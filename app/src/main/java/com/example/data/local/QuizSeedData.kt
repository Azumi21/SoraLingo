package com.example.data.local

import com.example.data.model.FlashcardEntity
import com.example.data.model.GrammarExercise
import com.example.data.model.GrammarLessonEntity
import com.example.data.model.LanguageTrack
import com.example.data.model.QuizMode
import com.example.data.model.QuizQuestion
import kotlinx.serialization.json.Json

object QuizSeedData {

    private val json = Json { ignoreUnknownKeys = true }

    private data class ScriptPair(
        val symbol: String,
        val romaji: String,
        val groupLabel: String,
        val tip: String,
    )

    private val japaneseScripts = listOf(
        ScriptPair("あ", "a", "Hiragana Dasar", "Vokal 'a' — dasar silabel pertama Jepang."),
        ScriptPair("い", "i", "Hiragana Dasar", "Vokal 'i' — bunyi seperti 'i' pada 'ikan'."),
        ScriptPair("う", "u", "Hiragana Dasar", "Vokal 'u' — diucapkan lembut tanpa memonyongkan bibir."),
        ScriptPair("え", "e", "Hiragana Dasar", "Vokal 'e' — bunyi seperti 'e' pada 'enak'."),
        ScriptPair("お", "o", "Hiragana Dasar", "Vokal 'o' — bulat dan jelas seperti 'o' pada 'oleh'."),
        ScriptPair("か", "ka", "Hiragana Baris K", "Konsonan k + a -> 'ka'."),
        ScriptPair("き", "ki", "Hiragana Baris K", "Konsonan k + i -> 'ki'."),
        ScriptPair("く", "ku", "Hiragana Baris K", "Konsonan k + u -> 'ku'."),
        ScriptPair("さ", "sa", "Hiragana Baris S", "Konsonan s + a -> 'sa'."),
        ScriptPair("し", "shi", "Hiragana Baris S", "Perhatian: bukan 'si', tetapi dibaca 'shi'."),
        ScriptPair("た", "ta", "Hiragana Baris T", "Konsonan t + a -> 'ta'."),
        ScriptPair("ち", "chi", "Hiragana Baris T", "Perhatian: baris T untuk i dibaca 'chi'."),
        ScriptPair("つ", "tsu", "Hiragana Baris T", "Perhatian: baris T untuk u dibaca 'tsu'."),
        ScriptPair("な", "na", "Hiragana Baris N", "Konsonan n + a -> 'na'."),
        ScriptPair("は", "ha", "Hiragana Baris H", "Dibaca 'ha' di dalam kata, dan 'wa' sebagai partikel."),
        ScriptPair("ま", "ma", "Hiragana Baris M", "Konsonan m + a -> 'ma'."),
        ScriptPair("ら", "ra", "Hiragana Baris R", "Bunyi R Jepang ringan di antara r dan l."),
        ScriptPair("ア", "a", "Katakana", "Katakana 'a' untuk kata serapan asing."),
        ScriptPair("カ", "ka", "Katakana", "Katakana 'ka' — sudutnya tegas dan lurus."),
        ScriptPair("サ", "sa", "Katakana", "Katakana 'sa' — sering muncul di menu kafe seperti サラダ (sarada)."),
    )

