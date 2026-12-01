package com.example.ui.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.local.SoraLingoDatabase
import com.example.data.local.UserPreferences
import com.example.data.local.UserPreferencesRepository
import com.example.data.model.DailyProgressEntity
import com.example.data.model.FlashcardEntity
import com.example.data.model.GrammarExample
import com.example.data.model.GrammarExercise
import com.example.data.model.GrammarLessonEntity
import com.example.data.model.LanguageTrack
import com.example.data.model.LevelProgressEntity
import com.example.data.model.QuizMode
import com.example.data.model.QuizQuestion
import com.example.data.model.QuizResultEntity
import com.example.data.model.VocabCategory
import com.example.data.repository.LearningRepository
import com.example.notifications.ReminderScheduler
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import kotlinx.serialization.json.Json

enum class FlashcardFilter(val label: String) {
    ALL("Semua"),
    DUE("Perlu Ulang"),
    MASTERED("Sudah Hafal"),
}

data class WeeklyDayStat(
    val dateKey: String,
    val dayLabel: String,
    val xp: Int,
    val isToday: Boolean,
)

data class LearningBadge(
    val id: String,
    val title: String,
    val subtitle: String,
    val unlocked: Boolean,
)

data class QuizSessionState(
    val mode: QuizMode? = null,
    val language: LanguageTrack = LanguageTrack.JAPANESE,
    val levelCode: String = "N5",
    val questions: List<QuizQuestion> = emptyList(),
    val currentIndex: Int = 0,
    val selectedOptionIndex: Int? = null,
    val builtTokens: List<String> = emptyList(),
    val isChecked: Boolean = false,
    val isCorrect: Boolean = false,
    val correctCount: Int = 0,
    val comboCount: Int = 0,
    val xpEarned: Int = 0,
    val isFinished: Boolean = false,
    val passedPromotionExam: Boolean = false,
    val newlyUnlockedLevelCode: String? = null,
) {
    val currentQuestion: QuizQuestion? get() = questions.getOrNull(currentIndex)
    val progressFraction: Float
        get() = if (questions.isEmpty()) 0f else (currentIndex + if (isChecked) 1 else 0).toFloat() / questions.size
}

data class SoraLingoUiState(
    val isLoaded: Boolean = false,
    val preferences: UserPreferences = UserPreferences(),
    val levelsForLanguage: List<LevelProgressEntity> = emptyList(),
    val activeLevel: LevelProgressEntity? = null,
    val nextLevel: LevelProgressEntity? = null,
    val flashcardsForLanguage: List<FlashcardEntity> = emptyList(),
    val totalCardsInActiveLevel: Int = 0,
    val allFlashcardsCount: Int = 0,
    val selectedCategory: VocabCategory = VocabCategory.ALL,
    val flashcardFilter: FlashcardFilter = FlashcardFilter.ALL,
    val grammarLessonsForLanguage: List<GrammarLessonEntity> = emptyList(),
    val todayProgress: DailyProgressEntity = DailyProgressEntity(LearningRepository.todayDateKey()),
    val weeklyStats: List<WeeklyDayStat> = emptyList(),
    val currentStreak: Int = 0,
    val totalXp: Int = 0,
    val masteredJp: Int = 0,
    val totalJpCards: Int = 0,
    val masteredKr: Int = 0,
    val totalKrCards: Int = 0,
    val completedGrammarJp: Int = 0,
    val totalGrammarJp: Int = 0,
    val completedGrammarKr: Int = 0,
    val totalGrammarKr: Int = 0,
    val highestJpLevel: String = "N5",
    val highestKrLevel: String = "TOPIK 1",
    val recentQuizzes: List<QuizResultEntity> = emptyList(),
    val badges: List<LearningBadge> = emptyList(),
)

class SoraLingoViewModel(application: Application) : AndroidViewModel(application) {

    private val database = SoraLingoDatabase.getInstance(application)
    private val prefsRepo = UserPreferencesRepository(application)
    private val repository = LearningRepository(database.soraLingoDao(), prefsRepo)
    private val json = Json { ignoreUnknownKeys = true }

    private val _selectedCategory = MutableStateFlow(VocabCategory.ALL)
    private val _flashcardFilter = MutableStateFlow(FlashcardFilter.ALL)

    private val _quizState = MutableStateFlow(QuizSessionState())
    val quizState: StateFlow<QuizSessionState> = _quizState.asStateFlow()

