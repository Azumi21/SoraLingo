package com.example

import com.example.data.local.JapaneseAdvancedSeedData
import com.example.data.local.JapaneseSeedData
import com.example.data.local.KoreanAdvancedSeedData
import com.example.data.local.KoreanSeedData
import com.example.data.local.LevelSeedData
import com.example.data.local.QuizSeedData
import com.example.data.model.DailyProgressEntity
import com.example.data.model.GrammarExample
import com.example.data.model.GrammarExercise
import com.example.data.model.LanguageTrack
import com.example.data.model.QuizMode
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
    fun offlineCurriculumSeedDataIsValidAcrossAllLevels() {
        val allCards = JapaneseSeedData.flashcards() +
            JapaneseAdvancedSeedData.flashcards() +
            KoreanSeedData.flashcards() +
            KoreanAdvancedSeedData.flashcards()
        assertEquals(140, allCards.size)

        val lessons = JapaneseSeedData.grammarLessons() +
            JapaneseAdvancedSeedData.grammarLessons() +
            KoreanSeedData.grammarLessons() +
            KoreanAdvancedSeedData.grammarLessons()
        assertEquals(39, lessons.size)

        lessons.forEach { lesson ->
            val examples = json.decodeFromString<List<GrammarExample>>(lesson.examplesJson)
            val exercises = json.decodeFromString<List<GrammarExercise>>(lesson.exercisesJson)
            assertTrue(examples.isNotEmpty())
            assertEquals(3, exercises.size)
            exercises.forEach { ex ->
                assertTrue(ex.correctIndex in ex.options.indices)
            }
        }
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
    fun quizGeneratorProducesPromotionExamsAndPracticeForAllLevels() {
        val allCards = JapaneseSeedData.flashcards() +
            JapaneseAdvancedSeedData.flashcards() +
            KoreanSeedData.flashcards() +
            KoreanAdvancedSeedData.flashcards()
        val allGrammar = JapaneseSeedData.grammarLessons() +
            JapaneseAdvancedSeedData.grammarLessons() +
            KoreanSeedData.grammarLessons() +
            KoreanAdvancedSeedData.grammarLessons()

        LevelSeedData.allLevels().forEach { level ->
            val track = LanguageTrack.fromCode(level.language)
            val exam = QuizSeedData.buildQuiz(
                language = track,
                levelCode = level.levelCode,
                mode = QuizMode.LEVEL_EXAM,
                flashcards = allCards,
                grammarLessons = allGrammar
            )
            assertTrue("Expected exam questions for ${level.levelCode}", exam.size >= 7)

            val mixed = QuizSeedData.buildQuiz(
                language = track,
                levelCode = level.levelCode,
                mode = QuizMode.MIXED,
                flashcards = allCards,
                grammarLessons = allGrammar
            )
            assertTrue("Expected mixed quiz questions for ${level.levelCode}", mixed.isNotEmpty())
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
