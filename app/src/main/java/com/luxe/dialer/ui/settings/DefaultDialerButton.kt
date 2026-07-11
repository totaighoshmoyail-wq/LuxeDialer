package com.luxe.dialer.ui.settings

import android.app.role.RoleManager
import android.content.Context
import android.content.Intent
import android.os.Build
import android.provider.Settings
import android.telecom.TelecomManager
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext

/**
 * Requests to become the system default dialer. Only when granted does the
 * custom [com.luxe.dialer.ui.callscreen.CallScreen] appear for live calls.
 */
@Composable
fun DefaultDialerButton(modifier: Modifier = Modifier) {
    val context = LocalContext.current
    val launcher = rememberLauncherForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { /* result handled by system; nothing required here */ }

    OutlinedButton(
        modifier = modifier,
        onClick = { launcher.launch(defaultDialerIntent(context)) },
    ) { Text("Set Luxe as default dialer") }
}

private fun defaultDialerIntent(context: Context): Intent {
    return if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
        val rm = context.getSystemService(RoleManager::class.java)
        rm?.createRequestRoleIntent(RoleManager.ROLE_DIALER)
            ?: Intent(Settings.ACTION_MANAGE_DEFAULT_APPS_SETTINGS)
    } else {
        @Suppress("DEPRECATION")
        Intent(TelecomManager.ACTION_CHANGE_DEFAULT_DIALER)
            .putExtra(
                TelecomManager.EXTRA_CHANGE_DEFAULT_DIALER_PACKAGE_NAME,
                context.packageName,
            )
    }
}