    private val koreanScripts = listOf(
        ScriptPair("ㅏ", "a", "Vokal Hangul", "Vokal 'a' — garis vertikal dengan satu goresan ke kanan."),
        ScriptPair("ㅓ", "eo", "Vokal Hangul", "Vokal 'eo' — terdengar seperti 'o' terbuka dengan mulut rileks."),
        ScriptPair("ㅗ", "o", "Vokal Hangul", "Vokal 'o' — garis horizontal dengan goresan ke atas."),
        ScriptPair("ㅜ", "u", "Vokal Hangul", "Vokal 'u' — garis horizontal dengan goresan ke bawah."),
        ScriptPair("ㅡ", "eu", "Vokal Hangul", "Vokal 'eu' — bibir datar ditarik ke samping."),
        ScriptPair("ㅣ", "i", "Vokal Hangul", "Vokal 'i' — garis tegak lurus seperti huruf 'I'."),
        ScriptPair("ㄱ", "g / k", "Konsonan Hangul", "Berbunyi lembut antara 'g' dan 'k'."),
        ScriptPair("ㄴ", "n", "Konsonan Hangul", "Berbentuk sudut L seperti lidah menyentuh langit-langit: 'n'."),
        ScriptPair("ㄷ", "d / t", "Konsonan Hangul", "Berbunyi antara 'd' dan 't'."),
        ScriptPair("ㄹ", "r / l", "Konsonan Hangul", "Dibaca 'r' di awal vokal, dan 'l' di akhir suku kata."),
        ScriptPair("ㅁ", "m", "Konsonan Hangul", "Berbentuk kotak seperti mulut tertutup: 'm'."),
        ScriptPair("ㅂ", "b / p", "Konsonan Hangul", "Berbunyi antara 'b' dan 'p'."),
        ScriptPair("ㅅ", "s", "Konsonan Hangul", "Berbunyi 's', dan menjadi 'sh' sebelum vokal 'i'."),
        ScriptPair("ㅇ", "ng / senyap", "Konsonan Hangul", "Senyap di awal suku kata, dan dibaca 'ng' di posisi akhir."),
        ScriptPair("ㅈ", "j", "Konsonan Hangul", "Berbunyi lembut seperti 'j'."),
        ScriptPair("ㅎ", "h", "Konsonan Hangul", "Konsonan 'h' — seperti orang memakai topi."),
        ScriptPair("가", "ga", "Suku Kata Hangul", "Gabungan konsonan ㄱ + vokal ㅏ menjadi 'ga'."),
        ScriptPair("나", "na", "Suku Kata Hangul", "Gabungan konsonan ㄴ + vokal ㅏ menjadi 'na'."),
        ScriptPair("사", "sa", "Suku Kata Hangul", "Gabungan konsonan ㅅ + vokal ㅏ menjadi 'sa'."),
        ScriptPair("하", "ha", "Suku Kata Hangul", "Gabungan konsonan ㅎ + vokal ㅏ menjadi 'ha'."),
    )

