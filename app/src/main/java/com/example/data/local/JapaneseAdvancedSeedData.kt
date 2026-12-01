package com.example.data.local

import com.example.data.model.FlashcardEntity
import com.example.data.model.GrammarExample
import com.example.data.model.GrammarExercise
import com.example.data.model.GrammarLessonEntity
import com.example.data.model.VocabCategory
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json

object JapaneseAdvancedSeedData {

    private val json = Json { ignoreUnknownKeys = true }

    fun flashcards(): List<FlashcardEntity> = listOf(
        // ==================== JLPT N4 ====================
        FlashcardEntity("jp_n4_01", "jp", "N4", VocabCategory.DAILY.label, "経験", "Keiken", "Pengalaman", "いい経験になりました。", "Ii keiken ni narimashita.", "Itu menjadi pengalaman yang berharga.", "Sering dipakai bersama する (mengalami) atau がある (memiliki pengalaman)."),
        FlashcardEntity("jp_n4_02", "jp", "N4", VocabCategory.DAILY.label, "準備", "Junbi", "Persiapan", "旅行の準備は終わりましたか。", "Ryokō no junbi wa owarimashita ka.", "Apakah persiapan liburan sudah selesai?", "Kata kerja formalnya adalah 準備する."),
        FlashcardEntity("jp_n4_03", "jp", "N4", VocabCategory.DAILY.label, "約束", "Yakusoku", "Janji", "友達と約束があります。", "Tomodachi to yakusoku ga arimasu.", "Saya ada janji dengan teman.", "Frasa populer: 約束を守る (menepati janji)."),
        FlashcardEntity("jp_n4_04", "jp", "N4", VocabCategory.TRAVEL.label, "案内", "Annai", "Panduan / Informasi arah", "駅まで案内しましょうか。", "Eki made annai shimashō ka.", "Maukah saya antar/pandu ke stasiun?", "Di tempat wisata sering terlihat papan 案内所 (pusat informasi)."),
        FlashcardEntity("jp_n4_05", "jp", "N4", VocabCategory.DAILY.label, "習慣", "Shūkan", "Kebiasaan", "早起きの習慣をつけたいです。", "Hayaoki no shūkan o tsuketai desu.", "Saya ingin membiasakan bangun pagi.", "Berbeda dengan 週間 (shūkan = minggu/durasi mingguan)."),
        FlashcardEntity("jp_n4_06", "jp", "N4", VocabCategory.DAILY.label, "意見", "Iken", "Pendapat", "あなたの意見を聞かせてください。", "Anata no iken o kikasete kudasai.", "Tolong sampaikan pendapatmu.", "Kata kunci penting saat diskusi mulai tingkat N4."),
        FlashcardEntity("jp_n4_07", "jp", "N4", VocabCategory.DAILY.label, "応援", "Ōen", "Dukungan / Semangat", "いつも応援しています。", "Itsumo ōen shite imasu.", "Saya selalu mendukungmu.", "Digunakan untuk memberi semangat dalam lomba, ujian, atau pekerjaan."),
        FlashcardEntity("jp_n4_08", "jp", "N4", VocabCategory.TRAVEL.label, "交通", "Kōtsū", "Lalu lintas / Transportasi", "ここは交通が便利です。", "Koko wa kōtsū ga benri desu.", "Di sini akses transportasinya praktis.", "Sering muncul pada istilah 交通費 (biaya transportasi)."),
        FlashcardEntity("jp_n4_09", "jp", "N4", VocabCategory.FOOD.label, "料理", "Ryōri", "Masakan / Memasak", "日本料理を作るのが好きです。", "Nihon ryōri o tsukuru no ga suki desu.", "Saya suka memasak masakan Jepang.", "Bisa menjadi kata benda maupun kata kerja (料理する)."),
        FlashcardEntity("jp_n4_10", "jp", "N4", VocabCategory.NUMBERS.label, "最近", "Saikin", "Akhir-akhir ini / Belakangan", "最近、日本語が上手になりましたね。", "Saikin, Nihongo ga jōzu ni narimashita ne.", "Akhir-akhir ini bahasa Jepangmu makin mahir ya.", "Menunjukkan rentang waktu dari beberapa waktu lalu hingga kini."),
        FlashcardEntity("jp_n4_11", "jp", "N4", VocabCategory.TRAVEL.label, "予約", "Yoyaku", "Reservasi / Pemesanan", "ホテルをネットで予約しました。", "Hoteru o netto de yoyaku shimashita.", "Saya memesan hotel melalui internet.", "Dipakai untuk tiket, hotel, maupun kursi restoran."),
        FlashcardEntity("jp_n4_12", "jp", "N4", VocabCategory.DAILY.label, "説明", "Setsumei", "Penjelasan", "先生が文法をわかりやすく説明しました。", "Sensei ga bunpō o wakariyasuku setsumei shimashita.", "Guru menjelaskan tata bahasa dengan mudah dipahami.", "Kata kerja: 説明する (menjelaskan)."),
        FlashcardEntity("jp_n4_13", "jp", "N4", VocabCategory.DAILY.label, "必要", "Hitsuyō", "Perlu / Dibutuhkan", "パスポートが必要です。", "Pasupōto ga hitsuyō desu.", "Paspor diperlukan.", "Kata sifat-na yang memakai partikel が untuk hal yang dibutuhkan."),
        FlashcardEntity("jp_n4_14", "jp", "N4", VocabCategory.TRAVEL.label, "景色", "Keshiki", "Pemandangan", "山の上からきれいな景色が見えます。", "Yama no ue kara kirei na keshiki ga miemasu.", "Dari puncak gunung terlihat pemandangan yang indah.", "Khusus untuk pemandangan alam atau kota yang luas."),
        FlashcardEntity("jp_n4_15", "jp", "N4", VocabCategory.FOOD.label, "味", "Aji", "Rasa (makanan/minuman)", "このスープはちょうどいい味ですね。", "Kono sūpu wa chōdo ii aji desu ne.", "Sup ini rasanya pas sekali ya.", "Dipakai untuk rasa masakan maupun kesan cita rasa."),

        // ==================== JLPT N3 ====================
        FlashcardEntity("jp_n3_01", "jp", "N3", VocabCategory.DAILY.label, "協力", "Kyōryoku", "Kerja sama", "皆さんの協力が必要です。", "Minasan no kyōryoku ga hitsuyō desu.", "Kerja sama Anda semua sangat diperlukan.", "Sering muncul di pengumuman resmi dan lingkungan kerja."),
        FlashcardEntity("jp_n3_02", "jp", "N3", VocabCategory.DAILY.label, "影響", "Eikyō", "Pengaruh / Dampak", "天気は気分に影響を与えます。", "Tenki wa kibun ni eikyō o ataemasu.", "Cuaca memberi pengaruh pada suasana hati.", "Pasangan kata umum: 影響を受ける (terpengaruh)."),
        FlashcardEntity("jp_n3_03", "jp", "N3", VocabCategory.DAILY.label, "解決", "Kaiketsu", "Penyelesaian / Solusi", "問題が無事に解決しました。", "Mondai ga buji ni kaiketsu shimashita.", "Masalahnya berhasil diselesaikan dengan lancar.", "Dipakai untuk menyelesaikan masalah, konflik, atau teka-teki."),
        FlashcardEntity("jp_n3_04", "jp", "N3", VocabCategory.DAILY.label, "集中", "Shūchū", "Konsentrasi / Fokus", "静かな場所で勉強に集中します。", "Shizuka na basho de benkyō ni shūchū shimasu.", "Saya fokus belajar di tempat yang tenang.", "Partikel targetnya biasanya に (～に集中する)."),
        FlashcardEntity("jp_n3_05", "jp", "N3", VocabCategory.TRAVEL.label, "確認", "Kakunin", "Konfirmasi / Pengecekan", "出発前に時間をもう一度確認しよう。", "Shuppatsu mae ni jikan o mō ichido kakunin shiyō.", "Mari cek ulang waktunya sebelum berangkat.", "Sangat umum di dunia kerja Jepang."),
        FlashcardEntity("jp_n3_06", "jp", "N3", VocabCategory.DAILY.label, "努力", "Doryoku", "Usaha keras", "毎日の努力が結果につながります。", "Mainichi no doryoku ga kekka ni tsunagarimasu.", "Usaha setiap hari akan berbuah hasil.", "Mencerminkan nilai ketekunan dalam budaya Jepang."),
        FlashcardEntity("jp_n3_07", "jp", "N3", VocabCategory.DAILY.label, "感想", "Kansō", "Kesan / Tanggapan", "映画を見た後で感想を話しました。", "Eiga o mita ato de kansō o hanashimashita.", "Setelah menonton film kami membicarakan kesannya.", "Lebih fokus pada perasaan pribadi dibanding 意見 (opini logis)."),
        FlashcardEntity("jp_n3_08", "jp", "N3", VocabCategory.DAILY.label, "比較", "Hikaku", "Perbandingan", "二つの文化を比較してみます。", "Futatsu no bunka o hikaku shite mimasu.", "Saya mencoba membandingkan dua budaya.", "Sering dipakai dalam esai dan presentasi."),
        FlashcardEntity("jp_n3_09", "jp", "N3", VocabCategory.NUMBERS.label, "予想", "Yosō", "Perkiraan / Prediksi", "予想以上に人が集まりました。", "Yosō ijō ni hito ga atsumarimashita.", "Orang yang berkumpul melebihi perkiraan.", "Frasa umum: 予想通り (sesuai perkiraan)."),
        FlashcardEntity("jp_n3_10", "jp", "N3", VocabCategory.DAILY.label, "積極的", "Sekkyokuteki", "Proaktif / Antusias", "会議で積極的に発言しました。", "Kaigi de sekkyokuteki ni hatsugen shimashita.", "Dia berbicara secara proaktif di rapat.", "Kata sifat golongan-na (な); lawannya adalah 消極的 (pasif)."),

        // ==================== JLPT N2 ====================
        FlashcardEntity("jp_n2_01", "jp", "N2", VocabCategory.ADVANCED.label, "把握", "Haaku", "Pemahaman menyeluruh / Menguasai situasi", "全体の状況を正確に把握する。", "Zentai no jōkyō o seikaku ni haaku suru.", "Memahami situasi keseluruhan secara akurat.", "Kosakata kunci dalam laporan bisnis dan berita."),
        FlashcardEntity("jp_n2_02", "jp", "N2", VocabCategory.ADVANCED.label, "検討", "Kentō", "Peninjauan / Pertimbangan matang", "新しい案を社内で検討しています。", "Atarashii an o shanai de kentō shite imasu.", "Kami sedang mempertimbangkan usulan baru di internal perusahaan.", "Lebih formal dan analitis daripada 考える."),
        FlashcardEntity("jp_n2_03", "jp", "N2", VocabCategory.ADVANCED.label, "普及", "Fukyū", "Penyebaran luas / Adopsi publik", "キャッシュレス決済が急速に普及した。", "Kyasshuresu kessai ga kyūsoku ni fukyū shita.", "Pembayaran nontunai menyebar luas dengan cepat.", "Dipakai untuk teknologi, aturan, atau tren yang meluas di masyarakat."),
        FlashcardEntity("jp_n2_04", "jp", "N2", VocabCategory.ADVANCED.label, "維持", "Iji", "Pemeliharaan / Mempertahankan", "健康を維持するために運動を続ける。", "Kenkō o iji suru tame ni undō o tsuzukeru.", "Terus berolahraga demi mempertahankan kesehatan.", "Juga sering muncul dalam frasa 現状維持 (mempertahankan status quo)."),
        FlashcardEntity("jp_n2_05", "jp", "N2", VocabCategory.ADVANCED.label, "傾向", "Keikō", "Kecenderungan / Tren", "近年、少子化が進む傾向にある。", "Kinnen, shōshika ga susumu keikō ni aru.", "Belakangan ini terdapat kecenderungan penurunan angka kelahiran.", "Pola umum: ～傾向がある / ～傾向にある."),
        FlashcardEntity("jp_n2_06", "jp", "N2", VocabCategory.ADVANCED.label, "克服", "Kokufuku", "Mengatasi (kesulitan/kelemahan)", "緊張を克服してスピーチをやり遂げた。", "Kinchō o kokufuku shite supīchi o yaritogeta.", "Dia mengatasi rasa gugup dan menuntaskan pidatonya.", "Khusus dipakai untuk menaklukkan tantangan, rasa takut, atau krisis."),
        FlashcardEntity("jp_n2_07", "jp", "N2", VocabCategory.ADVANCED.label, "配慮", "Hairyo", "Pertimbangan / Tenggang rasa", "環境への配慮が求められている。", "Kankyō e no hairyo ga motomerarete iru.", "Kepedulian terhadap lingkungan sangat dituntut.", "Menunjukkan perhatian halus terhadap pihak lain atau kondisi sekitar."),
        FlashcardEntity("jp_n2_08", "jp", "N2", VocabCategory.ADVANCED.label, "明確", "Meikaku", "Jelas dan tegas", "目標を明確にして計画を立てよう。", "Mokuhyō o meikaku ni shite keikaku o tateyō.", "Mari perjelas target lalu susun rencana.", "Kata sifat-na yang sering dipakai dalam dokumen resmi."),
        FlashcardEntity("jp_n2_09", "jp", "N2", VocabCategory.ADVANCED.label, "根拠", "Konkyo", "Dasar / Landasan bukti", "根拠のない噂を信じてはいけない。", "Konkyo no nai uwasa o shinjite wa ikenai.", "Jangan percaya rumor yang tidak memiliki dasar.", "Penting dalam soal pemahaman bacaan N2."),
        FlashcardEntity("jp_n2_10", "jp", "N2", VocabCategory.ADVANCED.label, "柔軟", "Jūnan", "Fleksibel / Luwes", "変化に対して柔軟に対応する。", "Henka ni taishite jūnan ni taiō suru.", "Merespons perubahan secara fleksibel.", "Dapat merujuk pada kelenturan fisik maupun pola pikir."),

        // ==================== JLPT N1 ====================
        FlashcardEntity("jp_n1_01", "jp", "N1", VocabCategory.ADVANCED.label, "網羅", "Mōra", "Mencakup secara menyeluruh", "試験範囲をすべて網羅した参考書。", "Shiken han'i o subete mōra shita sankōsho.", "Buku referensi yang mencakup seluruh cakupan ujian.", "Kosakata N1 untuk kelengkapan materi atau riset."),
        FlashcardEntity("jp_n1_02", "jp", "N1", VocabCategory.ADVANCED.label, "培う", "Tsuchikau", "Memupuk / Membina (kemampuan/tradisi)", "長年の経験で培った技術を生かす。", "Naganen no keiken de tsuchikatta gijutsu o ikasu.", "Memanfaatkan keahlian yang dipupuk lewat pengalaman bertahun-tahun.", "Kata kerja bernuansa sastra yang indah untuk proses bertahap."),
        FlashcardEntity("jp_n1_03", "jp", "N1", VocabCategory.ADVANCED.label, "葛藤", "Kattō", "Konflik batin / Pergolakan jiwa", "理想と現実の間で葛藤を抱える。", "Risō to genjitsu no aida de kattō o kakaeru.", "Memendam pergulatan batin antara idealisme dan realita.", "Sering muncul dalam karya sastra, kritik sosial, dan esai N1."),
        FlashcardEntity("jp_n1_04", "jp", "N1", VocabCategory.ADVANCED.label, "顕著", "Kencho", "Mencolok / Sangat nyata", "両者の違いが顕著に表れている。", "Ryōsha no chigai ga kencho ni arawarete iru.", "Perbedaan keduanya tampak sangat mencolok.", "Kata sifat-na akademik untuk menyoroti data atau gejala yang jelas."),
        FlashcardEntity("jp_n1_05", "jp", "N1", VocabCategory.ADVANCED.label, "妥当", "Datō", "Wajar / Layak / Tepat sasaran", "この結論は極めて妥当だと言える。", "Kono ketsuron wa kiwamete datō da to ieru.", "Kesimpulan ini dapat dikatakan sangat tepat dan beralasan.", "Sering dipasangkan dengan 妥当性 (validitas/kelayakan)."),
        FlashcardEntity("jp_n1_06", "jp", "N1", VocabCategory.ADVANCED.label, "抜本的", "Bapponteki", "Mendasar / Radikal (dari akar)", "制度の抜本的な見直しが必要だ。", "Seido no bapponteki na minaoshi ga hitsuyō da.", "Diperlukan peninjauan ulang sistem secara mendasar.", "Dipakai dalam kebijakan publik dan reformasi struktural."),
        FlashcardEntity("jp_n1_07", "jp", "N1", VocabCategory.ADVANCED.label, "懸念", "Kenen", "Kekhawatiran mendalam", "今後の経済状況に対する懸念が広がる。", "Kongo no keizai jōkyō ni taisuru kenen ga hirogaru.", "Kekhawatiran terhadap kondisi ekonomi ke depan semakin meluas.", "Lebih formal dan analitis daripada 心配."),
        FlashcardEntity("jp_n1_08", "jp", "N1", VocabCategory.ADVANCED.label, "洗練", "Senren", "Terpoles / Elegan dan berkelas", "洗練された文章に心を奪われた。", "Senren sareta bunshō ni kokoro o ubawareta.", "Hati saya terpikat oleh tulisan yang sangat terpoles itu.", "Sering berbentuk 洗練された (refined/sophisticated)."),
        FlashcardEntity("jp_n1_09", "jp", "N1", VocabCategory.ADVANCED.label, "一朝一夕", "Itchō isseki", "Dalam sekejap / Satu malam", "語学の習得は一朝一夕にはいかない。", "Gogaku no shūtoku wa itchō isseki ni wa ikanai.", "Penguasaan bahasa tidak bisa dicapai dalam semalam.", "Yojijukugo (idiom 4 kanji) khas N1."),
        FlashcardEntity("jp_n1_10", "jp", "N1", VocabCategory.ADVANCED.label, "示唆", "Shisa", "Isyarat / Implikasi / Petunjuk halus", "研究結果は新たな可能性を示唆している。", "Kenkyū kekka wa arata na kanōsei o shisa shite iru.", "Hasil riset mengisyaratkan kemungkinan baru.", "Istilah penting dalam jurnal ilmiah dan editorial surat kabar."),
    )

