package com.example.data.model

import androidx.room.Entity
import androidx.room.PrimaryKey
import kotlinx.serialization.Serializable

enum class LanguageTrack(
    val code: String,
    val displayName: String,
    val nativeLabel: String,
    val scriptSubtitle: String,
) {
    JAPANESE(
        code = "jp",
        displayName = "Bahasa Jepang",
        nativeLabel = "日本語",
        scriptSubtitle = "Hiragana, Katakana, Kanji • JLPT N5–N1"
    ),
    KOREAN(
        code = "kr",
        displayName = "Bahasa Korea",
        nativeLabel = "한국어",
        scriptSubtitle = "Hangul, Batchim • TOPIK 1–6"
    );

    companion object {
        fun fromCode(code: String): LanguageTrack =
            entries.firstOrNull { it.code == code } ?: JAPANESE
    }
}

enum class VocabCategory(val label: String) {
    ALL("Semua"),
    GREETINGS("Salam & Dasar"),
    FOOD("Makanan"),
    TRAVEL("Perjalanan"),
    NUMBERS("Angka & Waktu"),
    DAILY("Sehari-hari"),
    ADVANCED("Lanjutan & Akademik"),
}

enum class ScriptType(val code: String, val label: String) {
    HIRAGANA("hiragana", "Hiragana"),
    KATAKANA("katakana", "Katakana"),
    KANJI("kanji", "Kanji"),
    HANGUL_VOWEL("hangul_vowel", "Vokal"),
    HANGUL_CONSONANT("hangul_consonant", "Konsonan"),
    HANGUL_COMBO("hangul_combo", "Kombinasi & Batchim"),
}

data class LevelRequirementRule(
    val examQuestionCount: Int,
    val passingPercent: Int,
    val minCardMasteryRatio: Float,
    val requireAllGrammar: Boolean = true,
    val minHiraganaMastered: Int = 0,
    val minKatakanaMastered: Int = 0,
    val minKanjiMastered: Int = 0,
    val minHangulMastered: Int = 0,
)

data class LevelReadinessStatus(
    val levelCode: String,
    val masteredCards: Int,
    val requiredCards: Int,
    val completedGrammar: Int,
    val requiredGrammar: Int,
    val masteredHiragana: Int,
    val requiredHiragana: Int,
    val masteredKatakana: Int,
    val requiredKatakana: Int,
    val masteredKanji: Int,
    val requiredKanji: Int,
    val masteredHangul: Int,
    val requiredHangul: Int,
    val examQuestionCount: Int,
    val passingPercent: Int,
) {
    val isVocabReady: Boolean get() = masteredCards >= requiredCards
    val isGrammarReady: Boolean get() = completedGrammar >= requiredGrammar
    val isScriptReady: Boolean
        get() = masteredHiragana >= requiredHiragana &&
            masteredKatakana >= requiredKatakana &&
            masteredKanji >= requiredKanji &&
            masteredHangul >= requiredHangul
    val isExamEligible: Boolean get() = isVocabReady && isGrammarReady && isScriptReady
}

@Entity(tableName = "level_progress")
data class LevelProgressEntity(
    @PrimaryKey val levelId: String, // e.g. JP_N5 .. JP_N1, KR_T1 .. KR_T6
    val language: String,
    val orderIndex: Int,
    val levelCode: String, // "N5", "N4", ..., "TOPIK 1", ..., "TOPIK 6"
    val title: String,
    val description: String,
    val isUnlocked: Boolean = false,
    val isPassed: Boolean = false,
    val bestExamScore: Int = 0, // 0..100 percentage
)

@Entity(tableName = "script_characters")
data class ScriptCharacterEntity(
    @PrimaryKey val id: String,
    val language: String,
    val scriptType: String,
    val levelCode: String,
    val orderIndex: Int,
    val rowGroup: String,
    val symbol: String,
    val reading: String,
    val onyomi: String = "",
    val kunyomi: String = "",
    val meaning: String,
    val strokeCount: Int = 1,
    val mnemonicTip: String,
    val sampleWord: String,
    val sampleReading: String,
    val sampleMeaning: String,
    val isMastered: Boolean = false,
)