    private val japaneseSentences = listOf(
        QuizQuestion.SentenceBuilder(
            id = "jp_sb_1",
            language = LanguageTrack.JAPANESE,
            categoryLabel = "Susun Kalimat",
            prompt = "Susun menjadi: \"Saya adalah pelajar.\"",
            primaryDisplay = "Saya adalah pelajar.",
            secondaryHint = "Gunakan partikel topik は (wa) dan penutup sopan です",
            speakableText = "私は学生です",
            expectedTokens = listOf("私", "は", "学生", "です"),
            wordBankTokens = listOf("です", "私", "学生", "は", "を"),
            explanation = "私は学生です (Watashi wa gakusei desu) = Saya adalah pelajar."
        ),
        QuizQuestion.SentenceBuilder(
            id = "jp_sb_2",
            language = LanguageTrack.JAPANESE,
            categoryLabel = "Susun Kalimat",
            prompt = "Susun menjadi: \"Saya minum air.\"",
            primaryDisplay = "Saya minum air.",
            secondaryHint = "Objek air (水) diikuti partikel を sebelum kata kerja",
            speakableText = "水を飲みます",
            expectedTokens = listOf("水", "を", "飲みます"),
            wordBankTokens = listOf("飲みます", "水", "を", "は", "食べます"),
            explanation = "水を飲みます (Mizu o nomimasu) = Saya minum air."
        ),
        QuizQuestion.SentenceBuilder(
            id = "jp_sb_3",
            language = LanguageTrack.JAPANESE,
            categoryLabel = "Susun Kalimat",
            prompt = "Susun menjadi: \"Stasiunnya ada di mana?\"",
            primaryDisplay = "Stasiunnya ada di mana?",
            secondaryHint = "Akhiri pertanyaan sopan dengan か",
            speakableText = "駅はどこですか",
            expectedTokens = listOf("駅", "は", "どこ", "ですか"),
            wordBankTokens = listOf("どこ", "ですか", "駅", "は", "いくら"),
            explanation = "駅はどこですか (Eki wa doko desu ka) = Stasiunnya di mana?"
        ),
        QuizQuestion.SentenceBuilder(
            id = "jp_sb_4",
            language = LanguageTrack.JAPANESE,
            categoryLabel = "Susun Kalimat",
            prompt = "Susun menjadi: \"Saya belajar di kafe.\"",
            primaryDisplay = "Saya belajar di kafe.",
            secondaryHint = "Tempat aktivitas ditandai dengan partikel で",
            speakableText = "カフェで勉強します",
            expectedTokens = listOf("カフェ", "で", "勉強します"),
            wordBankTokens = listOf("勉強します", "カフェ", "で", "に", "本"),
            explanation = "カフェで勉強します (Kafe de benkyō shimasu) = Belajar di kafe."
        ),
        QuizQuestion.SentenceBuilder(
            id = "jp_sb_5",
            language = LanguageTrack.JAPANESE,
            categoryLabel = "Susun Kalimat",
            prompt = "Susun menjadi: \"Ramen ini sangat enak.\"",
            primaryDisplay = "Ramen ini sangat enak.",
            secondaryHint = "Susun topik terlebih dahulu lalu keterangan sifat",
            speakableText = "このラーメンはおいしいです",
            expectedTokens = listOf("このラーメン", "は", "おいしい", "です"),
            wordBankTokens = listOf("おいしい", "は", "です", "このラーメン", "を"),
            explanation = "このラーメンはおいしいです (Kono rāmen wa oishii desu)."
        ),
        QuizQuestion.SentenceBuilder(
            id = "jp_sb_6",
            language = LanguageTrack.JAPANESE,
            categoryLabel = "Susun Kalimat",
            prompt = "Susun menjadi: \"Tolong beri saya air putih.\"",
            primaryDisplay = "Tolong beri saya air putih.",
            secondaryHint = "Gunakan pola [Benda] + を + ください",
            speakableText = "お水をください",
            expectedTokens = listOf("お水", "を", "ください"),
            wordBankTokens = listOf("ください", "を", "お水", "です", "は"),
            explanation = "お水をください (Omizu o kudasai) = Tolong beri air putih."
        ),
    )

