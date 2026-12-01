package com.example.data.local

import com.example.data.model.LanguageTrack
import com.example.data.model.QuizQuestion

object DokkaiSeedData {

    fun readingQuestions(language: LanguageTrack, levelCode: String): List<QuizQuestion.MultipleChoice> {
        return when (language) {
            LanguageTrack.JAPANESE -> japaneseReading(levelCode)
            LanguageTrack.KOREAN -> koreanReading(levelCode)
        }
    }

    private fun japaneseReading(levelCode: String): List<QuizQuestion.MultipleChoice> = when (levelCode) {
        "N5" -> listOf(
            QuizQuestion.MultipleChoice(
                id = "jp_dokkai_n5_1",
                language = LanguageTrack.JAPANESE,
                categoryLabel = "N5 • Pemahaman Bacaan (読解)",
                prompt = "Kapan Tanaka-san pergi ke perpustakaan?",
                primaryDisplay = "Baca teks berikut dengan saksama:",
                passageText = "わたしは たなかです。まいにち 7じに おきます。あさごはんを たべてから、バスで だいがくへ いきます。どようびは ともだちと としょかんへ いって、にほんごを べんきょうします。",
                secondaryHint = "Watashi wa Tanaka desu. Mainichi shichi-ji ni okimasu. Asagohan o tabete kara, basu de daigaku e ikimasu. Doyōbi wa tomodachi to toshokan e itte, Nihongo o benkyō shimasu.",
                speakableText = "どようびは ともだちと としょかんへ いって、にほんごを べんきょうします",
                options = listOf("Hari Sabtu (どようび)", "Hari Minggu (にちようび)", "Setiap pagi jam 7", "Hari Jumat (きんようび)"),
                correctIndex = 0,
                explanation = "Kalimat terakhir menyatakan: 'どようびは ともだちと としょかんへ いって...' (Pada hari Sabtu pergi ke perpustakaan bersama teman)."
            ),
            QuizQuestion.MultipleChoice(
                id = "jp_dokkai_n5_2",
                language = LanguageTrack.JAPANESE,
                categoryLabel = "N5 • Pemahaman Bacaan (読解)",
                prompt = "Berapa harga kopi di kafe tersebut?",
                primaryDisplay = "Perhatikan pengumuman menu berikut:",
                passageText = "【さくらカフェ】\nコーヒー：300円\nおちゃ：250円\nケーキ：450円\n※ コーヒーと ケーキの セットは 650円です。",
                secondaryHint = "Kōhī 300-en, ocha 250-en, kēki 450-en. Kōhī to kēki no setto wa 650-en desu.",
                speakableText = "コーヒーはさんびゃくえんです",
                options = listOf("300 Yen", "250 Yen", "450 Yen", "650 Yen"),
                correctIndex = 0,
                explanation = "Tertulis jelas: コーヒー：300円 (Kopi 300 Yen). 650 Yen adalah harga paket kopi + kue."
            ),
            QuizQuestion.MultipleChoice(
                id = "jp_dokkai_n5_3",
                language = LanguageTrack.JAPANESE,
                categoryLabel = "N5 • Pemahaman Bacaan (読解)",
                prompt = "Apa yang diminum Rina setiap pagi?",
                primaryDisplay = "Baca catatan harian Rina:",
                passageText = "きのう、スーパーで りんご と ぎゅうにゅうを かいました。わたしは まいあさ パンを たべて、ぎゅうにゅうを のみます。コーヒーは あまり のみません。",
                secondaryHint = "Kinō sūpā de ringo to gyūnyū o kaimashita. Watashi wa maiasa pan o tabete, gyūnyū o nomimasu.",
                speakableText = "わたしは まいあさ パンを たべて、ぎゅうにゅうを のみます",
                options = listOf("Susu (ぎゅうにゅう)", "Kopi (コーヒー)", "Teh hijau (おちゃ)", "Jus apel (りんごジュース)"),
                correctIndex = 0,
                explanation = "Rina menulis 'まいあさ パンを たべて、ぎゅうにゅうを のみます' (Setiap pagi makan roti dan minum susu)."
            ),
            QuizQuestion.MultipleChoice(
                id = "jp_dokkai_n5_4",
                language = LanguageTrack.JAPANESE,
                categoryLabel = "N5 • Pemahaman Bacaan (読解)",
                prompt = "Mengapa hari ini Kenji naik taksi?",
                primaryDisplay = "Baca cerita singkat ini:",
                passageText = "きょうは あめが つよいです。いつもは じてんしゃで えきへ いきますが、きょうは タクシーに のりました。えきまで 10ぷん かかりました。",
                secondaryHint = "Kyō wa ame ga tsuyoi desu. Itsumo wa jitensha de eki e ikimasu ga, kyō wa takushī ni norimashita.",
                speakableText = "きょうは あめが つよいですから、タクシーに のりました",
                options = listOf("Karena hujan deras (あめが つよい)", "Karena sepedanya rusak", "Karena stasiunnya sangat dekat", "Karena pergi bersama guru"),
                correctIndex = 0,
                explanation = "Kalimat pertama menjelaskan 'きょうは あめが つよいです' (hari ini hujannya deras), sehingga tidak naik sepeda seperti biasa."
            ),
        )
        "N4" -> listOf(
            QuizQuestion.MultipleChoice(
                id = "jp_dokkai_n4_1",
                language = LanguageTrack.JAPANESE,
                categoryLabel = "N4 • Pemahaman Bacaan (読解)",
                prompt = "Apa alasan rapat dipindahkan ke Ruang 202?",
                primaryDisplay = "Baca memo kantor berikut:",
                passageText = "社員のみなさんへ：午後2時からの会議は、1階の部屋が工事中のため、2階の202号室で行うことになりました。資料は各自で準備してください。",
                secondaryHint = "Kōji-chū (sedang renovasi/konstruksi), 202-gōshitsu (Ruang 202).",
                speakableText = "一階の部屋が工事中のため、二階の二〇二号室で行います",
                options = listOf("Ruang di lantai 1 sedang direnovasi (工事中)", "Ruang 202 lebih luas", "Rapat diundur ke besok", "Dokumen belum siap"),
                correctIndex = 0,
                explanation = "Frasa '1階の部屋が工事中のため' berarti 'karena ruangan di lantai 1 sedang dalam pengerjaan/renovasi'."
            ),
            QuizQuestion.MultipleChoice(
                id = "jp_dokkai_n4_2",
                language = LanguageTrack.JAPANESE,
                categoryLabel = "N4 • Pemahaman Bacaan (読解)",
                prompt = "Apa rencana penulis pada liburan musim panas nanti?",
                primaryDisplay = "Baca paragraf berikut:",
                passageText = "今年の夏休みは、友達と電車で京都へ旅行したいと思っています。古いお寺を見たり、おいしい日本料理を食べたりするのが楽しみです。",
                secondaryHint = "Kyōto e ryokō shitai to omotte imasu.",
                speakableText = "友達と電車で京都へ旅行したいと思っています",
                options = listOf("Berwisata ke Kyoto naik kereta bersama teman", "Bekerja paruh waktu di restoran", "Tinggal di rumah belajar Kanji", "Pergi ke Kyoto naik pesawat sendirian"),
                correctIndex = 0,
                explanation = "Penulis menyatakan '友達と電車で京都へ旅行したいと思っています' (ingin berwisata ke Kyoto dengan kereta bersama teman)."
            ),
            QuizQuestion.MultipleChoice(
                id = "jp_dokkai_n4_3",
                language = LanguageTrack.JAPANESE,
                categoryLabel = "N4 • Pemahaman Bacaan (読解)",
                prompt = "Bagaimana kondisi stasiun di kota asal penulis?",
                primaryDisplay = "Baca deskripsi singkat ini:",
                passageText = "私の町は小さいですが、駅の前にお店が多くて、交通がとても便利です。それに、公園から見える山の景色もきれいです。",
                secondaryHint = "Kōtsū ga totemo benri desu.",
                speakableText = "交通がとても便利です",
                options = listOf("Banyak toko di depan stasiun dan transportasinya praktis", "Sepi dan sulit mencari kendaraan umum", "Kota besar dengan gedung tinggi", "Tidak ada taman di dekat stasiun"),
                correctIndex = 0,
                explanation = "Kalimatnya menyebut '駅の前にお店が多くて、交通がとても便利です' (banyak toko di depan stasiun dan akses transportasinya sangat praktis)."
            ),
            QuizQuestion.MultipleChoice(
                id = "jp_dokkai_n4_4",
                language = LanguageTrack.JAPANESE,
                categoryLabel = "N4 • Pemahaman Bacaan (読解)",
                prompt = "Mengapa penulis mulai bangun lebih pagi?",
                primaryDisplay = "Baca teks kebiasaan berikut:",
                passageText = "最近、朝早く起きる習慣をつけるようにしています。早く起きると、ゆっくり朝ごはんを食べることができるし、電車の時間も確認できます。",
                secondaryHint = "Hayaku okiru to yukkuri asagohan o taberu koto ga dekiru.",
                speakableText = "最近、朝早く起きる習慣をつけるようにしています",
                options = listOf("Agar bisa sarapan santai dan mengecek jadwal kereta", "Karena jam kerjanya dimajukan", "Karena sulit tidur di malam hari", "Agar bisa berolahraga malam"),
                correctIndex = 0,
                explanation = "Bangun pagi membuatnya bisa makan pagi dengan tenang dan mengecek waktu kereta."
            ),
        )
        "N3" -> listOf(
            QuizQuestion.MultipleChoice(
                id = "jp_dokkai_n3_1",
                language = LanguageTrack.JAPANESE,
                categoryLabel = "N3 • Pemahaman Bacaan (読解)",
                prompt = "Menurut penulis, apa faktor utama keberhasilan proyek tim?",
                primaryDisplay = "Baca opini berikut:",
                passageText = "大きな問題を解決するには、一人の努力だけでは十分ではない。お互いの意見を比べるだけでなく、全員が積極的に協力することが何より大切だ。",
                secondaryHint = null,
                speakableText = null,
                options = listOf("Kerja sama aktif dari seluruh anggota tim", "Kecepatan kerja individu tanpa diskusi", "Menghindari perbandingan pendapat", "Menunggu keputusan dari atasan saja"),
                correctIndex = 0,
                explanation = "'全員が積極的に協力することが何より大切だ' menegaskan kerja sama proaktif semua orang adalah yang terpenting."
            ),
            QuizQuestion.MultipleChoice(
                id = "jp_dokkai_n3_2",
                language = LanguageTrack.JAPANESE,
                categoryLabel = "N3 • Pemahaman Bacaan (読解)",
                prompt = "Apa efek lingkungan terhadap hasil belajar penulis?",
                primaryDisplay = "Baca kutipan esai N3:",
                passageText = "以前はカフェで勉強していたが、周りの音が気になって集中できなかった。静かな図書館に変えてから、予想以上に早く課題が終わるようになった。",
                secondaryHint = null,
                speakableText = null,
                options = listOf("Di perpustakaan yang tenang tugas selesai lebih cepat dari perkiraan", "Di kafe ia bisa fokus lebih lama", "Musik keras membantunya menghafal kosakata", "Tidak ada perbedaan antara kafe dan perpustakaan"),
                correctIndex = 0,
                explanation = "Setelah pindah ke perpustakaan yang tenang, tugas selesai lebih cepat dari dugaan ('予想以上に早く')."
            ),
            QuizQuestion.MultipleChoice(
                id = "jp_dokkai_n3_3",
                language = LanguageTrack.JAPANESE,
                categoryLabel = "N3 • Pemahaman Bacaan (読解)",
                prompt = "Apa yang sebaiknya dilakukan sebelum bepergian menurut bacaan?",
                primaryDisplay = "Baca informasi perjalanan berikut:",
                passageText = "天気予報によると、明日の午後は急に雨が降るかもしれない。出かける前に、傘を持ったかどうか確認したほうがいいだろう。",
                secondaryHint = null,
                speakableText = null,
                options = listOf("Mengecek apakah sudah membawa payung sebelum keluar", "Membatalkan semua rencana sejak pagi", "Membeli payung hanya setelah basah kehujanan", "Berangkat di sore hari tanpa persiapan"),
                correctIndex = 0,
                explanation = "'出かける前に、傘を持ったかどうか確認したほうがいい' menyarankan memeriksa payung sebelum pergi."
            ),
            QuizQuestion.MultipleChoice(
                id = "jp_dokkai_n3_4",
                language = LanguageTrack.JAPANESE,
                categoryLabel = "N3 • Pemahaman Bacaan (読解)",
                prompt = "Apa kesan penulis setelah menonton film dokumenter budaya?",
                primaryDisplay = "Baca ulasan berikut:",
                passageText = "二つの国の食文化を比較する映画を見た。最初は違いばかりに目がいったが、見終わるころには共通点も多いという感想を持った。",
                secondaryHint = null,
                speakableText = null,
                options = listOf("Awalnya fokus pada perbedaan, namun akhirnya sadar banyak kesamaan", "Kedua negara sama sekali tidak memiliki kemiripan", "Film tersebut hanya membahas resep makanan modern", "Penulis tidak tertarik dengan perbandingan budaya"),
                correctIndex = 0,
                explanation = "Di akhir film penulis mendapat kesan bahwa ternyata ada banyak kesamaan ('共通点も多い')."
            ),
        )
        "N2" -> listOf(
            QuizQuestion.MultipleChoice(
                id = "jp_dokkai_n2_1",
                language = LanguageTrack.JAPANESE,
                categoryLabel = "N2 • Pemahaman Bacaan (読解)",
                prompt = "Apa pokok bahasan laporan berikut?",
                primaryDisplay = "Baca kutipan artikel berita N2:",
                passageText = "近年、キャッシュレス決済が急速に普及する傾向にある。一方で、高齢者への配慮や災害時の利用方法を検討する必要があるという意見も少なくない。",
                secondaryHint = null,
                speakableText = null,
                options = listOf("Meluasnya pembayaran nontunai perlu diimbangi pertimbangan bagi lansia & kondisi bencana", "Pembayaran nontunai ditolak sepenuhnya oleh masyarakat", "Penggunaan uang tunai meningkat drastis belakangan ini", "Tidak ada kendala sama sekali dalam adopsi sistem digital"),
                correctIndex = 0,
                explanation = "Artikel menyoroti tren adopsi cepat pembayaran nontunai serta perlunya menimbang akses bagi lansia dan saat bencana."
            ),
            QuizQuestion.MultipleChoice(
                id = "jp_dokkai_n2_2",
                language = LanguageTrack.JAPANESE,
                categoryLabel = "N2 • Pemahaman Bacaan (読解)",
                prompt = "Sikap apa yang dituntut ketika menghadapi perubahan di perusahaan?",
                primaryDisplay = "Baca memo manajemen berikut:",
                passageText = "市場の変化が激しい現代において、過去の成功体験を維持するだけでは不十分だ。現状を正確に把握した上で、柔軟に対応する姿勢が求められている。",
                secondaryHint = null,
                speakableText = null,
                options = listOf("Memahami situasi saat ini secara akurat dan merespons secara fleksibel", "Mempertahankan pola lama tanpa modifikasi apa pun", "Mengabaikan kondisi pasar dan fokus pada rumor", "Menunda seluruh keputusan hingga krisis selesai"),
                correctIndex = 0,
                explanation = "'現状を正確に把握した上で、柔軟に対応する' = memahami situasi nyata lalu merespons secara luwes."
            ),
            QuizQuestion.MultipleChoice(
                id = "jp_dokkai_n2_3",
                language = LanguageTrack.JAPANESE,
                categoryLabel = "N2 • Pemahaman Bacaan (読解)",
                prompt = "Mengapa penulis menekankan pentingnya 根拠 (konkyo)?",
                primaryDisplay = "Baca paragraf opini N2:",
                passageText = "議論を深めるためには、まず自分の主張の目標を明確にし、客観的な根拠を示すことが不可欠だ。感情的な言葉だけでは相手の理解を得ることは難しい。",
                secondaryHint = null,
                speakableText = null,
                options = listOf("Karena opini emosional saja sulit memperoleh pemahaman tanpa bukti objektif", "Karena diskusi harus berlangsung singkat tanpa data", "Karena tujuan diskusi selalu berubah-ubah", "Karena bukti objektif hanya dibutuhkan dalam sains"),
                correctIndex = 0,
                explanation = "Penjelasan menekankan perlunya landasan objektif karena pernyataan emosional sulit meyakinkan lawan bicara."
            ),
            QuizQuestion.MultipleChoice(
                id = "jp_dokkai_n2_4",
                language = LanguageTrack.JAPANESE,
                categoryLabel = "N2 • Pemahaman Bacaan (読解)",
                prompt = "Apa makna keberhasilan pembicara dalam teks ini?",
                primaryDisplay = "Baca kutipan biografi singkat:",
                passageText = "大勢の前で話すことへの強い緊張を克服し、彼女は綿密な準備をもとに見事な発表をやり遂げた。",
                secondaryHint = null,
                speakableText = null,
                options = listOf("Berhasil mengatasi gugup berkat persiapan matang dan menuntaskan presentasi", "Membatalkan presentasi karena tekanan penonton", "Berbicara spontan tanpa menyiapkan materi", "Menyerahkan tugas presentasi kepada rekannya"),
                correctIndex = 0,
                explanation = "'緊張を克服し...やり遂げた' = mengatasi rasa gugup dan menuntaskan presentasi dengan gemilang."
            ),
        )
        else -> listOf( // N1
            QuizQuestion.MultipleChoice(
                id = "jp_dokkai_n1_1",
                language = LanguageTrack.JAPANESE,
                categoryLabel = "N1 • Pemahaman Bacaan (読解)",
                prompt = "Apa pesan utama penulis mengenai penguasaan keahlian tinggi?",
                primaryDisplay = "Baca esai sastra N1 berikut:",
                passageText = "洗練された表現力や深い洞察は、一朝一夕に身につくものではない。日々の地道な実践によって培われた感覚こそが、困難に直面したときの揺るぎない土台となる。",
                secondaryHint = null,
                speakableText = null,
                options = listOf("Keahlian matang tidak diraih semalam, melainkan dipupuk lewat praktik tekun harian", "Bakat bawaan jauh lebih menentukan daripada latihan harian", "Ekspresi sastra hanya berguna bagi peneliti bahasa", "Kesulitan sebaiknya dihindari agar fondasi tetap aman"),
                correctIndex = 0,
                explanation = "一朝一夕に身につくものではない (tidak diraih dalam semalam) dan 培われた感覚 (kepekaan yang dipupuk tiap hari) menjadi pesan utama."
            ),
            QuizQuestion.MultipleChoice(
                id = "jp_dokkai_n1_2",
                language = LanguageTrack.JAPANESE,
                categoryLabel = "N1 • Pemahaman Bacaan (読解)",
                prompt = "Apa kesimpulan analisis kebijakan dalam paragraf ini?",
                primaryDisplay = "Baca tajuk editorial N1:",
                passageText = "表面的な対策にとどまっていては、社会構造の歪みは解消されない。今後の持続可能性に対する懸念を払拭するには、現行制度の抜本的な見直しが極めて妥当であると言えよう。",
                secondaryHint = null,
                speakableText = null,
                options = listOf("Solusi dangkal tidak cukup; reformasi sistem secara mendasar sangat layak dilakukan", "Kebijakan sementara sudah memadai untuk menghilangkan semua kekhawatiran", "Struktur sosial tidak memiliki keterkaitan dengan sistem saat ini", "Menunda perubahan aturan adalah pilihan paling rasional"),
                correctIndex = 0,
                explanation = "'表面的な対策にとどまっていては...' menolak solusi permukaan dan menilai '抜本的な見直し' (peninjauan mendasar) sangat layak (妥当)."
            ),
            QuizQuestion.MultipleChoice(
                id = "jp_dokkai_n1_3",
                language = LanguageTrack.JAPANESE,
                categoryLabel = "N1 • Pemahaman Bacaan (読解)",
                prompt = "Apa implikasi hasil penelitian menurut teks berikut?",
                primaryDisplay = "Baca ringkasan riset N1:",
                passageText = "今回の調査は、都市部と地方における生活満足度の差が以前にも増して顕著に表れている実態を網羅的に示し、地域政策の再構築の必要性を示唆している。",
                secondaryHint = null,
                speakableText = null,
                options = listOf("Menunjukkan kesenjangan mencolok dan mengisyaratkan perlunya merancang ulang kebijakan daerah", "Membuktikan kepuasan hidup di desa dan kota kini identik", "Menolak perlunya survei menyeluruh di masa mendatang", "Menyarankan penghapusan anggaran pembangunan wilayah"),
                correctIndex = 0,
                explanation = "顕著に表れている (tampak sangat nyata) + 再構築の必要性を示唆している (mengisyaratkan perlunya rekonstruksi kebijakan daerah)."
            ),
            QuizQuestion.MultipleChoice(
                id = "jp_dokkai_n1_4",
                language = LanguageTrack.JAPANESE,
                categoryLabel = "N1 • Pemahaman Bacaan (読解)",
                prompt = "Bagaimana kondisi batin tokoh yang digambarkan penulis?",
                primaryDisplay = "Baca kutipan kritik sastra N1:",
                passageText = "若き日の理想と目の前の現実との間で深い葛藤を抱えながらも、彼はその矛盾を創作の原動力へと昇華させた。",
                secondaryHint = null,
                speakableText = null,
                options = listOf("Mengubah konflik batin antara idealisme dan realita menjadi daya dorong berkarya", "Menyerah pada kenyataan dan berhenti berkarya selamanya", "Tidak pernah merasakan pertentangan antara mimpi dan realita", "Mengabaikan kenyataan demi mempertahankan ilusi masa muda"),
                correctIndex = 0,
                explanation = "'葛藤を抱えながらも...原動力へと昇華させた' = meski bergulat secara batin, ia mengubahnya menjadi energi kreatif."
            ),
        )
    }

