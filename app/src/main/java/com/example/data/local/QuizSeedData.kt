package com.example.data.local

import com.example.data.model.FlashcardEntity
import com.example.data.model.GrammarExercise
import com.example.data.model.GrammarLessonEntity
import com.example.data.model.LanguageTrack
import com.example.data.model.QuizMode
import com.example.data.model.QuizQuestion
import com.example.data.model.ScriptCharacterEntity
import com.example.data.model.ScriptType
import kotlinx.serialization.json.Json

object QuizSeedData {

    private val json = Json { ignoreUnknownKeys = true }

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
        scriptCharacters: List<ScriptCharacterEntity> = ScriptSeedData.allCharacters(),
        questionCount: Int = 8,
    ): List<QuizQuestion> {
        val langCards = flashcards.filter { it.language == language.code }
        val levelCards = langCards.filter { it.levelCode == levelCode }.ifEmpty { langCards }
        val levelGrammar = grammarLessons.filter { it.language == language.code && it.levelCode == levelCode }
        val levelScripts = scriptCharacters.filter { it.language == language.code }

        val vocabQuestions = buildVocabQuestions(language, levelCards, langCards, count = 15)
        val grammarQuestions = buildGrammarQuestions(language, levelCode, levelGrammar)
        val scriptQuestions = buildScriptQuestions(language, levelCode, levelScripts, count = 12)
        val dokkaiQuestions = DokkaiSeedData.readingQuestions(language, levelCode).shuffled()
        val sentenceQuestions = if (language == LanguageTrack.JAPANESE) {
            japaneseSentences.shuffled()
        } else {
            koreanSentences.shuffled()
        }

        return when (mode) {
            QuizMode.LEVEL_EXAM -> {
                val targetCount = LevelSeedData.ruleFor(language.code, levelCode).examQuestionCount
                val examQuestions = mutableListOf<QuizQuestion>()
                val usedIds = mutableSetOf<String>()

                fun addUnique(candidates: List<QuizQuestion>, limit: Int) {
                    var added = 0
                    for (q in candidates) {
                        if (added >= limit || examQuestions.size >= targetCount) break
                        if (usedIds.add(q.id)) {
                            examQuestions += q
                            added++
                        }
                    }
                }

                // Balanced real-exam distribution: Script/Kanji + Vocab + Grammar + Dokkai (+ Sentence)
                addUnique(scriptQuestions, if (language == LanguageTrack.JAPANESE) 4 else 3)
                addUnique(vocabQuestions, 5)
                addUnique(grammarQuestions, 5)
                addUnique(dokkaiQuestions, 3)
                if (levelCode == "N5" || levelCode == "TOPIK 1") {
                    addUnique(sentenceQuestions, 1)
                }

                // Top up with remaining unique pool from same level until targetCount is reached
                val overflowPool = (grammarQuestions + vocabQuestions + scriptQuestions + dokkaiQuestions).shuffled()
                addUnique(overflowPool, targetCount - examQuestions.size)

                // Order sections naturally: Script/Kanji -> Vocab -> Grammar -> Sentence -> Dokkai
                examQuestions.sortedBy { q ->
                    when {
                        q is QuizQuestion.MultipleChoice && q.passageText != null -> 4
                        q is QuizQuestion.SentenceBuilder -> 3
                        q.categoryLabel.contains("Tata Bahasa") -> 2
                        q.categoryLabel.contains("Hiragana") ||
                            q.categoryLabel.contains("Katakana") ||
                            q.categoryLabel.contains("Kanji") ||
                            q.categoryLabel.contains("Hangul") ||
                            q.categoryLabel.contains("Vokal") ||
                            q.categoryLabel.contains("Konsonan") ||
                            q.categoryLabel.contains("Baris") ||
                            q.categoryLabel.contains("Dakuten") -> 0
                        else -> 1
                    }
                }.take(targetCount)
            }
            QuizMode.VOCABULARY -> vocabQuestions.take(questionCount)
            QuizMode.SCRIPT -> scriptQuestions.take(questionCount)
            QuizMode.SENTENCE -> sentenceQuestions.take(minOf(questionCount, sentenceQuestions.size))
            QuizMode.MIXED -> {
                val mixed = mutableListOf<QuizQuestion>()
                mixed += scriptQuestions.take(2)
                mixed += vocabQuestions.take(3)
                mixed += grammarQuestions.take(2)
                mixed += dokkaiQuestions.take(1)
                if (levelCode == "N5" || levelCode == "TOPIK 1") {
                    sentenceQuestions.firstOrNull()?.let { mixed += it }
                }
                mixed.distinctBy { it.id }.shuffled().take(questionCount)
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
            val distractorPool = levelCards.filter { it.id != target.id && it.meaningId != target.meaningId }
                .ifEmpty { allLangCards.filter { it.id != target.id && it.meaningId != target.meaningId } }
            val distractors = distractorPool
                .shuffled()
                .distinctBy { it.meaningId }
                .take(3)
                .map { it.meaningId }
            val allOptions = (distractors + target.meaningId).shuffled()
            val correctIdx = allOptions.indexOf(target.meaningId)
            QuizQuestion.MultipleChoice(
                id = "${language.code}_${target.levelCode}_vq_${target.id}_$index",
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
        levelCode: String,
        scripts: List<ScriptCharacterEntity>,
        count: Int,
    ): List<QuizQuestion.MultipleChoice> {
        if (scripts.size < 4) return emptyList()

        val filteredPool = if (language == LanguageTrack.JAPANESE) {
            if (levelCode == "N5") {
                val hira = scripts.filter { it.scriptType == ScriptType.HIRAGANA.code }.shuffled().take(4)
                val kata = scripts.filter { it.scriptType == ScriptType.KATAKANA.code }.shuffled().take(4)
                val kanjiN5 = scripts.filter { it.scriptType == ScriptType.KANJI.code && it.levelCode == "N5" }.shuffled().take(5)
                (hira + kata + kanjiN5).shuffled()
            } else {
                val kanjiLevel = scripts.filter { it.scriptType == ScriptType.KANJI.code && it.levelCode == levelCode }
                kanjiLevel.ifEmpty { scripts.filter { it.scriptType == ScriptType.KANJI.code } }.shuffled()
            }
        } else {
            scripts.shuffled()
        }

        return filteredPool.take(count).mapIndexed { index, target ->
            if (target.scriptType == ScriptType.KANJI.code) {
                val askReading = index % 2 == 1
                val kanjiPool = scripts.filter { it.scriptType == ScriptType.KANJI.code && it.id != target.id }
                if (askReading) {
                    val correctAns = target.sampleReading
                    val distractors = kanjiPool
                        .filter { it.sampleReading != correctAns }
                        .shuffled()
                        .distinctBy { it.sampleReading }
                        .take(3)
                        .map { it.sampleReading }
                    val allOptions = (distractors + correctAns).shuffled()
                    QuizQuestion.MultipleChoice(
                        id = "${language.code}_kanji_read_${target.id}",
                        language = language,
                        categoryLabel = "Kanji ${target.levelCode} • Cara Baca",
                        prompt = "Bagaimana cara membaca kata majemuk Kanji ini? (${target.sampleMeaning})",
                        primaryDisplay = target.sampleWord,
                        secondaryHint = "Kanji inti: ${target.symbol} (${target.meaning})",
                        speakableText = target.sampleWord,
                        options = allOptions,
                        correctIndex = allOptions.indexOf(correctAns),
                        explanation = "${target.sampleWord} dibaca \"${target.sampleReading}\" (${target.sampleMeaning}). Kanji ${target.symbol} punya On'yomi ${target.onyomi}."
                    )
                } else {
                    val correctAns = target.meaning
                    val distractors = kanjiPool
                        .filter { it.meaning != correctAns }
                        .shuffled()
                        .distinctBy { it.meaning }
                        .take(3)
                        .map { it.meaning }
                    val allOptions = (distractors + correctAns).shuffled()
                    QuizQuestion.MultipleChoice(
                        id = "${language.code}_kanji_mean_${target.id}",
                        language = language,
                        categoryLabel = "Kanji ${target.levelCode} • Arti",
                        prompt = "Apa arti Kanji berikut ini?",
                        primaryDisplay = target.symbol,
                        secondaryHint = "On: ${target.onyomi} | Kun: ${target.kunyomi}",
                        speakableText = target.sampleWord,
                        options = allOptions,
                        correctIndex = allOptions.indexOf(correctAns),
                        explanation = "Kanji ${target.symbol} berarti \"${target.meaning}\". Contoh: ${target.sampleWord} (${target.sampleReading} = ${target.sampleMeaning})."
                    )
                }
            } else {
                val sameTypePool = scripts.filter { it.scriptType == target.scriptType && it.reading != target.reading }
                    .ifEmpty { scripts.filter { it.reading != target.reading } }
                val distractors = sameTypePool
                    .shuffled()
                    .distinctBy { it.reading }
                    .take(3)
                    .map { it.reading }
                val allOptions = (distractors + target.reading).shuffled()
                QuizQuestion.MultipleChoice(
                    id = "${language.code}_sq_${target.id}",
                    language = language,
                    categoryLabel = "${ScriptType.entries.firstOrNull { it.code == target.scriptType }?.label ?: "Aksara"} • ${target.rowGroup}",
                    prompt = "Bagaimana cara membaca aksara ini?",
                    primaryDisplay = target.symbol,
                    secondaryHint = null,
                    speakableText = target.symbol,
                    options = allOptions,
                    correctIndex = allOptions.indexOf(target.reading),
                    explanation = "${target.symbol} dibaca \"${target.reading}\". ${target.mnemonicTip} Contoh: ${target.sampleWord} (${target.sampleReading} = ${target.sampleMeaning})."
                )
            }
        }
    }
}
