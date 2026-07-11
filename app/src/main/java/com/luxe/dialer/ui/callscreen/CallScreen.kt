package com.luxe.dialer.ui.callscreen

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.CallEnd
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.luxe.dialer.theme.AvatarStyle
import com.luxe.dialer.theme.CallBackground
import com.luxe.dialer.theme.CallScreenStyle
import com.luxe.dialer.theme.ControlLayout
import com.luxe.dialer.theme.LocalThemeSpec
import com.luxe.dialer.ui.components.Avatar

/**
 * The one call screen, driven entirely by [CallScreenStyle]. Used both for the
 * live in-call UI (via OngoingCallActivity) and for previews in Settings.
 */
@Composable
fun CallScreen(
    style: CallScreenStyle,
    callerName: String,
    callerNumber: String,
    isIncoming: Boolean,
    statusText: String,
    onAnswer: () -> Unit,
    onHangup: () -> Unit,
    onReject: () -> Unit,
    modifier: Modifier = Modifier,
) {
    val spec = LocalThemeSpec.current

    val bgModifier = when (style.background) {
        CallBackground.THEME_GRADIENT -> Modifier.background(Brush.verticalGradient(spec.gradient))
        CallBackground.SOLID -> Modifier.background(spec.background)
        CallBackground.RADIAL_GLOW -> Modifier.background(
            Brush.radialGradient(listOf(spec.primary.copy(alpha = 0.28f), spec.background))
        )
        CallBackground.BLURRED_PHOTO -> Modifier.background(
            Brush.verticalGradient(listOf(spec.surfaceVariant, spec.background))
        )
    }

    Box(modifier.fillMaxSize().then(bgModifier)) {
        if (style.showBlurScrim) {
            Box(Modifier.fillMaxSize().background(Color.Black.copy(alpha = 0.18f)))
        }

        Column(
            modifier = Modifier.fillMaxSize().padding(32.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            Spacer(Modifier.size(72.dp))
            Text(statusText.uppercase(), color = spec.onSurfaceVariant, fontSize = 13.sp, letterSpacing = 2.sp)
            Spacer(Modifier.size(28.dp))

            CallerAvatar(style.avatar, callerName)

            Spacer(Modifier.size(24.dp))
            Text(
                callerName.ifBlank { callerNumber },
                color = spec.onSurface,
                fontSize = 30.sp,
                fontWeight = FontWeight.SemiBold,
                textAlign = TextAlign.Center,
            )
            if (callerName.isNotBlank() && callerName != callerNumber) {
                Text(callerNumber, color = spec.onSurfaceVariant, fontSize = 16.sp)
            }

            Spacer(Modifier.weight(1f))

            Controls(
                layout = style.controls,
                isIncoming = isIncoming,
                accent = style.accentControls,
                round = style.roundButtons,
                onAnswer = onAnswer,
                onHangup = onHangup,
                onReject = onReject,
            )
            Spacer(Modifier.size(24.dp))
        }
    }
}

@Composable
private fun CallerAvatar(style: AvatarStyle, name: String) {
    val spec = LocalThemeSpec.current
    when (style) {
        AvatarStyle.CIRCLE -> Avatar(name, null, size = 132.dp)
        AvatarStyle.RING -> Box(contentAlignment = Alignment.Center) {
            Box(
                Modifier.size(156.dp).clip(CircleShape)
                    .border(2.dp, spec.accent, CircleShape)
            )
            Avatar(name, null, size = 132.dp)
        }
        AvatarStyle.FULL_BLEED, AvatarStyle.BLURRED_HERO -> Box(
            Modifier.size(168.dp).clip(CircleShape)
                .background(Brush.radialGradient(listOf(spec.primary, spec.secondary))),
            contentAlignment = Alignment.Center,
        ) { Avatar(name, null, size = 120.dp) }
    }
}

@Composable
private fun Controls(
    layout: ControlLayout,
    isIncoming: Boolean,
    accent: Boolean,
    round: Boolean,
    onAnswer: () -> Unit,
    onHangup: () -> Unit,
    onReject: () -> Unit,
) {
    val spec = LocalThemeSpec.current
    val answerColor = if (accent) spec.accent else Color(0xFF2ECC71)
    val declineColor = spec.error

    val arrangement = when (layout) {
        ControlLayout.CLASSIC_BOTTOM, ControlLayout.FLOATING_PILL -> Arrangement.SpaceEvenly
        ControlLayout.SPLIT_SIDES, ControlLayout.SWIPE_ARC -> Arrangement.SpaceBetween
    }

    Row(
        Modifier.fillMaxWidth().padding(horizontal = 8.dp),
        horizontalArrangement = arrangement,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        if (isIncoming) {
            CallActionButton(Icons.Filled.CallEnd, "Decline", declineColor, round, onReject)
            CallActionButton(Icons.Filled.Call, "Answer", answerColor, round, onAnswer)
        } else {
            Spacer(Modifier.width(1.dp))
            CallActionButton(Icons.Filled.CallEnd, "End", declineColor, round, onHangup)
            Spacer(Modifier.width(1.dp))
        }
    }
}

@Composable
private fun CallActionButton(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    label: String,
    color: Color,
    round: Boolean,
    onClick: () -> Unit,
) {
    val shape = if (round) CircleShape else androidx.compose.foundation.shape.RoundedCornerShape(24.dp)
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Surface(onClick = onClick, shape = shape, color = color, modifier = Modifier.size(72.dp)) {
            Box(contentAlignment = Alignment.Center) {
                Icon(icon, contentDescription = label, tint = Color.White)
            }
        }
        Spacer(Modifier.size(6.dp))
        Text(label, color = LocalThemeSpec.current.onSurfaceVariant, fontSize = 13.sp)
    }
}
