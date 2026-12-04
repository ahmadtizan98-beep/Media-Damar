package com.example.data.local

import android.content.Context
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.floatPreferencesKey
import androidx.datastore.preferences.core.intPreferencesKey
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.core.stringSetPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.example.model.AppDestination
import com.example.model.ContentViewMode
import com.example.model.EducationLevel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore: DataStore<Preferences> by preferencesDataStore(name = "allstudy_prefs")

data class UserPreferences(
    val activeUsername: String = "",
    val darkTheme: Boolean = false,
    val fontScale: Float = 1.0f,
    val defaultPage: AppDestination = AppDestination.MATERIALS,
    val preferredLevel: EducationLevel = EducationLevel.ALL,
    val instantFeedback: Boolean = true,
    val contentViewMode: ContentViewMode = ContentViewMode.AUTO,
    val bonusXp: Int = 120,
    val watchedVideoIds: Set<String> = emptySet()
)

class SettingsDataStore(private val context: Context) {
    private object Keys {
        val ACTIVE_USERNAME = stringPreferencesKey("active_username")
        val DARK_THEME = booleanPreferencesKey("dark_theme")
        val FONT_SCALE = floatPreferencesKey("font_scale")
        val DEFAULT_PAGE = stringPreferencesKey("default_page")
        val PREFERRED_LEVEL = stringPreferencesKey("preferred_level")
        val INSTANT_FEEDBACK = booleanPreferencesKey("instant_feedback")
        val CONTENT_VIEW_MODE = stringPreferencesKey("content_view_mode")
        val BONUS_XP = intPreferencesKey("bonus_xp")
        val WATCHED_VIDEO_IDS = stringSetPreferencesKey("watched_video_ids")
    }

    val preferencesFlow: Flow<UserPreferences> = context.dataStore.data.map { prefs ->
        val pageName = prefs[Keys.DEFAULT_PAGE] ?: AppDestination.MATERIALS.name
        val levelName = prefs[Keys.PREFERRED_LEVEL] ?: EducationLevel.ALL.name
        val modeName = prefs[Keys.CONTENT_VIEW_MODE] ?: ContentViewMode.AUTO.name
        UserPreferences(
            activeUsername = prefs[Keys.ACTIVE_USERNAME] ?: "",
            darkTheme = prefs[Keys.DARK_THEME] ?: false,
            fontScale = prefs[Keys.FONT_SCALE] ?: 1.0f,
            defaultPage = AppDestination.entries.firstOrNull { it.name == pageName }
                ?: AppDestination.MATERIALS,
            preferredLevel = EducationLevel.entries.firstOrNull { it.name == levelName }
                ?: EducationLevel.ALL,
            instantFeedback = prefs[Keys.INSTANT_FEEDBACK] ?: true,
            contentViewMode = ContentViewMode.entries.firstOrNull { it.name == modeName }
                ?: ContentViewMode.AUTO,
            bonusXp = prefs[Keys.BONUS_XP] ?: 120,
            watchedVideoIds = prefs[Keys.WATCHED_VIDEO_IDS] ?: emptySet()
        )
    }

    suspend fun setActiveUsername(username: String) {
        context.dataStore.edit { it[Keys.ACTIVE_USERNAME] = username }
    }

    suspend fun setDarkTheme(enabled: Boolean) {
        context.dataStore.edit { it[Keys.DARK_THEME] = enabled }
    }

    suspend fun setFontScale(scale: Float) {
        context.dataStore.edit { it[Keys.FONT_SCALE] = scale }
    }

    suspend fun setDefaultPage(destination: AppDestination) {
        context.dataStore.edit { it[Keys.DEFAULT_PAGE] = destination.name }
    }

    suspend fun setPreferredLevel(level: EducationLevel) {
        context.dataStore.edit { it[Keys.PREFERRED_LEVEL] = level.name }
    }

    suspend fun setInstantFeedback(enabled: Boolean) {
        context.dataStore.edit { it[Keys.INSTANT_FEEDBACK] = enabled }
    }

    suspend fun setContentViewMode(mode: ContentViewMode) {
        context.dataStore.edit { it[Keys.CONTENT_VIEW_MODE] = mode.name }
    }

    suspend fun awardVideoXp(videoId: String, xpAmount: Int) {
        context.dataStore.edit { prefs ->
            val currentSet = prefs[Keys.WATCHED_VIDEO_IDS] ?: emptySet()
            if (videoId !in currentSet) {
                prefs[Keys.WATCHED_VIDEO_IDS] = currentSet + videoId
                prefs[Keys.BONUS_XP] = (prefs[Keys.BONUS_XP] ?: 120) + xpAmount
            }
        }
    }

    suspend fun addBonusXp(xpAmount: Int) {
        context.dataStore.edit { prefs ->
            prefs[Keys.BONUS_XP] = (prefs[Keys.BONUS_XP] ?: 120) + xpAmount
        }
    }
}
