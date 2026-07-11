package com.luxe.dialer.data.settings

import android.content.Context
import androidx.datastore.preferences.core.booleanPreferencesKey
import androidx.datastore.preferences.core.edit
import androidx.datastore.preferences.core.stringPreferencesKey
import androidx.datastore.preferences.preferencesDataStore
import com.luxe.dialer.domain.model.AppSettings
import com.luxe.dialer.domain.repository.SettingsRepository
import com.luxe.dialer.theme.CallScreenStyles
import com.luxe.dialer.theme.DialPadStyles
import com.luxe.dialer.theme.LuxeThemes
import dagger.hilt.android.qualifiers.ApplicationContext
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject
import javax.inject.Singleton

private val Context.dataStore by preferencesDataStore(name = "luxe_settings")

@Singleton
class SettingsRepositoryImpl @Inject constructor(
    @ApplicationContext private val context: Context,
) : SettingsRepository {

    private object Keys {
        val THEME = stringPreferencesKey("theme_id")
        val DIALPAD = stringPreferencesKey("dialpad_style_id")
        val CALLSCREEN = stringPreferencesKey("callscreen_style_id")
        val HAPTICS = booleanPreferencesKey("haptics")
        val DIALTONE = booleanPreferencesKey("dial_tone")
    }

    override val settings: Flow<AppSettings> = context.dataStore.data.map { p ->
        AppSettings(
            themeId = p[Keys.THEME] ?: LuxeThemes.default.id,
            dialPadStyleId = p[Keys.DIALPAD] ?: DialPadStyles.default.id,
            callScreenStyleId = p[Keys.CALLSCREEN] ?: CallScreenStyles.default.id,
            hapticsEnabled = p[Keys.HAPTICS] ?: true,
            dialToneEnabled = p[Keys.DIALTONE] ?: true,
        )
    }

    override suspend fun setTheme(id: String) { context.dataStore.edit { it[Keys.THEME] = id } }
    override suspend fun setDialPadStyle(id: String) { context.dataStore.edit { it[Keys.DIALPAD] = id } }
    override suspend fun setCallScreenStyle(id: String) { context.dataStore.edit { it[Keys.CALLSCREEN] = id } }
    override suspend fun setHaptics(enabled: Boolean) { context.dataStore.edit { it[Keys.HAPTICS] = enabled } }
    override suspend fun setDialTone(enabled: Boolean) { context.dataStore.edit { it[Keys.DIALTONE] = enabled } }
}
