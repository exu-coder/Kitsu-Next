package moe.shizuku.manager.ui.component

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import moe.shizuku.manager.ui.theme.Kitsu
import moe.shizuku.manager.ui.theme.KitsuBlueButtonBrush
import moe.shizuku.manager.ui.theme.KitsuQuietButtonBrush

private val PillBorder = Brush.verticalGradient(
    listOf(Color(0xCCB9D9FF), Color(0x555A83C8), Color(0x776E9BE8))
)

/** The glowing electric-blue pill: the action the screen is asking for. */
@Composable
fun PillButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    content: @Composable RowScope.() -> Unit
) {
    Button(
        onClick = onClick,
        modifier = modifier
            .clip(CircleShape)
            .background(KitsuBlueButtonBrush)
            .border(1.dp, PillBorder, CircleShape),
        enabled = enabled,
        shape = CircleShape,
        contentPadding = PillPadding,
        colors = ButtonDefaults.buttonColors(
            containerColor = Color.Transparent,
            contentColor = Color.White,
            disabledContainerColor = Color.Transparent,
            disabledContentColor = Color.White.copy(alpha = 0.5f)
        ),
        content = content
    )
}

/** The dark frosted-glass pill: every other action. */
@Composable
fun PillButtonQuiet(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    colors: ButtonColors = ButtonDefaults.buttonColors(
        containerColor = Color.Transparent,
        contentColor = Kitsu.TextPrimary,
        disabledContainerColor = Color.Transparent,
        disabledContentColor = Kitsu.TextPrimary.copy(alpha = 0.45f)
    ),
    content: @Composable RowScope.() -> Unit
) {
    Button(
        onClick = onClick,
        modifier = modifier
            .clip(CircleShape)
            .background(KitsuQuietButtonBrush)
            .border(1.dp, PillBorder, CircleShape),
        enabled = enabled,
        shape = CircleShape,
        colors = colors,
        contentPadding = PillPadding,
        content = content
    )
}

private val PillPadding = PaddingValues(horizontal = 18.dp, vertical = 9.dp)

/** The three tones a glass action pill can wear. */
enum class PillTone { Blue, Danger, Quiet }

/**
 * A curved glass action pill in one of the Kitsu tones: electric blue for the main action,
 * rose glass for Stop, and dark glass for everything else.
 */
@Composable
fun GlassPillButton(
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
    enabled: Boolean = true,
    tone: PillTone = PillTone.Quiet,
    content: @Composable RowScope.() -> Unit
) {
    val fill = when (tone) {
        PillTone.Blue -> KitsuBlueButtonBrush
        PillTone.Danger -> moe.shizuku.manager.ui.theme.KitsuDangerButtonBrush
        PillTone.Quiet -> KitsuQuietButtonBrush
    }
    val rim = when (tone) {
        PillTone.Blue -> Brush.verticalGradient(listOf(Color(0xE6D4E8FF), Color(0x8878AEFF), Color(0xAA2F7DFF)))
        PillTone.Danger -> Brush.verticalGradient(listOf(Color(0xCCFFC7D2), Color(0x779A5264), Color(0x99753A4B)))
        PillTone.Quiet -> PillBorder
    }
    val textColor = when (tone) {
        PillTone.Danger -> Kitsu.RedText
        else -> Color.White
    }
    Button(
        onClick = onClick,
        modifier = modifier
            .clip(CircleShape)
            .background(fill)
            .border(1.dp, rim, CircleShape),
        enabled = enabled,
        shape = CircleShape,
        colors = ButtonDefaults.buttonColors(
            containerColor = Color.Transparent,
            contentColor = textColor,
            disabledContainerColor = Color.Transparent,
            disabledContentColor = textColor.copy(alpha = 0.42f)
        ),
        contentPadding = PaddingValues(horizontal = 12.dp, vertical = 8.dp),
        content = content
    )
}
