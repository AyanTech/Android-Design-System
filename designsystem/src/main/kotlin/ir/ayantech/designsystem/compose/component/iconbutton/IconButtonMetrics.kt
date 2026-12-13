package ir.ayantech.designsystem.compose.component.iconbutton

import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import ir.ayantech.designsystem.compose.component.button.ButtonSize
import ir.ayantech.designsystem.compose.theme.AyanTheme

internal class IconButtonMetrics(
    val size: Dp,
    val radius: Dp,
    val iconSize: Dp,
    val spinnerSize: Dp,
    val spinnerStroke: Dp,
)

internal fun iconButtonMetrics(theme: AyanTheme, size: ButtonSize): IconButtonMetrics {
    return when (size) {
        ButtonSize.Small -> {
            IconButtonMetrics(
                size = 24.dp,
                radius = theme.radius.radiusMedium,
                iconSize = 16.dp,
                spinnerSize = 13.33.dp,
                spinnerStroke = 1.5.dp,
            )
        }

        ButtonSize.Medium -> {
            paddedIconButtonMetrics(theme, theme.spacing.spaceSmall)
        }

        ButtonSize.Large -> {
            paddedIconButtonMetrics(theme, theme.spacing.spaceMedium)
        }

        ButtonSize.ExtraLarge -> {
            paddedIconButtonMetrics(theme, theme.spacing.spaceLarge)
        }

        ButtonSize.DoubleExtraLarge -> {
            paddedIconButtonMetrics(theme, theme.spacing.spaceXLarge)
        }
    }
}

private fun paddedIconButtonMetrics(theme: AyanTheme, padding: Dp): IconButtonMetrics {
    return IconButtonMetrics(
        size = 24.dp + padding * 2,
        radius = theme.radius.radiusLarge,
        iconSize = 24.dp,
        spinnerSize = 20.dp,
        spinnerStroke = 2.dp,
    )
}
