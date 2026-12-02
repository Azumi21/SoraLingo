package com.example.ui.viewmodel

import android.content.Context
import android.net.Uri
import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.auth.GoogleAuthHelper
import com.example.data.local.LevelSeedData
import com.example.data.local.SoraLingoDatabase
import com.example.data.local.UserPreferences
import com.example.data.model.DailyProgressEntity
import com.example.data.model.FlashcardEntity
import com.example.data.model.GrammarExample
import com.example.data.model.GrammarExercise
import com.example.data.model.GrammarLessonEntity
import com.example.data.model.LanguageTrack
import com.example.data.model.LevelProgressEntity
import com.example.data.model.LevelReadinessStatus
import com.example.data.model.QuizMode
import com.example.data.model.QuizQuestion
import com.example.data.model.QuizResultEntity
import com.example.data.model.ScriptCharacterEntity
import com.example.data.model.ScriptType
import com.example.data.model.VocabCategory
import com.example.data.remote.CloudLeaderboardRepository
import com.example.data.remote.CloudUiState
import com.example.data.remote.LeaderboardEntry
import com.example.data.remote.friendlyFirestoreMessage
import com.example.data.repository.LearningRepository
import com.example.notifications.ReminderScheduler
import com.example.utils.AvatarImageHelper
import com.google.firebase.Firebase
import com.google.firebase.auth.FirebaseAuthRecentLoginRequiredException
import com.google.firebase.auth.auth
import com.google.firebase.auth.userProfileChangeRequest
import com.google.firebase.firestore.FirebaseFirestoreException
import kotlinx.coroutines.CancellationException
import kotlinx.coroutines.FlowPreview
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.debounce
import kotlinx.coroutines.flow.distinctUntilChanged
import kotlinx.coroutines.flow.filter
import kotlinx.coroutines.flow.first
import kotlinx.coroutines.flow.map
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
    val passingPercentRequired: Int = 80,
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
    val currentUserId: String = "",
    val userDisplayName: String = "Pelajar SoraLingo",
    val userEmail: String? = null,
    val userPhotoUrl: String? = null,
    val googleDefaultPhotoUrl: String? = null,
    val preferences: UserPreferences = UserPreferences(),
    val levelsForLanguage: List<LevelProgressEntity> = emptyList(),
    val activeLevel: LevelProgressEntity? = null,
    val nextLevel: LevelProgressEntity? = null,
    val activeReadiness: LevelReadinessStatus? = null,
    val scriptsForLanguage: List<ScriptCharacterEntity> = emptyList(),
    val masteredHiraganaCount: Int = 0,
    val totalHiraganaCount: Int = 0,
    val masteredKatakanaCount: Int = 0,
    val totalKatakanaCount: Int = 0,
    val masteredKanjiCount: Int = 0,
    val totalKanjiCount: Int = 0,
    val masteredHangulCount: Int = 0,
    val totalHangulCount: Int = 0,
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

private data class CloudSyncSnapshotKey(
    val displayName: String,
    val photoUrl: String?,
    val selectedLanguage: String,
    val highestJpLevel: String,
    val highestKrLevel: String,
    val totalXp: Int,
    val currentStreak: Int,
    val masteredCount: Int,
    val completedGrammarCount: Int,
)

