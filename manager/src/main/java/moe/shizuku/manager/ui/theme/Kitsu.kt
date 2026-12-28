package moe.shizuku.manager.ui.theme

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.Typography
import androidx.compose.material3.darkColorScheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import moe.shizuku.manager.R

/**
 * Kitsu Next design language: a deep midnight-blue canvas with glowing glassy ribbons,
 * frosted glass cards, electric-blue accents and a single high-contrast serif face.
 */
object Kitsu {
    // Core palette
    val Ink = Color(0xFF02050B)
    val Navy = Color(0xFF050C18)
    val CardTop = Color(0xFF13253F)
    val CardMid = Color(0xFF0A1527)
    val CardBottom = Color(0xFF060E1B)
    val TextPrimary = Color(0xFFF4F8FF)
    val TextSecondary = Color(0xFFA9B9D2)
    val TextTertiary = Color(0xFF7E91AE)
    val Blue = Color(0xFF3B8CFF)
    val BlueBright = Color(0xFF6FB2FF)
    val BlueDeep = Color(0xFF0A44E0)
    val BlueGlow = Color(0xFF2F7DFF)
    val Ice = Color(0xFFCFE2FF)
    val BorderBright = Color(0xFFA9CCFF)
    val BorderDim = Color(0xFF3E63A6)
    val Divider = Color(0x33A9C4FF)
    val Green = Color(0xFF4FAE7C)
    val GreenSurface = Color(0xFF173D2B)
    val RedSurface = Color(0xFF4A1A28)
    val RedBorder = Color(0xFFC56B7E)
    val RedText = Color(0xFFFFDCE3)
}

/** Playfair Display, the one font the whole interface is set in. */
val KitsuFont = FontFamily(
    Font(R.font.playfair_regular, FontWeight.Normal, FontStyle.Normal),
    Font(R.font.playfair_medium, FontWeight.Medium, FontStyle.Normal),
    Font(R.font.playfair_semibold, FontWeight.SemiBold, FontStyle.Normal),
    Font(R.font.playfair_bold, FontWeight.Bold, FontStyle.Normal),
    Font(R.font.playfair_extrabold, FontWeight.ExtraBold, FontStyle.Normal),
    Font(R.font.playfair_italic, FontWeight.Normal, FontStyle.Italic),
    Font(R.font.playfair_semibolditalic, FontWeight.SemiBold, FontStyle.Italic),
)

private fun style(
    size: Int,
    lineHeight: Int,
    weight: FontWeight,
    letterSpacing: Float = 0f,
    align: TextAlign = TextAlign.Unspecified
) = TextStyle(
    fontFamily = KitsuFont,
    fontWeight = weight,
    fontSize = size.sp,
    lineHeight = lineHeight.sp,
    letterSpacing = letterSpacing.sp,
    textAlign = align
)

val KitsuTypography = Typography(
    displayLarge = style(46, 54, FontWeight.Normal),
    displayMedium = style(40, 48, FontWeight.Normal),
    displaySmall = style(36, 44, FontWeight.Normal),
    headlineLarge = style(32, 40, FontWeight.Medium),
    headlineMedium = style(28, 36, FontWeight.Normal),
    headlineSmall = style(24, 32, FontWeight.Medium),
    titleLarge = style(23, 30, FontWeight.Medium),
    titleMedium = style(19, 26, FontWeight.Normal),
    titleSmall = style(16, 23, FontWeight.Medium),
    bodyLarge = style(17, 24, FontWeight.Normal),
    bodyMedium = style(14, 20, FontWeight.Normal),
    bodySmall = style(12, 18, FontWeight.Normal),
    labelLarge = style(15, 20, FontWeight.Medium),
    labelMedium = style(13, 18, FontWeight.Medium),
    labelSmall = style(12, 16, FontWeight.Medium),
)

