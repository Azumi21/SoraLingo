package com.example.data.local

import com.example.data.model.FlashcardEntity
import com.example.data.model.GrammarExample
import com.example.data.model.GrammarExercise
import com.example.data.model.GrammarLessonEntity
import com.example.data.model.VocabCategory
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json

object JapaneseSeedData {

    private val json = Json { ignoreUnknownKeys = true }

    fun flashcards(): List<FlashcardEntity> = listOf(
        // Salam & Dasar
        FlashcardEntity(
            id = "jp_v_01",
            language = "jp",
            levelCode = "N5",
            category = VocabCategory.GREETINGS.label,
            nativeText = "おはようございます",
            readingText = "Ohayō gozaimasu",
            meaningId = "Selamat pagi (sopan)",
            exampleNative = "先生、おはようございます。",
            exampleReading = "Sensei, ohayō gozaimasu.",
            exampleMeaning = "Guru, selamat pagi.",
            culturalNote = "Gunakan bentuk penuh ini kepada guru, atasan, atau orang yang baru dikenal sebelum pukul 10 pagi."
        ),
        FlashcardEntity(
            id = "jp_v_02",
            language = "jp",
            levelCode = "N5",
            category = VocabCategory.GREETINGS.label,
            nativeText = "こんにちは",
            readingText = "Konnichiwa",
            meaningId = "Halo / Selamat siang",
            exampleNative = "こんにちは、元気ですか。",
            exampleReading = "Konnichiwa, genki desu ka.",
            exampleMeaning = "Halo, apa kabar?",
            culturalNote = "Huruf は di akhir dibaca 'wa', bukan 'ha', karena berfungsi sebagai partikel topik sejarah."
        ),
        FlashcardEntity(
            id = "jp_v_03",
            language = "jp",
            levelCode = "N5",
            category = VocabCategory.GREETINGS.label,
            nativeText = "ありがとうございます",
            readingText = "Arigatō gozaimasu",
            meaningId = "Terima kasih banyak",
            exampleNative = "手伝ってくれて、ありがとうございます。",
            exampleReading = "Tetsudatte kurete, arigatō gozaimasu.",
            exampleMeaning = "Terima kasih banyak sudah membantu.",
            culturalNote = "Bentuk sopan yang aman digunakan di segala situasi, mulai dari kasir toko hingga rekan kerja."
        ),
        FlashcardEntity(
            id = "jp_v_04",
            language = "jp",
            levelCode = "N5",
            category = VocabCategory.GREETINGS.label,
            nativeText = "すみません",
            readingText = "Sumimasen",
            meaningId = "Permisi / Maaf",
            exampleNative = "すみません、駅はどこですか。",
            exampleReading = "Sumimasen, eki wa doko desu ka.",
            exampleMeaning = "Permisi, stasiunnya di mana ya?",
            culturalNote = "Kata serbaguna untuk meminta maaf ringan, memanggil pelayan restoran, atau bertanya arah."
        ),
        FlashcardEntity(
            id = "jp_v_05",
            language = "jp",
            levelCode = "N5",
            category = VocabCategory.GREETINGS.label,
            nativeText = "はじめまして",
            readingText = "Hajimemashite",
            meaningId = "Senang bertemu Anda (pertama kali)",
            exampleNative = "はじめまして、アズミです。",
            exampleReading = "Hajimemashite, Azumi desu.",
            exampleMeaning = "Senang bertemu Anda, saya Azumi.",
            culturalNote = "Selalu diucapkan di awal perkenalan diri sebelum menyebutkan nama."
        ),
        FlashcardEntity(
            id = "jp_v_06",
            language = "jp",
            levelCode = "N5",
            category = VocabCategory.GREETINGS.label,
            nativeText = "よろしくお願いします",
            readingText = "Yoroshiku onegaishimasu",
            meaningId = "Mohon kerja samanya / Salam kenal",
            exampleNative = "今日からよろしくお願いします。",
            exampleReading = "Kyō kara yoroshiku onegaishimasu.",
            exampleMeaning = "Mulai hari ini mohon kerja samanya.",
            culturalNote = "Penutup wajib setelah memperkenalkan diri atau saat menitipkan sesuatu."
        ),
        FlashcardEntity(
            id = "jp_v_07",
            language = "jp",
            levelCode = "N5",
            category = VocabCategory.GREETINGS.label,
            nativeText = "おやすみなさい",
            readingText = "Oyasuminasai",
            meaningId = "Selamat tidur / Selamat malam",
            exampleNative = "もう遅いので、おやすみなさい。",
            exampleReading = "Mō osoi node, oyasuminasai.",
            exampleMeaning = "Karena sudah larut, selamat tidur.",
            culturalNote = "Digunakan saat berpisah di malam hari sebelum tidur, bukan saat menyapa di malam hari (konbanwa)."
        ),

        // Makanan
        FlashcardEntity(
            id = "jp_v_08",
            language = "jp",
            levelCode = "N5",
            category = VocabCategory.FOOD.label,
            nativeText = "いただきます",
            readingText = "Itadakimasu",
            meaningId = "Selamat makan (sebelum makan)",
            exampleNative = "おいしそう！いただきます。",
            exampleReading = "Oishisō! Itadakimasu.",
            exampleMeaning = "Kelihatannya lezat! Selamat makan.",
            culturalNote = "Bentuk rasa syukur kepada bahan makanan dan orang yang memasaknya sebelum mulai makan."
        ),
        FlashcardEntity(
            id = "jp_v_09",
            language = "jp",
            levelCode = "N5",
            category = VocabCategory.FOOD.label,
            nativeText = "お水",
            readingText = "Omizu",
            meaningId = "Air putih / Air minum",
            exampleNative = "すみません、お水をください。",
            exampleReading = "Sumimasen, omizu o kudasai.",
            exampleMeaning = "Permisi, minta air putihnya.",
            culturalNote = "Awalan 'o-' membuat kata benda 'mizu' terdengar lebih lembut dan sopan."
        ),
        FlashcardEntity(
            id = "jp_v_10",
            language = "jp",
            levelCode = "N5",
            category = VocabCategory.FOOD.label,
            nativeText = "おいしい",
            readingText = "Oishii",
            meaningId = "Enak / Lezat",
            exampleNative = "このラーメンはとてもおいしいです。",
            exampleReading = "Kono rāmen wa totemo oishii desu.",
            exampleMeaning = "Ramen ini sangat lezat.",
            culturalNote = "Kata sifat golongan-i (い). Untuk bentuk lampau sopan menjadi 'oishikatta desu'."
        ),
        FlashcardEntity(
            id = "jp_v_11",
            language = "jp",
            levelCode = "N5",
            category = VocabCategory.FOOD.label,
            nativeText = "朝ごはん",
            readingText = "Asagohan",
            meaningId = "Sarapan pagi",
            exampleNative = "毎日パンと卵の朝ごはんを食べます。",
            exampleReading = "Mainichi pan to tamago no asagohan o tabemasu.",
            exampleMeaning = "Setiap hari saya makan sarapan roti dan telur.",
            culturalNote = "Gabungan 'asa' (pagi) dan 'gohan' (nasi/makanan). Siang = hirugohan, malam = bangohan."
        ),
        FlashcardEntity(
            id = "jp_v_12",
            language = "jp",
            levelCode = "N5",
            category = VocabCategory.FOOD.label,
            nativeText = "お茶",
            readingText = "Ocha",
            meaningId = "Teh (umumnya teh hijau)",
            exampleNative = "温かいお茶を飲みませんか。",
            exampleReading = "Atatakai ocha o nomimasen ka.",
            exampleMeaning = "Maukah minum teh hangat?",
            culturalNote = "Di restoran Jepang, ocha hangat atau dingin sering disediakan gratis."
        ),
        FlashcardEntity(
            id = "jp_v_13",
            language = "jp",
            levelCode = "N5",
            category = VocabCategory.FOOD.label,
            nativeText = "お会計",
            readingText = "Okaikei",
            meaningId = "Tagihan / Pembayaran (di restoran)",
            exampleNative = "すみません、お会計をお願いします。",
            exampleReading = "Sumimasen, okaikei o onegaishimasu.",
            exampleMeaning = "Permisi, minta tagihannya ya.",
            culturalNote = "Frasa praktis saat selesai makan dan hendak membayar di kasir."
        ),

        // Perjalanan
        FlashcardEntity(
            id = "jp_v_14",
            language = "jp",
            levelCode = "N5",
            category = VocabCategory.TRAVEL.label,
            nativeText = "駅",
            readingText = "Eki",
            meaningId = "Stasiun kereta",
            exampleNative = "東京駅まで歩いて十分です。",
            exampleReading = "Tōkyō-eki made aruite juppun desu.",
            exampleMeaning = "Sampai Stasiun Tokyo berjalan kaki sepuluh menit.",
            culturalNote = "Kereta adalah transportasi utama di Jepang; mengenali kanji 駅 sangat membantu saat bepergian."
        ),
        FlashcardEntity(
            id = "jp_v_15",
            language = "jp",
            levelCode = "N5",
            category = VocabCategory.TRAVEL.label,
            nativeText = "切符",
            readingText = "Kippu",
            meaningId = "Tiket",
            exampleNative = "ここで新幹線の切符を買います。",
            exampleReading = "Koko de shinkansen no kippu o kaimasu.",
            exampleMeaning = "Saya membeli tiket Shinkansen di sini.",
            culturalNote = "Perhatikan konsonan ganda 'pp' (っ) yang dibaca dengan jeda singkat."
        ),
        FlashcardEntity(
            id = "jp_v_16",
            language = "jp",
            levelCode = "N5",
            category = VocabCategory.TRAVEL.label,
            nativeText = "右 / 左",
            readingText = "Migi / Hidari",
            meaningId = "Kanan / Kiri",
            exampleNative = "次の角を右に曲がってください。",
            exampleReading = "Tsugi no kado o migi ni magatte kudasai.",
            exampleMeaning = "Silakan belok kanan di belokan berikutnya.",
            culturalNote = "Padukan dengan 'massugu' (lurus) saat bertanya atau memahami petunjuk arah."
        ),
        FlashcardEntity(
            id = "jp_v_17",
            language = "jp",
            levelCode = "N5",
            category = VocabCategory.TRAVEL.label,
            nativeText = "空港",
            readingText = "Kūkō",
            meaningId = "Bandara",
            exampleNative = "バスで空港へ行きます。",
            exampleReading = "Basu de kūkō e ikimasu.",
            exampleMeaning = "Saya pergi ke bandara naik bus.",
            culturalNote = "Gabungan kanji 空 (langit) dan 港 (pelabuhan) — harfiahnya 'pelabuhan langit'."
        ),
        FlashcardEntity(
            id = "jp_v_18",
            language = "jp",
            levelCode = "N5",
            category = VocabCategory.TRAVEL.label,
            nativeText = "いくらですか",
            readingText = "Ikura desu ka",
            meaningId = "Berapa harganya?",
            exampleNative = "このお土産はいくらですか。",
            exampleReading = "Kono omiyage wa ikura desu ka.",
            exampleMeaning = "Oleh-oleh ini berapa harganya?",
            culturalNote = "Tunjuk barang sambil mengucapkan frasa ini saat berbelanja."
        ),
        FlashcardEntity(
            id = "jp_v_19",
            language = "jp",
            levelCode = "N5",
            category = VocabCategory.TRAVEL.label,
            nativeText = "ホテル",
            readingText = "Hoteru",
            meaningId = "Hotel",
            exampleNative = "ホテルは駅の近くにあります。",
            exampleReading = "Hoteru wa eki no chikaku ni arimasu.",
            exampleMeaning = "Hotelnya ada di dekat stasiun.",
            culturalNote = "Ditulis dengan Katakana karena merupakan kata serapan dari bahasa Inggris."
        ),

        // Angka & Waktu
        FlashcardEntity(
            id = "jp_v_20",
            language = "jp",
            levelCode = "N5",
            category = VocabCategory.NUMBERS.label,
            nativeText = "今日",
            readingText = "Kyō",
            meaningId = "Hari ini",
            exampleNative = "今日はいい天気ですね。",
            exampleReading = "Kyō wa ii tenki desu ne.",
            exampleMeaning = "Hari ini cuacanya cerah ya.",
            culturalNote = "Bacaan khusus dari 今 (sekarang) + 日 (hari): kyō."
        ),
        FlashcardEntity(
            id = "jp_v_21",
            language = "jp",
            levelCode = "N5",
            category = VocabCategory.NUMBERS.label,
            nativeText = "明日",
            readingText = "Ashita",
            meaningId = "Besok",
            exampleNative = "明日、友達と映画を見ます。",
            exampleReading = "Ashita, tomodachi to eiga o mimasu.",
            exampleMeaning = "Besok saya menonton film bersama teman.",
            culturalNote = "Dalam percakapan formal juga sering dibaca 'asu'."
        ),
        FlashcardEntity(
            id = "jp_v_22",
            language = "jp",
            levelCode = "N5",
            category = VocabCategory.NUMBERS.label,
            nativeText = "時間",
            readingText = "Jikan",
            meaningId = "Waktu / Jam (durasi)",
            exampleNative = "少し時間がありますか。",
            exampleReading = "Sukoshi jikan ga arimasu ka.",
            exampleMeaning = "Apakah Anda punya sedikit waktu?",
            culturalNote = "Untuk menyebut pukul (jam 3), gunakan 'san-ji'; untuk durasi 3 jam, gunakan 'san-jikan'."
        ),
        FlashcardEntity(
            id = "jp_v_23",
            language = "jp",
            levelCode = "N5",
            category = VocabCategory.NUMBERS.label,
            nativeText = "一・二・三",
            readingText = "Ichi • Ni • San",
            meaningId = "Satu • Dua • Tiga",
            exampleNative = "りんごを三つください。",
            exampleReading = "Ringo o mittsu kudasai.",
            exampleMeaning = "Minta tiga buah apel.",
            culturalNote = "Saat menghitung benda umum, bahasa Jepang memakai bentuk asli: hitotsu, futatsu, mittsu."
        ),
        FlashcardEntity(
            id = "jp_v_24",
            language = "jp",
            levelCode = "N5",
            category = VocabCategory.NUMBERS.label,
            nativeText = "毎日",
            readingText = "Mainichi",
            meaningId = "Setiap hari",
            exampleNative = "毎日日本語を練習します。",
            exampleReading = "Mainichi Nihongo o renshū shimasu.",
            exampleMeaning = "Saya berlatih bahasa Jepang setiap hari.",
            culturalNote = "Awalan 毎 (mai-) berarti 'setiap': maishū (setiap minggu), maitsuki (setiap bulan)."
        ),

        // Sehari-hari
        FlashcardEntity(
            id = "jp_v_25",
            language = "jp",
            levelCode = "N5",
            category = VocabCategory.DAILY.label,
            nativeText = "勉強する",
            readingText = "Benkyō suru",
            meaningId = "Belajar",
            exampleNative = "図書館で日本語を勉強します。",
            exampleReading = "Toshokan de Nihongo o benkyō shimasu.",
            exampleMeaning = "Saya belajar bahasa Jepang di perpustakaan.",
            culturalNote = "Bentuk sopannya adalah 'benkyō shimasu'."
        ),
        FlashcardEntity(
            id = "jp_v_26",
            language = "jp",
            levelCode = "N5",
            category = VocabCategory.DAILY.label,
            nativeText = "友達",
            readingText = "Tomodachi",
            meaningId = "Teman",
            exampleNative = "彼は私の大切な友達です。",
            exampleReading = "Kare wa watashi no taisetsu na tomodachi desu.",
            exampleMeaning = "Dia adalah teman berharga saya.",
            culturalNote = "Bisa merujuk pada satu teman maupun beberapa teman sesuai konteks."
        ),
        FlashcardEntity(
            id = "jp_v_27",
            language = "jp",
            levelCode = "N5",
            category = VocabCategory.DAILY.label,
            nativeText = "本",
            readingText = "Hon",
            meaningId = "Buku",
            exampleNative = "寝る前に本を読みます。",
            exampleReading = "Neru mae ni hon o yomimasu.",
            exampleMeaning = "Sebelum tidur saya membaca buku.",
            culturalNote = "Kanji 本 juga berarti 'asal/akar', seperti pada 日本 (Nihon - asal matahari)."
        ),
        FlashcardEntity(
            id = "jp_v_28",
            language = "jp",
            levelCode = "N5",
            category = VocabCategory.DAILY.label,
            nativeText = "天気",
            readingText = "Tenki",
            meaningId = "Cuaca",
            exampleNative = "明日の天気は晴れです。",
            exampleReading = "Ashita no tenki wa hare desu.",
            exampleMeaning = "Cuaca besok cerah.",
            culturalNote = "Obrolan tentang cuaca adalah pembuka percakapan yang paling akrab di Jepang."
        ),
        FlashcardEntity(
            id = "jp_v_29",
            language = "jp",
            levelCode = "N5",
            category = VocabCategory.DAILY.label,
            nativeText = "音楽",
            readingText = "Ongaku",
            meaningId = "Musik",
            exampleNative = "よく日本の音楽を聞きます。",
            exampleReading = "Yoku Nihon no ongaku o kikimasu.",
            exampleMeaning = "Saya sering mendengarkan musik Jepang.",
            culturalNote = "Gabungan 音 (suara) dan 楽 (senang/nyaman)."
        ),
        FlashcardEntity(
            id = "jp_v_30",
            language = "jp",
            levelCode = "N5",
            category = VocabCategory.DAILY.label,
            nativeText = "大好き",
            readingText = "Daisuki",
            meaningId = "Sangat suka / Favorit",
            exampleNative = "私は抹茶が大好きです。",
            exampleReading = "Watashi wa matcha ga daisuki desu.",
            exampleMeaning = "Saya sangat suka matcha.",
            culturalNote = "Hal yang disukai ditandai dengan partikel が (ga), bukan を."
        ),
    )

