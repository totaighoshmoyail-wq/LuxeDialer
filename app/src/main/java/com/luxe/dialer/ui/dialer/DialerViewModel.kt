package com.luxe.dialer.ui.dialer

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.luxe.dialer.domain.repository.SettingsRepository
import com.luxe.dialer.telecom.CallManager
import com.luxe.dialer.theme.DialPadStyle
import com.luxe.dialer.theme.DialPadStyles
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.map
import kotlinx.coroutines.flow.stateIn
import javax.inject.Inject

@HiltViewModel
class DialerViewModel @Inject constructor(
    private val callManager: CallManager,
    settingsRepository: SettingsRepository,
) : ViewModel() {

    private val _input = MutableStateFlow("")
    val input: StateFlow<String> = _input.asStateFlow()

    val dialPadStyle: StateFlow<DialPadStyle> = settingsRepository.settings
        .map { DialPadStyles.byId(it.dialPadStyleId) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5_000), DialPadStyles.default)

    fun onDigit(d: String) { _input.value += d }
    fun onBackspace() { _input.value = _input.value.dropLast(1) }
    fun onClear() { _input.value = "" }

    /** Requires CALL_PHONE (granted via PermissionGate). */
    fun placeCall() {
        val number = _input.value
        if (number.isBlank()) return
        callManager.placeCall(number)
    }
}
