package com.example

import com.example.data.local.DokkaiSeedData
import com.example.data.local.JapaneseAdvancedSeedData
import com.example.data.local.JapaneseSeedData
import com.example.data.local.KoreanAdvancedSeedData
import com.example.data.local.KoreanSeedData
import com.example.data.local.LevelSeedData
import com.example.data.local.QuizSeedData
import com.example.data.local.ScriptSeedData
import com.example.data.model.DailyProgressEntity
import com.example.data.model.GrammarExample
import com.example.data.model.GrammarExercise
import com.example.data.model.LanguageTrack
import com.example.data.model.QuizMode
import com.example.data.model.QuizQuestion
import com.example.data.model.ScriptType
import com.example.data.repository.LearningRepository
import kotlinx.serialization.json.Json
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

class ExampleUnitTest {

    private val json = Json { ignoreUnknownKeys = true }

    @Test
    fun offlineCurriculumAndScriptsAreValidAcrossAllLevels() {
        val allCards = JapaneseSeedData.flashcards() +
            JapaneseAdvancedSeedData.flashcards() +
            KoreanSeedData.flashcards() +
            KoreanAdvancedSeedData.flashcards()
        assertEquals(145, allCards.size)

        val lessons = JapaneseSeedData.grammarLessons() +
            JapaneseAdvancedSeedData.grammarLessons() +
            KoreanSeedData.grammarLessons() +
            KoreanAdvancedSeedData.grammarLessons()
        assertEquals(40, lessons.size)

        lessons.forEach { lesson ->
            val examples = json.decodeFromString<List<GrammarExample>>(lesson.examplesJson)
            val exercises = json.decodeFromString<List<GrammarExercise>>(lesson.exercisesJson)
            assertTrue(examples.isNotEmpty())
            assertEquals(3, exercises.size)
            exercises.forEach { ex ->
                assertTrue(ex.correctIndex in ex.options.indices)
            }
        }

        val scripts = ScriptSeedData.allCharacters()
        assertEquals(51, scripts.count { it.scriptType == ScriptType.HIRAGANA.code })
        assertEquals(51, scripts.count { it.scriptType == ScriptType.KATAKANA.code })
        assertEquals(70, scripts.count { it.scriptType == ScriptType.KANJI.code })
        assertEquals(32, scripts.count { it.language == "kr" })
    }

    @Test
    fun onlyFirstLevelIsInitiallyUnlockedForBothLanguages() {
        val levels = LevelSeedData.allLevels()
        val jpLevels = levels.filter { it.language == "jp" }.sortedBy { it.orderIndex }
        val krLevels = levels.filter { it.language == "kr" }.sortedBy { it.orderIndex }

        assertEquals(listOf("N5", "N4", "N3", "N2", "N1"), jpLevels.map { it.levelCode })
        assertTrue(jpLevels.first().isUnlocked)
        jpLevels.drop(1).forEach { assertFalse("JP ${it.levelCode} must start locked", it.isUnlocked) }

        assertEquals(
            listOf("TOPIK 1", "TOPIK 2", "TOPIK 3", "TOPIK 4", "TOPIK 5", "TOPIK 6"),
            krLevels.map { it.levelCode }
        )
        assertTrue(krLevels.first().isUnlocked)
        krLevels.drop(1).forEach { assertFalse("KR ${it.levelCode} must start locked", it.isUnlocked) }
    }