    fun grammarLessons(): List<GrammarLessonEntity> = listOf(
        GrammarLessonEntity(
            id = "jp_g_01",
            language = "jp",
            levelCode = "N5",
            orderIndex = 1,
            title = "Kalimat Topik: ～は～です",
            levelLabel = "Dasar 1",
            patternFormula = "[Topik] + は (wa) + [Keterangan] + です (desu)",
            explanation = "Partikel は (dibaca 'wa') menandai topik pembicaraan, sedangkan です di akhir kalimat memberikan kesan sopan dan berarti 'adalah'.",
            examplesJson = json.encodeToString(
                listOf(
                    GrammarExample("私は学生です。", "Watashi wa gakusei desu.", "Saya adalah mahasiswa.", "は"),
                    GrammarExample("これは本です。", "Kore wa hon desu.", "Ini adalah buku.", "は"),
                    GrammarExample("田中さんは先生です。", "Tanaka-san wa sensei desu.", "Tanaka adalah guru.", "です"),
                )
            ),
            exercisesJson = json.encodeToString(
                listOf(
                    GrammarExercise(
                        promptId = "Pilih partikel penanda topik yang tepat:",
                        sentenceWithBlank = "私 ___ 会社員です。",
                        readingHint = "Watashi ___ kaishain desu. (Saya adalah karyawan.)",
                        options = listOf("は (wa)", "を (o)", "で (de)"),
                        correctIndex = 0,
                        explanation = "は (wa) digunakan untuk menandai topik kalimat 'Saya'."
                    ),
                    GrammarExercise(
                        promptId = "Lengkapi akhir kalimat agar terdengar sopan:",
                        sentenceWithBlank = "これは日本のカメラ ___ 。",
                        readingHint = "Kore wa Nihon no kamera ___ . (Ini adalah kamera Jepang.)",
                        options = listOf("か", "です", "に"),
                        correctIndex = 1,
                        explanation = "です (desu) menutup kalimat kata benda secara sopan."
                    ),
                    GrammarExercise(
                        promptId = "Bagaimana cara membaca は ketika menjadi partikel?",
                        sentenceWithBlank = "今日 ___ 晴れです。",
                        readingHint = "Kyō ___ hare desu. (Hari ini cerah.)",
                        options = listOf("ha", "wa", "ba"),
                        correctIndex = 1,
                        explanation = "Hiragana は selalu dibaca 'wa' saat berfungsi sebagai partikel topik."
                    ),
                )
            )
        ),
        GrammarLessonEntity(
            id = "jp_g_02",
            language = "jp",
            levelCode = "N5",
            orderIndex = 2,
            title = "Kalimat Tanya: ～か",
            levelLabel = "Dasar 1",
            patternFormula = "[Kalimat Sopan] + か (ka)",
            explanation = "Untuk mengubah kalimat pernyataan menjadi pertanyaan sopan, cukup tambahkan partikel か di akhir kalimat tanpa mengubah susunan kata.",
            examplesJson = json.encodeToString(
                listOf(
                    GrammarExample("お元気ですか。", "Ogenki desu ka.", "Apakah Anda sehat?", "か"),
                    GrammarExample("それは何ですか。", "Sore wa nan desu ka.", "Itu apa?", "か"),
                    GrammarExample("コーヒーを飲みますか。", "Kōhī o nomimasu ka.", "Apakah Anda minum kopi?", "か"),
                )
            ),
            exercisesJson = json.encodeToString(
                listOf(
                    GrammarExercise(
                        promptId = "Tambahkan partikel tanya di akhir kalimat:",
                        sentenceWithBlank = "あなたは学生です ___ 。",
                        readingHint = "Anata wa gakusei desu ___ . (Apakah kamu pelajar?)",
                        options = listOf("ね", "か", "よ"),
                        correctIndex = 1,
                        explanation = "Partikel か di akhir kalimat berfungsi sebagai tanda tanya."
                    ),
                    GrammarExercise(
                        promptId = "Pilih kata tanya untuk menanyakan 'di mana':",
                        sentenceWithBlank = "駅は ___ ですか。",
                        readingHint = "Eki wa ___ desu ka. (Stasiunnya di mana?)",
                        options = listOf("どこ (doko)", "だれ (dare)", "いつ (itsu)"),
                        correctIndex = 0,
                        explanation = "'Doko' berarti di mana, 'dare' siapa, dan 'itsu' kapan."
                    ),
                    GrammarExercise(
                        promptId = "Lengkapi pertanyaan tentang harga:",
                        sentenceWithBlank = "このりんごは ___ ですか。",
                        readingHint = "Kono ringo wa ___ desu ka. (Apel ini berapa harganya?)",
                        options = listOf("なに (nani)", "いくら (ikura)", "どこ (doko)"),
                        correctIndex = 1,
                        explanation = "'Ikura' digunakan untuk menanyakan harga."
                    ),
                )
            )
        ),
        GrammarLessonEntity(
            id = "jp_g_03",
            language = "jp",
            levelCode = "N5",
            orderIndex = 3,
            title = "Objek Langsung: Partikel を (o)",
            levelLabel = "Dasar 2",
            patternFormula = "[Objek] + を (o) + [Kata Kerja -ます]",
            explanation = "Partikel を (dibaca 'o') menghubungkan objek dengan kata kerja tindakan, seperti makan, minum, membaca, atau membeli.",
            examplesJson = json.encodeToString(
                listOf(
                    GrammarExample("水を飲みます。", "Mizu o nomimasu.", "Saya minum air.", "を"),
                    GrammarExample("本を読みます。", "Hon o yomimasu.", "Saya membaca buku.", "を"),
                    GrammarExample("日本語を勉強します。", "Nihongo o benkyō shimasu.", "Saya belajar bahasa Jepang.", "を"),
                )
            ),
            exercisesJson = json.encodeToString(
                listOf(
                    GrammarExercise(
                        promptId = "Pilih partikel objek yang benar:",
                        sentenceWithBlank = "朝ごはん ___ 食べます。",
                        readingHint = "Asagohan ___ tabemasu. (Makan sarapan.)",
                        options = listOf("は", "を", "へ"),
                        correctIndex = 1,
                        explanation = "を menandai objek langsung dari kata kerja 'tabemasu' (makan)."
                    ),
                    GrammarExercise(
                        promptId = "Pilih kata kerja sopan yang cocok untuk musik:",
                        sentenceWithBlank = "音楽を ___ 。",
                        readingHint = "Ongaku o ___ . (Mendengarkan musik.)",
                        options = listOf("聞きます (kikimasu)", "飲みます (nomimasu)", "行きます (ikimasu)"),
                        correctIndex = 0,
                        explanation = "聞きます (kikimasu) berarti mendengarkan."
                    ),
                    GrammarExercise(
                        promptId = "Pilih terjemahan yang tepat untuk 'membeli tiket':",
                        sentenceWithBlank = "切符 ___ 買います。",
                        readingHint = "Kippu ___ kaimasu.",
                        options = listOf("を", "が", "に"),
                        correctIndex = 0,
                        explanation = "Membeli (kaimasu) membutuhkan partikel objek を setelah 'kippu'."
                    ),
                )
            )
        ),
        GrammarLessonEntity(
            id = "jp_g_04",
            language = "jp",
            levelCode = "N5",
            orderIndex = 4,
            title = "Tujuan & Tempat: に vs で",
            levelLabel = "Dasar 2",
            patternFormula = "[Tujuan] + に/へ 行きます  |  [Tempat Aktivitas] + で + [Aksi]",
            explanation = "Gunakan に (ni) atau へ (e) untuk tujuan arah pergi/datang, dan gunakan で (de) untuk lokasi tempat berlangsungnya suatu aktivitas.",
            examplesJson = json.encodeToString(
                listOf(
                    GrammarExample("学校に行きます。", "Gakkō ni ikimasu.", "Saya pergi ke sekolah.", "に"),
                    GrammarExample("カフェで勉強します。", "Kafe de benkyō shimasu.", "Saya belajar di kafe.", "で"),
                    GrammarExample("家に帰ります。", "Ie ni kaerimasu.", "Saya pulang ke rumah.", "に"),
                )
            ),
            exercisesJson = json.encodeToString(
                listOf(
                    GrammarExercise(
                        promptId = "Pilih partikel lokasi aktivitas:",
                        sentenceWithBlank = "レストラン ___ ごはんを食べます。",
                        readingHint = "Resutoran ___ gohan o tabemasu. (Makan di restoran.)",
                        options = listOf("で", "を", "は"),
                        correctIndex = 0,
                        explanation = "Karena 'makan' adalah aksi di lokasi tersebut, gunakan で (de)."
                    ),
                    GrammarExercise(
                        promptId = "Pilih partikel tujuan arah:",
                        sentenceWithBlank = "明日、東京 ___ 行きます。",
                        readingHint = "Ashita, Tōkyō ___ ikimasu. (Besok pergi ke Tokyo.)",
                        options = listOf("で", "に", "を"),
                        correctIndex = 1,
                        explanation = "に menandai arah tujuan untuk kata kerja 'ikimasu' (pergi)."
                    ),
                    GrammarExercise(
                        promptId = "Lengkapi kalimat berikut:",
                        sentenceWithBlank = "図書館 ___ 本を読みます。",
                        readingHint = "Toshokan ___ hon o yomimasu. (Membaca buku di perpustakaan.)",
                        options = listOf("で", "が", "か"),
                        correctIndex = 0,
                        explanation = "Aktivitas membaca berlangsung di perpustakaan, jadi memakai で."
                    ),
                )
            )
        ),
        GrammarLessonEntity(
            id = "jp_g_05",
            language = "jp",
            levelCode = "N5",
            orderIndex = 5,
            title = "Ajakan & Permintaan: ～ませんか / ～ください",
            levelLabel = "Menengah Awal",
            patternFormula = "[Kata Kerja -ます] -> ～ませんか (mengajak)  |  [Kata Benda] + をください",
            explanation = "Akhiran ～ませんか sangat halus untuk mengajak seseorang melakukan sesuatu. Untuk meminta barang atau memesan makanan, gunakan ～をください.",
            examplesJson = json.encodeToString(
                listOf(
                    GrammarExample("一緒にお茶を飲みませんか。", "Issho ni ocha o nomimasen ka.", "Maukah minum teh bersama?", "ませんか"),
                    GrammarExample("お水をください。", "Omizu o kudasai.", "Tolong beri saya air.", "ください"),
                    GrammarExample("週末に映画を見ませんか。", "Shūmatsu ni eiga o mimasen ka.", "Bagaimana kalau menonton film akhir pekan ini?", "ませんか"),
                )
            ),
            exercisesJson = json.encodeToString(
                listOf(
                    GrammarExercise(
                        promptId = "Pilih pola ajakan yang sopan:",
                        sentenceWithBlank = "一緒に昼ごはんを食べ ___ 。",
                        readingHint = "Issho ni hirugohan o tabe ___ . (Mau makan siang bersama?)",
                        options = listOf("ませんか", "ました", "です"),
                        correctIndex = 0,
                        explanation = "～ませんか digunakan untuk mengajak secara sopan."
                    ),
                    GrammarExercise(
                        promptId = "Pilih ungkapan memesan menu:",
                        sentenceWithBlank = "抹茶アイスクリームを ___ 。",
                        readingHint = "Matcha aisukurīmu o ___ . (Tolong es krim matcha.)",
                        options = listOf("ください", "ですか", "います"),
                        correctIndex = 0,
                        explanation = "～をください berarti 'tolong berikan ~'."
                    ),
                    GrammarExercise(
                        promptId = "Lengkapi ajakan berikut:",
                        sentenceWithBlank = "明日、公園に行き ___ 。",
                        readingHint = "Ashita, kōen ni iki ___ . (Mau pergi ke taman besok?)",
                        options = listOf("ませんか", "ますか", "ください"),
                        correctIndex = 0,
                        explanation = "Gunakan ～ませんか untuk menawarkan atau mengajak seseorang."
                    ),
                )
            )
        ),
        GrammarLessonEntity(
            id = "jp_g_06",
            language = "jp",
            levelCode = "N5",
            orderIndex = 6,
            title = "Kepemilikan & Keterangan: Partikel の (no)",
            levelLabel = "Dasar 1",
            patternFormula = "[Pemilik/Penjelas] + の (no) + [Kata Benda Utama]",
            explanation = "Partikel の menghubungkan dua kata benda untuk menyatakan kepemilikan (milik saya) atau kategori/asal (buku bahasa Jepang). Kata utama selalu diletakkan setelah の.",
            examplesJson = json.encodeToString(
                listOf(
                    GrammarExample("私の名前はミナです。", "Watashi no namae wa Mina desu.", "Nama saya adalah Mina.", "の"),
                    GrammarExample("日本語の本を読みます。", "Nihongo no hon o yomimasu.", "Saya membaca buku bahasa Jepang.", "の"),
                    GrammarExample("東京の天気は涼しいです。", "Tōkyō no tenki wa suzushii desu.", "Cuaca Tokyo sejuk.", "の"),
                )
            ),
            exercisesJson = json.encodeToString(
                listOf(
                    GrammarExercise(
                        promptId = "Gabungkan dua kata benda berikut:",
                        sentenceWithBlank = "私 ___ 友達は優しいです。",
                        readingHint = "Watashi ___ tomodachi wa yasashii desu. (Teman saya baik hati.)",
                        options = listOf("の", "を", "で"),
                        correctIndex = 0,
                        explanation = "の menghubungkan 'watashi' (saya) dengan 'tomodachi' (teman)."
                    ),
                    GrammarExercise(
                        promptId = "Pilih urutan yang benar untuk 'guru bahasa Jepang':",
                        sentenceWithBlank = "これは ___ です。",
                        readingHint = "Kore wa [guru bahasa Jepang] desu.",
                        options = listOf("日本語の先生", "先生の日本語", "日本語を先生"),
                        correctIndex = 0,
                        explanation = "Kata utama (先生/guru) berada di belakang setelah partikel の."
                    ),
                    GrammarExercise(
                        promptId = "Lengkapi frasa kepemilikan:",
                        sentenceWithBlank = "田中さん ___ 傘は青いです。",
                        readingHint = "Tanaka-san ___ kasa wa aoi desu. (Payung Tanaka berwarna biru.)",
                        options = listOf("の", "に", "か"),
                        correctIndex = 0,
                        explanation = "の menyatakan kepemilikan 'payung milik Tanaka'."
                    ),
                )
            )
        ),
    )
}
