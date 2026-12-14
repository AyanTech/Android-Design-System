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

internal fun buttonMetrics(theme: AyanTheme, size: ButtonSize): ButtonMetrics {
    val space = theme.space
    val verticalPadding = when (size) {
        ButtonSize.Small -> {
            return ButtonMetrics(
                height = 24.dp,
                radius = theme.radius.medium,
                horizontalPadding = space.medium,
                verticalPadding = space.none,
                labelPadding = space.small,
                labelStyle = theme.typography.text11Bold,
                iconSize = 16.dp,
                spinnerSize = 13.33.dp,
                spinnerStroke = 1.5.dp,
            )
        }

        ButtonSize.Medium -> {
            space.small
        }

        ButtonSize.Large -> {
            space.medium
        }

        ButtonSize.ExtraLarge -> {
            space.large
        }

        ButtonSize.DoubleExtraLarge -> {
            space.xLarge
        }
    }
    return ButtonMetrics(
        height = 24.dp + verticalPadding * 2,
        radius = theme.radius.large,
        horizontalPadding = space.xLarge,
        verticalPadding = verticalPadding,
        labelPadding = space.medium,
        labelStyle = theme.typography.text10Bold,
        iconSize = 24.dp,
        spinnerSize = 20.dp,
        spinnerStroke = 2.dp,
    )
}