    @Test
    fun n5PromotionExamRequiresVocabGrammarAndScriptsBeforeUnlocking() {
        val n5Cards = JapaneseSeedData.flashcards()
        val n5Grammar = JapaneseSeedData.grammarLessons()
        val jpScripts = ScriptSeedData.allCharacters().filter { it.language == "jp" }

        val initialReadiness = LearningRepository.computeReadinessStatus(
            language = "jp",
            levelCode = "N5",
            cards = n5Cards,
            grammar = n5Grammar,
            scripts = jpScripts,
        )
        assertFalse(initialReadiness.isExamEligible)
        assertEquals(15, initialReadiness.examQuestionCount)
        assertEquals(80, initialReadiness.passingPercent)

        val studiedCards = n5Cards.mapIndexed { idx, card ->
            if (idx < initialReadiness.requiredCards) card.copy(masteryLevel = 2) else card
        }
        val completedGrammar = n5Grammar.map { it.copy(isCompleted = true) }

        var hiraDone = 0
        var kataDone = 0
        var kanjiDone = 0
        val studiedScripts = jpScripts.map { script ->
            when {
                script.scriptType == ScriptType.HIRAGANA.code && hiraDone < 10 -> {
                    hiraDone++
                    script.copy(isMastered = true)
                }
                script.scriptType == ScriptType.KATAKANA.code && kataDone < 10 -> {
                    kataDone++
                    script.copy(isMastered = true)
                }
                script.scriptType == ScriptType.KANJI.code && script.levelCode == "N5" && kanjiDone < 10 -> {
                    kanjiDone++
                    script.copy(isMastered = true)
                }
                else -> script
            }
        }

        val readyStatus = LearningRepository.computeReadinessStatus(
            language = "jp",
            levelCode = "N5",
            cards = studiedCards,
            grammar = completedGrammar,
            scripts = studiedScripts,
        )
        assertTrue(readyStatus.isExamEligible)
    }

    @Test
    fun quizGeneratorProducesComprehensivePromotionExamsAndDokkaiAcrossAllLevels() {
        val allCards = JapaneseSeedData.flashcards() +
            JapaneseAdvancedSeedData.flashcards() +
            KoreanSeedData.flashcards() +
            KoreanAdvancedSeedData.flashcards()
        val allGrammar = JapaneseSeedData.grammarLessons() +
            JapaneseAdvancedSeedData.grammarLessons() +
            KoreanSeedData.grammarLessons() +
            KoreanAdvancedSeedData.grammarLessons()
        val allScripts = ScriptSeedData.allCharacters()

        LevelSeedData.allLevels().forEach { level ->
            val track = LanguageTrack.fromCode(level.language)
            val expectedCount = LevelSeedData.ruleFor(level.language, level.levelCode).examQuestionCount
            val exam = QuizSeedData.buildQuiz(
                language = track,
                levelCode = level.levelCode,
                mode = QuizMode.LEVEL_EXAM,
                flashcards = allCards,
                grammarLessons = allGrammar,
                scriptCharacters = allScripts,
            )
            assertEquals("Expected exact exam count for ${level.levelCode}", expectedCount, exam.size)
            assertTrue(
                "Expected at least one Dokkai reading passage in ${level.levelCode} exam",
                exam.any { it is QuizQuestion.MultipleChoice && !it.passageText.isNullOrBlank() }
            )
            assertTrue(
                "Expected reading comprehension questions in DokkaiSeedData for ${level.levelCode}",
                DokkaiSeedData.readingQuestions(track, level.levelCode).isNotEmpty()
            )
        }
    }

    @Test
    fun streakCalculationCountsConsecutiveDays() {
        val fmt = SimpleDateFormat("yyyy-MM-dd", Locale.US)
        val cal = Calendar.getInstance()
        val today = fmt.format(cal.time)
        cal.add(Calendar.DAY_OF_YEAR, -1)
        val yesterday = fmt.format(cal.time)
        cal.add(Calendar.DAY_OF_YEAR, -1)
        val twoDaysAgo = fmt.format(cal.time)

        val progress = listOf(
            DailyProgressEntity(dateKey = today, xpEarned = 40),
            DailyProgressEntity(dateKey = yesterday, xpEarned = 50),
            DailyProgressEntity(dateKey = twoDaysAgo, xpEarned = 30),
        )
        assertEquals(3, LearningRepository.calculateStreak(progress))
    }
}