    private val koreanSentences = listOf(
        QuizQuestion.SentenceBuilder(
            id = "kr_sb_1",
            language = LanguageTrack.KOREAN,
            categoryLabel = "Susun Kalimat",
            prompt = "Susun menjadi: \"Saya adalah pelajar.\"",
            primaryDisplay = "Saya adalah pelajar.",
            secondaryHint = "Gunakan partikel topik 는 pada 저는",
            speakableText = "저는 학생이에요",
            expectedTokens = listOf("저는", "학생", "이에요"),
            wordBankTokens = listOf("이에요", "저는", "학생", "를", "가요"),
            explanation = "저는 학생이에요 (Jeoneun haksaengieyo) = Saya adalah pelajar."
        ),
        QuizQuestion.SentenceBuilder(
            id = "kr_sb_2",
            language = LanguageTrack.KOREAN,
            categoryLabel = "Susun Kalimat",
            prompt = "Susun menjadi: \"Saya minum kopi.\"",
            primaryDisplay = "Saya minum kopi.",
            secondaryHint = "Objek kopi (커피) memakai partikel 를",
            speakableText = "커피를 마셔요",
            expectedTokens = listOf("커피", "를", "마셔요"),
            wordBankTokens = listOf("마셔요", "커피", "를", "을", "먹어요"),
            explanation = "커피를 마셔요 (Keopireul masyeoyo) = Saya minum kopi."
        ),
        QuizQuestion.SentenceBuilder(
            id = "kr_sb_3",
            language = LanguageTrack.KOREAN,
            categoryLabel = "Susun Kalimat",
            prompt = "Susun menjadi: \"Saya belajar di perpustakaan.\"",
            primaryDisplay = "Saya belajar di perpustakaan.",
            secondaryHint = "Tempat berlangsungnya aktivitas memakai 에서",
            speakableText = "도서관에서 공부해요",
            expectedTokens = listOf("도서관", "에서", "공부해요"),
            wordBankTokens = listOf("공부해요", "에서", "도서관", "에", "가요"),
            explanation = "도서관에서 공부해요 (Doseogwaneseo gongbuhaeyo) = Belajar di perpustakaan."
        ),
        QuizQuestion.SentenceBuilder(
            id = "kr_sb_4",
            language = LanguageTrack.KOREAN,
            categoryLabel = "Susun Kalimat",
            prompt = "Susun menjadi: \"Saya pergi ke sekolah.\"",
            primaryDisplay = "Saya pergi ke sekolah.",
            secondaryHint = "Tujuan arah memakai partikel 에",
            speakableText = "학교에 가요",
            expectedTokens = listOf("학교", "에", "가요"),
            wordBankTokens = listOf("가요", "학교", "에", "에서", "와요"),
            explanation = "학교에 가요 (Hakgyoe gayo) = Saya pergi ke sekolah."
        ),
        QuizQuestion.SentenceBuilder(
            id = "kr_sb_5",
            language = LanguageTrack.KOREAN,
            categoryLabel = "Susun Kalimat",
            prompt = "Susun menjadi: \"Makanan ini enak.\"",
            primaryDisplay = "Makanan ini enak.",
            secondaryHint = "Kata 이 음식 diikuti partikel 은",
            speakableText = "이 음식은 맛있어요",
            expectedTokens = listOf("이 음식", "은", "맛있어요"),
            wordBankTokens = listOf("맛있어요", "은", "이 음식", "는", "얼마예요"),
            explanation = "이 음식은 맛있어요 (I eumsigeun masisseoyo) = Makanan ini enak."
        ),
        QuizQuestion.SentenceBuilder(
            id = "kr_sb_6",
            language = LanguageTrack.KOREAN,
            categoryLabel = "Susun Kalimat",
            prompt = "Susun menjadi: \"Tolong beri air.\"",
            primaryDisplay = "Tolong beri air.",
            secondaryHint = "Pola sopan: 물 + 좀 + 주세요",
            speakableText = "물 좀 주세요",
            expectedTokens = listOf("물", "좀", "주세요"),
            wordBankTokens = listOf("주세요", "물", "좀", "마셔요", "를"),
            explanation = "물 좀 주세요 (Mul jom juseyo) = Tolong beri air."
        ),
    )

    fun buildQuiz(
        language: LanguageTrack,
        levelCode: String,
        mode: QuizMode,
        flashcards: List<FlashcardEntity>,
        grammarLessons: List<GrammarLessonEntity>,
        questionCount: Int = 7,
    ): List<QuizQuestion> {
        val langCards = flashcards.filter { it.language == language.code }
        val levelCards = langCards.filter { it.levelCode == levelCode }.ifEmpty { langCards }
        val levelGrammar = grammarLessons.filter { it.language == language.code && it.levelCode == levelCode }

        val vocabQuestions = buildVocabQuestions(language, levelCards, langCards, count = 8)
        val grammarQuestions = buildGrammarQuestions(language, levelCode, levelGrammar)
        val scriptQuestions = buildScriptQuestions(language, count = 8)
        val sentenceQuestions = if (language == LanguageTrack.JAPANESE) {
            japaneseSentences.shuffled()
        } else {
            koreanSentences.shuffled()
        }

        return when (mode) {
            QuizMode.LEVEL_EXAM -> {
                val examQuestions = mutableListOf<QuizQuestion>()
                examQuestions += vocabQuestions.take(4)
                examQuestions += grammarQuestions.take(3)
                val extraSlot = if (levelCode == "N5" || levelCode == "TOPIK 1") {
                    sentenceQuestions.firstOrNull() ?: scriptQuestions.first()
                } else {
                    grammarQuestions.drop(3).firstOrNull() ?: vocabQuestions.drop(4).firstOrNull()
                }
                if (extraSlot != null) examQuestions += extraSlot
                while (examQuestions.size < 8 && vocabQuestions.size > examQuestions.size) {
                    examQuestions += vocabQuestions[examQuestions.size]
                }
                examQuestions.shuffled().take(8)
            }
            QuizMode.VOCABULARY -> vocabQuestions.take(questionCount)
            QuizMode.SCRIPT -> scriptQuestions.take(questionCount)
            QuizMode.SENTENCE -> sentenceQuestions.take(minOf(questionCount, sentenceQuestions.size))
            QuizMode.MIXED -> {
                val mixed = mutableListOf<QuizQuestion>()
                mixed += vocabQuestions.take(3)
                mixed += grammarQuestions.take(2)
                mixed += if (levelCode == "N5" || levelCode == "TOPIK 1") {
                    scriptQuestions.take(1) + sentenceQuestions.take(1)
                } else {
                    vocabQuestions.drop(3).take(2)
                }
                mixed.shuffled().take(questionCount)
            }
        }
    }

