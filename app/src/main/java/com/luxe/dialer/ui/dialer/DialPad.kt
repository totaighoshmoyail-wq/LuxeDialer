package com.luxe.dialer.ui.dialer

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.scale
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Shape
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.luxe.dialer.theme.DialPadStyle
import com.luxe.dialer.theme.KeyFill
import com.luxe.dialer.theme.KeyShape
import com.luxe.dialer.theme.LocalThemeSpec
import com.luxe.dialer.ui.components.PolygonShape

private data class DialKey(val digit: String, val letters: String)

private val KEYS = listOf(
    DialKey("1", ""), DialKey("2", "ABC"), DialKey("3", "DEF"),
    DialKey("4", "GHI"), DialKey("5", "JKL"), DialKey("6", "MNO"),
    DialKey("7", "PQRS"), DialKey("8", "TUV"), DialKey("9", "WXYZ"),
    DialKey("*", ""), DialKey("0", "+"), DialKey("#", ""),
)

/**
 * The single, style-driven dial pad. Its whole appearance is a function of
 * [style] — so all 10 [DialPadStyle]s render through this one composable.
 */
@Composable
fun DialPad(
    style: DialPadStyle,
    onDigit: (String) -> Unit,
    modifier: Modifier = Modifier,
) {
    Column(
        modifier = modifier.fillMaxWidth().padding(horizontal = 24.dp),
        verticalArrangement = Arrangement.spacedBy(style.gapDp.dp),
    ) {
        KEYS.chunked(3).forEach { row ->
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                row.forEach { key ->
                    DialKeyButton(key = key, style = style, onDigit = onDigit)
                }
            }
        }
    }
}

@Composable
private fun DialKeyButton(key: DialKey, style: DialPadStyle, onDigit: (String) -> Unit) {
    val spec = LocalThemeSpec.current
    val interaction = remember { MutableInteractionSource() }
    val pressed by interaction.collectIsPressedAsState()
    val scale by animateFloatAsState(if (pressed) style.pressScale else 1f, label = "press")

    val shape: Shape = when (style.shape) {
        KeyShape.CIRCLE -> CircleShape
        KeyShape.PILL -> RoundedCornerShape(50)
        KeyShape.ROUNDED_SQUARE -> RoundedCornerShape(percent = style.cornerPercent.coerceAtMost(45))
        KeyShape.SQUIRCLE -> RoundedCornerShape(percent = style.cornerPercent)
        KeyShape.HEXAGON -> PolygonShape(6, rotationDeg = 90f)
        KeyShape.DIAMOND -> PolygonShape(4, rotationDeg = 45f)
    }

    var box = Modifier
        .size(style.keySizeDp.dp)
        .scale(scale)
        .clip(shape)

    box = when (style.fill) {
        KeyFill.SOLID -> box.background(spec.surfaceVariant)
        KeyFill.OUTLINE -> box.border(BorderStroke(1.5.dp, spec.outline), shape)
        KeyFill.GLASS -> box.background(spec.surface.copy(alpha = 0.45f))
            .border(BorderStroke(1.dp, spec.onSurface.copy(alpha = 0.12f)), shape)
        KeyFill.GRADIENT -> box.background(Brush.linearGradient(listOf(spec.primary.copy(alpha = 0.85f), spec.secondary.copy(alpha = 0.85f))))
        KeyFill.GLOW -> box.shadow(14.dp, shape, ambientColor = spec.primary, spotColor = spec.primary)
            .background(spec.surface).border(BorderStroke(1.dp, spec.primary), shape)
        KeyFill.ELEVATED -> box.shadow(6.dp, shape).background(spec.surface)
        KeyFill.GOLD_RING -> box.border(BorderStroke(2.dp, spec.accent), shape).background(spec.surface)
    }

    Box(
        modifier = box.clickableKey(interaction) { onDigit(key.digit) },
        contentAlignment = Alignment.Center,
    ) {
        val digitColor: Color =
            if (style.useAccentDigits) spec.accent
            else if (style.fill == KeyFill.GRADIENT) spec.onPrimary
            else spec.onSurface
        Column(horizontalAlignment = Alignment.CenterHorizontally) {
            Text(
                text = key.digit,
                color = digitColor,
                fontSize = 26.sp,
                fontWeight = FontWeight.Medium,
                textAlign = TextAlign.Center,
            )
            if (style.showLetters && key.letters.isNotEmpty()) {
                Text(
                    text = key.letters,
                    color = spec.onSurfaceVariant,
                    fontSize = 9.sp,
                    letterSpacing = 1.sp,
                )
            }
        }
    }
}

/** Ripple-free clickable so custom fills stay crisp. */
private fun Modifier.clickableKey(
    interaction: MutableInteractionSource,
    onClick: () -> Unit,
): Modifier = this.clickable(
    interactionSource = interaction,
    indication = null,
    onClick = onClick,
)
