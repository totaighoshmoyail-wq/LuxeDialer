package com.luxe.dialer.ui.dialer

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.weight
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.Backspace
import androidx.compose.material.icons.filled.Call
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.hilt.navigation.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import com.luxe.dialer.core.util.PhoneNumberUtil
import com.luxe.dialer.theme.LocalThemeSpec

@Composable
fun DialerScreen(viewModel: DialerViewModel = hiltViewModel()) {
    val input by viewModel.input.collectAsStateWithLifecycle()
    val style by viewModel.dialPadStyle.collectAsStateWithLifecycle()
    val spec = LocalThemeSpec.current

    Box(
        Modifier.fillMaxSize().background(Brush.verticalGradient(spec.gradient))
    ) {
        Column(
            modifier = Modifier.fillMaxSize().padding(top = 24.dp, bottom = 24.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Spacer(Modifier.weight(1f))
            Text(
                text = if (input.isEmpty()) "" else PhoneNumberUtil.format(input),
                color = spec.onSurface,
                fontSize = 34.sp,
                textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth().padding(horizontal = 24.dp),
            )
            Spacer(Modifier.weight(1f))

            DialPad(style = style, onDigit = viewModel::onDigit)

            Spacer(Modifier.size(20.dp))

            // Call row: backspace | call | (balance spacer)
            androidx.compose.foundation.layout.Row(
                modifier = Modifier.fillMaxWidth().padding(horizontal = 48.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.SpaceEvenly,
            ) {
                Spacer(Modifier.size(56.dp))
                Surface(
                    onClick = viewModel::placeCall,
                    shape = CircleShape,
                    color = spec.primary,
                    modifier = Modifier.size(68.dp),
                ) {
                    Box(contentAlignment = Alignment.Center) {
                        Icon(Icons.Filled.Call, contentDescription = "Call", tint = spec.onPrimary)
                    }
                }
                IconButton(
                    onClick = viewModel::onBackspace,
                    modifier = Modifier.size(56.dp),
                ) {
                    if (input.isNotEmpty()) {
                        Icon(
                            Icons.AutoMirrored.Filled.Backspace,
                            contentDescription = "Delete",
                            tint = spec.onSurfaceVariant,
                        )
                    }
                }
            }
        }
    }
}
