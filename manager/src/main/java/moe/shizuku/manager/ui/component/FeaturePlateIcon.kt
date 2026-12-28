package moe.shizuku.manager.ui.component

import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.unit.dp
import moe.shizuku.manager.ui.theme.GlassIconPlate

/**
 * A feature's icon on the glowing blue glass tile used by every list row.
 */
@Composable
fun FeaturePlateIcon(icon: ImageVector, modifier: Modifier = Modifier) {
    GlassIconPlate(icon = icon, modifier = modifier, size = 46.dp, iconSize = 23.dp)
}