    val uiState: StateFlow<SoraLingoUiState> = combine(
        repository.preferencesFlow,
        repository.allLevelsFlow,
        repository.allFlashcardsFlow,
        repository.allGrammarFlow,
        repository.allDailyProgressFlow,
        repository.recentQuizzesFlow,
        _selectedCategory,
        _flashcardFilter,
    ) { values ->
        val prefs = values[0] as UserPreferences
        @Suppress("UNCHECKED_CAST")
        val allLevels = values[1] as List<LevelProgressEntity>
        @Suppress("UNCHECKED_CAST")
        val allCards = values[2] as List<FlashcardEntity>
        @Suppress("UNCHECKED_CAST")
        val allGrammar = values[3] as List<GrammarLessonEntity>
        @Suppress("UNCHECKED_CAST")
        val allDaily = values[4] as List<DailyProgressEntity>
        @Suppress("UNCHECKED_CAST")
        val recentQuizzes = values[5] as List<QuizResultEntity>
        val category = values[6] as VocabCategory
        val cardFilter = values[7] as FlashcardFilter

        val activeLang = prefs.selectedLanguage
        val langCode = activeLang.code
        val langLevels = allLevels.filter { it.language == langCode }.sortedBy { it.orderIndex }

        val desiredLevelCode = prefs.activeLevelCode(activeLang)
        val activeLevel = langLevels.firstOrNull { it.levelCode == desiredLevelCode && it.isUnlocked }
            ?: langLevels.firstOrNull { it.isUnlocked }
        val activeLevelCode = activeLevel?.levelCode ?: desiredLevelCode
        val nextLevel = activeLevel?.let { curr ->
            langLevels.firstOrNull { it.orderIndex == curr.orderIndex + 1 }
        }

        val levelCards = allCards.filter { it.language == langCode && it.levelCode == activeLevelCode }
        val filteredCards = levelCards.filter { card ->
            val catMatch = category == VocabCategory.ALL || card.category == category.label
            val masteryMatch = when (cardFilter) {
                FlashcardFilter.ALL -> true
                FlashcardFilter.DUE -> card.masteryLevel < 3
                FlashcardFilter.MASTERED -> card.masteryLevel >= 3
            }
            catMatch && masteryMatch
        }

        val levelGrammar = allGrammar
            .filter { it.language == langCode && it.levelCode == activeLevelCode }
            .sortedBy { it.orderIndex }

        val todayKey = LearningRepository.todayDateKey()
        val todayProgress = allDaily.firstOrNull { it.dateKey == todayKey }
            ?: DailyProgressEntity(dateKey = todayKey)

        val dailyMap = allDaily.associateBy { it.dateKey }
        val weeklyStats = LearningRepository.lastSevenDaysKeys().map { (key, label) ->
            WeeklyDayStat(
                dateKey = key,
                dayLabel = label,
                xp = dailyMap[key]?.xpEarned ?: 0,
                isToday = key == todayKey
            )
        }

        val streak = LearningRepository.calculateStreak(allDaily)
        val totalXp = allDaily.sumOf { it.xpEarned }
        val jpCards = allCards.filter { it.language == "jp" }
        val krCards = allCards.filter { it.language == "kr" }
        val masteredJp = jpCards.count { it.masteryLevel >= 3 }
        val masteredKr = krCards.count { it.masteryLevel >= 3 }

        val jpGrammar = allGrammar.filter { it.language == "jp" }
        val krGrammar = allGrammar.filter { it.language == "kr" }
        val completedGrammarJp = jpGrammar.count { it.isCompleted }
        val completedGrammarKr = krGrammar.count { it.isCompleted }

        val jpLevels = allLevels.filter { it.language == "jp" }.sortedBy { it.orderIndex }
        val krLevels = allLevels.filter { it.language == "kr" }.sortedBy { it.orderIndex }
        val highestJp = jpLevels.lastOrNull { it.isUnlocked }?.levelCode ?: "N5"
        val highestKr = krLevels.lastOrNull { it.isUnlocked }?.levelCode ?: "TOPIK 1"
        val n1Passed = jpLevels.firstOrNull { it.levelCode == "N1" }?.isPassed == true
        val t6Passed = krLevels.firstOrNull { it.levelCode == "TOPIK 6" }?.isPassed == true
        val anyExamPassed = allLevels.any { it.isPassed }

        val badges = listOf(
            LearningBadge(
                id = "first_step",
                title = "Langkah Pertama",
                subtitle = "Raih XP pertamamu hari ini",
                unlocked = totalXp > 0
            ),
            LearningBadge(
                id = "first_promotion",
                title = "Naik Tingkat!",
                subtitle = "Lulus Tes Kenaikan Tingkat pertamamu",
                unlocked = anyExamPassed
            ),
            LearningBadge(
                id = "goal_hit",
                title = "Target Harian",
                subtitle = "Capai ${prefs.dailyGoalXp} XP dalam sehari",
                unlocked = todayProgress.xpEarned >= prefs.dailyGoalXp
            ),
            LearningBadge(
                id = "vocab_10",
                title = "Kolektor Kata",
                subtitle = "Hafalkan minimal 10 kartu kosakata",
                unlocked = (masteredJp + masteredKr) >= 10
            ),
            LearningBadge(
                id = "streak_3",
                title = "Konsisten 3 Hari",
                subtitle = "Pertahankan streak belajar 3 hari",
                unlocked = streak >= 3
            ),
            LearningBadge(
                id = "master_tier",
                title = "Master N1 / TOPIK 6",
                subtitle = "Tuntaskan ujian tingkat puncak Jepang atau Korea",
                unlocked = n1Passed || t6Passed
            ),
        )

        SoraLingoUiState(
            isLoaded = allCards.isNotEmpty(),
            preferences = prefs,
            levelsForLanguage = langLevels,
            activeLevel = activeLevel,
            nextLevel = nextLevel,
            flashcardsForLanguage = filteredCards,
            totalCardsInActiveLevel = levelCards.size,
            allFlashcardsCount = allCards.size,
            selectedCategory = category,
            flashcardFilter = cardFilter,
            grammarLessonsForLanguage = levelGrammar,
            todayProgress = todayProgress,
            weeklyStats = weeklyStats,
            currentStreak = streak,
            totalXp = totalXp,
            masteredJp = masteredJp,
            totalJpCards = jpCards.size,
            masteredKr = masteredKr,
            totalKrCards = krCards.size,
            completedGrammarJp = completedGrammarJp,
            totalGrammarJp = jpGrammar.size,
            completedGrammarKr = completedGrammarKr,
            totalGrammarKr = krGrammar.size,
            highestJpLevel = highestJp,
            highestKrLevel = highestKr,
            recentQuizzes = recentQuizzes,
            badges = badges,
        )
    }.stateIn(
        scope = viewModelScope,
        started = SharingStarted.WhileSubscribed(5000),
        initialValue = SoraLingoUiState()
    )