val KitsuColorScheme = darkColorScheme(
    primary = Color(0xFF5AA2FF),
    onPrimary = Color(0xFF041128),
    primaryContainer = Color(0xFF1A3B6E),
    onPrimaryContainer = Color(0xFFD9E9FF),
    inversePrimary = Color(0xFF1B5BD6),
    secondary = Color(0xFF7DB5FF),
    onSecondary = Color(0xFF05142E),
    secondaryContainer = Color(0xFF1B3560),
    onSecondaryContainer = Color(0xFFE4F0FF),
    tertiary = Color(0xFF8FC2FF),
    onTertiary = Color(0xFF04152B),
    tertiaryContainer = Color(0xFF143258),
    onTertiaryContainer = Color(0xFFD9EBFF),
    background = Kitsu.Ink,
    onBackground = Kitsu.TextPrimary,
    surface = Color(0xFF050B16),
    onSurface = Kitsu.TextPrimary,
    surfaceVariant = Color(0xFF101D32),
    onSurfaceVariant = Kitsu.TextSecondary,
    surfaceTint = Color(0xFF4C95FF),
    inverseSurface = Color(0xFFE6EEFA),
    inverseOnSurface = Color(0xFF0A1322),
    error = Color(0xFFFF6B7A),
    onError = Color(0xFF3A0710),
    errorContainer = Color(0xFF3B1420),
    onErrorContainer = Color(0xFFFFD9DE),
    outline = Color(0xFF5E7BA8),
    outlineVariant = Color(0xFF263B5E),
    scrim = Color(0xFF000000),
    surfaceBright = Color(0xFF223C66),
    surfaceContainer = Color(0xFF0A1527),
    surfaceContainerHigh = Color(0xFF0D1B31),
    surfaceContainerHighest = Color(0xFF12233E),
    surfaceContainerLow = Color(0xFF07111F),
    surfaceContainerLowest = Color(0xFF040A14),
    surfaceDim = Color(0xFF02050B),
)

val KitsuCardShape = RoundedCornerShape(28.dp)
val KitsuTileShape = RoundedCornerShape(16.dp)
val KitsuPillShape = CircleShape

/** Frosted glass card: translucent midnight gradient, bright blue rim and a soft outer glow. */
fun Modifier.kitsuGlass(
    shape: androidx.compose.ui.graphics.Shape = KitsuCardShape,
    glow: Boolean = true
): Modifier {
    val base = this
        .then(
            if (glow) {
                Modifier.shadow(
                    elevation = 12.dp,
                    shape = shape,
                    clip = false,
                    ambientColor = Kitsu.BlueGlow.copy(alpha = 0.32f),
                    spotColor = Kitsu.BlueGlow.copy(alpha = 0.42f)
                )
            } else Modifier
        )
        .clip(shape)
        .background(
            Brush.verticalGradient(
                0f to Color(0xA8162B4B),
                0.45f to Color(0x990B1628),
                1f to Color(0xB8060D18)
            )
        )
    return base.border(
        width = 1.2.dp,
        brush = Brush.linearGradient(
            0f to Color(0xCCAFD0FF),
            0.28f to Color(0x554B7BC9),
            0.62f to Color(0x664478CE),
            1f to Color(0x7799C3FF)
        ),
        shape = shape
    )
}

/** An icon sitting on its own glowing blue glass tile. */
@Composable
fun GlassIconPlate(
    icon: ImageVector,
    modifier: Modifier = Modifier,
    size: Dp = 50.dp,
    iconSize: Dp = 25.dp,
    tint: Color = Color(0xFFEEF5FF)
) {
    Box(
        modifier = modifier
            .size(size)
            .shadow(
                elevation = 8.dp,
                shape = KitsuTileShape,
                clip = false,
                ambientColor = Kitsu.BlueGlow.copy(alpha = 0.6f),
                spotColor = Kitsu.BlueGlow.copy(alpha = 0.6f)
            )
            .clip(KitsuTileShape)
            .background(
                Brush.verticalGradient(
                    listOf(
                        Color(0xFF2B508A),
                        Color(0xFF14305C),
                        Color(0xFF0A1C3A)
                    )
                )
            )
            .border(
                width = 1.dp,
                brush = Brush.verticalGradient(
                    listOf(Color(0xCCBFDBFF), Color(0x334E82D6))
                ),
                shape = KitsuTileShape
            ),
        contentAlignment = Alignment.Center
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = tint,
            modifier = Modifier.size(iconSize)
        )
    }
}

