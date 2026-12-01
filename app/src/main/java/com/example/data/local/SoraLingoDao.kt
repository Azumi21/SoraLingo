package com.example.data.local

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import com.example.data.model.DailyProgressEntity
import com.example.data.model.FlashcardEntity
import com.example.data.model.GrammarLessonEntity
import com.example.data.model.LevelProgressEntity
import com.example.data.model.QuizResultEntity
import com.example.data.model.ScriptCharacterEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface SoraLingoDao {

    // Levels
    @Query("SELECT * FROM level_progress ORDER BY language ASC, orderIndex ASC")
    fun observeAllLevels(): Flow<List<LevelProgressEntity>>

    @Query("SELECT * FROM level_progress WHERE language = :language ORDER BY orderIndex ASC")
    suspend fun getLevelsForLanguageOnce(language: String): List<LevelProgressEntity>

    @Query("SELECT * FROM level_progress WHERE levelId = :levelId LIMIT 1")
    suspend fun getLevelById(levelId: String): LevelProgressEntity?

    @Query("SELECT COUNT(*) FROM level_progress")
    suspend fun getLevelCount(): Int

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertLevels(levels: List<LevelProgressEntity>)

    @Query("UPDATE level_progress SET isPassed = :isPassed, bestExamScore = MAX(bestExamScore, :scorePercent) WHERE levelId = :levelId")
    suspend fun updateLevelExamResult(levelId: String, isPassed: Boolean, scorePercent: Int)

    @Query("UPDATE level_progress SET isUnlocked = 1 WHERE language = :language AND orderIndex = :orderIndex")
    suspend fun unlockLevelByOrder(language: String, orderIndex: Int)

    // Script Characters (Hiragana, Katakana, Kanji, Hangul)
    @Query("SELECT * FROM script_characters ORDER BY language ASC, orderIndex ASC")
    fun observeAllScripts(): Flow<List<ScriptCharacterEntity>>

    @Query("SELECT * FROM script_characters WHERE language = :language ORDER BY orderIndex ASC")
    suspend fun getScriptsOnce(language: String): List<ScriptCharacterEntity>

    @Query("SELECT COUNT(*) FROM script_characters")
    suspend fun getScriptCount(): Int

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertScripts(scripts: List<ScriptCharacterEntity>)

    @Query("UPDATE script_characters SET isMastered = :mastered WHERE id = :id")
    suspend fun updateScriptMastered(id: String, mastered: Boolean)

    // Flashcards
    @Query("SELECT * FROM flashcards")
    fun observeAllFlashcards(): Flow<List<FlashcardEntity>>

    @Query("SELECT * FROM flashcards WHERE language = :language")
    suspend fun getFlashcardsOnce(language: String): List<FlashcardEntity>

    @Query("SELECT COUNT(*) FROM flashcards")
    suspend fun getFlashcardCount(): Int

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertFlashcards(cards: List<FlashcardEntity>)

    @Query(
        "UPDATE flashcards SET masteryLevel = :masteryLevel, reviewCount = reviewCount + 1, " +
            "lastReviewedAt = :reviewedAt, nextReviewAt = :nextReviewAt WHERE id = :id"
    )
    suspend fun updateFlashcardMastery(
        id: String,
        masteryLevel: Int,
        reviewedAt: Long,
        nextReviewAt: Long,
    )

    // Grammar Lessons
    @Query("SELECT * FROM grammar_lessons ORDER BY orderIndex ASC")
    fun observeAllGrammarLessons(): Flow<List<GrammarLessonEntity>>

    @Query("SELECT * FROM grammar_lessons WHERE language = :language ORDER BY orderIndex ASC")
    suspend fun getGrammarLessonsOnce(language: String): List<GrammarLessonEntity>

    @Query("SELECT COUNT(*) FROM grammar_lessons")
    suspend fun getGrammarCount(): Int

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun insertGrammarLessons(lessons: List<GrammarLessonEntity>)

    @Query("UPDATE grammar_lessons SET isCompleted = 1, bestScore = MAX(bestScore, :score) WHERE id = :id")
    suspend fun markGrammarCompleted(id: String, score: Int)

    // Quizzes & Daily Progress
    @Query("SELECT * FROM quiz_results ORDER BY completedAt DESC LIMIT 20")
    fun observeRecentQuizResults(): Flow<List<QuizResultEntity>>

    @Insert
    suspend fun insertQuizResult(result: QuizResultEntity)

    @Query("SELECT * FROM daily_progress ORDER BY dateKey DESC")
    fun observeAllDailyProgress(): Flow<List<DailyProgressEntity>>

    @Query("SELECT * FROM daily_progress WHERE dateKey = :dateKey LIMIT 1")
    suspend fun getDailyProgress(dateKey: String): DailyProgressEntity?

    @Query("SELECT COALESCE(SUM(xpEarned), 0) FROM daily_progress")
    suspend fun getDailyProgressTotalXpOnce(): Int

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun upsertDailyProgress(progress: DailyProgressEntity)
}
