package com.example.data.local

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.PreferenceDataStoreFactory
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStoreFile
import com.example.data.model.LanguageTrack
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.util.concurrent.ConcurrentHashMap

data class UserPreferences(
    val selectedLanguage: LanguageTrack = LanguageTrack.JAPANESE,
    val selectedJapaneseLevelCode: String = "N5",
    val selectedKoreanLevelCode: String = "TOPIK 1",
    val dailyGoalXp: Int = 50,
    val showRomaji: Boolean = true,
    val reminderEnabled: Boolean = false,
    val reminderHour: Int = 19,
    val reminderMinute: Int = 30,
    val customDisplayName: String? = null,
    val customPhotoUrl: String? = null,
) {
    fun activeLevelCode(language: LanguageTrack = selectedLanguage): String =
        if (language == LanguageTrack.JAPANESE) selectedJapaneseLevelCode else selectedKoreanLevelCode
}

class UserPreferencesRepository(
    context: Context,
    userId: String = "default",
) {
    private val appContext = context.applicationContext
    private val safeId = sanitizeUserId(userId)
    private val store: DataStore<Preferences> = getOrCreateStore(appContext, safeId)
    private val deviceReminderStore: DataStore<Preferences> = getOrCreateStore(appContext, "default")

    private object Keys {
        val SELECTED_LANGUAGE = stringPreferencesKey("selected_language")
        val SELECTED_JP_LEVEL = stringPreferencesKey("selected_jp_level")
        val SELECTED_KR_LEVEL = stringPreferencesKey("selected_kr_level")
        val DAILY_GOAL_XP = intPreferencesKey("daily_goal_xp")
        val SHOW_ROMAJI = booleanPreferencesKey("show_romaji")
        val REMINDER_ENABLED = booleanPreferencesKey("reminder_enabled")
        val REMINDER_HOUR = intPreferencesKey("reminder_hour")
        val REMINDER_MINUTE = intPreferencesKey("reminder_minute")
        val CUSTOM_DISPLAY_NAME = stringPreferencesKey("custom_display_name")
        val CUSTOM_PHOTO_URL = stringPreferencesKey("custom_photo_url")
    }

    val preferencesFlow: Flow<UserPreferences> = store.data.map { prefs ->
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
            customDisplayName = prefs[Keys.CUSTOM_DISPLAY_NAME]?.takeIf { it.isNotBlank() },
            customPhotoUrl = prefs[Keys.CUSTOM_PHOTO_URL]?.takeIf { it.isNotBlank() },
        )
    }

    suspend fun setSelectedLanguage(language: LanguageTrack) {
        store.edit { it[Keys.SELECTED_LANGUAGE] = language.code }
    }

    suspend fun setSelectedLevel(language: LanguageTrack, levelCode: String) {
        store.edit {
            if (language == LanguageTrack.JAPANESE) {
                it[Keys.SELECTED_JP_LEVEL] = levelCode
            } else {
                it[Keys.SELECTED_KR_LEVEL] = levelCode
            }
        }
    }

    suspend fun setDailyGoalXp(goalXp: Int) {
        store.edit { it[Keys.DAILY_GOAL_XP] = goalXp }
    }

    suspend fun setShowRomaji(show: Boolean) {
        store.edit { it[Keys.SHOW_ROMAJI] = show }
    }

    suspend fun setProfileOverrides(displayName: String?, photoUrl: String?) {
        store.edit { prefs ->
            val trimmedName = displayName?.trim()?.take(80)
            if (trimmedName.isNullOrBlank()) {
                prefs.remove(Keys.CUSTOM_DISPLAY_NAME)
            } else {
                prefs[Keys.CUSTOM_DISPLAY_NAME] = trimmedName
            }

            val trimmedPhoto = photoUrl?.trim()?.take(24000)
            if (trimmedPhoto.isNullOrBlank()) {
                prefs.remove(Keys.CUSTOM_PHOTO_URL)
            } else {
                prefs[Keys.CUSTOM_PHOTO_URL] = trimmedPhoto
            }
        }
    }

    suspend fun setReminderSettings(enabled: Boolean, hour: Int, minute: Int) {
        store.edit {
            it[Keys.REMINDER_ENABLED] = enabled
            it[Keys.REMINDER_HOUR] = hour
            it[Keys.REMINDER_MINUTE] = minute
        }
        // Mirror reminder config to the device-level store so BootReceiver always restores it cleanly.
        if (safeId != "default") {
            deviceReminderStore.edit {
                it[Keys.REMINDER_ENABLED] = enabled
                it[Keys.REMINDER_HOUR] = hour
                it[Keys.REMINDER_MINUTE] = minute
            }
        }
    }

    companion object {
        private val stores = ConcurrentHashMap<String, DataStore<Preferences>>()

        private fun sanitizeUserId(userId: String): String =
            userId.replace(Regex("[^A-Za-z0-9_-]"), "_").take(64).ifBlank { "default" }

        private fun getOrCreateStore(appContext: Context, safeId: String): DataStore<Preferences> {
            return stores[safeId] ?: synchronized(this) {
                stores[safeId] ?: PreferenceDataStoreFactory.create(
                    produceFile = {
                        val fileName = if (safeId == "default") "soralingo_prefs" else "soralingo_prefs_$safeId"
                        appContext.preferencesDataStoreFile(fileName)
                    }
                ).also { stores[safeId] = it }
            }
        }
    }
}