    private fun koreanReading(levelCode: String): List<QuizQuestion.MultipleChoice> = when (levelCode) {
        "TOPIK 1" -> listOf(
            QuizQuestion.MultipleChoice(
                id = "kr_dokkai_t1_1",
                language = LanguageTrack.KOREAN,
                categoryLabel = "TOPIK 1 • Membaca (읽기)",
                prompt = "Di mana Minji belajar bahasa Korea hari ini?",
                primaryDisplay = "Baca teks berikut dengan saksama:",
                passageText = "저는 민지예요. 오늘 아침에 커피를 마셨어요. 오후에는 친구하고 도서관에서 한국어를 공부해요. 저녁에는 집에서 쉬어요.",
                secondaryHint = "O-hu-e-neun chingu-hago doseogwan-eseo Hangugeo-reul gongbuhaeyo.",
                speakableText = "오후에는 친구하고 도서관에서 한국어를 공부해요",
                options = listOf("Di perpustakaan (도서관)", "Di rumah (집)", "Di kedai kopi (카페)", "Di stasiun (역)"),
                correctIndex = 0,
                explanation = "Kalimat kedua menyatakan '도서관에서 한국어를 공부해요' (belajar bahasa Korea di perpustakaan)."
            ),
            QuizQuestion.MultipleChoice(
                id = "kr_dokkai_t1_2",
                language = LanguageTrack.KOREAN,
                categoryLabel = "TOPIK 1 • Membaca (읽기)",
                prompt = "Berapa harga dua botol air putih?",
                primaryDisplay = "Perhatikan daftar harga toko:",
                passageText = "[하늘 가게]\n물: 1,000원\n우유: 1,500원\n빵: 2,000원",
                secondaryHint = "Mul 1,000-won, uyu 1,500-won, ppang 2,000-won.",
                speakableText = "물은 천 원입니다",
                options = listOf("2,000 Won", "1,000 Won", "2,500 Won", "3,000 Won"),
                correctIndex = 0,
                explanation = "Satu botol air (물) seharga 1,000 Won, jadi dua botol seharga 2,000 Won."
            ),
            QuizQuestion.MultipleChoice(
                id = "kr_dokkai_t1_3",
                language = LanguageTrack.KOREAN,
                categoryLabel = "TOPIK 1 • Membaca (읽기)",
                prompt = "Apa pekerjaan ayah Sujin?",
                primaryDisplay = "Baca perkenalan Sujin:",
                passageText = "안녕하세요. 저는 수진이에요. 우리 가족은 네 명이에요. 아버지는 선생님이고, 어머니는 회사원이에요.",
                secondaryHint = "Abeojineun seonsaengnimigo, eomeonineun hoesawonieyo.",
                speakableText = "아버지는 선생님이에요",
                options = listOf("Guru (선생님)", "Karyawan kantor (회사원)", "Dokter (의사)", "Pelajar (학생)"),
                correctIndex = 0,
                explanation = "Tertulis '아버지는 선생님이고' (ayah adalah guru), sedangkan ibu adalah karyawan kantor."
            ),
            QuizQuestion.MultipleChoice(
                id = "kr_dokkai_t1_4",
                language = LanguageTrack.KOREAN,
                categoryLabel = "TOPIK 1 • Membaca (읽기)",
                prompt = "Bagaimana rasa bibimbap yang dimakan penulis?",
                primaryDisplay = "Baca catatan makan siang:",
                passageText = "점심에 식당에서 비빔밥을 먹었어요. 조금 매웠지만 정말 맛있었어요. 다음에 또 먹고 싶어요.",
                secondaryHint = "Jogeum maewotjiman jeongmal masisseosseoyo.",
                speakableText = "조금 매웠지만 정말 맛있었어요",
                options = listOf("Sedikit pedas tetapi sangat enak", "Hambar dan terlalu manis", "Dingin dan tidak enak", "Mahal dan porsinya kecil"),
                correctIndex = 0,
                explanation = "'조금 매웠지만 정말 맛있었어요' berarti 'agak pedas tetapi benar-benar enak'."
            ),
        )
        "TOPIK 2" -> listOf(
            QuizQuestion.MultipleChoice(
                id = "kr_dokkai_t2_1",
                language = LanguageTrack.KOREAN,
                categoryLabel = "TOPIK 2 • Membaca (읽기)",
                prompt = "Apa rencana penulis bulan depan?",
                primaryDisplay = "Baca teks berikut:",
                passageText = "다음 달에 휴가가 있어서 제주도로 여행 갈 거예요. 비행기 표도 벌써 예약했어요. 바다가 정말 기대돼요.",
                secondaryHint = null,
                speakableText = null,
                options = listOf("Berlibur ke Pulau Jeju naik pesawat", "Belajar untuk ujian masuk kerja", "Pindah rumah ke Seoul", "Mencari pekerjaan paruh waktu"),
                correctIndex = 0,
                explanation = "'제주도로 여행 갈 거예요' dan '비행기 표도 벌써 예약했어요' menandakan liburan ke Jeju dengan pesawat."
            ),
            QuizQuestion.MultipleChoice(
                id = "kr_dokkai_t2_2",
                language = LanguageTrack.KOREAN,
                categoryLabel = "TOPIK 2 • Membaca (읽기)",
                prompt = "Mengapa penulis selalu berjalan santai tiap hari?",
                primaryDisplay = "Baca teks kebiasaan sehat:",
                passageText = "요즘 회사 일이 많아서 자주 피곤해요. 그래서 건강을 위해 매일 저녁 30분씩 공원에서 산책해요.",
                secondaryHint = null,
                speakableText = null,
                options = listOf("Demi menjaga kesehatan karena sering lelah bekerja", "Karena tidak punya transportasi umum", "Untuk bertemu teman kuliah", "Karena jarak kantor hanya 30 menit"),
                correctIndex = 0,
                explanation = "'건강을 위해 매일 저녁 30분씩... 산책해요' = jalan santai demi kesehatan."
            ),
            QuizQuestion.MultipleChoice(
                id = "kr_dokkai_t2_3",
                language = LanguageTrack.KOREAN,
                categoryLabel = "TOPIK 2 • Membaca (읽기)",
                prompt = "Apa hobi yang diceritakan penulis?",
                primaryDisplay = "Baca teks singkat ini:",
                passageText = "제 취미는 주말마다 카메라로 풍경 사진을 찍는 거예요. 사진 찍을 때 기분이 정말 좋아져요.",
                secondaryHint = null,
                speakableText = null,
                options = listOf("Memotret pemandangan di akhir pekan", "Memasak makanan tradisional", "Menonton film di bioskop", "Bermain piano tiap malam"),
                correctIndex = 0,
                explanation = "'풍경 사진을 찍는 거예요' berarti memotret pemandangan."
            ),
        )
        "TOPIK 3" -> listOf(
            QuizQuestion.MultipleChoice(
                id = "kr_dokkai_t3_1",
                language = LanguageTrack.KOREAN,
                categoryLabel = "TOPIK 3 • Membaca (읽기)",
                prompt = "Bagaimana penulis akhirnya berhasil lulus ujian?",
                primaryDisplay = "Baca teks berikut:",
                passageText = "처음에는 한국어 말하기가 어려웠지만 포기하지 않았어요. 매일 녹음하고 복습하는 좋은 습관을 들인 덕분에 시험에 합격했어요.",
                secondaryHint = null,
                speakableText = null,
                options = listOf("Berkat kebiasaan baik merekam suara & mengulas materi setiap hari", "Karena soal ujiannya sangat mudah", "Karena mengikuti kelas privat seminggu sebelum ujian", "Karena sudah pernah tinggal di Korea sejak kecil"),
                correctIndex = 0,
                explanation = "'좋은 습관을 들인 덕분에 합격했어요' = lulus berkat membiasakan diri mengulas setiap hari."
            ),
            QuizQuestion.MultipleChoice(
                id = "kr_dokkai_t3_2",
                language = LanguageTrack.KOREAN,
                categoryLabel = "TOPIK 3 • Membaca (읽기)",
                prompt = "Apa saran utama untuk menginap di musim liburan?",
                primaryDisplay = "Baca tips wisata berikut:",
                passageText = "유명한 관광지는 휴가철에 사람이 많기 때문에 숙소를 미리 예약해 두는 것이 안전해요.",
                secondaryHint = null,
                speakableText = null,
                options = listOf("Memesan penginapan jauh-jauh hari sebelumnya", "Datang langsung tanpa reservasi", "Menghindari semua tempat wisata terkenal", "Menginap di stasiun kereta"),
                correctIndex = 0,
                explanation = "'숙소를 미리 예약해 두는 것이 안전해요' menyarankan reservasi penginapan sebelumnya."
            ),
            QuizQuestion.MultipleChoice(
                id = "kr_dokkai_t3_3",
                language = LanguageTrack.KOREAN,
                categoryLabel = "TOPIK 3 • Membaca (읽기)",
                prompt = "Apa yang dilakukan penulis untuk menjaga hubungan baik?",
                primaryDisplay = "Baca teks tentang relasi:",
                passageText = "사람들과의 관계를 소중히 여기기 때문에 오해가 생겼을 때는 솔직하게 대화로 해결하려고 노력해요.",
                secondaryHint = null,
                speakableText = null,
                options = listOf("Berusaha menyelesaikan kesalahpahaman lewat dialog jujur", "Menghindari pembicaraan saat ada masalah", "Memutus hubungan jika berbeda pendapat", "Mengirim pesan singkat tanpa bertemu"),
                correctIndex = 0,
                explanation = "'솔직하게 대화로 해결하려고 노력해요' = berusaha menyelesaikan melalui dialog terbuka."
            ),
        )
        "TOPIK 4" -> listOf(
            QuizQuestion.MultipleChoice(
                id = "kr_dokkai_t4_1",
                language = LanguageTrack.KOREAN,
                categoryLabel = "TOPIK 4 • Membaca (읽기)",
                prompt = "Apa tren pembelajaran yang disebutkan dalam teks?",
                primaryDisplay = "Baca kutipan artikel TOPIK 4:",
                passageText = "스마트폰 보급 이후 시간과 장소에 구애받지 않는 온라인 학습자가 꾸준히 증가하고 있다. 이에 따라 여러 언어 앱의 장점과 단점을 비교해 선택하는 것이 중요해졌다.",
                secondaryHint = null,
                speakableText = null,
                options = listOf("Pelajar daring terus bertambah sehingga penting membandingkan kelebihan-kekurangan aplikasi", "Pembelajaran daring menurun karena tidak praktis", "Aplikasi belajar tidak memerlukan koneksi atau evaluasi", "Semua pelajar lebih memilih buku cetak tebal"),
                correctIndex = 0,
                explanation = "Teks menyoroti peningkatan pelajar daring dan pentingnya membandingkan kelebihan/kekurangan platform."
            ),
            QuizQuestion.MultipleChoice(
                id = "kr_dokkai_t4_2",
                language = LanguageTrack.KOREAN,
                categoryLabel = "TOPIK 4 • Membaca (읽기)",
                prompt = "Bagaimana sikap yang dianjurkan dalam rapat tim?",
                primaryDisplay = "Baca teks berikut:",
                passageText = "회의에서 소극적으로 듣기만 하기보다 적극적으로 의견을 낼 때 팀의 성과가 향상될 가능성이 높다.",
                secondaryHint = null,
                speakableText = null,
                options = listOf("Aktif mengemukakan pendapat meningkatkan peluang keberhasilan tim", "Hanya mendengarkan secara pasif jauh lebih aman", "Pendapat pribadi sebaiknya disimpan setelah rapat", "Hasil rapat tidak dipengaruhi partisipasi anggota"),
                correctIndex = 0,
                explanation = "'적극적으로 의견을 낼 때... 가능성이 높다' = berpendapat proaktif meningkatkan potensi hasil baik."
            ),
            QuizQuestion.MultipleChoice(
                id = "kr_dokkai_t4_3",
                language = LanguageTrack.KOREAN,
                categoryLabel = "TOPIK 4 • Membaca (읽기)",
                prompt = "Apa keseimbangan budaya yang dibahas penulis?",
                primaryDisplay = "Baca paragraf budaya berikut:",
                passageText = "빠르게 변하는 현대 사회 속에서도 전통 문화를 잘 유지하고 계승한다면 새로운 매력을 만들어 낼 수 있다.",
                secondaryHint = null,
                speakableText = null,
                options = listOf("Mempertahankan tradisi di tengah era modern dapat melahirkan daya tarik baru", "Budaya tradisional harus ditinggalkan agar modern", "Tradisi hanya relevan di daerah pedesaan", "Perubahan modern selalu menghancurkan warisan budaya"),
                correctIndex = 0,
                explanation = "'전통 문화를 잘 유지하고... 새로운 매력을 만들어 낼 수 있다' = menjaga tradisi di era modern menghasilkan daya tarik baru."
            ),
        )
        "TOPIK 5" -> listOf(
            QuizQuestion.MultipleChoice(
                id = "kr_dokkai_t5_1",
                language = LanguageTrack.KOREAN,
                categoryLabel = "TOPIK 5 • Membaca (읽기)",
                prompt = "Apa kesimpulan penulis tentang fenomena sosial berikut?",
                primaryDisplay = "Baca wacana TOPIK 5:",
                passageText = "최근 1인 가구가 늘어나는 추세에 따라 환경 보호에 대한 개인의 인식 변화도 두드러진다. 단순한 유행이 아니라 지속 가능한 삶을 모색하려는 심층적인 변화로 볼 수 있다.",
                secondaryHint = null,
                speakableText = null,
                options = listOf("Perubahan kesadaran lingkungan mencerminkan pencarian gaya hidup berkelanjutan yang mendalam", "Tren rumah tangga tunggal hanya berlangsung sementara", "Kesadaran lingkungan menurun di kalangan anak muda", "Isu lingkungan tidak berkaitan dengan gaya hidup individu"),
                correctIndex = 0,
                explanation = "Penulis menilai perubahan itu sebagai '심층적인 변화' (perubahan mendalam) menuju gaya hidup berkelanjutan."
            ),
            QuizQuestion.MultipleChoice(
                id = "kr_dokkai_t5_2",
                language = LanguageTrack.KOREAN,
                categoryLabel = "TOPIK 5 • Membaca (읽기)",
                prompt = "Apa syarat tulisan argumentatif yang baik menurut teks?",
                primaryDisplay = "Baca kutipan esai TOPIK 5:",
                passageText = "설득력 있는 글을 쓰기 위해서는 주장에 명확한 근거가 뒷받침되어야 하며, 반대 관점에 대한 보편적 이해도 함께 고려해야 한다.",
                secondaryHint = null,
                speakableText = null,
                options = listOf("Argumen harus ditopang bukti jelas sekaligus mempertimbangkan sudut pandang berlawanan", "Cukup mengulang pendapat pribadi tanpa bukti", "Sudut pandang berbeda harus diabaikan sepenuhnya", "Tulisan panjang tidak membutuhkan struktur logis"),
                correctIndex = 0,
                explanation = "'명확한 근거가 뒷받침되어야 하며... 반대 관점도 고려해야 한다' = perlu bukti jelas & pertimbangan perspektif lain."
            ),
            QuizQuestion.MultipleChoice(
                id = "kr_dokkai_t5_3",
                language = LanguageTrack.KOREAN,
                categoryLabel = "TOPIK 5 • Membaca (읽기)",
                prompt = "Apa peran pertukaran budaya menurut paragraf ini?",
                primaryDisplay = "Baca teks berikut:",
                passageText = "국제 교류는 서로 다른 문화를 이해하고 편견을 극복하도록 촉진하는 중요한 통로이다.",
                secondaryHint = null,
                speakableText = null,
                options = listOf("Mendorong saling pengertian budaya dan mengatasi prasangka", "Membuat setiap negara kehilangan identitas lokal", "Hanya bermanfaat bagi sektor pariwisata komersial", "Menghambat komunikasi antarbangsa"),
                correctIndex = 0,
                explanation = "'이해하고 편견을 극복하도록 촉진하는' = mendorong pemahaman dan mengatasi prasangka."
            ),
        )
        else -> listOf( // TOPIK 6
            QuizQuestion.MultipleChoice(
                id = "kr_dokkai_t6_1",
                language = LanguageTrack.KOREAN,
                categoryLabel = "TOPIK 6 • Membaca (읽기)",
                prompt = "Apa makna peribahasa 일석이조 dalam konteks paragraf ini?",
                primaryDisplay = "Baca tajuk akademik TOPIK 6:",
                passageText = "공공 도서관을 지역 복합 문화 공간으로 탈바꿈시킨 정책은 독서 문화 함양과 지역 공동체 활성화라는 일석이조의 성과를 거두었다. 이는 향후 문화 행정의 방향을 시사한다.",
                secondaryHint = null,
                speakableText = null,
                options = listOf("Satu kebijakan membuahkan dua manfaat sekaligus: budaya baca dan penguatan komunitas", "Kebijakan tersebut menimbulkan dua kerugian bersamaan", "Perpustakaan umum sebaiknya dipisahkan dari kegiatan warga", "Hasil kebijakan belum menunjukkan arah yang jelas"),
                correctIndex = 0,
                explanation = "'독서 문화 함양과 지역 공동체 활성화라는 일석이조' berarti meraih dua hasil positif sekaligus dari satu langkah."
            ),
            QuizQuestion.MultipleChoice(
                id = "kr_dokkai_t6_2",
                language = LanguageTrack.KOREAN,
                categoryLabel = "TOPIK 6 • Membaca (읽기)",
                prompt = "Mengapa pendekatan multiperspektif (다각적) diperlukan?",
                primaryDisplay = "Baca analisis kebijakan TOPIK 6:",
                passageText = "현대 사회의 복합적인 위기는 단일한 해법으로 풀기 어렵다. 따라서 문제를 다각적으로 검토하고 지역 사회와의 상생을 도모하는 획기적인 전환이 요구된다.",
                secondaryHint = null,
                speakableText = null,
                options = listOf("Karena krisis kompleks tak bisa dipecahkan satu solusi tunggal sehingga butuh tinjauan berbagai sudut", "Karena pendekatan tunggal selalu paling efisien", "Karena masalah modern hanya menyangkut sektor ekonomi", "Karena perubahan mendasar berisiko merusak harmoni"),
                correctIndex = 0,
                explanation = "'단일한 해법으로 풀기 어렵다... 다각적으로 검토하고' = krisis kompleks menuntut tinjauan dari berbagai sudut pandang."
            ),
            QuizQuestion.MultipleChoice(
                id = "kr_dokkai_t6_3",
                language = LanguageTrack.KOREAN,
                categoryLabel = "TOPIK 6 • Membaca (읽기)",
                prompt = "Apa pesan paradoksal dalam kutipan sastra berikut?",
                primaryDisplay = "Baca kritik sastra TOPIK 6:",
                passageText = "화려한 수식어를 덜어낸 작가의 절제된 문체는 오히려 독자의 내면을 여실히 비추며, 역설적이게도 침묵 속에서 가장 깊은 울림을 자아낸다.",
                secondaryHint = null,
                speakableText = null,
                options = listOf("Gaya bahasa sederhana tanpa hiasan berlebihan justru menyentuh batin pembaca paling dalam", "Kalimat penuh metafora rumit selalu lebih bermakna", "Kesederhanaan tulisan mengurangi kekuatan emosi cerita", "Penulis menolak komunikasi dengan pembaca"),
                correctIndex = 0,
                explanation = "'절제된 문체는... 가장 깊은 울림을 자아낸다' menyoroti paradoks kesederhanaan yang melahirkan gema batin terkuat."
            ),
        )
    }
}
