package com.luxe.dialer.ui.settings

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.luxe.dialer.theme.CallScreenStyles
import com.luxe.dialer.theme.DialPadStyles
import com.luxe.dialer.theme.LocalThemeSpec
import com.luxe.dialer.theme.LuxeThemes
import com.luxe.dialer.theme.ThemeSpec

@Composable
fun SettingsScreen(viewModel: SettingsViewModel = hiltViewModel()) {
    val state by viewModel.uiState.collectAsStateWithLifecycle()
    val spec = LocalThemeSpec.current
    val s = state.settings

    Column(
        Modifier.fillMaxWidth().verticalScroll(rememberScrollState()).padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp),
    ) {
        SectionTitle("Theme")
        LazyRow(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
            items(LuxeThemes.all, key = { it.id }) { theme ->
                ThemeSwatch(
                    theme = theme,
                    selected = theme.id == s.themeId,
                    onClick = { viewModel.selectTheme(theme.id) },
                )
            }
        }

        SectionTitle("Dial Pad Style")
        ChipRow(
            options = DialPadStyles.all.map { it.id to it.displayName },
            selectedId = s.dialPadStyleId,
            onSelect = viewModel::selectDialPad,
        )

        SectionTitle("Call Screen Style")
        ChipRow(
            options = CallScreenStyles.all.map { it.id to it.displayName },
            selectedId = s.callScreenStyleId,
            onSelect = viewModel::selectCallScreen,
        )

        SectionTitle("Behaviour")
        ToggleRow("Haptic feedback", s.hapticsEnabled, viewModel::setHaptics)
        ToggleRow("Dial tones", s.dialToneEnabled, viewModel::setDialTone)

        SectionTitle("Default Dialer")
        Text(
            "Set Luxe as your default dialer to use the custom call screens on real calls.",
            style = MaterialTheme.typography.bodyLarge,
            color = spec.onSurfaceVariant,
        )
        DefaultDialerButton(Modifier.fillMaxWidth())
        Spacer(Modifier.height(24.dp))
    }
}

@Composable
private fun SectionTitle(text: String) {
    Text(text, style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.SemiBold)
}

@Composable
private fun ThemeSwatch(theme: ThemeSpec, selected: Boolean, onClick: () -> Unit) {
    val ring = if (selected) theme.accent else theme.outline
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Box(
            Modifier
                .size(64.dp)
                .clip(CircleShape)
                .background(Brush.linearGradient(theme.gradient))
                .border(width = if (selected) 3.dp else 1.dp, color = ring, shape = CircleShape)
                .clickable(onClick = onClick),
            contentAlignment = Alignment.Center,
        ) {
            Box(Modifier.size(22.dp).clip(CircleShape).background(theme.primary))
        }
        Text(
            theme.displayName,
            style = MaterialTheme.typography.labelLarge,
            modifier = Modifier.padding(top = 6.dp).size(width = 72.dp, height = 32.dp),
        )
    }
}

@Composable
private fun ChipRow(
    options: List<Pair<String, String>>,
    selectedId: String,
    onSelect: (String) -> Unit,
) {
    val spec = LocalThemeSpec.current
    LazyRow(horizontalArrangement = Arrangement.spacedBy(10.dp)) {
        items(options, key = { it.first }) { (id, label) ->
            val sel = id == selectedId
            Box(
                Modifier
                    .clip(RoundedCornerShape(50))
                    .background(if (sel) spec.primary else spec.surfaceVariant)
                    .clickable { onSelect(id) }
                    .padding(horizontal = 18.dp, vertical = 10.dp),
            ) {
                Text(
                    label,
                    color = if (sel) spec.onPrimary else spec.onSurface,
                    style = MaterialTheme.typography.labelLarge,
                )
            }
        }
    }
}

@Composable
private fun ToggleRow(label: String, checked: Boolean, onChange: (Boolean) -> Unit) {
    Row(
        Modifier.fillMaxWidth(),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Text(label, style = MaterialTheme.typography.bodyLarge)
        Switch(checked = checked, onCheckedChange = onChange)
    }
}
