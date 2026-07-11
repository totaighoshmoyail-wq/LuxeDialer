package com.luxe.dialer.domain.repository

import com.luxe.dialer.domain.model.AppSettings
import kotlinx.coroutines.flow.Flow

interface SettingsRepository {
    val settings: Flow<AppSettings>
    suspend fun setTheme(id: String)
    suspend fun setDialPadStyle(id: String)
    suspend fun setCallScreenStyle(id: String)
    suspend fun setHaptics(enabled: Boolean)
    suspend fun setDialTone(enabled: Boolean)
}
