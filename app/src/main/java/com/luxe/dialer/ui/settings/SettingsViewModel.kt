package com.luxe.dialer.ui.settings

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.luxe.dialer.domain.model.AppSettings
import com.luxe.dialer.domain.repository.SettingsRepository
import com.luxe.dialer.theme.CallScreenStyles
import com.luxe.dialer.theme.DialPadStyles
import com.luxe.dialer.theme.LuxeThemes
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import javax.inject.Inject

data class SettingsUiState(
    val settings: AppSettings = AppSettings(
        themeId = LuxeThemes.default.id,
        dialPadStyleId = DialPadStyles.default.id,
        callScreenStyleId = CallScreenStyles.default.id,
    ),
)

@HiltViewModel
class SettingsViewModel @Inject constructor(
    private val settingsRepository: SettingsRepository,
) : ViewModel() {

    val uiState: StateFlow<SettingsUiState> = settingsRepository.settings
        .map { SettingsUiState(it) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), SettingsUiState())

    fun selectTheme(id: String) = viewModelScope.launch { settingsRepository.setTheme(id) }
    fun selectDialPad(id: String) = viewModelScope.launch { settingsRepository.setDialPadStyle(id) }
    fun selectCallScreen(id: String) = viewModelScope.launch { settingsRepository.setCallScreenStyle(id) }
    fun setHaptics(v: Boolean) = viewModelScope.launch { settingsRepository.setHaptics(v) }
    fun setDialTone(v: Boolean) = viewModelScope.launch { settingsRepository.setDialTone(v) }
}
