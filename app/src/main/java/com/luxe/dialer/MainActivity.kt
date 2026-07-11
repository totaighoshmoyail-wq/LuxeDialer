package com.luxe.dialer

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.getValue
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.luxe.dialer.theme.LuxeTheme
import com.luxe.dialer.theme.LuxeThemes
import com.luxe.dialer.ui.LuxeApp
import com.luxe.dialer.ui.settings.SettingsViewModel
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val settingsVm: SettingsViewModel = hiltViewModel()
            val state by settingsVm.uiState.collectAsStateWithLifecycle()
            LuxeTheme(spec = LuxeThemes.byId(state.settings.themeId)) {
                LuxeApp()
            }
        }
    }
}
