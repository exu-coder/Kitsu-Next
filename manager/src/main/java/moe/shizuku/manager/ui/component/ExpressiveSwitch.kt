package moe.shizuku.manager.ui.component

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.spring
import androidx.compose.animation.core.Spring
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.selection.toggleable
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.SwitchColors
import androidx.compose.material3.SwitchDefaults
import androidx.compose.material3.ripple
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.clip
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.lerp
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.disabled
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.dp
import moe.shizuku.manager.ui.theme.LocalTelevision

/**
 * The switch used everywhere in Kitsu Next.
 *
 * A glowing electric-blue pill when on and a dark glass pill when off, with a soft white
 * thumb and a tiny check or minus mark. Drawn by hand so the gradient, rim light and glow
 * match the rest of the glass interface instead of the stock Material switch.
 */
@Composable
fun ExpressiveSwitch(
    checked: Boolean,
    onCheckedChange: ((Boolean) -> Unit)?,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    focusableWhenDisabled: Boolean = false,
    @Suppress("UNUSED_PARAMETER") colors: SwitchColors = SwitchDefaults.colors()
) {
    val steadyFocus = focusableWhenDisabled && onCheckedChange != null && LocalTelevision.current
    val toggle = when {
        steadyFocus -> {
            val interactions = remember { MutableInteractionSource() }
            Modifier
                .clip(CircleShape)
                .toggleable(
                    value = checked,
                    interactionSource = interactions,
                    indication = ripple(),
                    role = Role.Switch,
                    onValueChange = { if (enabled) onCheckedChange?.invoke(it) }
                )
                .semantics { if (!enabled) disabled() }
        }
        onCheckedChange != null -> {
            Modifier
                .clip(CircleShape)
                .toggleable(
                    value = checked,
                    enabled = enabled,
                    role = Role.Switch,
                    onValueChange = onCheckedChange
                )
        }
        else -> Modifier
    }
    val progress by animateFloatAsState(
        targetValue = if (checked) 1f else 0f,
        animationSpec = spring(dampingRatio = Spring.DampingRatioLowBouncy, stiffness = Spring.StiffnessMediumLow),
        label = "kitsuSwitch"
    )

    Box(
        modifier = modifier
            .size(width = 56.dp, height = 34.dp)
            .then(toggle)
            .alpha(if (enabled) 1f else 0.4f)
    ) {
        Canvas(modifier = Modifier.matchParentSize()) {
            val w = size.width
            val h = size.height
            val inset = 3.dp.toPx()
            val trackW = w - inset * 2
            val trackH = h - inset * 2
            val radius = CornerRadius(trackH / 2f)

            // Outer glow when on.
            if (progress > 0.01f) {
                drawRoundRect(
                    color = Color(0xFF2F7DFF).copy(alpha = 0.30f * progress),
                    topLeft = Offset(inset - 1.dp.toPx(), inset - 1.dp.toPx()),
                    size = Size(trackW + 2.dp.toPx(), trackH + 2.dp.toPx()),
                    cornerRadius = CornerRadius((trackH + 2.dp.toPx()) / 2f)
                )
            }

            // Track fill.
            val trackBrush = Brush.horizontalGradient(
                colors = listOf(
                    lerp(Color(0xFF1A2740), Color(0xFF3B8CFF), progress),
                    Color(0xFF0B1424)
                ),
                startX = inset,
                endX = inset + trackW
            )
            drawRoundRect(
                brush = trackBrush,
                topLeft = Offset(inset, inset),
                size = Size(trackW, trackH),
                cornerRadius = radius
            )
            if (progress > 0.01f) {
                drawRoundRect(
                    brush = Brush.horizontalGradient(
                        colors = listOf(
                            Color(0xFF65B0FF).copy(alpha = progress),
                            Color(0xFF2D7DFF).copy(alpha = progress),
                            Color(0xFF0B46E2).copy(alpha = progress)
                        ),
                        startX = inset,
                        endX = inset + trackW
                    ),
                    topLeft = Offset(inset, inset),
                    size = Size(trackW, trackH),
                    cornerRadius = radius
                )
                // Glass highlight along the top half of the on-track.
                drawRoundRect(
                    brush = Brush.verticalGradient(
                        colors = listOf(
                            Color.White.copy(alpha = 0.28f * progress),
                            Color.Transparent
                        ),
                        startY = inset,
                        endY = inset + trackH
                    ),
                    topLeft = Offset(inset, inset),
                    size = Size(trackW, trackH),
                    cornerRadius = radius
                )
            }

            // Rim light.
            drawRoundRect(
                color = lerp(Color(0xFF4C5D78), Color(0xFF6FB4FF), progress).copy(alpha = 0.78f),
                topLeft = Offset(inset, inset),
                size = Size(trackW, trackH),
                cornerRadius = radius,
                style = Stroke(width = 1.2.dp.toPx())
            )

            // Thumb.
            val thumbR = trackH / 2f - 2.2.dp.toPx()
            val startX = inset + trackH / 2f
            val endX = inset + trackW - trackH / 2f
            val cx = startX + (endX - startX) * progress
            val cy = h / 2f

            // Thumb shadow.
            drawCircle(
                color = Color(0x66000000),
                radius = thumbR + 0.5.dp.toPx(),
                center = Offset(cx, cy + 1.2.dp.toPx())
            )
            // Thumb glow when on.
            if (progress > 0.01f) {
                drawCircle(
                    color = Color(0xFFBBDCFF).copy(alpha = 0.45f * progress),
                    radius = thumbR + 2.dp.toPx(),
                    center = Offset(cx, cy)
                )
            }
            drawCircle(
                brush = Brush.verticalGradient(
                    colors = listOf(Color(0xFFFFFFFF), Color(0xFFD7E5FA)),
                    startY = cy - thumbR,
                    endY = cy + thumbR
                ),
                radius = thumbR,
                center = Offset(cx, cy)
            )
            drawCircle(
                color = Color(0x55060710),
                radius = thumbR,
                center = Offset(cx, cy),
                style = Stroke(width = 0.8.dp.toPx())
            )

            // Small mark in the thumb: a check when on, a dash when off.
            if (progress > 0.5f) {
                val mark = Path().apply {
                    moveTo(cx - thumbR * 0.42f, cy + thumbR * 0.02f)
                    lineTo(cx - thumbR * 0.10f, cy + thumbR * 0.34f)
                    lineTo(cx + thumbR * 0.46f, cy - thumbR * 0.32f)
                }
                drawPath(
                    path = mark,
                    color = Color(0xFF1757D6),
                    style = Stroke(
                        width = 1.9.dp.toPx(),
                        cap = StrokeCap.Round,
                        join = StrokeJoin.Round
                    )
                )
            } else {
                drawLine(
                    color = Color(0xCC56637A),
                    start = Offset(cx - thumbR * 0.38f, cy),
                    end = Offset(cx + thumbR * 0.38f, cy),
                    strokeWidth = 1.8.dp.toPx(),
                    cap = StrokeCap.Round
                )
            }
        }
    }
}