/** Electric blue primary action fill. */
val KitsuBlueButtonBrush = Brush.verticalGradient(
    0f to Color(0xFF57A4FF),
    0.5f to Color(0xFF2A78FF),
    1f to Color(0xFF0B46E2)
)

/** Dark glass action fill. */
val KitsuQuietButtonBrush = Brush.verticalGradient(
    0f to Color(0xE61A2A45),
    0.5f to Color(0xD90D192D),
    1f to Color(0xE6070F1E)
)

/** Stop / destructive action fill. */
val KitsuDangerButtonBrush = Brush.verticalGradient(
    0f to Color(0xE64E2030),
    0.5f to Color(0xD83A1522),
    1f to Color(0xE62A0E19)
)

/** Large serif page title with optional actions on the right. */
@Composable
fun KitsuPageHeader(
    title: String,
    modifier: Modifier = Modifier,
    subtitle: String? = null,
    onBack: (() -> Unit)? = null,
    actions: @Composable RowScope.() -> Unit = {}
) {
    Row(
        modifier = modifier
            .fillMaxWidth()
            .padding(start = 22.dp, end = 18.dp, top = 16.dp, bottom = 6.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp)
    ) {
        if (onBack != null) {
            Box(
                modifier = Modifier
                    .size(42.dp)
                    .clip(CircleShape)
                    .background(Color(0x99203256))
                    .border(1.dp, Color(0x77A9CCFF), CircleShape)
                    .clickable(onClick = onBack),
                contentAlignment = Alignment.Center
            ) {
                Icon(
                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                    contentDescription = null,
                    tint = Kitsu.TextPrimary,
                    modifier = Modifier.size(22.dp)
                )
            }
        }
        androidx.compose.foundation.layout.Column(modifier = Modifier.weight(1f)) {
            Text(
                text = title,
                style = MaterialTheme.typography.displaySmall.copy(
                    fontWeight = FontWeight.Normal,
                    fontSize = 36.sp,
                    lineHeight = 43.sp
                ),
                color = Kitsu.TextPrimary,
                maxLines = 1
            )
            if (subtitle != null) {
                Text(
                    text = subtitle,
                    style = MaterialTheme.typography.bodyMedium,
                    color = Kitsu.TextSecondary
                )
            }
        }
        Row(
            horizontalArrangement = Arrangement.spacedBy(10.dp),
            verticalAlignment = Alignment.CenterVertically,
            content = actions
        )
    }
}

/**
 * Full-screen background: black-navy with large glassy blue ribbon waves.
 * Drawn procedurally so it stays sharp at any resolution and adds no image to the APK.
 */
