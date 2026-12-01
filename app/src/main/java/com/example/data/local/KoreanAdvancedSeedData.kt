package com.example.data.local

import com.example.data.model.FlashcardEntity
import com.example.data.model.GrammarExample
import com.example.data.model.GrammarExercise
import com.example.data.model.GrammarLessonEntity
import com.example.data.model.VocabCategory
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json

object KoreanAdvancedSeedData {

    private val json = Json { ignoreUnknownKeys = true }

    fun flashcards(): List<FlashcardEntity> = listOf(
        // ==================== TOPIK 2 ====================
        FlashcardEntity("kr_t2_01", "kr", "TOPIK 2", VocabCategory.DAILY.label, "약속", "Yaksok", "Janji", "주말에 친구와 약속이 있어요.", "Jumare chinguwa yaksogi isseoyo.", "Akhir pekan ada janji dengan teman.", "Sering dipakai dalam frasa 약속을 지키다 (menepati janji)."),
        FlashcardEntity("kr_t2_02", "kr", "TOPIK 2", VocabCategory.DAILY.label, "준비하다", "Junbihada", "Mempersiapkan", "시험을 열심히 준비했어요.", "Siheomeul yeolsimhi junbihaesseoyo.", "Saya mempersiapkan ujian dengan sungguh-sungguh.", "Objek yang dipersiapkan memakai partikel 을/를."),
        FlashcardEntity("kr_t2_03", "kr", "TOPIK 2", VocabCategory.TRAVEL.label, "여행", "Yeohaeng", "Perjalanan / Wisata", "다음 달에 제주도로 여행 갈 거예요.", "Daeum dare Jejudo-ro yeohaeng gal geoyeyo.", "Bulan depan saya akan berwisata ke Pulau Jeju.", "Pasangan kata umum: 여행을 가다 / 여행하다."),
        FlashcardEntity("kr_t2_04", "kr", "TOPIK 2", VocabCategory.DAILY.label, "취미", "Chwimi", "Hobi", "제 취미는 사진 찍기예요.", "Je chwimineun sajin jjikgiyeyo.", "Hobi saya adalah memotret.", "Pertanyaan akrab saat berkenalan: 취미가 뭐예요?"),
        FlashcardEntity("kr_t2_05", "kr", "TOPIK 2", VocabCategory.DAILY.label, "기분", "Gibun", "Suasana hati / Perasaan", "맑은 하늘을 보니 기분이 좋아요.", "Malgeun haneureul boni gibuni joayo.", "Melihat langit cerah membuat suasana hati saya senang.", "Berbeda dengan 감정 (emosi mendalam)."),
        FlashcardEntity("kr_t2_06", "kr", "TOPIK 2", VocabCategory.TRAVEL.label, "교통", "Gyotong", "Transportasi / Lalu lintas", "서울은 대중교통이 편리해요.", "Seoureun daejunggyotongi pyeollihaeyo.", "Transportasi umum di Seoul sangat nyaman.", "대중교통 berarti transportasi publik (bus, kereta)."),
        FlashcardEntity("kr_t2_07", "kr", "TOPIK 2", VocabCategory.DAILY.label, "건강", "Geongang", "Kesehatan", "건강을 위해 매일 산책해요.", "Geongangeul wihae maeil sanchaekhaeyo.", "Demi kesehatan, saya berjalan santai tiap hari.", "Sapaan penutup surat sering berbunyi: 건강하세요!"),
        FlashcardEntity("kr_t2_08", "kr", "TOPIK 2", VocabCategory.FOOD.label, "주문하다", "Jumunhada", "Memesan (menu/barang)", "메뉴를 보고 음식을 주문했어요.", "Menyureul bogo eumsigeul jumunhaesseoyo.", "Saya melihat menu lalu memesan makanan.", "Berlaku di restoran maupun belanja daring."),

        // ==================== TOPIK 3 ====================
        FlashcardEntity("kr_t3_01", "kr", "TOPIK 3", VocabCategory.DAILY.label, "경험", "Gyeongheom", "Pengalaman", "해외에서 산 경험이 있어요.", "Haeoeeseo san gyeongheomi isseoyo.", "Saya punya pengalaman tinggal di luar negeri.", "Sering berpasangan dengan -(으)ㄴ 적이 있다."),
        FlashcardEntity("kr_t3_02", "kr", "TOPIK 3", VocabCategory.DAILY.label, "습관", "Seupgwan", "Kebiasaan", "좋은 습관을 기르는 것이 중요해요.", "Joeun seupgwaneul gireuneun geosi jungyohaeyo.", "Membina kebiasaan baik itu penting.", "Kata kerja pendamping: 습관을 들이다 / 고치다."),
        FlashcardEntity("kr_t3_03", "kr", "TOPIK 3", VocabCategory.DAILY.label, "노력", "Noryeok", "Usaha / Upaya", "꾸준한 노력 덕분에 합격했어요.", "Kkujunhan noryeok deokbune hapgyeokhaesseoyo.", "Berkat usaha konsisten saya berhasil lulus.", "Bentuk kata kerja: 노력하다 (berusaha keras)."),
        FlashcardEntity("kr_t3_04", "kr", "TOPIK 3", VocabCategory.DAILY.label, "이유", "Iyu", "Alasan", "늦은 이유를 설명해 주세요.", "Neujeun iyureul seolmyeonghae juseyo.", "Tolong jelaskan alasan terlambatnya.", "Frasa umum: 그 이유는 ... 때문이다."),
        FlashcardEntity("kr_t3_05", "kr", "TOPIK 3", VocabCategory.DAILY.label, "관계", "Gwangye", "Hubungan / Keterkaitan", "인간관계를 소중히 여겨요.", "Ingangwangyereul sojunghi yeogyeoyo.", "Saya menghargai hubungan antarmanusia.", "Juga muncul dalam frasa 관계가 있다 (ada kaitannya)."),
        FlashcardEntity("kr_t3_06", "kr", "TOPIK 3", VocabCategory.DAILY.label, "결정하다", "Gyeoljeonghada", "Memutuskan", "진로를 신중하게 결정했어요.", "Jilloreul sinjunghage gyeoljeonghaesseoyo.", "Saya memutuskan jalur karier dengan hati-hati.", "Sinonim ringan di percakapan: 정하다."),
        FlashcardEntity("kr_t3_07", "kr", "TOPIK 3", VocabCategory.TRAVEL.label, "예약", "Yeyak", "Reservasi / Pemesanan tempat", "미리 숙소를 예약해 두었어요.", "Miri suksoreul yeyakhae dueosseoyo.", "Saya sudah memesan penginapan sebelumnya.", "Penting untuk hotel, restoran ramai, dan tiket kereta."),
        FlashcardEntity("kr_t3_08", "kr", "TOPIK 3", VocabCategory.DAILY.label, "집중하다", "Jipjunghada", "Berkonsentrasi", "조용한 음악을 틀고 공부에 집중해요.", "Joyonghan eumageul teulgo gongbue jipjunghaeyo.", "Saya memutar musik tenang lalu fokus belajar.", "Target fokus memakai partikel -에."),

        // ==================== TOPIK 4 ====================
        FlashcardEntity("kr_t4_01", "kr", "TOPIK 4", VocabCategory.ADVANCED.label, "영향", "Yeonghyang", "Pengaruh / Dampak", "환경 변화가 생활에 큰 영향을 미쳐요.", "Hwangyeong byeonhwaga saenghware keun yeonghyangeul michyeoyo.", "Perubahan lingkungan memberi dampak besar pada kehidupan.", "Pasangan kata: 영향을 주다 / 미치다 / 받다."),
        FlashcardEntity("kr_t4_02", "kr", "TOPIK 4", VocabCategory.ADVANCED.label, "해결하다", "Haegyeolhada", "Menyelesaikan (masalah)", "대화를 통해 오해를 해결했어요.", "Daehwareul tonghae ohaereul haegyeolhaesseoyo.", "Kami menyelesaikan kesalahpahaman lewat dialog.", "Objek khas: 문제 (masalah), 갈등 (konflik), 오해 (salah paham)."),
        FlashcardEntity("kr_t4_03", "kr", "TOPIK 4", VocabCategory.ADVANCED.label, "비교하다", "Bigyohada", "Membandingkan", "장점과 단점을 비교해 봅시다.", "Jangjeomgwa danjeomeul bigyohae bopsida.", "Mari kita bandingkan kelebihan dan kekurangannya.", "Kosakata inti untuk esai analisis TOPIK II."),
        FlashcardEntity("kr_t4_04", "kr", "TOPIK 4", VocabCategory.ADVANCED.label, "증가하다", "Jeunggahada", "Meningkat / Bertambah", "온라인 학습자가 꾸준히 증가하고 있다.", "Ollain hakseupjaga kkujunhi jeunggahago itda.", "Pelajar daring terus meningkat secara konsisten.", "Lawan katanya adalah 감소하다 (menurun)."),
        FlashcardEntity("kr_t4_05", "kr", "TOPIK 4", VocabCategory.ADVANCED.label, "유지하다", "Yujihada", "Mempertahankan / Menjaga", "적당한 거리를 유지하는 것이 좋아요.", "Jeokdanghan georireul yujihaneun geosi joayo.", "Baik untuk menjaga jarak yang wajar.", "Dipakai untuk suhu, kesehatan, hubungan, maupun kualitas."),
        FlashcardEntity("kr_t4_06", "kr", "TOPIK 4", VocabCategory.ADVANCED.label, "적극적", "Jeokgeukjeok", "Proaktif / Aktif", "회의에서 적극적으로 의견을 냈어요.", "Hoeuieseo jeokgeukjeogeuro uigyeoneul naesseoyo.", "Dia menyampaikan pendapat secara aktif di rapat.", "Lawan katanya: 소극적 (pasif)."),
        FlashcardEntity("kr_t4_07", "kr", "TOPIK 4", VocabCategory.ADVANCED.label, "가능성", "Ganeungseong", "Kemungkinan / Potensi", "성공할 가능성이 매우 높아요.", "Seonggonghal ganeungseongi maeu nopayo.", "Kemungkinan berhasilnya sangat tinggi.", "Akhiran -성 mengubah kata dasar menjadi konsep abstrak."),
        FlashcardEntity("kr_t4_08", "kr", "TOPIK 4", VocabCategory.ADVANCED.label, "전통", "Jeontong", "Tradisi", "한국의 전통 문화를 체험해 보았어요.", "Hangugeui jeontong munhwareul cheheomhae boasseoyo.", "Saya mencoba mengalami budaya tradisional Korea.", "Lawan/pasangan konteks: 현대 (modern)."),

        // ==================== TOPIK 5 ====================
        FlashcardEntity("kr_t5_01", "kr", "TOPIK 5", VocabCategory.ADVANCED.label, "현상", "Hyeonsang", "Fenomena / Gejala", "최근 이러한 사회 현상이 두드러진다.", "Choegeun ireohan sahoe hyeonsangi dudeureojinda.", "Belakangan ini fenomena sosial semacam ini makin menonjol.", "Istilah esai dan berita tingkat lanjut."),
        FlashcardEntity("kr_t5_02", "kr", "TOPIK 5", VocabCategory.ADVANCED.label, "극복하다", "Geukbokhada", "Mengatasi / Menaklukkan kesulitan", "어려운 시기를 슬기롭게 극복했다.", "Eoryeoun sigireul seulgiropge geukbokhaetda.", "Mereka mengatasi masa sulit dengan bijaksana.", "Khusus dipakai untuk krisis, rintangan, atau keterbatasan."),
        FlashcardEntity("kr_t5_03", "kr", "TOPIK 5", VocabCategory.ADVANCED.label, "근거", "Geungeo", "Dasar / Bukti argumen", "주장에는 명확한 근거가 뒷받침되어야 한다.", "Jujangeneun myeonghwakhan geungeoga dwitbatchimdoeeoya handa.", "Argumen harus ditopang oleh bukti dasar yang jelas.", "Kunci penting dalam penulisan esai nomor 54 TOPIK."),
        FlashcardEntity("kr_t5_04", "kr", "TOPIK 5", VocabCategory.ADVANCED.label, "인식", "Insik", "Kesadaran / Persepsi", "환경 보호에 대한 인식이 높아지고 있다.", "Hwangyeong boho-e daehan insigi nopajigo itda.", "Kesadaran terhadap pelestarian lingkungan makin meningkat.", "Bentuk kata kerja: 인식하다 (menyadari/memahami)."),
        FlashcardEntity("kr_t5_05", "kr", "TOPIK 5", VocabCategory.ADVANCED.label, "추세", "Chuse", "Tren / Kecenderungan", "1인 가구가 늘어나는 추세이다.", "Irin gaguga neureonaneun chuseida.", "Terdapat tren meningkatnya rumah tangga tunggal.", "Pola baku berita: -는 추세이다."),
        FlashcardEntity("kr_t5_06", "kr", "TOPIK 5", VocabCategory.ADVANCED.label, "보편적", "Bopyeonjeok", "Universal / Umum berlaku", "인권은 보편적인 가치로 존중받아야 한다.", "Ingwoneun bopyeonjeogin gachiro jonjungbadaya handa.", "Hak asasi harus dihormati sebagai nilai universal.", "Kosakata sosiologi & filsafat TOPIK 5."),
        FlashcardEntity("kr_t5_07", "kr", "TOPIK 5", VocabCategory.ADVANCED.label, "촉진하다", "Chokjinhada", "Mendorong / Mempercepat", "교류는 상호 이해를 촉진한다.", "Gyoryuneun sangho ihaereul chokjinhanda.", "Pertukaran budaya mendorong saling pengertian.", "Digunakan untuk pertumbuhan, inovasi, atau kerja sama."),
        FlashcardEntity("kr_t5_08", "kr", "TOPIK 5", VocabCategory.ADVANCED.label, "심층적", "Simcheungjeok", "Mendalam / In-depth", "이 주제에 대해 심층적으로 논의했다.", "I jujee daehae simcheungjeogeuro nonuihaetda.", "Mereka membahas topik ini secara mendalam.", "Sering muncul dalam laporan riset dan wawancara mendalam."),

        // ==================== TOPIK 6 ====================
        FlashcardEntity("kr_t6_01", "kr", "TOPIK 6", VocabCategory.ADVANCED.label, "일석이조", "Ilseok-ijo", "Sekali mendayung dua tiga pulau terlampaui", "걷기 운동은 건강과 절약의 일석이조 효과가 있다.", "Geotgi undongeun geonganggwa jeoryageui ilseok-ijo hyogwaga itda.", "Olahraga jalan kaki memberi manfaat ganda bagi kesehatan dan penghematan.", "Sajaseongeo (idiom 4 karakter) paling terkenal di TOPIK 6."),
        FlashcardEntity("kr_t6_02", "kr", "TOPIK 6", VocabCategory.ADVANCED.label, "함양하다", "Hamyanghada", "Membina / Memupuk (moral/kemampuan)", "독서를 통해 비판적 사고력을 함양한다.", "Dokseoreul tonghae bipanjeok sagoryeogeul hamyanghanda.", "Membina daya pikir kritis melalui membaca.", "Padanan tingkat tinggi dari 기르다 / 키우다."),
        FlashcardEntity("kr_t6_03", "kr", "TOPIK 6", VocabCategory.ADVANCED.label, "시사하다", "Sisahada", "Mengisyaratkan / Memberi implikasi", "이 결과는 정책의 전환이 필요함을 시사한다.", "I gyeolgwaneun jeongchaegeui jeonhwani piryohameul sisahanda.", "Hasil ini mengisyaratkan perlunya perubahan kebijakan.", "Sangat sering muncul di soal membaca akademik TOPIK 6."),
        FlashcardEntity("kr_t6_04", "kr", "TOPIK 6", VocabCategory.ADVANCED.label, "도모하다", "Domohada", "Mengupayakan / Merencanakan kemajuan", "지역 사회와의 상생을 도모하다.", "Jiyeok sahoewaui sangsaengeul domohada.", "Mengupayakan pertumbuhan bersama masyarakat lokal.", "Dipakai untuk tujuan mulia seperti harmoni, perkembangan, atau efisiensi."),
        FlashcardEntity("kr_t6_05", "kr", "TOPIK 6", VocabCategory.ADVANCED.label, "획기적", "Hoekgijeok", "Terobosan / Inovatif luar biasa", "획기적인 기술 발전이 산업을 바꾸었다.", "Hoekgijeogin gisul baljeoni saneobeul bakkueotda.", "Kemajuan teknologi yang revolusioner mengubah industri.", "Menekankan perubahan besar yang menandai era baru."),
        FlashcardEntity("kr_t6_06", "kr", "TOPIK 6", VocabCategory.ADVANCED.label, "여실히", "Yeosilhi", "Dengan sangat jelas / Sebagaimana adanya", "통계는 당시 상황을 여실히 보여 준다.", "Tonggyeneun dangsi sanghwangeul yeosilhi boyeo junda.", "Statistik menunjukkan situasi saat itu dengan sangat gamblang.", "Kata keterangan sastra & jurnalistik tingkat tinggi."),
        FlashcardEntity("kr_t6_07", "kr", "TOPIK 6", VocabCategory.ADVANCED.label, "다각적", "Dagakjeok", "Multiperspektif / Dari berbagai sudut", "문제를 다각적으로 검토할 필요가 있다.", "Munjereul dagakjeogeuro geomtohal piryoga itda.", "Masalah perlu ditinjau dari berbagai sudut pandang.", "Kata kunci analisis kebijakan di level mahir."),
        FlashcardEntity("kr_t6_08", "kr", "TOPIK 6", VocabCategory.ADVANCED.label, "역설적", "Yeokseoljeok", "Paradoksal / Ironis", "역설적이게도 침묵이 가장 큰 울림을 주었다.", "Yeokseoljeogigedo chimmugi gajang keun ullimeul jueotda.", "Secara paradoksal, keheningan justru memberi gema terdalam.", "Dari kata 역설 (paradoks)."),
    )

