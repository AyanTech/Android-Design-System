package ir.ayantech.designsystem.compose.component.button

import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import ir.ayantech.designsystem.compose.theme.AyanTheme

internal class ButtonMetrics(
    val height: Dp,
    val radius: Dp,
    val horizontalPadding: Dp,
    val verticalPadding: Dp,
    val labelPadding: Dp,
    val labelStyle: TextStyle,
    val iconSize: Dp,
    val spinnerSize: Dp,
    val spinnerStroke: Dp,
)

internal fun buttonMetrics(theme: AyanTheme, size: AyanButtonSize): ButtonMetrics {
    val spacing = theme.spacing
    val verticalPadding = when (size) {
        AyanButtonSize.Small -> {
            return ButtonMetrics(
                height = 24.dp,
                radius = theme.radius.radiusMedium,
                horizontalPadding = spacing.spaceMedium,
                verticalPadding = spacing.spaceNone,
                labelPadding = spacing.spaceSmall,
                labelStyle = theme.typography.text11Bold,
                iconSize = 16.dp,
                spinnerSize = 13.33.dp,
                spinnerStroke = 1.5.dp,
            )
        }

        AyanButtonSize.Medium -> {
            spacing.spaceSmall
        }

        AyanButtonSize.Large -> {
            spacing.spaceMedium
        }

        AyanButtonSize.ExtraLarge -> {
            spacing.spaceLarge
        }

        AyanButtonSize.DoubleExtraLarge -> {
            spacing.spaceXLarge
        }
    }
    return ButtonMetrics(
        height = 24.dp + verticalPadding * 2,
        radius = theme.radius.radiusLarge,
        horizontalPadding = spacing.spaceXLarge,
        verticalPadding = verticalPadding,
        labelPadding = spacing.spaceMedium,
        labelStyle = theme.typography.text10Bold,
        iconSize = 24.dp,
        spinnerSize = 20.dp,
        spinnerStroke = 2.dp,
    )
}
