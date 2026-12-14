package ir.ayantech.designsystem.compose.component.fab

import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import ir.ayantech.designsystem.compose.theme.AyanTheme

internal class FabMetrics(
    val size: Dp,
    val iconSize: Dp,
    val horizontalPadding: Dp,
)

internal fun fabMetrics(theme: AyanTheme, size: FabSize): FabMetrics {
    val space = theme.space
    return when (size) {
        FabSize.Small -> {
            FabMetrics(40.dp, 24.dp, space.xLarge)
        }

        FabSize.Medium -> {
            FabMetrics(80.dp, 28.dp, space.x2Large)
        }

        FabSize.Large -> {
            FabMetrics(96.dp, 36.dp, space.x3Large)
        }
    }
}
