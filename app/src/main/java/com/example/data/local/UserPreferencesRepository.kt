package com.example.data.local

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.data.model.LanguageTrack
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "soralingo_prefs")

data class UserPreferences(
    val selectedLanguage: LanguageTrack = LanguageTrack.JAPANESE,
    val selectedJapaneseLevelCode: String = "N5",
    val selectedKoreanLevelCode: String = "TOPIK 1",
    val dailyGoalXp: Int = 50,
    val showRomaji: Boolean = true,
    val reminderEnabled: Boolean = false,
    val reminderHour: Int = 19,
    val reminderMinute: Int = 30,
) {
    fun activeLevelCode(language: LanguageTrack = selectedLanguage): String =
        if (language == LanguageTrack.JAPANESE) selectedJapaneseLevelCode else selectedKoreanLevelCode
}

class UserPreferencesRepository(private val context: Context) {

    private object Keys {
        val SELECTED_LANGUAGE = stringPreferencesKey("selected_language")
        val SELECTED_JP_LEVEL = stringPreferencesKey("selected_jp_level")
        val SELECTED_KR_LEVEL = stringPreferencesKey("selected_kr_level")
        val DAILY_GOAL_XP = intPreferencesKey("daily_goal_xp")
        val SHOW_ROMAJI = booleanPreferencesKey("show_romaji")
        val REMINDER_ENABLED = booleanPreferencesKey("reminder_enabled")
        val REMINDER_HOUR = intPreferencesKey("reminder_hour")
        val REMINDER_MINUTE = intPreferencesKey("reminder_minute")
    }

    val preferencesFlow: Flow<UserPreferences> = context.dataStore.data.map { prefs ->
        UserPreferences(
            selectedLanguage = LanguageTrack.fromCode(
                prefs[Keys.SELECTED_LANGUAGE] ?: LanguageTrack.JAPANESE.code
            ),
            selectedJapaneseLevelCode = prefs[Keys.SELECTED_JP_LEVEL] ?: "N5",
            selectedKoreanLevelCode = prefs[Keys.SELECTED_KR_LEVEL] ?: "TOPIK 1",
            dailyGoalXp = prefs[Keys.DAILY_GOAL_XP] ?: 50,
            showRomaji = prefs[Keys.SHOW_ROMAJI] ?: true,
            reminderEnabled = prefs[Keys.REMINDER_ENABLED] ?: false,
            reminderHour = prefs[Keys.REMINDER_HOUR] ?: 19,
            reminderMinute = prefs[Keys.REMINDER_MINUTE] ?: 30,
        )
    }

    suspend fun setSelectedLanguage(language: LanguageTrack) {
        context.dataStore.edit { it[Keys.SELECTED_LANGUAGE] = language.code }
    }

    suspend fun setSelectedLevel(language: LanguageTrack, levelCode: String) {
        context.dataStore.edit {
            if (language == LanguageTrack.JAPANESE) {
                it[Keys.SELECTED_JP_LEVEL] = levelCode
            } else {
                it[Keys.SELECTED_KR_LEVEL] = levelCode
            }
        }
    }

    suspend fun setDailyGoalXp(goalXp: Int) {
        context.dataStore.edit { it[Keys.DAILY_GOAL_XP] = goalXp }
    }

    suspend fun setShowRomaji(show: Boolean) {
        context.dataStore.edit { it[Keys.SHOW_ROMAJI] = show }
    }

    suspend fun setReminderSettings(enabled: Boolean, hour: Int, minute: Int) {
        context.dataStore.edit {
            it[Keys.REMINDER_ENABLED] = enabled
            it[Keys.REMINDER_HOUR] = hour
            it[Keys.REMINDER_MINUTE] = minute
        }
    }
}
