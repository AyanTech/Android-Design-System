package ir.ayantech.designsystem.compose.component.fab

import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import ir.ayantech.designsystem.compose.theme.AyanTheme

internal class FabMetrics(
    val size: Dp,
    val iconSize: Dp,
    val horizontalPadding: Dp,
)

internal fun fabMetrics(theme: AyanTheme, size: AyanFabSize): FabMetrics {
    val spacing = theme.spacing
    return when (size) {
        AyanFabSize.Small -> {
            FabMetrics(40.dp, 24.dp, spacing.spaceXLarge)
        }

        AyanFabSize.Medium -> {
            FabMetrics(80.dp, 28.dp, spacing.space2XLarge)
        }

        AyanFabSize.Large -> {
            FabMetrics(96.dp, 36.dp, spacing.space3XLarge)
        }
    }
}