@OptIn(FlowPreview::class)
class SoraLingoViewModel(
    private val appContext: Context,
    private val repository: LearningRepository,
    private val cloudRepo: CloudLeaderboardRepository,
    private val currentUserId: String,
    private val userDisplayName: String,
    private val userEmail: String?,
    private val userPhotoUrl: String?,
) : ViewModel() {

    private val json = Json { ignoreUnknownKeys = true }

    private val _selectedCategory = MutableStateFlow(VocabCategory.ALL)
    private val _flashcardFilter = MutableStateFlow(FlashcardFilter.ALL)

    private val _quizState = MutableStateFlow(QuizSessionState())
    val quizState: StateFlow<QuizSessionState> = _quizState.asStateFlow()

    private val _progressTabIndex = MutableStateFlow(0)
    val progressTabIndex: StateFlow<Int> = _progressTabIndex.asStateFlow()

    private val _isSyncingCloud = MutableStateFlow(false)
    val isSyncingCloud: StateFlow<Boolean> = _isSyncingCloud.asStateFlow()

    private val _isDeletingAccount = MutableStateFlow(false)
    val isDeletingAccount: StateFlow<Boolean> = _isDeletingAccount.asStateFlow()

    private val _isSavingProfile = MutableStateFlow(false)
    val isSavingProfile: StateFlow<Boolean> = _isSavingProfile.asStateFlow()

    val leaderboardState: StateFlow<CloudUiState<List<LeaderboardEntry>>> =
        cloudRepo.observeLeaderboard()
            .map<List<LeaderboardEntry>, CloudUiState<List<LeaderboardEntry>>> {
                CloudUiState.Success(it)
            }
            .catch { error ->
                val firestoreError = generateSequence(error) { it.cause }
                    .filterIsInstance<FirebaseFirestoreException>()
                    .firstOrNull()
                if (firestoreError == null && error is CancellationException) throw error
                val rootError = firestoreError ?: error
                Log.w(TAG, "Error observing leaderboard", rootError)
                emit(CloudUiState.Error(friendlyFirestoreMessage(rootError)))
            }
            .stateIn(
                scope = viewModelScope,
                started = SharingStarted.WhileSubscribed(0L),
                initialValue = CloudUiState.Loading
            )

    private var cloudSyncJob: Job? = null

    val uiState: StateFlow<SoraLingoUiState> = combine(
        repository.preferencesFlow,
        repository.allLevelsFlow,
        repository.allScriptsFlow,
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
        val allScripts = values[2] as List<ScriptCharacterEntity>
        @Suppress("UNCHECKED_CAST")
        val allCards = values[3] as List<FlashcardEntity>
        @Suppress("UNCHECKED_CAST")
        val allGrammar = values[4] as List<GrammarLessonEntity>
        @Suppress("UNCHECKED_CAST")
        val allDaily = values[5] as List<DailyProgressEntity>
        @Suppress("UNCHECKED_CAST")
        val recentQuizzes = values[6] as List<QuizResultEntity>
        val category = values[7] as VocabCategory
        val cardFilter = values[8] as FlashcardFilter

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

        val langScripts = allScripts.filter { it.language == langCode }.sortedBy { it.orderIndex }
        val jpScripts = allScripts.filter { it.language == "jp" }
        val krScripts = allScripts.filter { it.language == "kr" }
        val hira = jpScripts.filter { it.scriptType == ScriptType.HIRAGANA.code }
        val kata = jpScripts.filter { it.scriptType == ScriptType.KATAKANA.code }
        val kanji = jpScripts.filter { it.scriptType == ScriptType.KANJI.code }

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

        val activeReadiness = LearningRepository.computeReadinessStatus(
            language = langCode,
            levelCode = activeLevelCode,
            cards = levelCards,
            grammar = levelGrammar,
            scripts = langScripts,
        )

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
                id = "script_starter",
                title = "Penjelajah Aksara",
                subtitle = "Kuasai minimal 20 karakter Hiragana/Katakana/Kanji/Hangul",
                unlocked = allScripts.count { it.isMastered } >= 20
            ),
            LearningBadge(
                id = "first_promotion",
                title = "Naik Tingkat Resmi!",
                subtitle = "Lulus Ujian Kenaikan Tingkat pertamamu (min. 80%)",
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
                id = "master_tier",
                title = "Master N1 / TOPIK 6",
                subtitle = "Tuntaskan ujian tingkat puncak Jepang atau Korea",
                unlocked = n1Passed || t6Passed
            ),
        )

        val effectiveDisplayName = prefs.customDisplayName?.takeIf { it.isNotBlank() } ?: userDisplayName
        val effectivePhotoUrl = prefs.customPhotoUrl?.takeIf { it.isNotBlank() } ?: userPhotoUrl

        SoraLingoUiState(
            isLoaded = allCards.isNotEmpty(),
            currentUserId = currentUserId,
            userDisplayName = effectiveDisplayName,
            userEmail = userEmail,
            userPhotoUrl = effectivePhotoUrl,
            googleDefaultPhotoUrl = userPhotoUrl,
            preferences = prefs,
            levelsForLanguage = langLevels,
            activeLevel = activeLevel,
            nextLevel = nextLevel,
            activeReadiness = activeReadiness,
            scriptsForLanguage = langScripts,
            masteredHiraganaCount = hira.count { it.isMastered },
            totalHiraganaCount = hira.size,
            masteredKatakanaCount = kata.count { it.isMastered },
            totalKatakanaCount = kata.size,
            masteredKanjiCount = kanji.count { it.isMastered },
            totalKanjiCount = kanji.size,
            masteredHangulCount = krScripts.count { it.isMastered },
            totalHangulCount = krScripts.size,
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
        started = SharingStarted.WhileSubscribed(STOP_TIMEOUT_MILLIS),
        initialValue = SoraLingoUiState(
            currentUserId = currentUserId,
            userDisplayName = userDisplayName,
            userEmail = userEmail,
            userPhotoUrl = userPhotoUrl,
            googleDefaultPhotoUrl = userPhotoUrl,
        )
    )

    init {
        cloudSyncJob = viewModelScope.launch {
            repository.ensureOfflineCurriculumSeeded()

            // Restore cloud XP/unlocked levels & custom profile first if user logs in on a clean device
            cloudRepo.fetchUserProfile(currentUserId).onSuccess { cloudProfile ->
                if (cloudProfile != null) {
                    repository.restoreFromCloudIfNeeded(
                        cloudTotalXp = cloudProfile.totalXp.toInt(),
                        highestJpLevel = cloudProfile.highestJpLevel,
                        highestKrLevel = cloudProfile.highestKrLevel,
                        cloudDisplayName = cloudProfile.displayName,
                        cloudPhotoUrl = cloudProfile.photoUrl,
                    )
                }
            }

            // Wait until local curriculum state is ready, then keep cloud profile & leaderboard synced
            uiState.filter { it.isLoaded }.first()
            uiState
                .filter { it.isLoaded }
                .map { state ->
                    CloudSyncSnapshotKey(
                        displayName = state.userDisplayName,
                        photoUrl = state.userPhotoUrl,
                        selectedLanguage = state.preferences.selectedLanguage.code,
                        highestJpLevel = state.highestJpLevel,
                        highestKrLevel = state.highestKrLevel,
                        totalXp = state.totalXp,
                        currentStreak = state.currentStreak,
                        masteredCount = state.masteredJp + state.masteredKr,
                        completedGrammarCount = state.completedGrammarJp + state.completedGrammarKr,
                    )
                }
                .distinctUntilChanged()
                .debounce(400L)
                .collect { key ->
                    pushToCloud(key)
                }
        }
    }

    fun selectProgressTab(index: Int) {
        _progressTabIndex.value = index.coerceIn(0, 1)
    }

    fun syncCloudNow(onComplete: ((String) -> Unit)? = null) {
        val state = uiState.value
        if (!state.isLoaded) return
        viewModelScope.launch {
            val res = pushToCloud(
                CloudSyncSnapshotKey(
                    displayName = state.userDisplayName,
                    photoUrl = state.userPhotoUrl,
                    selectedLanguage = state.preferences.selectedLanguage.code,
                    highestJpLevel = state.highestJpLevel,
                    highestKrLevel = state.highestKrLevel,
                    totalXp = state.totalXp,
                    currentStreak = state.currentStreak,
                    masteredCount = state.masteredJp + state.masteredKr,
                    completedGrammarCount = state.completedGrammarJp + state.completedGrammarKr,
                )
            )
            res.onSuccess {
                onComplete?.invoke("Progres dan peringkat akun berhasil disinkronkan.")
            }.onFailure { err ->
                onComplete?.invoke(friendlyFirestoreMessage(err))
            }
        }
    }

    fun updateProfile(
        newDisplayName: String,
        selectedPhotoUrl: String?,
        pickedImageUri: Uri?,
        onResult: (success: Boolean, message: String) -> Unit,
    ) {
        val trimmedName = newDisplayName.trim()
        if (trimmedName.isEmpty()) {
            onResult(false, "Nama tampilan tidak boleh kosong.")
            return
        }
        val safeName = trimmedName.take(80)
        if (_isSavingProfile.value) return

        viewModelScope.launch {
            _isSavingProfile.value = true
            try {
                val resolvedPhoto = if (pickedImageUri != null) {
                    val compressed = AvatarImageHelper.compressUriToDataUri(appContext, pickedImageUri)
                    if (compressed.isFailure) {
                        onResult(
                            false,
                            compressed.exceptionOrNull()?.localizedMessage
                                ?: "Gagal memproses foto profil yang dipilih."
                        )
                        return@launch
                    }
                    compressed.getOrNull()
                } else {
                    selectedPhotoUrl?.trim()?.takeIf { it.isNotEmpty() }
                }

                // Store null in DataStore if matching Google default photo so reverting stays clean
                val photoOverride = if (resolvedPhoto == userPhotoUrl) null else resolvedPhoto
                repository.setProfileOverrides(
                    displayName = safeName,
                    photoUrl = photoOverride,
                )

                runCatching {
                    val req = userProfileChangeRequest {
                        displayName = safeName
                    }
                    Firebase.auth.currentUser?.updateProfile(req)
                }

                val state = uiState.value
                val syncResult = pushToCloud(
                    CloudSyncSnapshotKey(
                        displayName = safeName,
                        photoUrl = resolvedPhoto,
                        selectedLanguage = state.preferences.selectedLanguage.code,
                        highestJpLevel = state.highestJpLevel,
                        highestKrLevel = state.highestKrLevel,
                        totalXp = state.totalXp,
                        currentStreak = state.currentStreak,
                        masteredCount = state.masteredJp + state.masteredKr,
                        completedGrammarCount = state.completedGrammarJp + state.completedGrammarKr,
                    )
                )
                if (syncResult.isSuccess) {
                    onResult(true, "Profil akun dan peringkat berhasil diperbarui.")
                } else {
                    onResult(
                        true,
                        "Profil tersimpan di perangkat. Sinkronisasi peringkat akan dilanjutkan saat online."
                    )
                }
            } finally {
                _isSavingProfile.value = false
            }
        }
    }

    private suspend fun pushToCloud(snapshot: CloudSyncSnapshotKey): Result<Unit> {
        _isSyncingCloud.value = true
        return try {
            cloudRepo.syncAccountAndLeaderboard(
                userId = currentUserId,
                displayName = snapshot.displayName,
                email = userEmail,
                photoUrl = snapshot.photoUrl,
                selectedLanguage = snapshot.selectedLanguage,
                highestJpLevel = snapshot.highestJpLevel,
                highestKrLevel = snapshot.highestKrLevel,
                totalXp = snapshot.totalXp,
                currentStreak = snapshot.currentStreak,
                masteredCount = snapshot.masteredCount,
                completedGrammarCount = snapshot.completedGrammarCount,
            )
        } finally {
            _isSyncingCloud.value = false
        }
    }

    fun signOut() {
        cloudSyncJob?.cancel()
        cloudSyncJob = null
        viewModelScope.launch {
            GoogleAuthHelper.signOutCleanly(appContext)
        }
    }

    fun deleteAccount(
        activityContext: Context,
        onError: (String) -> Unit,
    ) {
        if (_isDeletingAccount.value) return
        viewModelScope.launch {
            _isDeletingAccount.value = true
            try {
                val user = Firebase.auth.currentUser
                val lastSignIn = user?.metadata?.lastSignInTimestamp ?: 0L
                val isRecentLogin = lastSignIn > 0L && (System.currentTimeMillis() - lastSignIn) < 4L * 60L * 1000L
                if (!isRecentLogin) {
                    val reauth = GoogleAuthHelper.reauthenticateWithGoogle(activityContext)
                    if (reauth.isFailure) {
                        onError(
                            reauth.exceptionOrNull()?.localizedMessage
                                ?: "Verifikasi ulang akun Google diperlukan untuk menghapus akun."
                        )
                        return@launch
                    }
                }

                cloudSyncJob?.cancel()
                cloudSyncJob = null

                val fsResult = cloudRepo.deleteAccountData(currentUserId)
                if (fsResult.isFailure) {
                    onError(friendlyFirestoreMessage(fsResult.exceptionOrNull() ?: Exception()))
                    return@launch
                }

                var authDelete = GoogleAuthHelper.deleteCurrentAuthUser(activityContext)
                if (authDelete.isFailure &&
                    authDelete.exceptionOrNull() is FirebaseAuthRecentLoginRequiredException
                ) {
                    val reauth = GoogleAuthHelper.reauthenticateWithGoogle(activityContext)
                    if (reauth.isSuccess) {
                        authDelete = GoogleAuthHelper.deleteCurrentAuthUser(activityContext)
                    }
                }

                if (authDelete.isSuccess) {
                    SoraLingoDatabase.deleteDatabaseForUser(appContext, currentUserId)
                } else {
                    onError(
                        authDelete.exceptionOrNull()?.localizedMessage
                            ?: "Gagal menghapus akun Google dari sistem autentikasi."
                    )
                }
            } finally {
                _isDeletingAccount.value = false
            }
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
                val passReq = LevelSeedData.ruleFor(prev.language, prev.levelCode).passingPercent
                "Tingkat ${level.levelCode} masih terkunci. Penuhi syarat & lulus ujian ${prev.levelCode} (min. $passReq%) terlebih dahulu."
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

    fun toggleScriptMastered(script: ScriptCharacterEntity) {
        viewModelScope.launch {
            repository.setScriptMastered(
                scriptId = script.id,
                mastered = !script.isMastered,
                previouslyMastered = script.isMastered,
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
            if (enabled) {
                ReminderScheduler.scheduleDailyReminder(appContext, hour, minute)
            } else {
                ReminderScheduler.cancelDailyReminder(appContext)
            }
        }
    }

    fun startQuiz(
        mode: QuizMode,
        levelCodeOverride: String? = null,
        onBlockedMessage: ((String) -> Unit)? = null,
    ) {
        val language = uiState.value.preferences.selectedLanguage
        val activeCode = levelCodeOverride
            ?: uiState.value.activeLevel?.levelCode
            ?: uiState.value.preferences.activeLevelCode(language)

        if (mode == QuizMode.LEVEL_EXAM) {
            val readiness = uiState.value.activeReadiness
            if (readiness != null && readiness.levelCode == activeCode && !readiness.isExamEligible) {
                val missing = buildList {
                    if (!readiness.isVocabReady) {
                        add("Kosakata ${readiness.masteredCards}/${readiness.requiredCards}")
                    }
                    if (!readiness.isGrammarReady) {
                        add("Gramatika ${readiness.completedGrammar}/${readiness.requiredGrammar}")
                    }
                    if (!readiness.isScriptReady) {
                        add("Aksara & Kanji belum memenuhi target")
                    }
                }.joinToString(" • ")
                onBlockedMessage?.invoke("Ujian $activeCode belum terbuka. Lengkapi: $missing")
                return
            }
        }

        val passingRequired = LevelSeedData.ruleFor(language.code, activeCode).passingPercent

        viewModelScope.launch {
            val questions = repository.generateQuiz(language, activeCode, mode)
            if (questions.isNotEmpty()) {
                _quizState.value = QuizSessionState(
                    mode = mode,
                    language = language,
                    levelCode = activeCode,
                    passingPercentRequired = passingRequired,
                    questions = questions,
                    currentIndex = 0,
                )
            } else if (mode == QuizMode.LEVEL_EXAM) {
                onBlockedMessage?.invoke("Lengkapi syarat kosakata, gramatika, dan aksara untuk membuka Ujian $activeCode.")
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
            val requiredPercent = current.passingPercentRequired
            val passedExam = mode == QuizMode.LEVEL_EXAM && percent >= requiredPercent
            val bonusXp = if (passedExam) 80 else 0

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

    private companion object {
        const val TAG = "SoraLingoVM"
        const val STOP_TIMEOUT_MILLIS = 5000L
    }
}
