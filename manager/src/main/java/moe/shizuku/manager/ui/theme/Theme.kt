package moe.shizuku.manager.ui.theme

import android.app.Activity
import android.content.Context
import android.content.ContextWrapper
import androidx.appcompat.app.AppCompatDelegate
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.LocalRippleConfiguration
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MotionScheme
import androidx.compose.material3.RippleConfiguration
import androidx.compose.material.ripple.RippleAlpha
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.dp
import androidx.core.view.WindowInsetsControllerCompat
import moe.shizuku.manager.utils.EnvironmentUtils

/** The indigo seed kept for settings compatibility. */
const val DEFAULT_ACCENT_COLOR = "#3F51B5"

/** Kept for the screens that still branch on the pure black preference. */
val LocalAmoledTheme = staticCompositionLocalOf { false }

/** True on a television. */
val LocalTelevision = staticCompositionLocalOf { false }

/** True on a watch. */
val LocalWatch = staticCompositionLocalOf { false }

/** The logical width a phone layout is written for. A watch is below it, so it is scaled. */
private const val WatchTargetWidthDp = 350f

/** Do not shrink so far that text stops being readable on the smallest watch. */
private const val WatchMinScale = 0.65f

private val TelevisionRipple = RippleConfiguration(
    rippleAlpha = RippleAlpha(
        draggedAlpha = 0.16f,
        focusedAlpha = 0.32f,
        hoveredAlpha = 0.08f,
        pressedAlpha = 0.10f
    )
)

/** Bumped when a theme preference changes so the theme re-reads the prefs. */
object ThemeState {
    var version by mutableIntStateOf(0)
        private set

    fun refresh() {
        version++
    }
}

@Composable
fun ShizukuTheme(content: @Composable () -> Unit) {
    ThemeState.version

    val configuration = LocalConfiguration.current
    val inheritedDensity = LocalDensity.current
    val alreadyWatch = LocalWatch.current
    val watch = remember { EnvironmentUtils.isWatch() }
    val densityScale = if (watch && !alreadyWatch && configuration.screenWidthDp > 0) {
        (configuration.screenWidthDp / WatchTargetWidthDp).coerceIn(WatchMinScale, 1f)
    } else {
        1f
    }
    val density = if (densityScale == 1f) {
        inheritedDensity
    } else {
        Density(inheritedDensity.density * densityScale, inheritedDensity.fontScale)
    }

    // Kitsu Next is always the dark midnight-glass interface.
    val darkTheme = true

    val view = LocalView.current
    if (!view.isInEditMode) {
        LaunchedEffect(darkTheme) {
            val window = view.context.findActivity()?.window ?: return@LaunchedEffect
            WindowInsetsControllerCompat(window, window.decorView).apply {
                isAppearanceLightStatusBars = false
                isAppearanceLightNavigationBars = false
            }
        }
    }

    val television = remember { EnvironmentUtils.isTelevision() }

    CompositionLocalProvider(
        LocalDensity provides density,
        LocalWatch provides (alreadyWatch || watch),
        LocalAmoledTheme provides false,
        LocalTelevision provides television,
        LocalRippleConfiguration provides
            if (television) TelevisionRipple else LocalRippleConfiguration.current
    ) {
        MaterialTheme(
            colorScheme = KitsuColorScheme,
            typography = KitsuTypography,
            shapes = androidx.compose.material3.Shapes(
                extraSmall = androidx.compose.foundation.shape.RoundedCornerShape(10.dp),
                small = androidx.compose.foundation.shape.RoundedCornerShape(16.dp),
                medium = androidx.compose.foundation.shape.RoundedCornerShape(22.dp),
                large = KitsuCardShape,
                extraLarge = androidx.compose.foundation.shape.RoundedCornerShape(36.dp)
            ),
            motionScheme = MotionScheme.expressive()
        ) {
            Box(modifier = Modifier.fillMaxSize()) {
                KitsuBackdrop(modifier = Modifier.fillMaxSize())
                content()
            }
        }
    }
}

private fun Context.findActivity(): Activity? {
    var context: Context = this
    while (context is ContextWrapper) {
        if (context is Activity) return context
        context = context.baseContext
    }
    return context as? Activity
}
