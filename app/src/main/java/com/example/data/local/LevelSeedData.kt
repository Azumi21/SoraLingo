package com.example.data.local

import com.example.data.model.LevelProgressEntity

object LevelSeedData {

    fun allLevels(): List<LevelProgressEntity> = listOf(
        // Bahasa Jepang (JLPT N5 -> N1)
        LevelProgressEntity(
            levelId = "JP_N5",
            language = "jp",
            orderIndex = 1,
            levelCode = "N5",
            title = "Pemula (JLPT N5)",
            description = "Hiragana, Katakana, sapaan dasar, partikel inti, dan kalimat sederhana.",
            isUnlocked = true,
            isPassed = false,
            bestExamScore = 0
        ),
        LevelProgressEntity(
            levelId = "JP_N4",
            language = "jp",
            orderIndex = 2,
            levelCode = "N4",
            title = "Dasar Lanjut (JLPT N4)",
            description = "Bentuk lampau, keinginan (～たい), alasan, dan percakapan sehari-hari.",
            isUnlocked = false,
            isPassed = false,
            bestExamScore = 0
        ),
        LevelProgressEntity(
            levelId = "JP_N3",
            language = "jp",
            orderIndex = 3,
            levelCode = "N3",
            title = "Menengah (JLPT N3)",
            description = "Pengandaian, kalimat pasif, kebiasaan, serta kosakata kerja & sosial.",
            isUnlocked = false,
            isPassed = false,
            bestExamScore = 0
        ),
        LevelProgressEntity(
            levelId = "JP_N2",
            language = "jp",
            orderIndex = 4,
            levelCode = "N2",
            title = "Menengah Atas (JLPT N2)",
            description = "Tata bahasa formal & tertulis, berita, opini, serta ekspresi bisnis.",
            isUnlocked = false,
            isPassed = false,
            bestExamScore = 0
        ),
        LevelProgressEntity(
            levelId = "JP_N1",
            language = "jp",
            orderIndex = 5,
            levelCode = "N1",
            title = "Mahir (JLPT N1)",
            description = "Nuansa sastra & akademik tinggi, kanji lanjutan, dan ungkapan kompleks.",
            isUnlocked = false,
            isPassed = false,
            bestExamScore = 0
        ),

        // Bahasa Korea (TOPIK 1 -> TOPIK 6)
        LevelProgressEntity(
            levelId = "KR_T1",
            language = "kr",
            orderIndex = 1,
            levelCode = "TOPIK 1",
            title = "Pemula 1 (TOPIK 1)",
            description = "Hangul, partikel dasar, akhiran -아요/-어요, dan ungkapan perkenalan.",
            isUnlocked = true,
            isPassed = false,
            bestExamScore = 0
        ),
        LevelProgressEntity(
            levelId = "KR_T2",
            language = "kr",
            orderIndex = 2,
            levelCode = "TOPIK 2",
            title = "Pemula 2 (TOPIK 2)",
            description = "Bentuk lampau, rencana masa depan, keinginan (-고 싶다), dan penghubung kalimat.",
            isUnlocked = false,
            isPassed = false,
            bestExamScore = 0
        ),
        LevelProgressEntity(
            levelId = "KR_T3",
            language = "kr",
            orderIndex = 3,
            levelCode = "TOPIK 3",
            title = "Menengah 1 (TOPIK 3)",
            description = "Pengandaian, alasan (-기 때문에), pengalaman, dan percakapan situasional.",
            isUnlocked = false,
            isPassed = false,
            bestExamScore = 0
        ),
        LevelProgressEntity(
            levelId = "KR_T4",
            language = "kr",
            orderIndex = 4,
            levelCode = "TOPIK 4",
            title = "Menengah 2 (TOPIK 4)",
            description = "Kalimat tidak langsung, dugaan, perubahan kondisi, dan kosakata media.",
            isUnlocked = false,
            isPassed = false,
            bestExamScore = 0
        ),
        LevelProgressEntity(
            levelId = "KR_T5",
            language = "kr",
            orderIndex = 5,
            levelCode = "TOPIK 5",
            title = "Mahir 1 (TOPIK 5)",
            description = "Gaya tulis formal, konsesi (-음에도 불구하고), serta wacana sosial & budaya.",
            isUnlocked = false,
            isPassed = false,
            bestExamScore = 0
        ),
        LevelProgressEntity(
            levelId = "KR_T6",
            language = "kr",
            orderIndex = 6,
            levelCode = "TOPIK 6",
            title = "Mahir 2 (TOPIK 6)",
            description = "Idiom empat karakter (사자성어), tata bahasa akademik, dan ekspresi profesional.",
            isUnlocked = false,
            isPassed = false,
            bestExamScore = 0
        ),
    )
}
