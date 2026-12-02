package com.example.data.repository

import com.example.data.local.JapaneseAdvancedSeedData
import com.example.data.local.JapaneseSeedData
import com.example.data.local.JapaneseVocabExpansionSeedData
import com.example.data.local.KoreanAdvancedSeedData
import com.example.data.local.KoreanSeedData
import com.example.data.local.LevelSeedData
import com.example.data.local.QuizSeedData
import com.example.data.local.ScriptSeedData
import com.example.data.local.SoraLingoDao
import com.example.data.local.UserPreferences
import com.example.data.local.UserPreferencesRepository
import com.example.data.local.VocabBankLoader
import com.example.data.model.DailyProgressEntity
import com.example.data.model.FlashcardEntity
import com.example.data.model.GrammarLessonEntity
import com.example.data.model.LanguageTrack
import com.example.data.model.LevelProgressEntity
import com.example.data.model.LevelReadinessStatus
import com.example.data.model.QuizMode
import com.example.data.model.QuizQuestion
import com.example.data.model.QuizResultEntity
import com.example.data.model.ScriptCharacterEntity
import com.example.data.model.ScriptType
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.withContext
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale
import kotlin.math.ceil

class LearningRepository(
    private val dao: SoraLingoDao,
    private val prefsRepo: UserPreferencesRepository,
) {
    val preferencesFlow: Flow<UserPreferences> = prefsRepo.preferencesFlow
    val allLevelsFlow: Flow<List<LevelProgressEntity>> = dao.observeAllLevels()
    val allScriptsFlow: Flow<List<ScriptCharacterEntity>> = dao.observeAllScripts()
    val allFlashcardsFlow: Flow<List<FlashcardEntity>> = dao.observeAllFlashcards()
    val allGrammarFlow: Flow<List<GrammarLessonEntity>> = dao.observeAllGrammarLessons()
    val allDailyProgressFlow: Flow<List<DailyProgressEntity>> = dao.observeAllDailyProgress()
    val recentQuizzesFlow: Flow<List<QuizResultEntity>> = dao.observeRecentQuizResults()

    suspend fun ensureOfflineCurriculumSeeded() {
        val allSeedLevels = LevelSeedData.allLevels()
        if (dao.getLevelCount() < allSeedLevels.size) {
            dao.insertLevels(allSeedLevels)
        }
        val allSeedScripts = ScriptSeedData.allCharacters()
        if (dao.getScriptCount() < allSeedScripts.size) {
            dao.insertScripts(allSeedScripts)
        }
        val allSeedCards = withContext(Dispatchers.IO) {
            JapaneseSeedData.flashcards() +
                JapaneseAdvancedSeedData.flashcards() +
                JapaneseVocabExpansionSeedData.flashcards() +
                KoreanSeedData.flashcards() +
                KoreanAdvancedSeedData.flashcards() +
                VocabBankLoader.loadExpandedFlashcards()
        }
        if (dao.getFlashcardCount() < allSeedCards.size) {
            dao.insertFlashcards(allSeedCards)
        }
        val allSeedGrammar = JapaneseSeedData.grammarLessons() +
            JapaneseAdvancedSeedData.grammarLessons() +
            KoreanSeedData.grammarLessons() +
            KoreanAdvancedSeedData.grammarLessons()
        if (dao.getGrammarCount() < allSeedGrammar.size) {
            dao.insertGrammarLessons(allSeedGrammar)
        }
    }

    suspend fun setSelectedLanguage(language: LanguageTrack) {
        prefsRepo.setSelectedLanguage(language)
    }

    /**
     * Enforces strict sequential level lock: a user can only switch to an already-unlocked level.
     */
    suspend fun selectUnlockedLevel(language: LanguageTrack, levelCode: String): Boolean {
        ensureOfflineCurriculumSeeded()
        val levels = dao.getLevelsForLanguageOnce(language.code)
        val target = levels.firstOrNull { it.levelCode == levelCode } ?: return false
        if (!target.isUnlocked) {
            return false
        }
        prefsRepo.setSelectedLevel(language, levelCode)
        return true
    }

    suspend fun setDailyGoalXp(goalXp: Int) {
        prefsRepo.setDailyGoalXp(goalXp)
    }

    suspend fun setShowRomaji(show: Boolean) {
        prefsRepo.setShowRomaji(show)
    }

    suspend fun setReminderSettings(enabled: Boolean, hour: Int, minute: Int) {
        prefsRepo.setReminderSettings(enabled, hour, minute)
    }

    suspend fun setProfileOverrides(displayName: String?, photoUrl: String?) {
        prefsRepo.setProfileOverrides(displayName, photoUrl)
    }

    suspend fun setScriptMastered(scriptId: String, mastered: Boolean, previouslyMastered: Boolean) {
        dao.updateScriptMastered(scriptId, mastered)
        if (mastered && !previouslyMastered) {
            addDailyProgress(xpGain = 5)
        }
    }

    suspend fun recordFlashcardReview(cardId: String, masteryLevel: Int) {
        val now = System.currentTimeMillis()
        val intervalMillis = when (masteryLevel) {
            1 -> 4L * 60L * 60L * 1000L
            2 -> 24L * 60L * 60L * 1000L
            else -> 3L * 24L * 60L * 60L * 1000L
        }
        dao.updateFlashcardMastery(
            id = cardId,
            masteryLevel = masteryLevel,
            reviewedAt = now,
            nextReviewAt = now + intervalMillis
        )
        val xpGain = when (masteryLevel) {
            3 -> 10
            2 -> 8
            else -> 5
        }
        addDailyProgress(xpGain = xpGain, cardsDelta = 1)
    }

    suspend fun completeGrammarLesson(lessonId: String, score: Int) {
        dao.markGrammarCompleted(lessonId, score)
        val xpGain = 20 + (score * 5)
        addDailyProgress(xpGain = xpGain, grammarDelta = 1)
    }

    suspend fun generateQuiz(
        language: LanguageTrack,
        levelCode: String,
        mode: QuizMode,
    ): List<QuizQuestion> {
        ensureOfflineCurriculumSeeded()
        val levels = dao.getLevelsForLanguageOnce(language.code)
        val targetLevel = levels.firstOrNull { it.levelCode == levelCode }
        if (targetLevel == null || !targetLevel.isUnlocked) {
            return emptyList()
        }

        val cards = dao.getFlashcardsOnce(language.code)
        val grammar = dao.getGrammarLessonsOnce(language.code)
        val scripts = dao.getScriptsOnce(language.code)

        if (mode == QuizMode.LEVEL_EXAM) {
            val readiness = computeReadinessStatus(
                language = language.code,
                levelCode = levelCode,
                cards = cards.filter { it.levelCode == levelCode },
                grammar = grammar.filter { it.levelCode == levelCode },
                scripts = scripts,
            )
            if (!readiness.isExamEligible) {
                return emptyList()
            }
        }

        return QuizSeedData.buildQuiz(
            language = language,
            levelCode = levelCode,
            mode = mode,
            flashcards = cards,
            grammarLessons = grammar,
            scriptCharacters = scripts,
        )
    }

    /**
     * Records quiz completion and, if it was a LEVEL_EXAM meeting the level's passingPercent (80%/85%),
     * marks the current level passed and unlocks the immediate next level (never skipping).
     */
    suspend fun recordQuizCompletion(
        language: LanguageTrack,
        levelCode: String,
        mode: QuizMode,
        score: Int,
        totalQuestions: Int,
        xpEarned: Int,
    ): String? {
        val safeTotal = totalQuestions.coerceAtLeast(1)
        val scorePercent = (score * 100) / safeTotal
        val requiredPercent = LevelSeedData.ruleFor(language.code, levelCode).passingPercent
        val passedExam = mode == QuizMode.LEVEL_EXAM && scorePercent >= requiredPercent

        var newlyUnlockedLevelCode: String? = null
        var finalXp = xpEarned

        if (mode == QuizMode.LEVEL_EXAM) {
            val levels = dao.getLevelsForLanguageOnce(language.code)
            val currentLevel = levels.firstOrNull { it.levelCode == levelCode }
            if (currentLevel != null) {
                val alreadyPassed = currentLevel.isPassed
                dao.updateLevelExamResult(
                    levelId = currentLevel.levelId,
                    isPassed = alreadyPassed || passedExam,
                    scorePercent = scorePercent
                )
                if (passedExam) {
                    finalXp += 80
                    val nextLevel = levels.firstOrNull { it.orderIndex == currentLevel.orderIndex + 1 }
                    if (nextLevel != null && !nextLevel.isUnlocked) {
                        dao.unlockLevelByOrder(language.code, nextLevel.orderIndex)
                        newlyUnlockedLevelCode = nextLevel.levelCode
                    }
                }
            }
        }

        dao.insertQuizResult(
            QuizResultEntity(
                language = language.code,
                levelCode = levelCode,
                quizMode = mode.id,
                score = score,
                totalQuestions = totalQuestions,
                xpEarned = finalXp,
                passedExam = passedExam,
            )
        )
        addDailyProgress(xpGain = finalXp, quizzesDelta = 1)
        return newlyUnlockedLevelCode
    }

    private suspend fun addDailyProgress(
        xpGain: Int,
        cardsDelta: Int = 0,
        quizzesDelta: Int = 0,
        grammarDelta: Int = 0,
    ) {
        val today = todayDateKey()
        val existing = dao.getDailyProgress(today) ?: DailyProgressEntity(dateKey = today)
        dao.upsertDailyProgress(
            existing.copy(
                xpEarned = existing.xpEarned + xpGain,
                cardsReviewed = existing.cardsReviewed + cardsDelta,
                quizzesCompleted = existing.quizzesCompleted + quizzesDelta,
                grammarCompleted = existing.grammarCompleted + grammarDelta,
            )
        )
    }

    suspend fun restoreFromCloudIfNeeded(
        cloudTotalXp: Int,
        highestJpLevel: String,
        highestKrLevel: String,
        cloudDisplayName: String? = null,
        cloudPhotoUrl: String? = null,
    ) {
        ensureOfflineCurriculumSeeded()
        val currentPrefs = prefsRepo.preferencesFlow.first()
        if (currentPrefs.customDisplayName == null && !cloudDisplayName.isNullOrBlank()) {
            prefsRepo.setProfileOverrides(
                displayName = cloudDisplayName,
                photoUrl = currentPrefs.customPhotoUrl ?: cloudPhotoUrl,
            )
        } else if (currentPrefs.customPhotoUrl == null && !cloudPhotoUrl.isNullOrBlank()) {
            prefsRepo.setProfileOverrides(
                displayName = currentPrefs.customDisplayName,
                photoUrl = cloudPhotoUrl,
            )
        }
        val allDaily = dao.getDailyProgressTotalXpOnce()
        if (allDaily == 0 && cloudTotalXp > 0) {
            dao.upsertDailyProgress(
                DailyProgressEntity(
                    dateKey = "0000-cloud-sync",
                    xpEarned = cloudTotalXp,
                )
            )
        }

        val jpLevels = dao.getLevelsForLanguageOnce(LanguageTrack.JAPANESE.code)
        val targetJpOrder = jpLevels.firstOrNull { it.levelCode == highestJpLevel }?.orderIndex ?: 0
        jpLevels.filter { it.orderIndex <= targetJpOrder && !it.isUnlocked }.forEach { level ->
            dao.unlockLevelByOrder(LanguageTrack.JAPANESE.code, level.orderIndex)
        }

        val krLevels = dao.getLevelsForLanguageOnce(LanguageTrack.KOREAN.code)
        val targetKrOrder = krLevels.firstOrNull { it.levelCode == highestKrLevel }?.orderIndex ?: 0
        krLevels.filter { it.orderIndex <= targetKrOrder && !it.isUnlocked }.forEach { level ->
            dao.unlockLevelByOrder(LanguageTrack.KOREAN.code, level.orderIndex)
        }
    }

    companion object {
        private val dateFormat = SimpleDateFormat("yyyy-MM-dd", Locale.US)

        fun computeReadinessStatus(
            language: String,
            levelCode: String,
            cards: List<FlashcardEntity>,
            grammar: List<GrammarLessonEntity>,
            scripts: List<ScriptCharacterEntity>,
        ): LevelReadinessStatus {
            val rule = LevelSeedData.ruleFor(language, levelCode)
            val masteredCards = cards.count { it.masteryLevel >= 2 }
            val requiredCards = if (cards.isEmpty()) 0 else {
                ceil(cards.size * rule.minCardMasteryRatio).toInt().coerceAtLeast(1)
            }
            val completedGrammar = grammar.count { it.isCompleted }
            val requiredGrammar = if (rule.requireAllGrammar) grammar.size else 0

            val masteredHira = scripts.count {
                it.language == "jp" && it.scriptType == ScriptType.HIRAGANA.code && it.isMastered
            }
            val masteredKata = scripts.count {
                it.language == "jp" && it.scriptType == ScriptType.KATAKANA.code && it.isMastered
            }
            val masteredKanji = scripts.count {
                it.language == "jp" && it.scriptType == ScriptType.KANJI.code &&
                    it.levelCode == levelCode && it.isMastered
            }
            val masteredHangul = scripts.count {
                it.language == "kr" && it.isMastered
            }

            return LevelReadinessStatus(
                levelCode = levelCode,
                masteredCards = masteredCards,
                requiredCards = requiredCards,
                completedGrammar = completedGrammar,
                requiredGrammar = requiredGrammar,
                masteredHiragana = masteredHira,
                requiredHiragana = rule.minHiraganaMastered,
                masteredKatakana = masteredKata,
                requiredKatakana = rule.minKatakanaMastered,
                masteredKanji = masteredKanji,
                requiredKanji = rule.minKanjiMastered,
                masteredHangul = masteredHangul,
                requiredHangul = rule.minHangulMastered,
                examQuestionCount = rule.examQuestionCount,
                passingPercent = rule.passingPercent,
            )
        }

        fun todayDateKey(): String = dateFormat.format(Date())

        fun lastSevenDaysKeys(): List<Pair<String, String>> {
            val dayLabelFormat = SimpleDateFormat("EEE", Locale.forLanguageTag("id-ID"))
            val calendar = Calendar.getInstance()
            calendar.add(Calendar.DAY_OF_YEAR, -6)
            return (0..6).map {
                val date = calendar.time
                val key = dateFormat.format(date)
                val shortLabel = dayLabelFormat.format(date).take(3)
                calendar.add(Calendar.DAY_OF_YEAR, 1)
                key to shortLabel
            }
        }

        fun calculateStreak(progressList: List<DailyProgressEntity>): Int {
            val activeKeys = progressList.filter { it.xpEarned > 0 }.map { it.dateKey }.toSet()
            if (activeKeys.isEmpty()) return 0

            val calendar = Calendar.getInstance()
            val todayKey = dateFormat.format(calendar.time)
            if (!activeKeys.contains(todayKey)) {
                calendar.add(Calendar.DAY_OF_YEAR, -1)
                val yesterdayKey = dateFormat.format(calendar.time)
                if (!activeKeys.contains(yesterdayKey)) return 0
            }

            var streak = 0
            while (activeKeys.contains(dateFormat.format(calendar.time))) {
                streak++
                calendar.add(Calendar.DAY_OF_YEAR, -1)
            }
            return streak
        }
    }
}
