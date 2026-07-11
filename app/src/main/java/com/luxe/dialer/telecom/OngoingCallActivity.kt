package com.luxe.dialer.telecom

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.luxe.dialer.theme.CallScreenStyles
import com.luxe.dialer.theme.LuxeTheme
import com.luxe.dialer.theme.LuxeThemes
import com.luxe.dialer.ui.callscreen.CallScreen
import com.luxe.dialer.ui.settings.SettingsViewModel
import dagger.hilt.android.AndroidEntryPoint

/** Hosts the themed in-call UI when Luxe Dialer is the default dialer. */
@AndroidEntryPoint
class OngoingCallActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            val settingsVm: SettingsViewModel = hiltViewModel()
            val ui by settingsVm.uiState.collectAsStateWithLifecycle()
            val snapshot by OngoingCall.call.collectAsStateWithLifecycle()
            LuxeTheme(spec = LuxeThemes.byId(ui.settings.themeId)) {
                CallScreen(
                    style = CallScreenStyles.byId(ui.settings.callScreenStyleId),
                    callerName = snapshot?.number ?: "",
                    callerNumber = snapshot?.number ?: "",
                    isIncoming = snapshot?.isIncoming ?: false,
                    statusText = callStatus(snapshot?.state),
                    onAnswer = { OngoingCall.answer() },
                    onHangup = { OngoingCall.hangup(); finish() },
                    onReject = { OngoingCall.reject(); finish() },
                )
            }
        }
    }

    private fun callStatus(state: Int?): String = when (state) {
        android.telecom.Call.STATE_RINGING -> "Incoming call"
        android.telecom.Call.STATE_DIALING -> "Calling…"
        android.telecom.Call.STATE_ACTIVE -> "In call"
        android.telecom.Call.STATE_DISCONNECTED -> "Call ended"
        else -> ""
    }
}