    fun grammarLessons(): List<GrammarLessonEntity> = listOf(
        // ==================== JLPT N4 ====================
        GrammarLessonEntity(
            id = "jp_n4_g_01",
            language = "jp",
            levelCode = "N4",
            orderIndex = 1,
            title = "Keinginan: ～たいです",
            levelLabel = "N4 • Modul 1",
            patternFormula = "[Akar Kata Kerja -ます] + たいです",
            explanation = "Gunakan ～たい untuk mengungkapkan keinginan pribadi pembicara ('ingin melakukan sesuatu'). Objeknya dapat memakai が atau を.",
            examplesJson = json.encodeToString(
                listOf(
                    GrammarExample("日本へ行きたいです。", "Nihon e ikitai desu.", "Saya ingin pergi ke Jepang.", "たい"),
                    GrammarExample("寿司が食べたいです。", "Sushi ga tabetai desu.", "Saya ingin makan sushi.", "たい"),
                    GrammarExample("日本語を話したいです。", "Nihongo o hanashitai desu.", "Saya ingin berbicara bahasa Jepang.", "たい"),
                )
            ),
            exercisesJson = json.encodeToString(
                listOf(
                    GrammarExercise("Ubah '飲みます' (minum) menjadi bentuk ingin:", "冷たいお茶を ___ 。", "Tsumetai ocha o ___ .", listOf("飲みたいです", "飲みますたい", "飲むたいです"), 0, "Buang ます dari 飲みます lalu tambahkan たいです -> 飲みたいです."),
                    GrammarExercise("Pilih bentuk negatif sopan dari 買いたい (ingin beli):", "今日は何も ___ 。", "Kyō wa nanimo ___ .", listOf("買いたくないです", "買いたいですない", "買いませんたい"), 0, "～たい berubah seperti kata sifat-i: たい -> たくないです."),
                    GrammarExercise("Lengkapi kalimat keinginan belajar:", "もっと漢字を ___ 。", "Motto kanji o ___ . (Ingin menghafal lebih banyak kanji.)", listOf("覚えたいです", "覚えますたい", "覚えたです"), 0, "覚えます -> buang ます -> 覚えたいです."),
                )
            )
        ),
        GrammarLessonEntity(
            id = "jp_n4_g_02",
            language = "jp",
            levelCode = "N4",
            orderIndex = 2,
            title = "Alasan & Sebab: ～から / ～ので",
            levelLabel = "N4 • Modul 2",
            patternFormula = "[Sebab] + から / ので + [Akibat]",
            explanation = "から dan ので sama-sama berarti 'karena', tetapi ので terdengar lebih lembut, objektif, dan sopan dalam situasi formal.",
            examplesJson = json.encodeToString(
                listOf(
                    GrammarExample("雨が降っているから、傘を持ちます。", "Ame ga futte iru kara, kasa o mochimasu.", "Karena sedang hujan, saya membawa payung.", "から"),
                    GrammarExample("用事があるので、お先に失礼します。", "Yōji ga aru node, osaki ni shitsurei shimasu.", "Karena ada urusan, saya permisi pulang duluan.", "ので"),
                    GrammarExample("時間がなかったから、急ぎました。", "Jikan ga nakatta kara, isogimashita.", "Karena tidak ada waktu, saya terburu-buru.", "から"),
                )
            ),
            exercisesJson = json.encodeToString(
                listOf(
                    GrammarExercise("Pilih kata hubung alasan yang paling lembut:", "頭が痛い ___ 、早く帰ります。", "Atama ga itai ___ , hayaku kaerimasu.", listOf("ので", "を", "まで"), 0, "ので memberikan alasan dengan nada sopan dan halus."),
                    GrammarExercise("Lengkapi hubungan kata benda + ので:", "今日は日曜日 ___ 、道が空いています。", "Kyō wa nichiyōbi ___ , michi ga suite imasu.", listOf("なので", "ので", "だから"), 0, "Kata benda dan kata sifat-na memerlukan な sebelum ので -> な+ので."),
                    GrammarExercise("Pilih kalimat alasan yang tepat:", "暑いです ___ 、窓を開けましょう。", "Atsui desu ___ , mado o akemashō.", listOf("から", "に", "へ"), 0, "から dapat langsung mengikuti bentuk sopan です/ます."),
                )
            )
        ),
        GrammarLessonEntity(
            id = "jp_n4_g_03",
            language = "jp",
            levelCode = "N4",
            orderIndex = 3,
            title = "Kemampuan: ～ことができます",
            levelLabel = "N4 • Modul 3",
            patternFormula = "[Kata Kerja Kamus] + ことができます",
            explanation = "Pola ini menyatakan kemampuan atau izin untuk melakukan sesuatu ('bisa / dapat ...').",
            examplesJson = json.encodeToString(
                listOf(
                    GrammarExample("漢字を読むことができます。", "Kanji o yomu koto ga dekimasu.", "Saya bisa membaca Kanji.", "ことができます"),
                    GrammarExample("ここで写真を撮ることができますか。", "Koko de shashin o toru koto ga dekimasu ka.", "Apakah boleh/bisa mengambil foto di sini?", "ことができますか"),
                    GrammarExample("ピアノを弾くことができません。", "Piano o hiku koto ga dekimasen.", "Saya tidak bisa bermain piano.", "ことができません"),
                )
            ),
            exercisesJson = json.encodeToString(
                listOf(
                    GrammarExercise("Pilih bentuk kata kerja sebelum ことができます:", "日本語を ___ ことができます。", "Nihongo o ___ koto ga dekimasu.", listOf("話す", "話します", "話して"), 0, "Sebelum こと selalu gunakan bentuk kamus (話す)."),
                    GrammarExercise("Lengkapi pola kemampuan:", "車で駅まで行く ___ ができます。", "Kuruma de eki made iku ___ ga dekimasu.", listOf("こと", "もの", "とき"), 0, "こと mengubah kata kerja menjadi frasa benda sebelum ができます."),
                    GrammarExercise("Pilih arti 'tidak bisa berenang':", "私は泳ぐ ___ 。", "Watashi wa oyogu ___ .", listOf("ことができません", "ことができます", "ことにします"), 0, "ができません berarti tidak mampu/tidak bisa."),
                )
            )
        ),
        GrammarLessonEntity(
            id = "jp_n4_g_04",
            language = "jp",
            levelCode = "N4",
            orderIndex = 4,
            title = "Mencoba Melakukan: ～てみます",
            levelLabel = "N4 • Modul 4",
            patternFormula = "[Bentuk て Kata Kerja] + みます",
            explanation = "Gunakan ～てみます saat ingin mencoba melakukan suatu tindakan untuk mengetahui hasilnya ('mencoba ...').",
            examplesJson = json.encodeToString(
                listOf(
                    GrammarExample("日本の抹茶を飲んでみます。", "Nihon no matcha o nonde mimasu.", "Saya akan mencoba minum matcha Jepang.", "飲んでみます"),
                    GrammarExample("この靴を履いてみてもいいですか。", "Kono kutsu o haite mite mo ii desu ka.", "Bolehkah saya mencoba memakai sepatu ini?", "履いてみて"),
                    GrammarExample("難しいですが、やってみます。", "Muzukashii desu ga, yatte mimasu.", "Memang sulit, tapi saya akan mencobanya.", "やってみます"),
                )
            ),
            exercisesJson = json.encodeToString(
                listOf(
                    GrammarExercise("Ubah '食べます' (makan) ke bentuk 'mencoba makan':", "納豆を ___ たいです。", "Nattō o ___ tai desu.", listOf("食べてみ", "食べますみ", "食べるみ"), 0, "Bentuk て dari 食べます adalah 食べて, lalu + み + たいです -> 食べてみたい."),
                    GrammarExercise("Pilih kalimat 'Saya mencoba berbicara dengan guru':", "先生に ___ みました。", "Sensei ni ___ mimashita.", listOf("話して", "話す", "話した"), 0, "～てみる selalu didahului kata kerja bentuk て (話して)."),
                    GrammarExercise("Lengkapi ajakan 'Mari coba pergi bersama':", "一度、京都へ行って ___ 。", "Ichido, Kyōto e itte ___ .", listOf("みましょう", "みますか", "みるです"), 0, "Ajakan sopan dari みます adalah みましょう -> 行ってみましょう."),
                )
            )
        ),

        // ==================== JLPT N3 ====================
        GrammarLessonEntity(
            id = "jp_n3_g_01",
            language = "jp",
            levelCode = "N3",
            orderIndex = 1,
            title = "Pengandaian Alami: ～たら",
            levelLabel = "N3 • Modul 1",
            patternFormula = "[Bentuk Lampau た] + ら + [Hasil/Tindakan]",
            explanation = "～たら adalah bentuk pengandaian serbaguna ('kalau / jika / setelah ...'). Cocok untuk syarat, rencana setelah sesuatu terjadi, maupun penemuan tak terduga.",
            examplesJson = json.encodeToString(
                listOf(
                    GrammarExample("日本へ行ったら、京都に行きたい。", "Nihon e ittara, Kyōto ni ikitai.", "Kalau pergi ke Jepang, saya ingin ke Kyoto.", "行ったら"),
                    GrammarExample("安かったら、買います。", "Yasukattara, kaimasu.", "Kalau murah, saya beli.", "安かったら"),
                    GrammarExample("家に着いたら、連絡してください。", "Ie ni tsuitara, renraku shite kudasai.", "Setelah sampai di rumah, tolong hubungi saya.", "着いたら"),
                )
            ),
            exercisesJson = json.encodeToString(
                listOf(
                    GrammarExercise("Ubah '雨が降る' (turun hujan) menjadi bentuk ～たら:", "明日、雨が ___ 出かけません。", "Ashita, ame ga ___ dekakemasen.", listOf("降ったら", "降るたら", "降りたら"), 0, "Bentuk た dari 降る adalah 降った, lalu tambah ら -> 降ったら."),
                    GrammarExercise("Pilih pengandaian dari '暇 (hima = senggang)':", "時間があって ___ 、遊びに来てください。", "Jikan ga atte ___ , asobi ni kite kudasai.", listOf("暇だったら", "暇たら", "暇かったら"), 0, "Kata sifat-na memakai だったら -> 暇だったら."),
                    GrammarExercise("Pilih kalimat 'Setelah selesai bekerja, mari minum teh':", "仕事が ___ 、お茶を飲みましょう。", "Shigoto ga ___ , ocha o nomimashō.", listOf("終わったら", "終わるたら", "終わってたら"), 0, "終わった + ら = 終わったら (setelah selesai)."),
                )
            )
        ),
        GrammarLessonEntity(
            id = "jp_n3_g_02",
            language = "jp",
            levelCode = "N3",
            orderIndex = 2,
            title = "Upaya & Kebiasaan: ～ようにする",
            levelLabel = "N3 • Modul 2",
            patternFormula = "[Kata Kerja Kamus / ない] + ようにする",
            explanation = "Menyatakan usaha sadar seseorang untuk membiasakan diri melakukan (atau menghindari) sesuatu.",
            examplesJson = json.encodeToString(
                listOf(
                    GrammarExample("毎日運動するようにしています。", "Mainichi undō suru yō ni shite imasu.", "Saya berusaha rutin berolahraga setiap hari.", "ようにしています"),
                    GrammarExample("甘いものを食べないようにしている。", "Amai mono o tabenai yō ni shite iru.", "Saya berusaha tidak makan makanan manis.", "ないようにしている"),
                    GrammarExample("遅刻しないように気をつけます。", "Chikoku shinai yō ni ki o tsukemasu.", "Saya berhati-hati agar tidak terlambat.", "ように"),
                )
            ),
            exercisesJson = json.encodeToString(
                listOf(
                    GrammarExercise("Lengkapi kalimat usaha berbicara bahasa Jepang:", "できるだけ日本語を話す ___ しています。", "Dekiru dake Nihongo o hanasu ___ shite imasu.", listOf("ように", "ために", "ことに"), 0, "ようにしています berarti terus berusaha membiasakan diri."),
                    GrammarExercise("Pilih bentuk negatif 'berusaha tidak lupa':", "約束を ___ ように、メモします。", "Yakusoku o ___ yō ni, memo shimasu.", listOf("忘れない", "忘れる", "忘れた"), 0, "Gunakan bentuk ない sebelum ように: 忘れないように."),
                    GrammarExercise("Lengkapi pola kebiasaan tidur awal:", "夜は早く寝る ___ しました。", "Yoru wa hayaku neru ___ shimashita.", listOf("ように", "ほど", "ばかり"), 0, "寝るようにしました = memutuskan untuk berusaha tidur lebih awal."),
                )
            )
        ),
        GrammarLessonEntity(
            id = "jp_n3_g_03",
            language = "jp",
            levelCode = "N3",
            orderIndex = 3,
            title = "Sebab Tak Terduga: ～おかげで / ～せいで",
            levelLabel = "N3 • Modul 3",
            patternFormula = "[Sebab] + おかげで (hasil baik)  |  せいで (hasil buruk)",
            explanation = "Keduanya berarti 'berkat / gara-gara'. Gunakan おかげで untuk rasa syukur atas hasil positif, dan せいで untuk hasil negatif.",
            examplesJson = json.encodeToString(
                listOf(
                    GrammarExample("先生のおかげで、試験に合格しました。", "Sensei no okage de, shiken ni gōkaku shimashita.", "Berkat guru, saya lulus ujian.", "おかげで"),
                    GrammarExample("台風の影響のせいで、電車が止まった。", "Taifū no eikyō no sei de, densha ga tomatta.", "Gara-gara dampak topan, kereta berhenti.", "せいで"),
                    GrammarExample("毎日練習したおかげで、話せるようになった。", "Mainichi renshū shita okage de, hanaseru yō ni natta.", "Berkat berlatih tiap hari, saya jadi bisa berbicara.", "おかげで"),
                )
            ),
            exercisesJson = json.encodeToString(
                listOf(
                    GrammarExercise("Pilih penanda sebab untuk hasil positif:", "薬を飲んだ ___ 、すっかり良くなりました。", "Kusuri o nonda ___ , sukkari yoku narimashita.", listOf("おかげで", "せいで", "ばかりに"), 0, "Hasilnya sembuh (positif), maka gunakan おかげで."),
                    GrammarExercise("Pilih penanda sebab untuk hasil negatif:", "寝坊した ___ 、バスに乗り遅れた。", "Nebō shita ___ , basu ni noriokureta.", listOf("せいで", "おかげで", "ために"), 0, "Ketinggalan bus adalah hasil negatif, jadi memakai せいで."),
                    GrammarExercise("Lengkapi dengan partikel penghubung kata benda:", "天気 ___ おかげで、いい写真が撮れた。", "Tenki ___ okage de, ii shashin ga toreta.", listOf("の", "な", "に"), 0, "Kata benda diikuti の sebelum おかげで / せいで."),
                )
            )
        ),

        // ==================== JLPT N2 ====================
        GrammarLessonEntity(
            id = "jp_n2_g_01",
            language = "jp",
            levelCode = "N2",
            orderIndex = 1,
            title = "Kontras Formal: ～にもかかわらず",
            levelLabel = "N2 • Modul 1",
            patternFormula = "[Fakta A] + にもかかわらず + [Hasil Berlawanan B]",
            explanation = "Ungkapan formal ('meskipun / walaupun demikian') yang menekankan bahwa hasil B terjadi di luar dugaan fakta A.",
            examplesJson = json.encodeToString(
                listOf(
                    GrammarExample("大雨にもかかわらず、多くの人が参加した。", "Ōame ni mo kakawarazu, ōku no hito ga sanka shita.", "Meskipun hujan deras, banyak orang ikut berpartisipasi.", "にもかかわらず"),
                    GrammarExample("忙しいにもかかわらず、丁寧に対応してくれた。", "Isogashii ni mo kakawarazu, teinei ni taiō shite kureta.", "Meski sibuk, beliau melayani dengan sangat sopan.", "にもかかわらず"),
                    GrammarExample("何度も注意したにもかかわらず、同じミスをした。", "Nando mo chūi shita ni mo kakawarazu, onaji misu o shita.", "Walau sudah berkali-kali diingatkan, kesalahan sama tetap dilakukan.", "にもかかわらず"),
                )
            ),
            exercisesJson = json.encodeToString(
                listOf(
                    GrammarExercise("Lengkapi kalimat kontras formal berikut:", "予算が限られている ___ 、素晴らしい成果を出した。", "Yosan ga kagirarete iru ___ , subarashii seika o dashita.", listOf("にもかかわらず", "にしたがって", "をめぐって"), 0, "にもかかわらず menyatakan kontras meski anggaran terbatas."),
                    GrammarExercise("Pilih bentuk yang benar untuk kata benda '悪天候 (cuaca buruk)':", "悪天候 ___ 、大会は予定通り開催された。", "Akutenkō ___ , taikai wa yoteidōri kaisai sareta.", listOf("にもかかわらず", "なのにもかかわらず", "だにもかかわらず"), 0, "Kata benda langsung disambung dengan にもかかわらず."),
                    GrammarExercise("Apa nuansa utama ～にもかかわらず?", "Pilih fungsi yang paling tepat:", "Digunakan dalam tulisan/pidato resmi untuk...", listOf("Menyatakan kontras tak terduga", "Menjelaskan urutan waktu", "Memberikan syarat mutlak"), 0, "～にもかかわらず adalah ungkapan konsesif formal."),
                )
            )
        ),
        GrammarLessonEntity(
            id = "jp_n2_g_02",
            language = "jp",
            levelCode = "N2",
            orderIndex = 2,
            title = "Perubahan Seiring Proses: ～に伴って (にともなって)",
            levelLabel = "N2 • Modul 2",
            patternFormula = "[Perubahan A] + に伴って + [Perubahan B]",
            explanation = "Menyatakan bahwa seiring terjadinya perubahan A, perubahan B turut menyertai. Sangat sering muncul dalam berita ekonomi dan sosial.",
            examplesJson = json.encodeToString(
                listOf(
                    GrammarExample("人口の増加に伴って、住宅が不足している。", "Jinkō no zōka ni tomonatte, jūtaku ga fusoku shite iru.", "Seiring bertambahnya populasi, perumahan mengalami kekurangan.", "に伴って"),
                    GrammarExample("AI技術の発展に伴い、働き方が変わってきた。", "AI gijutsu no hatten ni tomonai, hatarakikata ga kawatte kita.", "Seiring perkembangan teknologi AI, cara kerja pun berubah.", "に伴い"),
                    GrammarExample("引っ越しに伴って、家具を買い替えた。", "Hikkoshi ni tomonatte, kagu o kaikaeta.", "Bersamaan dengan pindahan, saya mengganti perabot.", "に伴って"),
                )
            ),
            exercisesJson = json.encodeToString(
                listOf(
                    GrammarExercise("Pilih pola yang menyatakan perubahan beriringan:", "高齢化が進む ___ 、医療費が増えている。", "Kōreika ga susumu ___ , iryōhi ga fuete iru.", listOf("に伴って", "にもかかわらず", "おかげで"), 0, "Seiring penuaan populasi, biaya medis meningkat -> に伴って."),
                    GrammarExercise("Bentuk tulis yang setara dengan に伴って adalah:", "経済の成長 ___ 、都市化が急速に進んだ。", "Keizai no seichō ___ , toshika ga kyūsoku ni susunda.", listOf("に伴い", "に限り", "にあたり"), 0, "に伴い adalah bentuk ringkas formal dari に伴って."),
                    GrammarExercise("Pola kata sebelum に伴って untuk kata kerja adalah:", "Pilih bentuk tepat:", "システムを ___ に伴って、マニュアルを更新した。", listOf("変更する", "変更して", "変更したばかり"), 0, "Kata kerja sebelum に伴って berbentuk kamus (変更する)."),
                )
            )
        ),
        GrammarLessonEntity(
            id = "jp_n2_g_03",
            language = "jp",
            levelCode = "N2",
            orderIndex = 3,
            title = "Tanpa Kecuali / Ruang Lingkup: ～にわたって",
            levelLabel = "N2 • Modul 3",
            patternFormula = "[Durasi / Wilayah / Bidang] + にわたって",
            explanation = "Menunjukkan bahwa suatu kondisi atau kegiatan berlangsung merata meliputi seluruh rentang waktu, jarak, atau bidang tersebut.",
            examplesJson = json.encodeToString(
                listOf(
                    GrammarExample("会議は三日間にわたって行われた。", "Kaigi wa mikkakan ni watatte okonawareta.", "Konferensi berlangsung selama tiga hari penuh.", "にわたって"),
                    GrammarExample("全国にわたって強い風が吹くでしょう。", "Zenkoku ni watatte tsuyoi kaze ga fuku deshō.", "Angin kencang diperkirakan bertiup di seluruh negeri.", "にわたって"),
                    GrammarExample("多岐にわたる分野で活躍している。", "Taki ni wataru bun'ya de katsuyaku shite iru.", "Aktif berkiprah di berbagai bidang yang luas.", "にわたる"),
                )
            ),
            exercisesJson = json.encodeToString(
                listOf(
                    GrammarExercise("Lengkapi kalimat tentang durasi penelitian:", "この調査は十年 ___ 続けられた。", "Kono chōsa wa jūnen ___ tsuzukerareta.", listOf("にわたって", "にかけて", "につれて"), 0, "にわたって menekankan rentang penuh selama 10 tahun."),
                    GrammarExercise("Bentuk penghubung sebelum kata benda (分野 = bidang) adalah:", "幅広い分野 ___ 研究。", "Habahiroi bun'ya ___ kenkyū.", listOf("にわたる", "にわたって", "にわたり"), 0, "Sebelum kata benda gunakan bentuk kamus にわたる."),
                    GrammarExercise("Pilih pasangan kata yang cocok dengan にわたって:", "Pilih konteks paling tepat:", "Kapan memakai ～にわたって?", listOf("Menyatakan cakupan penuh waktu/wilayah", "Menyatakan penyesalan", "Menyatakan dugaan lemah"), 0, "にわたって berarti mencakup keseluruhan rentang."),
                )
            )
        ),

        // ==================== JLPT N1 ====================
        GrammarLessonEntity(
            id = "jp_n1_g_01",
            language = "jp",
            levelCode = "N1",
            orderIndex = 1,
            title = "Konsesi Tingkat Tinggi: ～とはいえ",
            levelLabel = "N1 • Modul 1",
            patternFormula = "[Fakta A] + とはいえ + [Realita B]",
            explanation = "Berarti 'meskipun memang benar A, namun kenyataannya B'. Lebih bernuansa pengakuan logis sebelum menyampaikan pengecualian.",
            examplesJson = json.encodeToString(
                listOf(
                    GrammarExample("春になったとはいえ、朝晩はまだ冷え込む。", "Haru ni natta to wa ie, asaban wa mada hiekomu.", "Meski memang sudah masuk musim semi, pagi dan malam masih terasa dingin.", "とはいえ"),
                    GrammarExample("経験者とはいえ、新しい環境では緊張するものだ。", "Keikensha to wa ie, atarashii kankyō de wa kinchō suru mono da.", "Walaupun berpengalaman, di lingkungan baru tentu tetap merasa gugup.", "とはいえ"),
                    GrammarExample("便利な時代とはいえ、直接会う大切さは変わらない。", "Benri na jidai to wa ie, chokusetsu au taisetsusa wa kawaranai.", "Meskipun zaman sudah serba praktis, pentingnya bertemu langsung tidak berubah.", "とはいえ"),
                )
            ),
            exercisesJson = json.encodeToString(
                listOf(
                    GrammarExercise("Lengkapi kalimat konsesi N1 berikut:", "合格した ___ 、まだまだ勉強を続けるつもりだ。", "Gōkaku shita ___ , madamada benkyō o tsuzukeru tsumori da.", listOf("とはいえ", "にせよ", "ばかりに"), 0, "とはいえ mengakui keberhasilan sambil menegaskan kelanjutan belajar."),
                    GrammarExercise("Pilih sambungan kata benda yang tepat:", "休日 ___ 、仕事のことを考えてしまう。", "Kyūjitsu ___ , shigoto no koto o kangaete shimau.", listOf("とはいえ", "なとはいえ", "のとはいえ"), 0, "Kata benda langsung diikuti とはいえ tanpa の/な."),
                    GrammarExercise("Makna inti dari ～とはいえ dalam wacana N1 adalah:", "Pilih makna yang sesuai:", "Fungsi klausa setelah とはいえ...", listOf("Menyampaikan kontras realita meski premis diakui", "Menyatakan perintah mutlak", "Menunjukkan perbandingan dua benda"), 0, "とはいえ = 'meski diakui demikian, namun...'."),
                )
            )
        ),
        GrammarLessonEntity(
            id = "jp_n1_g_02",
            language = "jp",
            levelCode = "N1",
            orderIndex = 2,
            title = "Keterpaksaan Situasi: ～余儀なくされる",
            levelLabel = "N1 • Modul 2",
            patternFormula = "[Kata Benda Keputusan/Tindakan] + を余儀なくされる",
            explanation = "Ekspresi formal tingkat N1 yang berarti 'terpaksa melakukan sesuatu karena keadaan mendesak yang tidak dapat dihindari'.",
            examplesJson = json.encodeToString(
                listOf(
                    GrammarExample("悪天候のため、計画の変更を余儀なくされた。", "Akutenkō no tame, keikaku no henkō o yoginaku sareta.", "Akibat cuaca buruk, rencana terpaksa diubah.", "を余儀なくされた"),
                    GrammarExample("資金不足により、事業の縮小を余儀なくされている。", "Shikin busoku ni yori, jigyō no shukushō o yoginaku sarete iru.", "Karena kekurangan dana, skala usaha terpaksa diperkecil.", "を余儀なくされている"),
                    GrammarExample("住民は避難を余儀なくされた。", "Jūmin wa hinan o yoginaku sareta.", "Warga terpaksa mengungsi.", "を余儀なくされた"),
                )
            ),
            exercisesJson = json.encodeToString(
                listOf(
                    GrammarExercise("Lengkapi kalimat berita resmi berikut:", "老朽化のため、建物の閉鎖 ___ 。", "Rōkyūka no tame, tatemono no heisa ___ . (Terpaksa ditutup.)", listOf("を余儀なくされた", "を極めた", "に及ばなかった"), 0, "を余儀なくされた menyatakan keterpaksaan akibat faktor eksternal."),
                    GrammarExercise("Partikel apa yang selalu mendahului 余儀なくされる?", "選択 ___ 余儀なくされる。", "Sentaku ___ yoginaku sareru.", listOf("を", "に", "が"), 0, "Pola bakunya adalah [Kata Benda] + を余儀なくされる."),
                    GrammarExercise("Kapan ungkapan ～を余儀なくされる paling tepat digunakan?", "Pilih konteks tepat:", "Situasi yang cocok...", listOf("Keputusan berat akibat kondisi di luar kendali", "Ajakan santai kepada teman", "Keinginan pribadi yang menyenangkan"), 0, "Hanya digunakan untuk keadaan memaksa yang tak terhindarkan."),
                )
            )
        ),
        GrammarLessonEntity(
            id = "jp_n1_g_03",
            language = "jp",
            levelCode = "N1",
            orderIndex = 3,
            title = "Tingkat Puncak: ～極まりない (きわまりない)",
            levelLabel = "N1 • Modul 3",
            patternFormula = "[Akar Kata Sifat-な] + 極まりない / 極まる",
            explanation = "Menekankan tingkat sifat yang ekstrem dan tidak terhingga ('amat sangat / luar biasa ...'). Sering dipakai untuk penilaian kuat, positif maupun negatif.",
            examplesJson = json.encodeToString(
                listOf(
                    GrammarExample("彼の態度は失礼極まりない。", "Kare no taido wa shitsurei kiwamarinai.", "Sikapnya sungguh keterlaluan tidak sopannya.", "極まりない"),
                    GrammarExample("準備不足のまま登るのは危険極まりない。", "Junbi busoku no mama noboru no wa kiken kiwamarinai.", "Mendaki tanpa persiapan itu amat sangat berbahaya.", "極まりない"),
                    GrammarExample("優勝できて感激の極みだ。", "Yūshō dekite kangeki no kiwami da.", "Bisa menang adalah puncak kebahagiaan yang luar biasa.", "極みだ"),
                )
            ),
            exercisesJson = json.encodeToString(
                listOf(
                    GrammarExercise("Pilih kata yang tepat untuk 'amat sangat tidak sopan':", "説明もなく約束を破るとは、無責任 ___ 。", "Setsumei mo naku yakusoku o yaburu to wa, musekinin ___ .", listOf("極まりない", "極まりある", "に足らない"), 0, "Kata sifat-na 無責任 + 極まりない = sungguh sangat tidak bertanggung jawab."),
                    GrammarExercise("Pilih kata sifat yang tepat sebelum 極まりない:", "深夜に一人で歩くのは ___ 極まりない。", "Shin'ya ni hitori de aruku no wa ___ kiwamarinai.", listOf("危険", "危険な", "危険だ"), 0, "Gunakan bentuk dasar kata sifat-na tanpa な atau だ."),
                    GrammarExercise("Arti dari 遺憾極まりない (ikan kiwamarinai) adalah:", "Makna ungkapan:", "Dalam pernyataan resmi berarti...", listOf("Sangat disayangkan sekali", "Sangat membanggakan", "Tidak perlu dipikirkan"), 0, "遺憾 (disayangkan) + 極まりない = amat sangat disayangkan."),
                )
            )
        ),
    )
}