@Entity(tableName = "flashcards")
data class FlashcardEntity(
    @PrimaryKey val id: String,
    val language: String,
    val levelCode: String, // "N5".."N1" or "TOPIK 1".."TOPIK 6"
    val category: String,
    val nativeText: String,
    val readingText: String,
    val meaningId: String,
    val exampleNative: String,
    val exampleReading: String,
    val exampleMeaning: String,
    val culturalNote: String,
    val masteryLevel: Int = 0, // 0: Baru, 1: Perlu Ulang, 2: Lumayan, 3: Hafal
    val reviewCount: Int = 0,
    val lastReviewedAt: Long = 0L,
    val nextReviewAt: Long = 0L,
)

@Entity(tableName = "grammar_lessons")
data class GrammarLessonEntity(
    @PrimaryKey val id: String,
    val language: String,
    val levelCode: String,
    val orderIndex: Int,
    val title: String,
    val levelLabel: String,
    val patternFormula: String,
    val explanation: String,
    val examplesJson: String,
    val exercisesJson: String,
    val isCompleted: Boolean = false,
    val bestScore: Int = 0,
)

@Entity(tableName = "quiz_results")
data class QuizResultEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0L,
    val language: String,
    val levelCode: String,
    val quizMode: String,
    val score: Int,
    val totalQuestions: Int,
    val xpEarned: Int,
    val passedExam: Boolean = false,
    val completedAt: Long = System.currentTimeMillis(),
)

@Entity(tableName = "daily_progress")
data class DailyProgressEntity(
    @PrimaryKey val dateKey: String, // yyyy-MM-dd
    val xpEarned: Int = 0,
    val cardsReviewed: Int = 0,
    val quizzesCompleted: Int = 0,
    val grammarCompleted: Int = 0,
)

@Serializable
data class GrammarExample(
    val nativeSentence: String,
    val reading: String,
    val translationId: String,
    val highlightToken: String,
)

@Serializable
data class GrammarExercise(
    val promptId: String,
    val sentenceWithBlank: String,
    val readingHint: String,
    val options: List<String>,
    val correctIndex: Int,
    val explanation: String,
)

enum class QuizMode(
    val id: String,
    val title: String,
    val subtitle: String,
    val xpRewardPerCorrect: Int,
) {
    LEVEL_EXAM(
        id = "UJIAN_TINGKAT",
        title = "Tes Kenaikan Tingkat Resmi",
        subtitle = "Ujian terpadu tanpa Romaji (Aksara/Kanji, Kosakata, Gramatika & Bacaan)",
        xpRewardPerCorrect = 20
    ),
    MIXED(
        id = "CAMPURAN",
        title = "Kuis Harian Campuran",
        subtitle = "Kosakata, tata bahasa, bacaan, dan susun kalimat sesuai tingkat aktif",
        xpRewardPerCorrect = 15
    ),
    VOCABULARY(
        id = "KOSAKATA",
        title = "Tebak Arti Kosakata",
        subtitle = "Uji ingatan arti kata pada tingkat yang sedang dipelajari",
        xpRewardPerCorrect = 12
    ),
    SCRIPT(
        id = "AKSARA",
        title = "Aksara, Kana, Kanji & Hangul",
        subtitle = "Kenali Hiragana, Katakana, Kanji bertingkat, dan Hangul",
        xpRewardPerCorrect = 14
    ),
    SENTENCE(
        id = "KALIMAT",
        title = "Susun Kalimat Sederhana",
        subtitle = "Rangkai kata menjadi kalimat yang tepat",
        xpRewardPerCorrect = 18
    ),
}

sealed interface QuizQuestion {
    val id: String
    val language: LanguageTrack
    val categoryLabel: String
    val prompt: String
    val primaryDisplay: String
    val secondaryHint: String?
    val speakableText: String?
    val explanation: String

    data class MultipleChoice(
        override val id: String,
        override val language: LanguageTrack,
        override val categoryLabel: String,
        override val prompt: String,
        override val primaryDisplay: String,
        override val secondaryHint: String?,
        override val speakableText: String?,
        val options: List<String>,
        val correctIndex: Int,
        override val explanation: String,
        val passageText: String? = null,
    ) : QuizQuestion

    data class SentenceBuilder(
        override val id: String,
        override val language: LanguageTrack,
        override val categoryLabel: String,
        override val prompt: String,
        override val primaryDisplay: String,
        override val secondaryHint: String?,
        override val speakableText: String?,
        val expectedTokens: List<String>,
        val wordBankTokens: List<String>,
        override val explanation: String,
    ) : QuizQuestion
}