    init {
        viewModelScope.launch {
            repository.ensureOfflineCurriculumSeeded()
        }
    }

    fun selectLanguage(language: LanguageTrack) {
        viewModelScope.launch {
            repository.setSelectedLanguage(language)
        }
    }

    fun selectLevel(
        level: LevelProgressEntity,
        onLockedMessage: (String) -> Unit,
    ) {
        if (!level.isUnlocked) {
            val prev = uiState.value.levelsForLanguage
                .firstOrNull { it.orderIndex == level.orderIndex - 1 }
            val requirementText = if (prev != null) {
                "Tingkat ${level.levelCode} masih terkunci. Lulus Tes Kenaikan ${prev.levelCode} (min. 70%) terlebih dahulu."
            } else {
                "Tingkat ${level.levelCode} masih terkunci."
            }
            onLockedMessage(requirementText)
            return
        }
        viewModelScope.launch {
            repository.selectUnlockedLevel(
                language = LanguageTrack.fromCode(level.language),
                levelCode = level.levelCode
            )
        }
    }

    fun selectCategory(category: VocabCategory) {
        _selectedCategory.value = category
    }

    fun selectFlashcardFilter(filter: FlashcardFilter) {
        _flashcardFilter.value = filter
    }

    fun toggleRomaji() {
        val current = uiState.value.preferences.showRomaji
        viewModelScope.launch {
            repository.setShowRomaji(!current)
        }
    }

    fun rateFlashcard(cardId: String, masteryLevel: Int) {
        viewModelScope.launch {
            repository.recordFlashcardReview(cardId, masteryLevel)
        }
    }

    fun parseGrammarExamples(lesson: GrammarLessonEntity): List<GrammarExample> =
        runCatching { json.decodeFromString<List<GrammarExample>>(lesson.examplesJson) }
            .getOrDefault(emptyList())

    fun parseGrammarExercises(lesson: GrammarLessonEntity): List<GrammarExercise> =
        runCatching { json.decodeFromString<List<GrammarExercise>>(lesson.exercisesJson) }
            .getOrDefault(emptyList())

    fun completeGrammarLesson(lessonId: String, score: Int, total: Int) {
        viewModelScope.launch {
            repository.completeGrammarLesson(lessonId, score)
        }
    }

