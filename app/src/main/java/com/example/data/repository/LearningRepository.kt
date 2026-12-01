package com.example.data.repository

import com.example.data.local.JapaneseAdvancedSeedData
import com.example.data.local.JapaneseSeedData
import com.example.data.local.KoreanAdvancedSeedData
import com.example.data.local.KoreanSeedData
import com.example.data.local.LevelSeedData
import com.example.data.local.QuizSeedData
import com.example.data.local.SoraLingoDao
import com.example.data.local.UserPreferences
import com.example.data.local.UserPreferencesRepository
import com.example.data.model.DailyProgressEntity
import com.example.data.model.FlashcardEntity
import com.example.data.model.GrammarLessonEntity
import com.example.data.model.LanguageTrack
import com.example.data.model.LevelProgressEntity
import com.example.data.model.QuizMode
import com.example.data.model.QuizQuestion
import com.example.data.model.QuizResultEntity
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.first
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale

class LearningRepository(
    private val dao: SoraLingoDao,
    private val prefsRepo: UserPreferencesRepository,
) {
    val preferencesFlow: Flow<UserPreferences> = prefsRepo.preferencesFlow
    val allLevelsFlow: Flow<List<LevelProgressEntity>> = dao.observeAllLevels()
    val allFlashcardsFlow: Flow<List<FlashcardEntity>> = dao.observeAllFlashcards()
    val allGrammarFlow: Flow<List<GrammarLessonEntity>> = dao.observeAllGrammarLessons()
    val allDailyProgressFlow: Flow<List<DailyProgressEntity>> = dao.observeAllDailyProgress()
    val recentQuizzesFlow: Flow<List<QuizResultEntity>> = dao.observeRecentQuizResults()

    suspend fun ensureOfflineCurriculumSeeded() {
        val allSeedLevels = LevelSeedData.allLevels()
        if (dao.getLevelCount() < allSeedLevels.size) {
            dao.insertLevels(allSeedLevels)
        }
        val allSeedCards = JapaneseSeedData.flashcards() +
            JapaneseAdvancedSeedData.flashcards() +
            KoreanSeedData.flashcards() +
            KoreanAdvancedSeedData.flashcards()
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
        return QuizSeedData.buildQuiz(
            language = language,
            levelCode = levelCode,
            mode = mode,
            flashcards = cards,
            grammarLessons = grammar
        )
    }

    /**
     * Records quiz completion and, if it was a LEVEL_EXAM with >= 70% score,
     * marks the current level passed and unlocks the immediate next level (never skipping).
     * Returns the newly unlocked level code if a promotion occurred, or null otherwise.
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
        val passedExam = mode == QuizMode.LEVEL_EXAM && scorePercent >= PASSING_EXAM_PERCENT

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
                    finalXp += 50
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

    companion object {
        const val PASSING_EXAM_PERCENT = 70
        private val dateFormat = SimpleDateFormat("yyyy-MM-dd", Locale.US)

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
