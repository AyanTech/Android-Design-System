package ir.ayantech.designsystem.compose.component.iconbutton

import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import ir.ayantech.designsystem.compose.component.button.AyanButtonSize
import ir.ayantech.designsystem.compose.theme.AyanTheme

internal class IconButtonMetrics(
    val size: Dp,
    val radius: Dp,
    val iconSize: Dp,
    val spinnerSize: Dp,
    val spinnerStroke: Dp,
)

internal fun iconButtonMetrics(theme: AyanTheme, size: AyanButtonSize): IconButtonMetrics {
    if (size == AyanButtonSize.Small) {
        return IconButtonMetrics(
            size = 24.dp,
            radius = theme.radius.radiusMedium,
            iconSize = 16.dp,
            spinnerSize = 13.33.dp,
            spinnerStroke = 1.5.dp,
        )
    }

    val padding = when (size) {
        AyanButtonSize.Small -> {
            theme.spacing.spaceNone
        }

        AyanButtonSize.Medium -> {
            theme.spacing.spaceSmall
        }

        AyanButtonSize.Large -> {
            theme.spacing.spaceMedium
        }

        AyanButtonSize.ExtraLarge -> {
            theme.spacing.spaceLarge
        }

        AyanButtonSize.DoubleExtraLarge -> {
            theme.spacing.spaceXLarge
        }
    }
    return IconButtonMetrics(
        size = 24.dp + padding * 2,
        radius = theme.radius.radiusLarge,
        iconSize = 24.dp,
        spinnerSize = 20.dp,
        spinnerStroke = 2.dp,
    )
}
