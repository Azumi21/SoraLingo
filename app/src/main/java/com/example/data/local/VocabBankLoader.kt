package com.example.data.local

import com.example.data.model.FlashcardEntity
import com.example.data.model.VocabCategory

object VocabBankLoader {

    fun loadExpandedFlashcards(): List<FlashcardEntity> {
        val jpN5 = parseResource("vocab_jp_n5_extra.tsv", "jp")
        val jpAdv = parseResource("vocab_jp_adv_extra.tsv", "jp")
        val krT1 = parseResource("vocab_kr_t1_extra.tsv", "kr")
        val krAdv = parseResource("vocab_kr_adv_extra.tsv", "kr")
        return jpN5 + jpAdv + krT1 + krAdv
    }

    private fun parseResource(resourceName: String, language: String): List<FlashcardEntity> {
        val stream = VocabBankLoader::class.java.classLoader?.getResourceAsStream(resourceName)
            ?: Thread.currentThread().contextClassLoader?.getResourceAsStream(resourceName)
            ?: error("Missing vocabulary resource: $resourceName")

        val cards = mutableListOf<FlashcardEntity>()
        stream.bufferedReader(Charsets.UTF_8).useLines { lines ->
            lines.forEachIndexed { lineIdx, rawLine ->
                val line = rawLine.trim()
                if (line.isEmpty() || line.startsWith("#")) return@forEachIndexed
                val parts = line.split('\t')
                require(parts.size == 10) {
                    "Invalid vocab row in $resourceName line ${lineIdx + 1}: expected 10 tab columns, got ${parts.size}"
                }
                val category = VocabCategory.valueOf(parts[2].trim())
                cards += FlashcardEntity(
                    id = parts[0].trim(),
                    language = language,
                    levelCode = parts[1].trim(),
                    category = category.label,
                    nativeText = parts[3].trim(),
                    readingText = parts[4].trim(),
                    meaningId = parts[5].trim(),
                    exampleNative = parts[6].trim(),
                    exampleReading = parts[7].trim(),
                    exampleMeaning = parts[8].trim(),
                    culturalNote = parts[9].trim(),
                )
            }
        }
        return cards
    }
}
