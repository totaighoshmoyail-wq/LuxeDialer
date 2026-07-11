package com.luxe.dialer.telecom

import android.content.Intent
import android.telecom.Call
import android.telecom.InCallService

/**
 * The system binds this only when Luxe Dialer is the DEFAULT dialer.
 * On a call it publishes state to [OngoingCall] and launches the custom UI.
 */
class LuxeInCallService : InCallService() {

    override fun onCallAdded(call: Call) {
        super.onCallAdded(call)
        OngoingCall.bind(call)
        startActivity(
            Intent(this, OngoingCallActivity::class.java)
                .addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
        )
    }

    override fun onCallRemoved(call: Call) {
        super.onCallRemoved(call)
        OngoingCall.clear(call)
    }
}
