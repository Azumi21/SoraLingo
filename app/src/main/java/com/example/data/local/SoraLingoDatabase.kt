package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.data.model.DailyProgressEntity
import com.example.data.model.FlashcardEntity
import com.example.data.model.GrammarLessonEntity
import com.example.data.model.LevelProgressEntity
import com.example.data.model.QuizResultEntity
import com.example.data.model.ScriptCharacterEntity
import java.util.concurrent.ConcurrentHashMap

@Database(
    entities = [
        LevelProgressEntity::class,
        ScriptCharacterEntity::class,
        FlashcardEntity::class,
        GrammarLessonEntity::class,
        QuizResultEntity::class,
        DailyProgressEntity::class,
    ],
    version = 3,
    exportSchema = false,
)
abstract class SoraLingoDatabase : RoomDatabase() {
    abstract fun soraLingoDao(): SoraLingoDao

    companion object {
        private val instances = ConcurrentHashMap<String, SoraLingoDatabase>()

        private fun sanitizeUserId(userId: String): String =
            userId.replace(Regex("[^A-Za-z0-9_-]"), "_").take(64).ifBlank { "default" }

        fun getInstance(context: Context, userId: String = "default"): SoraLingoDatabase {
            val safeId = sanitizeUserId(userId)
            return instances[safeId] ?: synchronized(this) {
                instances[safeId] ?: Room.databaseBuilder(
                    context.applicationContext,
                    SoraLingoDatabase::class.java,
                    if (safeId == "default") "soralingo_offline.db" else "soralingo_offline_$safeId.db"
                )
                    .fallbackToDestructiveMigration(dropAllTables = true)
                    .build()
                    .also { instances[safeId] = it }
            }
        }

        fun deleteDatabaseForUser(context: Context, userId: String) {
            val safeId = sanitizeUserId(userId)
            val dbName = if (safeId == "default") "soralingo_offline.db" else "soralingo_offline_$safeId.db"
            synchronized(this) {
                instances.remove(safeId)?.close()
                context.applicationContext.deleteDatabase(dbName)
            }
        }
    }
}
