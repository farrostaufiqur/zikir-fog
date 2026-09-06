package info.smaalbayan.zikir.data

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.floatPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map

private val Context.dataStore by preferencesDataStore(name = "zikir_settings")

data class SettingsState(
    val fontScale: Float = 1.0f,
    val showArab: Boolean = true,
    val showLatin: Boolean = true,
    val showIndo: Boolean = true,
    val darkTheme: Boolean = false,
    val soundVolume: Float = 0.8f,
    val soundMuted: Boolean = false,
    val buttonScale: Float = 1.0f,
)

class SettingsRepository(private val context: Context) {

    private object Keys {
        val FONT_SCALE = floatPreferencesKey("font_scale")
        val SHOW_ARAB = booleanPreferencesKey("show_arab")
        val SHOW_LATIN = booleanPreferencesKey("show_latin")
        val SHOW_INDO = booleanPreferencesKey("show_indo")
        val DARK_THEME = booleanPreferencesKey("dark_theme")
        val SOUND_VOLUME = floatPreferencesKey("sound_volume")
        val SOUND_MUTED = booleanPreferencesKey("sound_muted")
        val BUTTON_SCALE = floatPreferencesKey("button_scale")
    }

    val settingsFlow: Flow<SettingsState> = context.dataStore.data.map { prefs ->
        SettingsState(
            fontScale = prefs[Keys.FONT_SCALE] ?: 1.0f,
            showArab = prefs[Keys.SHOW_ARAB] ?: true,
            showLatin = prefs[Keys.SHOW_LATIN] ?: true,
            showIndo = prefs[Keys.SHOW_INDO] ?: true,
            darkTheme = prefs[Keys.DARK_THEME] ?: false,
            soundVolume = prefs[Keys.SOUND_VOLUME] ?: 0.8f,
            soundMuted = prefs[Keys.SOUND_MUTED] ?: false,
            buttonScale = prefs[Keys.BUTTON_SCALE] ?: 1.0f,
        )
    }

    suspend fun setFontScale(scale: Float) {
        context.dataStore.edit { it[Keys.FONT_SCALE] = scale }
    }

    suspend fun setShowArab(show: Boolean) {
        context.dataStore.edit { it[Keys.SHOW_ARAB] = show }
    }

    suspend fun setShowLatin(show: Boolean) {
        context.dataStore.edit { it[Keys.SHOW_LATIN] = show }
    }

    suspend fun setShowIndo(show: Boolean) {
        context.dataStore.edit { it[Keys.SHOW_INDO] = show }
    }

    suspend fun setDarkTheme(enabled: Boolean) {
        context.dataStore.edit { it[Keys.DARK_THEME] = enabled }
    }

    suspend fun setSoundVolume(volume: Float) {
        context.dataStore.edit { it[Keys.SOUND_VOLUME] = volume }
    }

    suspend fun setSoundMuted(muted: Boolean) {
        context.dataStore.edit { it[Keys.SOUND_MUTED] = muted }
    }

    suspend fun setButtonScale(scale: Float) {
        context.dataStore.edit { it[Keys.BUTTON_SCALE] = scale }
    }
}