    fun setDailyGoalXp(goalXp: Int) {
        viewModelScope.launch {
            repository.setDailyGoalXp(goalXp)
        }
    }

    fun updateReminder(enabled: Boolean, hour: Int, minute: Int) {
        viewModelScope.launch {
            repository.setReminderSettings(enabled, hour, minute)
            val app = getApplication<Application>()
            if (enabled) {
                ReminderScheduler.scheduleDailyReminder(app, hour, minute)
            } else {
                ReminderScheduler.cancelDailyReminder(app)
            }
        }
    }

    fun startQuiz(mode: QuizMode, levelCodeOverride: String? = null) {
        val language = uiState.value.preferences.selectedLanguage
        val activeCode = levelCodeOverride
            ?: uiState.value.activeLevel?.levelCode
            ?: uiState.value.preferences.activeLevelCode(language)

        viewModelScope.launch {
            val questions = repository.generateQuiz(language, activeCode, mode)
            if (questions.isNotEmpty()) {
                _quizState.value = QuizSessionState(
                    mode = mode,
                    language = language,
                    levelCode = activeCode,
                    questions = questions,
                    currentIndex = 0,
                )
            }
        }
    }

    fun selectQuizOption(index: Int) {
        _quizState.update { state ->
            if (state.isChecked) state else state.copy(selectedOptionIndex = index)
        }
    }

    fun toggleSentenceToken(token: String) {
        _quizState.update { state ->
            if (state.isChecked) return@update state
            val updated = if (state.builtTokens.contains(token)) {
                state.builtTokens - token
            } else {
                state.builtTokens + token
            }
            state.copy(builtTokens = updated)
        }
    }

    fun removeBuiltTokenAt(index: Int) {
        _quizState.update { state ->
            if (state.isChecked || index !in state.builtTokens.indices) return@update state
            val updated = state.builtTokens.toMutableList().apply { removeAt(index) }
            state.copy(builtTokens = updated)
        }
    }

    fun checkQuizAnswer() {
        _quizState.update { state ->
            val q = state.currentQuestion ?: return@update state
            if (state.isChecked) return@update state

            val correct = when (q) {
                is QuizQuestion.MultipleChoice -> state.selectedOptionIndex == q.correctIndex
                is QuizQuestion.SentenceBuilder -> state.builtTokens == q.expectedTokens
            }
            val baseXp = state.mode?.xpRewardPerCorrect ?: 12
            val newCombo = if (correct) state.comboCount + 1 else 0
            val comboBonus = if (correct && newCombo >= 3) 5 else 0
            val gained = if (correct) baseXp + comboBonus else 3

            state.copy(
                isChecked = true,
                isCorrect = correct,
                correctCount = state.correctCount + if (correct) 1 else 0,
                comboCount = newCombo,
                xpEarned = state.xpEarned + gained,
            )
        }
    }

    fun advanceQuiz() {
        val current = _quizState.value
        if (!current.isChecked) return
        val nextIdx = current.currentIndex + 1
        if (nextIdx >= current.questions.size) {
            val mode = current.mode ?: QuizMode.MIXED
            val total = current.questions.size.coerceAtLeast(1)
            val percent = (current.correctCount * 100) / total
            val passedExam = mode == QuizMode.LEVEL_EXAM && percent >= LearningRepository.PASSING_EXAM_PERCENT
            val bonusXp = if (passedExam) 50 else 0

            viewModelScope.launch {
                val newlyUnlocked = repository.recordQuizCompletion(
                    language = current.language,
                    levelCode = current.levelCode,
                    mode = mode,
                    score = current.correctCount,
                    totalQuestions = current.questions.size,
                    xpEarned = current.xpEarned,
                )
                _quizState.update {
                    it.copy(
                        isFinished = true,
                        xpEarned = it.xpEarned + bonusXp,
                        passedPromotionExam = passedExam,
                        newlyUnlockedLevelCode = newlyUnlocked,
                    )
                }
            }
        } else {
            _quizState.update {
                it.copy(
                    currentIndex = nextIdx,
                    selectedOptionIndex = null,
                    builtTokens = emptyList(),
                    isChecked = false,
                    isCorrect = false,
                )
            }
        }
    }

    fun switchToNewlyUnlockedLevel(levelCode: String) {
        val lang = _quizState.value.language
        viewModelScope.launch {
            repository.selectUnlockedLevel(lang, levelCode)
        }
        _quizState.value = QuizSessionState()
    }

    fun exitQuiz() {
        _quizState.value = QuizSessionState()
    }
}
