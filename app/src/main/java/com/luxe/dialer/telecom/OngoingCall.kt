package com.luxe.dialer.telecom

import android.telecom.Call
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow

/** UI-facing snapshot of the current call. */
data class CallSnapshot(
    val number: String,
    val state: Int,               // Call.STATE_* constants
    val isIncoming: Boolean,
)

/**
 * Process-wide bridge between [LuxeInCallService] (framework side) and the
 * Compose call UI. Kept deliberately tiny; the framework owns the real Call.
 */
object OngoingCall {
    private val _call = MutableStateFlow<CallSnapshot?>(null)
    val call: StateFlow<CallSnapshot?> = _call

    @Volatile private var activeCall: Call? = null

    fun bind(call: Call) {
        activeCall = call
        _call.value = call.toSnapshot()
        call.registerCallback(callback)
    }

    fun clear(call: Call) {
        call.unregisterCallback(callback)
        if (activeCall === call) { activeCall = null; _call.value = null }
    }

    fun answer() = activeCall?.answer(android.telecom.VideoProfile.STATE_AUDIO_ONLY)
    fun hangup() = activeCall?.disconnect()
    fun reject() = activeCall?.reject(false, null)

    private val callback = object : Call.Callback() {
        override fun onStateChanged(call: Call, state: Int) {
            _call.value = call.toSnapshot()
        }
    }

    private fun Call.toSnapshot(): CallSnapshot {
        val number = details.handle?.schemeSpecificPart ?: "Unknown"
        val incoming = state == Call.STATE_RINGING
        return CallSnapshot(number = number, state = state, isIncoming = incoming)
    }
}