    private fun buildVocabQuestions(
        language: LanguageTrack,
        levelCards: List<FlashcardEntity>,
        allLangCards: List<FlashcardEntity>,
        count: Int,
    ): List<QuizQuestion.MultipleChoice> {
        if (allLangCards.size < 4 || levelCards.isEmpty()) return emptyList()
        return levelCards.shuffled().take(count).mapIndexed { index, target ->
            val distractorPool = levelCards.filter { it.id != target.id }.ifEmpty {
                allLangCards.filter { it.id != target.id }
            }
            val distractors = distractorPool
                .shuffled()
                .take(3)
                .map { it.meaningId }
            val allOptions = (distractors + target.meaningId).shuffled()
            val correctIdx = allOptions.indexOf(target.meaningId)
            QuizQuestion.MultipleChoice(
                id = "${language.code}_${target.levelCode}_vq_$index",
                language = language,
                categoryLabel = "${target.levelCode} • ${target.category}",
                prompt = "Apa arti kosakata berikut?",
                primaryDisplay = target.nativeText,
                secondaryHint = target.readingText,
                speakableText = target.nativeText,
                options = allOptions,
                correctIndex = correctIdx,
                explanation = "${target.nativeText} (${target.readingText}) berarti \"${target.meaningId}\"."
            )
        }
    }

    private fun buildGrammarQuestions(
        language: LanguageTrack,
        levelCode: String,
        lessons: List<GrammarLessonEntity>,
    ): List<QuizQuestion.MultipleChoice> {
        val list = mutableListOf<QuizQuestion.MultipleChoice>()
        lessons.forEach { lesson ->
            val exercises = runCatching {
                json.decodeFromString<List<GrammarExercise>>(lesson.exercisesJson)
            }.getOrDefault(emptyList())
            exercises.forEachIndexed { idx, ex ->
                list += QuizQuestion.MultipleChoice(
                    id = "${lesson.id}_ex_$idx",
                    language = language,
                    categoryLabel = "$levelCode • Tata Bahasa",
                    prompt = ex.promptId,
                    primaryDisplay = ex.sentenceWithBlank,
                    secondaryHint = ex.readingHint,
                    speakableText = null,
                    options = ex.options,
                    correctIndex = ex.correctIndex,
                    explanation = ex.explanation
                )
            }
        }
        return list.shuffled()
    }

    private fun buildScriptQuestions(
        language: LanguageTrack,
        count: Int,
    ): List<QuizQuestion.MultipleChoice> {
        val pool = if (language == LanguageTrack.JAPANESE) japaneseScripts else koreanScripts
        return pool.shuffled().take(count).mapIndexed { index, target ->
            val distractors = pool
                .filter { it.symbol != target.symbol && it.romaji != target.romaji }
                .shuffled()
                .take(3)
                .map { it.romaji }
            val allOptions = (distractors + target.romaji).shuffled()
            val correctIdx = allOptions.indexOf(target.romaji)
            QuizQuestion.MultipleChoice(
                id = "${language.code}_sq_$index",
                language = language,
                categoryLabel = target.groupLabel,
                prompt = "Bagaimana cara membaca aksara ini?",
                primaryDisplay = target.symbol,
                secondaryHint = null,
                speakableText = target.symbol,
                options = allOptions,
                correctIndex = correctIdx,
                explanation = "${target.symbol} dibaca \"${target.romaji}\". ${target.tip}"
            )
        }
    }
}
