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

@Database(
    entities = [
        LevelProgressEntity::class,
        FlashcardEntity::class,
        GrammarLessonEntity::class,
        QuizResultEntity::class,
        DailyProgressEntity::class,
    ],
    version = 2,
    exportSchema = false,
)
abstract class SoraLingoDatabase : RoomDatabase() {
    abstract fun soraLingoDao(): SoraLingoDao

    companion object {
        @Volatile
        private var INSTANCE: SoraLingoDatabase? = null

        fun getInstance(context: Context): SoraLingoDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    SoraLingoDatabase::class.java,
                    "soralingo_offline.db"
                )
                    .fallbackToDestructiveMigration(dropAllTables = true)
                    .build()
                    .also { INSTANCE = it }
            }
        }
    }
}
