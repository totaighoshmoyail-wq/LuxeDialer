package com.luxe.dialer.telecom

import android.Manifest
import android.content.Context
import android.net.Uri
import android.os.Bundle
import android.telecom.TelecomManager
import androidx.annotation.RequiresPermission
import com.luxe.dialer.core.util.PhoneNumberUtil
import dagger.hilt.android.qualifiers.ApplicationContext
import javax.inject.Inject
import javax.inject.Singleton

/**
 * Places outgoing calls. Uses TelecomManager.placeCall which routes through the
 * system (and through [LuxeInCallService] if this app is the default dialer).
 */
@Singleton
class CallManager @Inject constructor(
    @ApplicationContext private val context: Context,
) {
    private val telecomManager: TelecomManager? =
        context.getSystemService(Context.TELECOM_SERVICE) as? TelecomManager

    @RequiresPermission(Manifest.permission.CALL_PHONE)
    fun placeCall(rawNumber: String) {
        val number = PhoneNumberUtil.normalize(rawNumber)
        if (number.isBlank()) return
        val uri = Uri.fromParts("tel", number, null)
        telecomManager?.placeCall(uri, Bundle())
    }
}
