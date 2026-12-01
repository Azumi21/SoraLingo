package com.example.data.local

import com.example.data.model.FlashcardEntity
import com.example.data.model.GrammarExample
import com.example.data.model.GrammarExercise
import com.example.data.model.GrammarLessonEntity
import com.example.data.model.VocabCategory
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json

object KoreanSeedData {

    private val json = Json { ignoreUnknownKeys = true }

    fun flashcards(): List<FlashcardEntity> = listOf(
        // Salam & Dasar
        FlashcardEntity(
            id = "kr_v_01",
            language = "kr",
            levelCode = "TOPIK 1",
            category = VocabCategory.GREETINGS.label,
            nativeText = "안녕하세요",
            readingText = "Annyeonghaseyo",
            meaningId = "Halo / Apa kabar (sopan)",
            exampleNative = "안녕하세요, 오늘 기분이 어때요?",
            exampleReading = "Annyeonghaseyo, oneul gibuni eottaeyo?",
            exampleMeaning = "Halo, bagaimana perasaanmu hari ini?",
            culturalNote = "Sapaan sopan standar yang berlaku pagi, siang, maupun malam hari kepada siapa saja."
        ),
        FlashcardEntity(
            id = "kr_v_02",
            language = "kr",
            levelCode = "TOPIK 1",
            category = VocabCategory.GREETINGS.label,
            nativeText = "감사합니다",
            readingText = "Gamsahamnida",
            meaningId = "Terima kasih (formal)",
            exampleNative = "도와주셔서 감사합니다.",
            exampleReading = "Dowajusyeoseo gamsahamnida.",
            exampleMeaning = "Terima kasih sudah membantu saya.",
            culturalNote = "Gabungan ㅂ + ㄴ dibaca menjadi 'mnida'. Ini ungkapan paling aman dan hormat."
        ),
        FlashcardEntity(
            id = "kr_v_03",
            language = "kr",
            levelCode = "TOPIK 1",
            category = VocabCategory.GREETINGS.label,
            nativeText = "죄송합니다",
            readingText = "Joesonghamnida",
            meaningId = "Maaf (formal)",
            exampleNative = "늦어서 정말 죄송합니다.",
            exampleReading = "Neujeoseo jeongmal joesonghamnida.",
            exampleMeaning = "Maaf sekali karena terlambat.",
            culturalNote = "Untuk situasi yang lebih santai dengan teman, gunakan '미안해요' (mianhaeyo)."
        ),
        FlashcardEntity(
            id = "kr_v_04",
            language = "kr",
            levelCode = "TOPIK 1",
            category = VocabCategory.GREETINGS.label,
            nativeText = "만나서 반갑습니다",
            readingText = "Mannaseo bangapseumnida",
            meaningId = "Senang bertemu dengan Anda",
            exampleNative = "처음 뵙겠습니다, 만나서 반갑습니다.",
            exampleReading = "Cheoeum boepgesseumnida, mannaseo bangapseumnida.",
            exampleMeaning = "Salam kenal, senang bertemu dengan Anda.",
            culturalNote = "Sangat umum diucapkan setelah menyebutkan nama saat perkenalan pertama."
        ),
        FlashcardEntity(
            id = "kr_v_05",
            language = "kr",
            levelCode = "TOPIK 1",
            category = VocabCategory.GREETINGS.label,
            nativeText = "괜찮아요",
            readingText = "Gwaenchanayo",
            meaningId = "Tidak apa-apa / Baik-baik saja",
            exampleNative = "천천히 해도 괜찮아요.",
            exampleReading = "Cheoncheonhi haedo gwaenchanayo.",
            exampleMeaning = "Tidak apa-apa meskipun melakukannya pelan-pelan.",
            culturalNote = "Bisa dipakai untuk menenangkan orang lain atau menjawab penawaran dengan sopan."
        ),
        FlashcardEntity(
            id = "kr_v_06",
            language = "kr",
            levelCode = "TOPIK 1",
            category = VocabCategory.GREETINGS.label,
            nativeText = "잘 자요",
            readingText = "Jal jayo",
            meaningId = "Selamat tidur",
            exampleNative = "내일 만나요, 잘 자요!",
            exampleReading = "Naeil mannayo, jal jayo!",
            exampleMeaning = "Sampai jumpa besok, selamat tidur!",
            culturalNote = "Kepada orang yang jauh lebih tua, gunakan bentuk hormat '안녕히 주무세요' (annyeonghi jumuseyo)."
        ),
        FlashcardEntity(
            id = "kr_v_07",
            language = "kr",
            levelCode = "TOPIK 1",
            category = VocabCategory.GREETINGS.label,
            nativeText = "잠시만요",
            readingText = "Jamsimanyo",
            meaningId = "Permisi sebentar / Tunggu sebentar",
            exampleNative = "잠시만요, 저기요!",
            exampleReading = "Jamsimanyo, jeogiyo!",
            exampleMeaning = "Permisi sebentar, Pak/Bu!",
            culturalNote = "Berguna saat melewati kerumunan atau meminta orang lain menunggu sesaat."
        ),

        // Makanan
        FlashcardEntity(
            id = "kr_v_08",
            language = "kr",
            levelCode = "TOPIK 1",
            category = VocabCategory.FOOD.label,
            nativeText = "맛있어요",
            readingText = "Masisseoyo",
            meaningId = "Enak / Lezat",
            exampleNative = "이 비빔밥이 정말 맛있어요.",
            exampleReading = "I bibimbabi jeongmal masisseoyo.",
            exampleMeaning = "Bibimbap ini benar-benar enak.",
            culturalNote = "Terdiri dari 'mat' (rasa) + 'isseoyo' (ada). Lawan katanya adalah '맛없어요' (maseopseoyo)."
        ),
        FlashcardEntity(
            id = "kr_v_09",
            language = "kr",
            levelCode = "TOPIK 1",
            category = VocabCategory.FOOD.label,
            nativeText = "물",
            readingText = "Mul",
            meaningId = "Air minum",
            exampleNative = "물 좀 주세요.",
            exampleReading = "Mul jom juseyo.",
            exampleMeaning = "Tolong beri saya air.",
            culturalNote = "Menambahkan '좀' (jom) membuat permintaan terdengar lebih halus."
        ),
        FlashcardEntity(
            id = "kr_v_10",
            language = "kr",
            levelCode = "TOPIK 1",
            category = VocabCategory.FOOD.label,
            nativeText = "밥",
            readingText = "Bap",
            meaningId = "Nasi / Makanan",
            exampleNative = "오늘 저녁에 밥 같이 먹을래요?",
            exampleReading = "Oneul jeonyeoge bap gachi meogeullaeyo?",
            exampleMeaning = "Malam ini mau makan bersama?",
            culturalNote = "'밥 먹었어요?' (Sudah makan?) adalah sapaan hangat khas Korea untuk menanyakan kabar."
        ),
        FlashcardEntity(
            id = "kr_v_11",
            language = "kr",
            levelCode = "TOPIK 1",
            category = VocabCategory.FOOD.label,
            nativeText = "커피",
            readingText = "Keopi",
            meaningId = "Kopi",
            exampleNative = "아이스 아메리카노 한 잔 주세요.",
            exampleReading = "Aiseu amerikano han jan juseyo.",
            exampleMeaning = "Tolong satu gelas es Americano.",
            culturalNote = "Budaya kafe di Korea sangat populer; 'han jan' berarti satu cangkir/gelas."
        ),
        FlashcardEntity(
            id = "kr_v_12",
            language = "kr",
            levelCode = "TOPIK 1",
            category = VocabCategory.FOOD.label,
            nativeText = "잘 먹겠습니다",
            readingText = "Jal meokgesseumnida",
            meaningId = "Selamat makan (sebelum makan)",
            exampleNative = "맛있겠다! 잘 먹겠습니다.",
            exampleReading = "Masitgetda! Jal meokgesseumnida.",
            exampleMeaning = "Kelihatannya enak! Saya akan makan dengan lahap.",
            culturalNote = "Diucapkan sebelum mulai makan sebagai bentuk terima kasih kepada yang menyiapkan makanan."
        ),
        FlashcardEntity(
            id = "kr_v_13",
            language = "kr",
            levelCode = "TOPIK 1",
            category = VocabCategory.FOOD.label,
            nativeText = "계산서",
            readingText = "Gyesanseo",
            meaningId = "Struk / Tagihan makan",
            exampleNative = "여기 계산서 좀 주세요.",
            exampleReading = "Yeogi gyesanseo jom juseyo.",
            exampleMeaning = "Permisi, tolong tagihannya di sini.",
            culturalNote = "Di banyak restoran Korea, tagihan sudah diletakkan di meja setelah memesan."
        ),

        // Perjalanan
        FlashcardEntity(
            id = "kr_v_14",
            language = "kr",
            levelCode = "TOPIK 1",
            category = VocabCategory.TRAVEL.label,
            nativeText = "지하철역",
            readingText = "Jihacheol-yeok",
            meaningId = "Stasiun kereta bawah tanah",
            exampleNative = "지하철역이 어디에 있어요?",
            exampleReading = "Jihacheol-yeogi eodie isseoyo?",
            exampleMeaning = "Stasiun kereta bawah tanahnya ada di mana?",
            culturalNote = "'Jihacheol' = kereta bawah tanah, 'yeok' = stasiun."
        ),
        FlashcardEntity(
            id = "kr_v_15",
            language = "kr",
            levelCode = "TOPIK 1",
            category = VocabCategory.TRAVEL.label,
            nativeText = "얼마예요?",
            readingText = "Eolmayeyo?",
            meaningId = "Berapa harganya?",
            exampleNative = "이 가방은 얼마예요?",
            exampleReading = "I gabangeun eolmayeyo?",
            exampleMeaning = "Tas ini berapa harganya?",
            culturalNote = "Ungkapan paling penting saat berbelanja di pasar tradisional maupun toko."
        ),
        FlashcardEntity(
            id = "kr_v_16",
            language = "kr",
            levelCode = "TOPIK 1",
            category = VocabCategory.TRAVEL.label,
            nativeText = "오른쪽 / 왼쪽",
            readingText = "Oreunjjok / Oenjjok",
            meaningId = "Sebelah kanan / Sebelah kiri",
            exampleNative = "오른쪽으로 가세요.",
            exampleReading = "Oreunjjogeuro gaseyo.",
            exampleMeaning = "Silakan pergi ke arah kanan.",
            culturalNote = "Lurus disebut '직진' (jikjin) atau '똑바로' (ttokbaro)."
        ),
        FlashcardEntity(
            id = "kr_v_17",
            language = "kr",
            levelCode = "TOPIK 1",
            category = VocabCategory.TRAVEL.label,
            nativeText = "공항",
            readingText = "Gonghang",
            meaningId = "Bandara",
            exampleNative = "인천 공항까지 버스로 가요.",
            exampleReading = "Incheon gonghangkkaji beoseuro gayo.",
            exampleMeaning = "Saya pergi ke Bandara Incheon naik bus.",
            culturalNote = "Sama-sama berasal dari akar kata Tionghoa-Korea untuk 'langit' dan 'pelabuhan'."
        ),
        FlashcardEntity(
            id = "kr_v_18",
            language = "kr",
            levelCode = "TOPIK 1",
            category = VocabCategory.TRAVEL.label,
            nativeText = "지도",
            readingText = "Jido",
            meaningId = "Peta",
            exampleNative = "지도를 보면서 걸어가요.",
            exampleReading = "Jidoreul bomyeonseo georeogayo.",
            exampleMeaning = "Saya berjalan sambil melihat peta.",
            culturalNote = "Naver Map dan KakaoMap adalah peta yang paling akurat di Korea."
        ),
        FlashcardEntity(
            id = "kr_v_19",
            language = "kr",
            levelCode = "TOPIK 1",
            category = VocabCategory.TRAVEL.label,
            nativeText = "표",
            readingText = "Pyo",
            meaningId = "Tiket",
            exampleNative = "부산행 기차 표를 샀어요.",
            exampleReading = "Busanhaeng gicha pyoreul sasseoyo.",
            exampleMeaning = "Saya sudah membeli tiket kereta menuju Busan.",
            culturalNote = "Untuk tiket pertunjukan atau film, sering juga dipakai kata serapan '티켓' (tiket)."
        ),

        // Angka & Waktu
        FlashcardEntity(
            id = "kr_v_20",
            language = "kr",
            levelCode = "TOPIK 1",
            category = VocabCategory.NUMBERS.label,
            nativeText = "오늘",
            readingText = "Oneul",
            meaningId = "Hari ini",
            exampleNative = "오늘 날씨가 참 좋네요.",
            exampleReading = "Oneul nalssiga cham jonneyo.",
            exampleMeaning = "Cuaca hari ini benar-benar bagus ya.",
            culturalNote = "Gunakan dengan '어제' (eoje = kemarin) dan '내일' (naeil = besok)."
        ),
        FlashcardEntity(
            id = "kr_v_21",
            language = "kr",
            levelCode = "TOPIK 1",
            category = VocabCategory.NUMBERS.label,
            nativeText = "내일",
            readingText = "Naeil",
            meaningId = "Besok",
            exampleNative = "내일 도서관에서 공부할 거예요.",
            exampleReading = "Naeil doseogwaneseo gongbuhal geoyeyo.",
            exampleMeaning = "Besok saya akan belajar di perpustakaan.",
            culturalNote = "Kata waktu seperti 오늘/내일 biasanya diletakkan di awal kalimat."
        ),
        FlashcardEntity(
            id = "kr_v_22",
            language = "kr",
            levelCode = "TOPIK 1",
            category = VocabCategory.NUMBERS.label,
            nativeText = "하나 • 둘 • 셋",
            readingText = "Hana • Dul • Set",
            meaningId = "Satu • Dua • Tiga (Asli Korea)",
            exampleNative = "사과 두 개 주세요.",
            exampleReading = "Sagwa du gae juseyo.",
            exampleMeaning = "Tolong dua buah apel.",
            culturalNote = "Angka Asli Korea dipakai untuk menyebut jam dan menghitung jumlah benda."
        ),
        FlashcardEntity(
            id = "kr_v_23",
            language = "kr",
            levelCode = "TOPIK 1",
            category = VocabCategory.NUMBERS.label,
            nativeText = "일 • 이 • 삼",
            readingText = "Il • I • Sam",
            meaningId = "Satu • Dua • Tiga (Sino-Korea)",
            exampleNative = "삼 분만 기다려 주세요.",
            exampleReading = "Sam bunman gidaryeo juseyo.",
            exampleMeaning = "Tolong tunggu tiga menit saja.",
            culturalNote = "Angka Sino-Korea dipakai untuk menit, tanggal, nomor telepon, dan mata uang Won."
        ),
        FlashcardEntity(
            id = "kr_v_24",
            language = "kr",
            levelCode = "TOPIK 1",
            category = VocabCategory.NUMBERS.label,
            nativeText = "매일",
            readingText = "Maeil",
            meaningId = "Setiap hari",
            exampleNative = "매일 한국어를 조금씩 연습해요.",
            exampleReading = "Maeil hangugeoreul jogeumssik yeonseuphaeyo.",
            exampleMeaning = "Setiap hari saya berlatih bahasa Korea sedikit demi sedikit.",
            culturalNote = "Konsistensi harian adalah kunci utama menghafal kosakata baru."
        ),

        // Sehari-hari
        FlashcardEntity(
            id = "kr_v_25",
            language = "kr",
            levelCode = "TOPIK 1",
            category = VocabCategory.DAILY.label,
            nativeText = "공부하다",
            readingText = "Gongbuhada",
            meaningId = "Belajar",
            exampleNative = "집에서 한국어를 공부해요.",
            exampleReading = "Jibeseo hangugeoreul gongbuhaeyo.",
            exampleMeaning = "Saya belajar bahasa Korea di rumah.",
            culturalNote = "Kata kerja berakhiran '-하다' berubah menjadi '-해요' dalam bentuk sopan kasual."
        ),
        FlashcardEntity(
            id = "kr_v_26",
            language = "kr",
            levelCode = "TOPIK 1",
            category = VocabCategory.DAILY.label,
            nativeText = "친구",
            readingText = "Chingu",
            meaningId = "Teman",
            exampleNative = "주말에 친구를 만나요.",
            exampleReading = "Jumare chingureul mannayo.",
            exampleMeaning = "Di akhir pekan saya bertemu teman.",
            culturalNote = "Dalam budaya Korea, 'chingu' umumnya merujuk pada teman sebaya (lahir di tahun yang sama)."
        ),
        FlashcardEntity(
            id = "kr_v_27",
            language = "kr",
            levelCode = "TOPIK 1",
            category = VocabCategory.DAILY.label,
            nativeText = "책",
            readingText = "Chaek",
            meaningId = "Buku",
            exampleNative = "이 책은 아주 재미있어요.",
            exampleReading = "I chaegeun aju jaemiisseoyo.",
            exampleMeaning = "Buku ini sangat menarik.",
            culturalNote = "Perhatikan konsonan aspirasi ㅊ (ch) yang diucapkan dengan hembusan udara."
        ),
        FlashcardEntity(
            id = "kr_v_28",
            language = "kr",
            levelCode = "TOPIK 1",
            category = VocabCategory.DAILY.label,
            nativeText = "날씨",
            readingText = "Nalssi",
            meaningId = "Cuaca",
            exampleNative = "오늘 날씨가 따뜻해요.",
            exampleReading = "Oneul nalssiga ttatteuthaeyo.",
            exampleMeaning = "Cuaca hari ini hangat.",
            culturalNote = "Konsonan ganda ㅆ (ss) diucapkan tegas tanpa hembusan napas."
        ),
        FlashcardEntity(
            id = "kr_v_29",
            language = "kr",
            levelCode = "TOPIK 1",
            category = VocabCategory.DAILY.label,
            nativeText = "음악",
            readingText = "Eumak",
            meaningId = "Musik",
            exampleNative = "산책하면서 음악을 들어요.",
            exampleReading = "Sanchaekhamyeonseo eumageul deureoyo.",
            exampleMeaning = "Saya mendengarkan musik sambil berjalan santai.",
            culturalNote = "Karena ㅋ/ㄱ bertemu vokal berikutnya, 음+악 menyambung menjadi 'eu-mak'."
        ),
        FlashcardEntity(
            id = "kr_v_30",
            language = "kr",
            levelCode = "TOPIK 1",
            category = VocabCategory.DAILY.label,
            nativeText = "좋아해요",
            readingText = "Joahaeyo",
            meaningId = "Suka / Menyukai",
            exampleNative = "저는 조용한 카페를 좋아해요.",
            exampleReading = "Jeoneun joyonghan kapereul joahaeyo.",
            exampleMeaning = "Saya menyukai kafe yang tenang.",
            culturalNote = "Huruf ㅎ pada 좋아 tidak terdengar kuat, sehingga dibaca mengalir menjadi 'jo-a-hae-yo'."
        ),
    )