    fun grammarLessons(): List<GrammarLessonEntity> = listOf(
        // ==================== TOPIK 2 ====================
        GrammarLessonEntity(
            id = "kr_t2_g_01",
            language = "kr",
            levelCode = "TOPIK 2",
            orderIndex = 1,
            title = "Bentuk Lampau: -았어요 / -었어요",
            levelLabel = "TOPIK 2 • Modul 1",
            patternFormula = "Vokal ㅏ/ㅗ + 았어요  |  Vokal lain + 었어요  |  하다 -> 했어요",
            explanation = "Menyatakan peristiwa yang sudah terjadi di masa lampau ('sudah / telah ...'). Aturan pemilihan vokalnya sama persis dengan -아요/-어요.",
            examplesJson = json.encodeToString(
                listOf(
                    GrammarExample("어제 친구를 만났어요.", "Eoje chingureul mannasseoyo.", "Kemarin saya bertemu teman.", "만났어요"),
                    GrammarExample("아침에 빵을 먹었어요.", "Achime ppangeul meogeosseoyo.", "Pagi tadi saya makan roti.", "먹었어요"),
                    GrammarExample("주말에 집에서 공부했어요.", "Jumare jibeseo gongbuhaesseoyo.", "Akhir pekan saya belajar di rumah.", "공부했어요"),
                )
            ),
            exercisesJson = json.encodeToString(
                listOf(
                    GrammarExercise("Ubah '가다' (pergi) ke bentuk lampau sopan:", "어제 학교에 ___ .", "Eoje hakgyoe ___ .", listOf("갔어요", "가요", "갔아요"), 0, "가 + 았어요 menyatu menjadi 갔어요."),
                    GrammarExercise("Ubah '공부하다' (belajar) ke bentuk lampau:", "어젯밤에 한국어를 ___ .", "Eojetbame hangugeoreul ___ .", listOf("공부했어요", "공부하었어요", "공부해요"), 0, "하다 selalu berubah menjadi 했어요 di bentuk lampau."),
                    GrammarExercise("Ubah '마시다' (minum) ke bentuk lampau:", "아까 물을 ___ .", "Akka mureul ___ .", listOf("마셨어요", "마시었어요", "마셨아요"), 0, "마시 + 었어요 menyatu menjadi 마셨어요."),
                )
            )
        ),
        GrammarLessonEntity(
            id = "kr_t2_g_02",
            language = "kr",
            levelCode = "TOPIK 2",
            orderIndex = 2,
            title = "Keinginan: -고 싶다",
            levelLabel = "TOPIK 2 • Modul 2",
            patternFormula = "[Akar Kata Kerja] + 고 싶어요",
            explanation = "Digunakan untuk menyatakan keinginan pembicara ('ingin ...'). Untuk orang ketiga, gunakan -고 싶어해요.",
            examplesJson = json.encodeToString(
                listOf(
                    GrammarExample("한국에 가고 싶어요.", "Hanguge gago sipeoyo.", "Saya ingin pergi ke Korea.", "고 싶어요"),
                    GrammarExample("비빔밥을 먹고 싶어요.", "Bibimbabeul meokgo sipeoyo.", "Saya ingin makan bibimbap.", "고 싶어요"),
                    GrammarExample("새로운 친구를 사귀고 싶어요.", "Saeroun chingureul sagwigo sipeoyo.", "Saya ingin mendapat teman baru.", "고 싶어요"),
                )
            ),
            exercisesJson = json.encodeToString(
                listOf(
                    GrammarExercise("Lengkapi kalimat 'Saya ingin melihat laut':", "바다를 보 ___ .", "Badareul bo ___ .", listOf("고 싶어요", "고 있어요", "아 싶어요"), 0, "Akar kata kerja 보 langsung diikuti 고 싶어요."),
                    GrammarExercise("Lengkapi kalimat 'Saya ingin belajar bahasa Korea':", "한국어를 ___ .", "Hangugeoreul ___ .", listOf("배우고 싶어요", "배우아 싶어요", "배우 싶어요"), 0, "배우다 + 고 싶어요 = 배우고 싶어요."),
                    GrammarExercise("Bagaimana bentuk sopan untuk 'tidak ingin makan'?", "지금은 아무것도 ___ .", "Jigeumeun amugeotdo ___ .", listOf("먹고 싶지 않아요", "먹고 안 싶어요", "먹지 싶어요"), 0, "Bentuk negatif bakunya adalah -고 싶지 않아요."),
                )
            )
        ),
        GrammarLessonEntity(
            id = "kr_t2_g_03",
            language = "kr",
            levelCode = "TOPIK 2",
            orderIndex = 3,
            title = "Rencana Masa Depan: -(으)ㄹ 거예요",
            levelLabel = "TOPIK 2 • Modul 3",
            patternFormula = "[Vokal] + ㄹ 거예요  |  [Konsonan] + 을 거예요",
            explanation = "Menyatakan rencana atau niat di masa depan ('akan ...').",
            examplesJson = json.encodeToString(
                listOf(
                    GrammarExample("내일 도서관에 갈 거예요.", "Naeil doseogwane gal geoyeyo.", "Besok saya akan pergi ke perpustakaan.", "갈 거예요"),
                    GrammarExample("저녁에 불고기를 먹을 거예요.", "Jeonyeoge bulgogireul meogeul geoyeyo.", "Malam ini saya akan makan bulgogi.", "먹을 거예요"),
                    GrammarExample("올해 꼭 TOPIK 시험을 볼 거예요.", "Olhae kkok TOPIK siheomeul bol geoyeyo.", "Tahun ini saya pasti akan ikut ujian TOPIK.", "볼 거예요"),
                )
            ),
            exercisesJson = json.encodeToString(
                listOf(
                    GrammarExercise("Ubah '가다' (pergi) menjadi bentuk akan:", "주말에 부산에 ___ .", "Jumare Busane ___ .", listOf("갈 거예요", "가을 거예요", "갔어요"), 0, "가 berakhir vokal, jadi tambah ㄹ + 거예요 -> 갈 거예요."),
                    GrammarExercise("Ubah '읽다' (membaca) menjadi bentuk akan:", "오늘 밤에 이 책을 ___ .", "Oneul bame i chaegeul ___ .", listOf("읽을 거예요", "읽ㄹ 거예요", "읽었어요"), 0, "읽 berakhir konsonan, sehingga memakai 을 거예요."),
                    GrammarExercise("Ubah '만나다' (bertemu) menjadi bentuk akan:", "내일 오후에 친구를 ___ .", "Naeil ohue chingureul ___ .", listOf("만날 거예요", "만나을 거예요", "만났어요"), 0, "만나 berakhir vokal -> 만날 거예요."),
                )
            )
        ),

        // ==================== TOPIK 3 ====================
        GrammarLessonEntity(
            id = "kr_t3_g_01",
            language = "kr",
            levelCode = "TOPIK 3",
            orderIndex = 1,
            title = "Pengalaman: -(으)ㄴ 적이 있다 / 없다",
            levelLabel = "TOPIK 3 • Modul 1",
            patternFormula = "[Akar Kata Kerja] + (으)ㄴ 적이 있어요 / 없어요",
            explanation = "Menyatakan apakah seseorang pernah atau belum pernah mengalami suatu hal di masa lalu.",
            examplesJson = json.encodeToString(
                listOf(
                    GrammarExample("한복을 입어 본 적이 있어요.", "Hanbogeul ibeo bon jeogi isseoyo.", "Saya pernah mencoba memakai hanbok.", "ㄴ 적이 있어요"),
                    GrammarExample("눈을 본 적이 없어요.", "Nuneul bon jeogi eopseoyo.", "Saya belum pernah melihat salju.", "ㄴ 적이 없어요"),
                    GrammarExample("제주도에 간 적이 있어요?", "Jejudoe gan jeogi isseoyo?", "Apakah kamu pernah pergi ke Pulau Jeju?", "ㄴ 적이 있어요"),
                )
            ),
            exercisesJson = json.encodeToString(
                listOf(
                    GrammarExercise("Lengkapi 'Saya pernah makan kimchi':", "김치를 먹 ___ 있어요.", "Kimchireul meog ___ isseoyo.", listOf("은 적이", "는 적이", "을 적이"), 0, "먹 berakhir konsonan ㄱ, sehingga memakai 은 적이."),
                    GrammarExercise("Lengkapi 'Saya belum pernah pergi ke Seoul':", "서울에 가 ___ 없어요.", "Seoure ga ___ eopseoyo.", listOf("본 적이", "을 적이", "는 적이"), 0, "가 본 적이 없어요 = belum pernah mencoba pergi."),
                    GrammarExercise("Pilih bentuk lampau pengalaman untuk '타다' (naik):", "비행기를 ___ 적이 있어요.", "Bihaenggireul ___ jeogi isseoyo.", listOf("탄", "타는", "탈"), 0, "타 + ㄴ = 탄 (pernah naik)."),
                )
            )
        ),
        GrammarLessonEntity(
            id = "kr_t3_g_02",
            language = "kr",
            levelCode = "TOPIK 3",
            orderIndex = 2,
            title = "Alasan Jelas: -기 때문에",
            levelLabel = "TOPIK 3 • Modul 2",
            patternFormula = "[Kata Kerja/Sifat] + 기 때문에  |  [Kata Benda] + 때문에",
            explanation = "Menjelaskan sebab atau alasan secara jelas dan cukup formal ('karena ...'). Berbeda dengan -아/어서, -기 때문에 boleh diikuti kalimat lampau atau ajakan di klausa utama.",
            examplesJson = json.encodeToString(
                listOf(
                    GrammarExample("비가 오기 때문에 우산을 썼어요.", "Biga ogi ttaemune usaneul sseosseoyo.", "Karena turun hujan, saya memakai payung.", "기 때문에"),
                    GrammarExample("감기 때문에 학교에 못 갔어요.", "Gamgi ttaemune hakgyoe mot gasseoyo.", "Karena flu, saya tidak bisa pergi ke sekolah.", "때문에"),
                    GrammarExample("길이 복잡하기 때문에 지하철이 빨라요.", "Giri bokjaphagi ttaemune jihacheori ppallayo.", "Karena jalan macet, kereta bawah tanah lebih cepat.", "기 때문에"),
                )
            ),
            exercisesJson = json.encodeToString(
                listOf(
                    GrammarExercise("Sambungkan kata kerja '바쁘다' (sibuk) dengan 때문에:", "요즘 너무 바쁘 ___ 만날 수 없어요.", "Yojeum neomu bappeu ___ mannal su eopseoyo.", listOf("기 때문에", "때문에", "은 때문에"), 0, "Kata sifat/kerja memakai -기 때문에."),
                    GrammarExercise("Sambungkan kata benda '눈' (salju) dengan 때문에:", "폭설 ___ 비행기가 지연됐어요.", "Pokseol ___ bihaenggiga jiyeondwaesseoyo.", listOf("때문에", "기 때문에", "에 때문에"), 0, "Kata benda langsung diikuti 때문에 tanpa 기."),
                    GrammarExercise("Pilih kalimat sebab yang paling alami:", "한국 문화가 좋 ___ 한국어를 배워요.", "Hanguk munhwaga jo ___ hangugeoreul baewoyo.", listOf("기 때문에", "기 위해", "기 전에"), 0, "좋기 때문에 = karena menyukai budaya Korea."),
                )
            )
        ),
        GrammarLessonEntity(
            id = "kr_t3_g_03",
            language = "kr",
            levelCode = "TOPIK 3",
            orderIndex = 3,
            title = "Syarat & Pengandaian: -(으)면",
            levelLabel = "TOPIK 3 • Modul 3",
            patternFormula = "[Vokal/ㄹ] + 면  |  [Konsonan] + 으면",
            explanation = "Menyatakan syarat atau kondisi ('jika / kalau ...').",
            examplesJson = json.encodeToString(
                listOf(
                    GrammarExample("시간이 있으면 같이 커피 마셔요.", "Sigani isseumyeon gachi keopi masyeoyo.", "Kalau ada waktu, mari minum kopi bersama.", "있으면"),
                    GrammarExample("봄이 오면 벚꽃이 피어요.", "Bomi omyeon beotkkochi pieoyo.", "Jika musim semi tiba, bunga sakura bermekaran.", "오면"),
                    GrammarExample("모르면 저에게 물어보세요.", "Moreumyeon jeoege mureoboseyo.", "Jika tidak tahu, silakan tanya pada saya.", "모르면"),
                )
            ),
            exercisesJson = json.encodeToString(
                listOf(
                    GrammarExercise("Ubah '날씨가 좋다' (cuaca bagus) dengan pengandaian:", "내일 날씨가 ___ 산책하러 가요.", "Naeil nalssiga ___ sanchaekhareo gayo.", listOf("좋으면", "좋면", "좋으면요"), 0, "좋 berakhir konsonan ㅎ, jadi memakai 으면 -> 좋으면."),
                    GrammarExercise("Ubah '도착하다' (tiba) dengan -(으)면:", "집에 ___ 연락할게요.", "Jibe ___ yeollakhalgeyo.", listOf("도착하면", "도착하으면", "도착했으면"), 0, "하 berakhir vokal, jadi memakai 면 -> 도착하면."),
                    GrammarExercise("Ubah '열심히 공부하다' menjadi syarat kelulusan:", "열심히 ___ 합격할 수 있어요.", "Yeolsimhi ___ hapgyeokhal su isseoyo.", listOf("공부하면", "공부하으면", "공부해서"), 0, "공부하다 + 면 = 공부하면 (jika belajar giat)."),
                )
            )
        ),

        // ==================== TOPIK 4 ====================
        GrammarLessonEntity(
            id = "kr_t4_g_01",
            language = "kr",
            levelCode = "TOPIK 4",
            orderIndex = 1,
            title = "Dugaan & Kesan: -(으)ㄴ/는 것 같다",
            levelLabel = "TOPIK 4 • Modul 1",
            patternFormula = "Kata Kerja Sekarang: -는 것 같다  |  Lampau / Kata Sifat: -(으)ㄴ 것 같다",
            explanation = "Pola sangat populer dalam bahasa Korea untuk menyampaikan dugaan atau pendapat secara halus ('sepertinya / tampaknya ...').",
            examplesJson = json.encodeToString(
                listOf(
                    GrammarExample("밖에 비가 오는 것 같아요.", "Bakke biga oneun geot gatayo.", "Sepertinya di luar sedang turun hujan.", "오는 것 같아요"),
                    GrammarExample("오늘 날씨가 좀 추운 것 같아요.", "Oneul nalssiga jom chuun geot gatayo.", "Sepertinya cuaca hari ini agak dingin.", "추운 것 같아요"),
                    GrammarExample("벌써 다 끝난 것 같아요.", "Beolsseo da kkeutnan geot gatayo.", "Sepertinya semuanya sudah selesai.", "끝난 것 같아요"),
                )
            ),
            exercisesJson = json.encodeToString(
                listOf(
                    GrammarExercise("Pilih dugaan untuk kata kerja sedang berlangsung '자다' (tidur):", "아기가 지금 ___ 것 같아요.", "Agiga jigeum ___ geot gatayo.", listOf("자는", "잔", "잘"), 0, "Kata kerja masa kini memakai -는 것 같아요 -> 자는 것 같아요."),
                    GrammarExercise("Pilih dugaan untuk kata sifat '비싸다' (mahal):", "이 가방은 조금 ___ 것 같아요.", "I gabangeun jogeum ___ geot gatayo.", listOf("비싼", "비싸는", "비쌀"), 0, "Kata sifat memakai -(으)ㄴ 것 같아요 -> 비싼 것 같아요."),
                    GrammarExercise("Pilih dugaan masa depan '올 것 같다' (sepertinya akan datang):", "곧 손님이 ___ .", "Got sonnimi ___ .", listOf("올 것 같아요", "오는 것 같아요", "온 것 같아요"), 0, "Untuk perkiraan masa depan gunakan -(으)ㄹ 것 같아요."),
                )
            )
        ),
        GrammarLessonEntity(
            id = "kr_t4_g_02",
            language = "kr",
            levelCode = "TOPIK 4",
            orderIndex = 2,
            title = "Perubahan Keadaan: -아/어지다",
            levelLabel = "TOPIK 4 • Modul 2",
            patternFormula = "[Akar Kata Sifat] + 아지다 / 어지다 / 해지다",
            explanation = "Mengubah kata sifat menjadi proses perubahan keadaan ('menjadi lebih ...').",
            examplesJson = json.encodeToString(
                listOf(
                    GrammarExample("날씨가 점점 따뜻해졌어요.", "Nalssiga jeomjeom ttatteuthaejyeosseoyo.", "Cuacanya berangsur menjadi hangat.", "해졌어요"),
                    GrammarExample("한국어 실력이 많이 좋아졌어요.", "Hangugeo sillyeogi mani joajyeosseoyo.", "Kemampuan bahasa Koreamu menjadi jauh lebih baik.", "아졌어요"),
                    GrammarExample("거리가 예전보다 깨끗해졌어요.", "Georiga yejeonboda kkaekkeuthaejyeosseoyo.", "Jalanan menjadi lebih bersih dibanding dulu.", "해졌어요"),
                )
            ),
            exercisesJson = json.encodeToString(
                listOf(
                    GrammarExercise("Ubah '많다' (banyak) menjadi 'menjadi banyak':", "사람들이 점점 ___ .", "Saramdeuri jeomjeom ___ .", listOf("많아졌어요", "많어졌어요", "많해졌어요"), 0, "많 memiliki vokal ㅏ, sehingga memakai 아지다 -> 많아졌어요."),
                    GrammarExercise("Ubah '유명하다' (terkenal) menjadi 'menjadi terkenal':", "그 노래가 전 세계에서 ___ .", "Geu noraega jeon segyeeseo ___ .", listOf("유명해졌어요", "유명아졌어요", "유명어졌어요"), 0, "하다 berubah menjadi 해지다 -> 유명해졌어요."),
                    GrammarExercise("Ubah '크다' (besar) menjadi 'menjadi besar':", "아이가 벌써 많이 ___ .", "Aiga beolsseo mani ___ .", listOf("커졌어요", "크아졌어요", "크해졌어요"), 0, "크 + 어지다 mengalami pelesapan ㅡ menjadi 커졌어요."),
                )
            )
        ),
        GrammarLessonEntity(
            id = "kr_t4_g_03",
            language = "kr",
            levelCode = "TOPIK 4",
            orderIndex = 3,
            title = "Kalimat Tidak Langsung: -다고 하다",
            levelLabel = "TOPIK 4 • Modul 3",
            patternFormula = "Kata Kerja: -ㄴ/는다고 해요  |  Kata Sifat: -다고 해요",
            explanation = "Digunakan untuk mengutip atau menyampaikan ulang ucapan atau informasi dari orang lain ('katanya ...').",
            examplesJson = json.encodeToString(
                listOf(
                    GrammarExample("친구가 내일 온다고 했어요.", "Chinguga naeil ondago haesseoyo.", "Teman bilang dia akan datang besok.", "온다고 했어요"),
                    GrammarExample("그 식당 음식이 맛있다고 해요.", "Geu sikdang eumsigi masitdago haeyo.", "Katanya makanan restoran itu enak.", "맛있다고 해요"),
                    GrammarExample("내일은 눈이 내린다고 해요.", "Naeireun nuni naerindago haeyo.", "Katanya besok salju akan turun.", "내린다고 해요"),
                )
            ),
            exercisesJson = json.encodeToString(
                listOf(
                    GrammarExercise("Kutip kalimat kata sifat '바쁘다' (sibuk):", "민수 씨가 요즘 아주 ___ 해요.", "Minsu ssiga yojeum aju ___ haeyo.", listOf("바쁘다고", "바쁘는다고", "바쁜다고"), 0, "Kata sifat langsung disambung dengan -다고."),
                    GrammarExercise("Kutip kalimat kata kerja '가다' (pergi):", "언니가 내일 서울에 ___ 했어요.", "Eonniga naeil Seoure ___ haesseoyo.", listOf("간다고", "가다고", "갔다고"), 0, "Kata kerja bervokal akhir memakai -ㄴ다고 -> 간다고."),
                    GrammarExercise("Kutip kalimat kata benda '학생' (pelajar):", "그분은 대학교 ___ 해요.", "Geubuneun daehakgyo ___ haeyo.", listOf("학생이라고", "학생다고", "학생는다고"), 0, "Kata benda memakai -(이)라고 -> 학생이라고."),
                )
            )
        ),

        // ==================== TOPIK 5 ====================
        GrammarLessonEntity(
            id = "kr_t5_g_01",
            language = "kr",
            levelCode = "TOPIK 5",
            orderIndex = 1,
            title = "Konsesi Formal: -(으)ㅁ에도 불구하고",
            levelLabel = "TOPIK 5 • Modul 1",
            patternFormula = "[Kata Benda / Akar + (으)ㅁ] + 에도 불구하고",
            explanation = "Ekspresi formal tingkat tinggi ('meskipun demikian / walaupun ada kondisi A'). Sangat sering dipakai dalam artikel berita dan esai TOPIK II.",
            examplesJson = json.encodeToString(
                listOf(
                    GrammarExample("어려움에도 불구하고 끝까지 포기하지 않았다.", "Eoryeoumedo bulguhago kkeutkkaji pogihaji anatda.", "Meskipun menghadapi kesulitan, ia tidak menyerah sampai akhir.", "에도 불구하고"),
                    GrammarExample("바쁨에도 불구하고 참석해 주셔서 감사합니다.", "Bappeumedo bulguhago chamseokhae jusyeoseo gamsahamnida.", "Terima kasih sudah hadir meski sedang sibuk.", "에도 불구하고"),
                    GrammarExample("많은 반대에도 불구하고 계획은 추진되었다.", "Maneun bandaeedo bulguhago gyehoegeun chujindoeeotda.", "Meski banyak tentangan, rencana tersebut tetap dijalankan.", "에도 불구하고"),
                )
            ),
            exercisesJson = json.encodeToString(
                listOf(
                    GrammarExercise("Lengkapi frasa konsesi formal berikut:", "날씨가 추움 ___ 많은 사람들이 모였다.", "Nalssiga chuum ___ maneun saramdeuri moyeotda.", listOf("에도 불구하고", "에 불구하고", "으로 불구하고"), 0, "Bentuk bakunya adalah -(으)ㅁ에도 불구하고."),
                    GrammarExercise("Sambungkan kata benda '실패' (kegagalan) dengan pola ini:", "여러 번의 실패 ___ 다시 도전했다.", "Yeoreo beoneui silpae ___ dasi dojeonhaetda.", listOf("에도 불구하고", "ㅁ에도 불구하고", "기 불구하고"), 0, "Kata benda langsung memakai 에도 불구하고."),
                    GrammarExercise("Nuansa gaya bahasa dari -(으)ㅁ에도 불구하고 adalah:", "Pilih register yang tepat:", "Digunakan dalam konteks...", listOf("Tulisan resmi, berita, dan pidato formal", "Obrolan akrab dengan adik", "Kalimat perintah langsung"), 0, "Termasuk tata bahasa ragam formal tertulis/pidato."),
                )
            )
        ),
        GrammarLessonEntity(
            id = "kr_t5_g_02",
            language = "kr",
            levelCode = "TOPIK 5",
            orderIndex = 2,
            title = "Cakupan & Dasar Tindakan: -에 따라 / -에 따르면",
            levelLabel = "TOPIK 5 • Modul 2",
            patternFormula = "[Sumber/Aturan] + 에 따르면 (menurut)  |  [Perubahan] + 에 따라 (seiring/sesuai)",
            explanation = "-에 따르면 mengutip sumber laporan atau data ('menurut ...'), sedangkan -에 따라 menyatakan perubahan atau penyesuaian seiring faktor tertentu.",
            examplesJson = json.encodeToString(
                listOf(
                    GrammarExample("최근 조사에 따르면 독서 시간이 줄었다고 한다.", "Choegeun josa-e ttareumyeon dokseo sigani jureotdago handa.", "Menurut survei terbaru, waktu membaca berkurang.", "에 따르면"),
                    GrammarExample("시대의 변화에 따라 생활 방식도 달라진다.", "Sidae-eui byeonhwa-e ttara saenghwal bangsikdo dallajinda.", "Seiring perubahan zaman, gaya hidup pun ikut berubah.", "에 따라"),
                    GrammarExample("개인의 취향에 따라 선택이 다르다.", "Gaeineui chwihyange ttara seontaegi dareuda.", "Pilihannya berbeda tergantung selera masing-masing.", "에 따라"),
                )
            ),
            exercisesJson = json.encodeToString(
                listOf(
                    GrammarExercise("Pilih pola untuk mengutip laporan statistik:", "통계청 발표 ___ 인구가 감소하고 있다.", "Tonggyecheong balpyo ___ inguga gamsohago itda.", listOf("에 따르면", "에 따라서는", "에 불구하고"), 0, "Untuk mengutip sumber/laporan gunakan -에 따르면."),
                    GrammarExercise("Pilih pola untuk 'tergantung situasi':", "상황 ___ 대처 방법이 달라져야 한다.", "Sanghwang ___ daecheo bangbeobi dallajyeoya handa.", listOf("에 따라", "에 따르면", "에 비해"), 0, "-에 따라 menyatakan penyesuaian sesuai situasi."),
                    GrammarExercise("Lengkapi partikel pada '규칙' (peraturan):", "학교 규칙 ___ 행동해야 한다.", "Hakgyo gyuchik ___ haengdonghaeya handa.", listOf("에 따라", "을 따라", "로 따르면"), 0, "규칙에 따라 = sesuai peraturan."),
                )
            )
        ),
        GrammarLessonEntity(
            id = "kr_t5_g_03",
            language = "kr",
            levelCode = "TOPIK 5",
            orderIndex = 3,
            title = "Penegasan Pernyataan Formal: -는 바이다",
            levelLabel = "TOPIK 5 • Modul 3",
            patternFormula = "[Akar Kata Kerja] + 는 바이다 / (으)ㄴ 바 있다",
            explanation = "Digunakan dalam pernyataan resmi, kesimpulan laporan, atau pengumuman untuk menegaskan pandangan, harapan, atau fakta yang telah dilakukan.",
            examplesJson = json.encodeToString(
                listOf(
                    GrammarExample("깊은 감사의 말씀을 전하는 바입니다.", "Gipeun gamsaeui malsseumeul jeonhaneun baimnida.", "Dengan ini kami menyampaikan ucapan terima kasih yang mendalam.", "는 바입니다"),
                    GrammarExample("이 문제는 신중히 검토해야 할 바이다.", "I munjeneun sinjunghi geomtohaeya hal baida.", "Masalah ini adalah hal yang patut ditinjau secara saksama.", "할 바이다"),
                    GrammarExample("모두가 함께 노력하기를 바라는 바이다.", "Moduga hamkke noryeokhagireul baraneun baida.", "Besar harapan kami agar semua pihak berusaha bersama.", "는 바이다"),
                )
            ),
            exercisesJson = json.encodeToString(
                listOf(
                    GrammarExercise("Lengkapi penutup pidato resmi berikut:", "여러분의 건승을 기원하 ___ .", "Yeoreobuneui geonseungeul giwonha ___ .", listOf("는 바입니다", "고 바입니다", "기 바입니다"), 0, "Kata kerja masa kini + 는 바입니다."),
                    GrammarExercise("Apa fungsi utama akhiran -는 바이다?", "Pilih jawaban paling tepat:", "Dalam tulisan/pidato resmi berarti...", listOf("Menegaskan sikap/maksud pembicara secara formal", "Menanyakan izin secara santai", "Menunjukkan keraguan"), 0, "Memberikan bobot formal dan tegas pada pernyataan."),
                    GrammarExercise("Pilih sambungan kata kerja '전하다' (menyampaikan):", "유감의 뜻을 ___ 바입니다.", "Yugameui tteuseul ___ baimnida.", listOf("전하는", "전한는", "전하고"), 0, "전하다 + 는 -> 전하는 바입니다."),
                )
            )
        ),

        // ==================== TOPIK 6 ====================
        GrammarLessonEntity(
            id = "kr_t6_g_01",
            language = "kr",
            levelCode = "TOPIK 6",
            orderIndex = 1,
            title = "Keniscayaan Alami: -기 마련이다",
            levelLabel = "TOPIK 6 • Modul 1",
            patternFormula = "[Akar Kata Kerja / Kata Sifat] + 기 마련이다",
            explanation = "Menyatakan sesuatu yang sudah sewajarnya atau pasti terjadi sebagai hukum alam/kelaziman ('sudah pasti akan / wajarnya demikian').",
            examplesJson = json.encodeToString(
                listOf(
                    GrammarExample("꾸준히 연습하면 실력이 늘기 마련이다.", "Kkujunhi yeonseuphamyeon sillyeogi neulgi maryeonida.", "Jika berlatih konsisten, kemampuan sudah pasti akan meningkat.", "기 마련이다"),
                    GrammarExample("무리한 계획을 세우면 지치기 마련이다.", "Murihan gyehoegeul seumyeon jichigi maryeonida.", "Jika menyusun rencana berlebihan, wajarnya akan kelelahan.", "기 마련이다"),
                    GrammarExample("시간이 지나면 상처도 아물기 마련이다.", "Sigani jinamyeon sangcheodo amulgi maryeonida.", "Seiring waktu berjalan, luka pun niscaya sembuh.", "기 마련이다"),
                )
            ),
            exercisesJson = json.encodeToString(
                listOf(
                    GrammarExercise("Lengkapi peribahasa modern berikut:", "거짓말은 언젠가 드러나 ___ .", "Geojitmareun eonjenga deureona ___ .", listOf("기 마련이다", "는 마련이다", "을 마련이다"), 0, "Akar kata kerja + 기 마련이다."),
                    GrammarExercise("Pilih bentuk tepat dengan kata sifat '어렵다' (sulit):", "처음에는 누구나 익숙하지 않아 ___ .", "Cheoeumeneun nuguna iksukhaji ana ___ .", listOf("어렵기 마련이다", "어려운 마련이다", "어려워 마련이다"), 0, "어렵 + 기 마련이다 = 어렵기 마련이다."),
                    GrammarExercise("Makna dari -기 마련이다 paling dekat dengan:", "Pilih makna yang tepat:", "Menunjukkan bahwa suatu hasil...", listOf("Wajar dan hampir pasti terjadi", "Hampir mustahil terjadi", "Terjadi karena paksaan"), 0, "-기 마련이다 = sudah sewajarnya/pasti demikian."),
                )
            )
        ),
        GrammarLessonEntity(
            id = "kr_t6_g_02",
            language = "kr",
            levelCode = "TOPIK 6",
            orderIndex = 2,
            title = "Keharusan Mutlak: -(으)ㄹ 수밖에 없다 / -지 않을 수 없다",
            levelLabel = "TOPIK 6 • Modul 2",
            patternFormula = "[Akar] + 지 않을 수 없다 (tidak bisa tidak / mau tidak mau)",
            explanation = "Bentuk penyangkalan ganda tingkat mahir untuk menegaskan bahwa suatu perasaan, penilaian, atau tindakan tidak terelakkan.",
            examplesJson = json.encodeToString(
                listOf(
                    GrammarExample("그의 열정에 감탄하지 않을 수 없었다.", "Geueui yeoljeonge gamtanhaji aneul su eopseotda.", "Mau tidak mau saya kagum pada semangatnya.", "지 않을 수 없었다"),
                    GrammarExample("현실적인 문제를 고려하지 않을 수 없다.", "Hyeonsiljeogin munjereul goryeohaji aneul su eopda.", "Kita tidak bisa tidak mempertimbangkan masalah realistis.", "지 않을 수 없다"),
                    GrammarExample("이 주장의 타당성을 인정하지 않을 수 없다.", "I jujangeui tadangseongeul injeonghaji aneul su eopda.", "Mau tak mau harus mengakui validitas argumen ini.", "지 않을 수 없다"),
                )
            ),
            exercisesJson = json.encodeToString(
                listOf(
                    GrammarExercise("Lengkapi kalimat penegasan TOPIK 6:", "그 결과에 놀라 ___ 없었다.", "Geu gyeolgwae nolla ___ eopseotda.", listOf("지 않을 수", "지 못할 수", "는 않을 수"), 0, "Pola bakunya adalah -지 않을 수 없다."),
                    GrammarExercise("Arti kalimat '우려하지 않을 수 없다' adalah:", "Pilih terjemahan yang tepat:", "Dalam tajuk rencana berarti...", listOf("Mau tidak mau merasa khawatir", "Sama sekali tidak khawatir", "Berusaha melupakan kekhawatiran"), 0, "Penyangkalan ganda berarti 'mau tidak mau / pasti merasa...'."),
                    GrammarExercise("Pilih bentuk tepat untuk kata kerja '공감하다' (berempati):", "독자라면 누구나 ___ .", "Dokjaramyeon nuguna ___ .", listOf("공감하지 않을 수 없다", "공감하고 않을 수 없다", "공감한 않을 수 없다"), 0, "공감하다 + 지 않을 수 없다."),
                )
            )
        ),
        GrammarLessonEntity(
            id = "kr_t6_g_03",
            language = "kr",
            levelCode = "TOPIK 6",
            orderIndex = 3,
            title = "Penekanan Mutlak: -기 그지없다 / -을 따름이다",
            levelLabel = "TOPIK 6 • Modul 3",
            patternFormula = "[Kata Sifat] + 기 그지없다 (tiada tara)  |  [Kata Kerja] + (으)ㄹ 따름이다 (hanya bisa)",
            explanation = "Ungkapan sastra dan formal tingkat puncak: -기 그지없다 berarti 'amat sangat / tiada batasnya', sedangkan -(으)ㄹ 따름이다 berarti 'hanya bisa melakukan ... semata'.",
            examplesJson = json.encodeToString(
                listOf(
                    GrammarExample("오랜만에 고향을 찾으니 반갑기 그지없다.", "Oraenmane gohyangeul chajeuni bangapgi geujieopda.", "Mengunjungi kampung halaman setelah sekian lama sungguh membahagiakan tiada tara.", "기 그지없다"),
                    GrammarExample("그저 감사할 따름입니다.", "Geujeo gamsahal ttareumimnida.", "Saya hanya bisa mengucapkan terima kasih semata.", "할 따름입니다"),
                    GrammarExample("무사히 끝나서 다행이기 그지없다.", "Musahi kkeutnaseo dahaengigi geujieopda.", "Sungguh lega tiada tara karena berakhir dengan selamat.", "기 그지없다"),
                )
            ),
            exercisesJson = json.encodeToString(
                listOf(
                    GrammarExercise("Lengkapi kalimat kesedihan sastra '안타깝다':", "그런 일이 벌어져서 안타깝 ___ .", "Geureon iri beoreojyeoseo antakkap ___ .", listOf("기 그지없다", "ㄹ 따름이다", "기 마련이다"), 0, "Kata sifat + 기 그지없다 = sangat disayangkan tiada tara."),
                    GrammarExercise("Lengkapi kalimat kerendahan hati '존경하다':", "그분의 헌신을 그저 존경 ___ .", "Geubuneui heonsineul geujeo jongyeong ___ .", listOf("할 따름이다", "기 그지없다", "는 바이다"), 0, "그저 + kata kerja + (으)ㄹ 따름이다 = hanya bisa menghormati."),
                    GrammarExercise("Pasangan jenis kata untuk -기 그지없다 adalah:", "Pilih kategori kata:", "Biasanya melekat pada...", listOf("Kata sifat perasaan/penilaian", "Kata benda tempat", "Kata bilangan"), 0, "-기 그지없다 melekat pada kata sifat seperti 반갑다, 안타깝다, 슬프다."),
                )
            )
        ),
    )
}