@Composable
fun KitsuBackdrop(modifier: Modifier = Modifier) {
    Canvas(modifier = modifier.fillMaxSize()) {
        val w = size.width
        val h = size.height

        drawRect(
            brush = Brush.verticalGradient(
                0f to Color(0xFF000205),
                0.35f to Color(0xFF020917),
                0.7f to Color(0xFF010710),
                1f to Color(0xFF000308)
            )
        )

        // Wide ambient blue light pools.
        drawRect(
            brush = Brush.radialGradient(
                colors = listOf(
                    Color(0xD91F66F0),
                    Color(0x661341A6),
                    Color(0x22102F72),
                    Color.Transparent
                ),
                center = Offset(w * 0.94f, h * 0.11f),
                radius = w * 0.95f
            )
        )
        drawRect(
            brush = Brush.radialGradient(
                colors = listOf(
                    Color(0xB3256BE0),
                    Color(0x55143F9E),
                    Color.Transparent
                ),
                center = Offset(w * 1.04f, h * 0.36f),
                radius = w * 0.62f
            )
        )
        drawRect(
            brush = Brush.radialGradient(
                colors = listOf(
                    Color(0xC21A5AD0),
                    Color(0x4D123B8C),
                    Color.Transparent
                ),
                center = Offset(w * 0.0f, h * 0.94f),
                radius = w * 0.85f
            )
        )
        drawRect(
            brush = Brush.radialGradient(
                colors = listOf(
                    Color(0x99205FCF),
                    Color(0x4010338A),
                    Color.Transparent
                ),
                center = Offset(w * 0.88f, h * 0.82f),
                radius = w * 0.5f
            )
        )

        // ---- Glassy ribbon 1: the broad S-wave across the top. ----
        val waveTop = Path().apply {
            moveTo(-0.08f * w, 0.055f * h)
            cubicTo(0.16f * w, -0.02f * h, 0.30f * w, 0.145f * h, 0.48f * w, 0.13f * h)
            cubicTo(0.68f * w, 0.112f * h, 0.74f * w, 0.012f * h, 1.08f * w, 0.095f * h)
        }
        val waveBody = Path().apply {
            moveTo(-0.08f * w, 0.055f * h)
            cubicTo(0.16f * w, -0.02f * h, 0.30f * w, 0.145f * h, 0.48f * w, 0.13f * h)
            cubicTo(0.68f * w, 0.112f * h, 0.74f * w, 0.012f * h, 1.08f * w, 0.095f * h)
            lineTo(1.08f * w, 0.20f * h)
            cubicTo(0.80f * w, 0.12f * h, 0.72f * w, 0.245f * h, 0.50f * w, 0.25f * h)
            cubicTo(0.28f * w, 0.255f * h, 0.16f * w, 0.085f * h, -0.08f * w, 0.165f * h)
            close()
        }
        drawPath(
            path = waveBody,
            brush = Brush.linearGradient(
                0f to Color(0x661C5BC8),
                0.35f to Color(0x995AA5FF),
                0.62f to Color(0x55246BE0),
                1f to Color(0x882D7CFF),
                start = Offset(0f, 0f),
                end = Offset(w, h * 0.22f)
            )
        )
        glowStroke(
            path = waveTop,
            width = 2.2.dp.toPx(),
            color = Color(0xFF9CCBFF),
            alpha = 0.95f
        )
        glowStroke(waveTop, 22.dp.toPx(), Color(0xFF2E7FFF), 0.16f)
        glowStroke(waveTop, 9.dp.toPx(), Color(0xFF4B96FF), 0.30f)

        // ---- Ribbon 2: sweeping from the top-right corner down toward the centre. ----
        val ribbon2Edge = Path().apply {
            moveTo(1.08f * w, 0.015f * h)
            cubicTo(0.86f * w, 0.075f * h, 0.82f * w, 0.225f * h, 0.66f * w, 0.30f * h)
            cubicTo(0.88f * w, 0.24f * h, 0.94f * w, 0.14f * h, 1.10f * w, 0.17f * h)
        }
        val ribbon2 = Path().apply {
            moveTo(1.08f * w, 0.015f * h)
            cubicTo(0.86f * w, 0.075f * h, 0.82f * w, 0.225f * h, 0.66f * w, 0.30f * h)
            cubicTo(0.88f * w, 0.24f * h, 0.94f * w, 0.14f * h, 1.10f * w, 0.17f * h)
            close()
        }
        drawPath(
            path = ribbon2,
            brush = Brush.linearGradient(
                0f to Color(0xAA2770E8),
                0.5f to Color(0xCC6FB5FF),
                1f to Color(0x77225FCB),
                start = Offset(w * 0.68f, h * 0.30f),
                end = Offset(w, 0f)
            )
        )
        glowStroke(ribbon2Edge, 1.8.dp.toPx(), Color(0xFFB9DBFF), 0.85f)
        glowStroke(ribbon2Edge, 16.dp.toPx(), Color(0xFF3B8CFF), 0.22f)

        // ---- Ribbon 3: a soft vertical fold behind the middle of the page. ----
        val fold = Path().apply {
            moveTo(1.02f * w, 0.42f * h)
            cubicTo(0.82f * w, 0.48f * h, 0.90f * w, 0.60f * h, 0.74f * w, 0.68f * h)
            cubicTo(0.95f * w, 0.63f * h, 1.03f * w, 0.52f * h, 1.10f * w, 0.55f * h)
            close()
        }
        drawPath(
            path = fold,
            brush = Brush.verticalGradient(
                0f to Color(0x661E5ED2),
                0.6f to Color(0xAA5BA4FF),
                1f to Color(0x44215CC6)
            )
        )
        glowStroke(fold, 1.2.dp.toPx(), Color(0x9999C8FF), 0.55f)

        // ---- Ribbon 4: the bright wave rising from the bottom-left corner. ----
        val bottomEdge = Path().apply {
            moveTo(-0.08f * w, 0.79f * h)
            cubicTo(0.10f * w, 0.80f * h, 0.13f * w, 0.94f * h, 0.44f * w, 1.07f * h)
        }
        val bottomBody = Path().apply {
            moveTo(-0.08f * w, 0.79f * h)
            cubicTo(0.10f * w, 0.80f * h, 0.13f * w, 0.94f * h, 0.44f * w, 1.07f * h)
            lineTo(-0.08f * w, 1.07f * h)
            close()
        }
        drawPath(
            path = bottomBody,
            brush = Brush.linearGradient(
                0f to Color(0xCC4D9BFF),
                0.5f to Color(0xAA1E63DE),
                1f to Color(0x44103692),
                start = Offset(0f, h * 0.78f),
                end = Offset(w * 0.4f, h)
            )
        )
        glowStroke(bottomEdge, 2.dp.toPx(), Color(0xFFB5D8FF), 0.9f)
        glowStroke(bottomEdge, 20.dp.toPx(), Color(0xFF2F7FFF), 0.24f)
        glowStroke(bottomEdge, 8.dp.toPx(), Color(0xFF4A96FF), 0.36f)

        // ---- Bottom-right secondary ribbon. ----
        val bottomRight = Path().apply {
            moveTo(1.08f * w, 0.70f * h)
            cubicTo(0.92f * w, 0.76f * h, 0.95f * w, 0.90f * h, 0.72f * w, 1.06f * h)
            lineTo(1.08f * w, 1.06f * h)
            close()
        }
        drawPath(
            path = bottomRight,
            brush = Brush.linearGradient(
                0f to Color(0x33205FCF),
                1f to Color(0xAA4E9BFF),
                start = Offset(w, h * 0.7f),
                end = Offset(w * 0.7f, h)
            )
        )
        glowStroke(bottomRight, 1.2.dp.toPx(), Color(0x889CCBFF), 0.5f)
    }
}

private fun DrawScope.glowStroke(
    path: Path,
    width: Float,
    color: Color,
    alpha: Float
) {
    drawPath(
        path = path,
        color = color.copy(alpha = alpha),
        style = Stroke(width = width, cap = StrokeCap.Round, join = StrokeJoin.Round)
    )
}

/** Transparent app bar colours so the midnight ribbon background shows behind every screen. */
@OptIn(androidx.compose.material3.ExperimentalMaterial3Api::class)
@Composable
fun kitsuTopAppBarColors(): androidx.compose.material3.TopAppBarColors =
    androidx.compose.material3.TopAppBarDefaults.topAppBarColors(
        containerColor = Color.Transparent,
        scrolledContainerColor = Color(0xCC050C18),
        titleContentColor = Kitsu.TextPrimary,
        navigationIconContentColor = Kitsu.TextPrimary,
        actionIconContentColor = Kitsu.TextPrimary
    )