    fun grammarLessons(): List<GrammarLessonEntity> = listOf(
        GrammarLessonEntity(
            id = "kr_g_01",
            language = "kr",
            levelCode = "TOPIK 1",
            orderIndex = 1,
            title = "Partikel Topik: 은 / 는",
            levelLabel = "Dasar 1",
            patternFormula = "[Konsonan Akhir] + 은  |  [Vokal Akhir] + 는",
            explanation = "Partikel 은/는 menandai topik kalimat. Gunakan 은 jika kata sebelumnya berakhir konsonan (batchim), dan gunakan 는 jika berakhir vokal.",
            examplesJson = json.encodeToString(
                listOf(
                    GrammarExample("저는 학생이에요.", "Jeoneun haksaengieyo.", "Saya adalah mahasiswa.", "는"),
                    GrammarExample("이 책은 좋아요.", "I chaegeun joayo.", "Buku ini bagus.", "은"),
                    GrammarExample("한국어는 재미있어요.", "Hangugeoneun jaemiisseoyo.", "Bahasa Korea menyenangkan.", "는"),
                )
            ),
            exercisesJson = json.encodeToString(
                listOf(
                    GrammarExercise(
                        promptId = "Pilih partikel topik untuk '저' (berakhir vokal):",
                        sentenceWithBlank = "저 ___ 인도네시아 사람이에요.",
                        readingHint = "Jeo ___ Indonesia saramieyo. (Saya orang Indonesia.)",
                        options = listOf("은", "는", "를"),
                        correctIndex = 1,
                        explanation = "'저' berakhir huruf vokal 'ㅓ', sehingga memakai 는."
                    ),
                    GrammarExercise(
                        promptId = "Pilih partikel topik untuk '이 음식' (berakhir konsonan ㄱ):",
                        sentenceWithBlank = "이 음식 ___ 맛있어요.",
                        readingHint = "I eumsik ___ masisseoyo. (Makanan ini enak.)",
                        options = listOf("은", "는", "에"),
                        correctIndex = 0,
                        explanation = "'음식' memiliki konsonan akhir (batchim) ㄱ, jadi menggunakan 은."
                    ),
                    GrammarExercise(
                        promptId = "Pilih partikel topik untuk '오늘' (berakhir konsonan ㄹ):",
                        sentenceWithBlank = "오늘 ___ 날씨가 좋아요.",
                        readingHint = "Oneul ___ nalssiga joayo. (Hari ini cuacanya bagus.)",
                        options = listOf("는", "은", "을"),
                        correctIndex = 0,
                        explanation = "'오늘' berakhir konsonan ㄹ, sehingga menggunakan 은 (di opsi ini index 1 -> wait).",
                    ).let {
                        // Ensure correctIndex matches options cleanly!
                        GrammarExercise(
                            promptId = "Pilih partikel topik untuk '오늘' (berakhir konsonan ㄹ):",
                            sentenceWithBlank = "오늘 ___ 날씨가 좋아요.",
                            readingHint = "Oneul ___ nalssiga joayo. (Hari ini cuacanya bagus.)",
                            options = listOf("은", "는", "가"),
                            correctIndex = 0,
                            explanation = "'오늘' berakhir konsonan ㄹ, sehingga menggunakan 은."
                        )
                    },
                )
            )
        ),
        GrammarLessonEntity(
            id = "kr_g_02",
            language = "kr",
            levelCode = "TOPIK 1",
            orderIndex = 2,
            title = "Akhiran Sopan: -아요 / -어요 / -해요",
            levelLabel = "Dasar 1",
            patternFormula = "Vokal terang (ㅏ,ㅗ) + 아요  |  Vokal lain + 어요  |  하다 -> 해요",
            explanation = "Bentuk sopan kasual (-아요/-어요) paling sering dipakai dalam percakapan sehari-hari. Perhatikan vokal terakhir pada akar kata kerja atau kata sifat.",
            examplesJson = json.encodeToString(
                listOf(
                    GrammarExample("집에 가요.", "Jibe gayo.", "Saya pergi ke rumah.", "가요"),
                    GrammarExample("밥을 먹어요.", "Babeul meogeoyo.", "Saya makan nasi.", "먹어요"),
                    GrammarExample("한국어를 공부해요.", "Hangugeoreul gongbuhaeyo.", "Saya belajar bahasa Korea.", "해요"),
                )
            ),
            exercisesJson = json.encodeToString(
                listOf(
                    GrammarExercise(
                        promptId = "Ubah '먹다' (makan, vokal ㅓ) ke bentuk sopan:",
                        sentenceWithBlank = "점심을 ___ .",
                        readingHint = "Jeomsimeul ___ . (Makan siang.)",
                        options = listOf("먹어요", "먹아요", "먹해요"),
                        correctIndex = 0,
                        explanation = "Akar kata '먹' memiliki vokal ㅓ, sehingga dipasangkan dengan -어요."
                    ),
                    GrammarExercise(
                        promptId = "Ubah '공부하다' (belajar) ke bentuk sopan:",
                        sentenceWithBlank = "매일 ___ .",
                        readingHint = "Maeil ___ . (Belajar setiap hari.)",
                        options = listOf("공부아요", "공부해요", "공부어요"),
                        correctIndex = 1,
                        explanation = "Semua kata berakhiran 하다 selalu berubah menjadi 해요."
                    ),
                    GrammarExercise(
                        promptId = "Ubah '보다' (melihat, vokal ㅗ) ke bentuk sopan:",
                        sentenceWithBlank = "영화를 ___ .",
                        readingHint = "Yeonghwareul ___ . (Menonton film.)",
                        options = listOf("보어요", "봐요", "보해요"),
                        correctIndex = 1,
                        explanation = "보 + 아요 menyatu menjadi 봐요 (bwayo)."
                    ),
                )
            )
        ),
        GrammarLessonEntity(
            id = "kr_g_03",
            language = "kr",
            levelCode = "TOPIK 1",
            orderIndex = 3,
            title = "Partikel Objek: 을 / 를",
            levelLabel = "Dasar 2",
            patternFormula = "[Konsonan Akhir] + 을  |  [Vokal Akhir] + 를",
            explanation = "Partikel 을/를 menandai objek langsung dari kata kerja. Gunakan 을 setelah konsonan akhir dan 를 setelah vokal akhir.",
            examplesJson = json.encodeToString(
                listOf(
                    GrammarExample("물을 마셔요.", "Mureul masyeoyo.", "Saya minum air.", "를"),
                    GrammarExample("커피를 마셔요.", "Keopireul masyeoyo.", "Saya minum kopi.", "를"),
                    GrammarExample("책을 읽어요.", "Chaegeul ilgeoyo.", "Saya membaca buku.", "을"),
                )
            ),
            exercisesJson = json.encodeToString(
                listOf(
                    GrammarExercise(
                        promptId = "Pilih partikel objek untuk '물' (konsonan akhir ㄹ):",
                        sentenceWithBlank = "물 ___ 마셔요.",
                        readingHint = "Mul ___ masyeoyo. (Minum air.)",
                        options = listOf("을", "를", "은"),
                        correctIndex = 0,
                        explanation = "'물' berakhir konsonan ㄹ, maka memakai 을."
                    ),
                    GrammarExercise(
                        promptId = "Pilih partikel objek untuk '친구' (vokal akhir ㅜ):",
                        sentenceWithBlank = "친구 ___ 만나요.",
                        readingHint = "Chingu ___ mannayo. (Bertemu teman.)",
                        options = listOf("을", "를", "이"),
                        correctIndex = 1,
                        explanation = "'친구' berakhir vokal ㅜ, jadi memakai 를."
                    ),
                    GrammarExercise(
                        promptId = "Pilih partikel objek untuk '음악' (konsonan akhir ㄱ):",
                        sentenceWithBlank = "음악 ___ 들어요.",
                        readingHint = "Eumak ___ deureoyo. (Mendengarkan musik.)",
                        options = listOf("을", "를", "에"),
                        correctIndex = 0,
                        explanation = "'음악' berakhir konsonan ㄱ, jadi memakai 을."
                    ),
                )
            )
        ),
        GrammarLessonEntity(
            id = "kr_g_04",
            language = "kr",
            levelCode = "TOPIK 1",
            orderIndex = 4,
            title = "Lokasi & Arah: 에 vs 에서",
            levelLabel = "Dasar 2",
            patternFormula = "[Tempat] + 에 (keberadaan/tujuan)  |  [Tempat] + 에서 (lokasi aksi)",
            explanation = "Gunakan 에 untuk menunjukkan tujuan (pergi ke) atau keberadaan (ada di). Gunakan 에서 untuk menunjukkan tempat di mana suatu aktivitas dilakukan.",
            examplesJson = json.encodeToString(
                listOf(
                    GrammarExample("학교에 가요.", "Hakgyoe gayo.", "Saya pergi ke sekolah.", "에"),
                    GrammarExample("카페에서 커피를 마셔요.", "Kapeeseo keopireul masyeoyo.", "Saya minum kopi di kafe.", "에서"),
                    GrammarExample("집에 있어요.", "Jibe isseoyo.", "Saya ada di rumah.", "에"),
                )
            ),
            exercisesJson = json.encodeToString(
                listOf(
                    GrammarExercise(
                        promptId = "Pilih partikel lokasi aktivitas:",
                        sentenceWithBlank = "도서관 ___ 공부해요.",
                        readingHint = "Doseogwan ___ gongbuhaeyo. (Belajar di perpustakaan.)",
                        options = listOf("에", "에서", "를"),
                        correctIndex = 1,
                        explanation = "Karena ada aktivitas belajar di perpustakaan, gunakan 에서."
                    ),
                    GrammarExercise(
                        promptId = "Pilih partikel tujuan untuk pergi:",
                        sentenceWithBlank = "서울 ___ 가요.",
                        readingHint = "Seoul ___ gayo. (Pergi ke Seoul.)",
                        options = listOf("에", "에서", "은"),
                        correctIndex = 0,
                        explanation = "Untuk kata kerja perpindahan seperti 가요 (pergi), gunakan 에."
                    ),
                    GrammarExercise(
                        promptId = "Pilih partikel keberadaan:",
                        sentenceWithBlank = "친구가 집 ___ 있어요.",
                        readingHint = "Chinguga jip ___ isseoyo. (Teman ada di rumah.)",
                        options = listOf("에", "에서", "을"),
                        correctIndex = 0,
                        explanation = "Kata 있어요 (berada) berpasangan dengan partikel 에."
                    ),
                )
            )
        ),
        GrammarLessonEntity(
            id = "kr_g_05",
            language = "kr",
            levelCode = "TOPIK 1",
            orderIndex = 5,
            title = "Kalimat Negatif: 안 + [Kata Kerja]",
            levelLabel = "Menengah Awal",
            patternFormula = "안 + [Kata Kerja / Kata Sifat]  |  [Kata Benda] + 안 해요",
            explanation = "Cara termudah membuat kalimat negatif ('tidak') adalah menaruh 안 tepat sebelum kata kerja atau kata sifat. Untuk kata kerja '-하다', taruh 안 sebelum 하다.",
            examplesJson = json.encodeToString(
                listOf(
                    GrammarExample("오늘 커피를 안 마셔요.", "Oneul keopireul an masyeoyo.", "Hari ini saya tidak minum kopi.", "안"),
                    GrammarExample("매운 음식을 안 먹어요.", "Maeun eumsigeul an meogeoyo.", "Saya tidak makan makanan pedas.", "안"),
                    GrammarExample("오늘은 공부 안 해요.", "Oneureun gongbu an haeyo.", "Hari ini saya tidak belajar.", "안"),
                )
            ),
            exercisesJson = json.encodeToString(
                listOf(
                    GrammarExercise(
                        promptId = "Lengkapi kalimat 'Saya tidak pergi ke sekolah':",
                        sentenceWithBlank = "학교에 ___ 가요.",
                        readingHint = "Hakgyoe ___ gayo.",
                        options = listOf("안", "에", "은"),
                        correctIndex = 0,
                        explanation = "Taruh 안 tepat di depan kata kerja 가요."
                    ),
                    GrammarExercise(
                        promptId = "Pilih posisi 안 untuk kata kerja '운동하다' (olahraga):",
                        sentenceWithBlank = "오늘 ___ .",
                        readingHint = "Hari ini tidak berolahraga.",
                        options = listOf("운동 안 해요", "안 운동해요", "운동해요 안"),
                        correctIndex = 0,
                        explanation = "Untuk kata kerja gabungan 하다, 안 diletakkan di antara kata benda dan 해요."
                    ),
                    GrammarExercise(
                        promptId = "Lengkapi kalimat 'Cuacanya tidak dingin':",
                        sentenceWithBlank = "날씨가 ___ 추워요.",
                        readingHint = "Nalssiga ___ chuwoyo.",
                        options = listOf("안", "를", "에서"),
                        correctIndex = 0,
                        explanation = "안 digunakan sebelum kata sifat 추워요 (dingin)."
                    ),
                )
            )
        ),
        GrammarLessonEntity(
            id = "kr_g_06",
            language = "kr",
            levelCode = "TOPIK 1",
            orderIndex = 6,
            title = "Permintaan Sopan: -(으)세요 & 주세요",
            levelLabel = "Menengah Awal",
            patternFormula = "[Benda] + 주세요 (tolong beri)  |  [Akar Kerja] + (으)세요 (silakan)",
            explanation = "Gunakan 주세요 saat meminta atau memesan sesuatu, dan -(으)세요 untuk mempersilakan atau menyuruh dengan sopan.",
            examplesJson = json.encodeToString(
                listOf(
                    GrammarExample("물 좀 주세요.", "Mul jom juseyo.", "Tolong beri air.", "주세요"),
                    GrammarExample("천천히 말하세요.", "Cheoncheonhi malhaseyo.", "Silakan berbicara pelan-pelan.", "세요"),
                    GrammarExample("여기에 앉으세요.", "Yeogie anjeuseyo.", "Silakan duduk di sini.", "으세요"),
                )
            ),
            exercisesJson = json.encodeToString(
                listOf(
                    GrammarExercise(
                        promptId = "Lengkapi kalimat memesan kopi:",
                        sentenceWithBlank = "따뜻한 커피 한 잔 ___ .",
                        readingHint = "Ttatteuthan keopi han jan ___ . (Tolong satu gelas kopi hangat.)",
                        options = listOf("주세요", "가요", "먹어요"),
                        correctIndex = 0,
                        explanation = "주세요 berarti 'tolong berikan'."
                    ),
                    GrammarExercise(
                        promptId = "Pilih bentuk silakan masuk (들어가다):",
                        sentenceWithBlank = "안으로 ___ .",
                        readingHint = "Aneureo ___ . (Silakan masuk ke dalam.)",
                        options = listOf("들어가세요", "들어가을", "들어주세요"),
                        correctIndex = 0,
                        explanation = "Karena 가 berakhir vokal, tambahkan -세요 -> 들어가세요."
                    ),
                    GrammarExercise(
                        promptId = "Lengkapi kalimat 'Tolong dengarkan' (듣다 -> 들으세요):",
                        sentenceWithBlank = "잘 ___ .",
                        readingHint = "Jal ___ . (Silakan dengarkan baik-baik.)",
                        options = listOf("들으세요", "들아요", "주세요"),
                        correctIndex = 0,
                        explanation = "들으세요 adalah bentuk sopan untuk mempersilakan mendengarkan."
                    ),
                )
            )
        ),
    )
}
