package ir.ayantech.designsystem.compose.component.button

import androidx.compose.foundation.BorderStroke
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import ir.ayantech.designsystem.compose.internal.button.resolveButtonColors
import ir.ayantech.designsystem.compose.theme.AyanTheme

internal enum class ButtonState {
    Enabled,
    Hovered,
    Focused,
    Pressed,
    Disabled,
    Loading,
}

internal class ButtonAppearance(
    val container: Color,
    val label: Color,
    val icon: Color,
    val spinner: Color,
    val border: BorderStroke? = null,
)

internal fun resolveButtonState(
    status: AyanButtonStatus,
    tone: AyanButtonTone,
    pressed: Boolean,
    focused: Boolean,
    hovered: Boolean,
): ButtonState {
    return when {
        status == AyanButtonStatus.Loading && tone == AyanButtonTone.Primary -> {
            ButtonState.Loading
        }

        status != AyanButtonStatus.Ready -> {
            ButtonState.Disabled
        }

        pressed -> {
            ButtonState.Pressed
        }

        focused -> {
            ButtonState.Focused
        }

        hovered -> {
            ButtonState.Hovered
        }

        else -> {
            ButtonState.Enabled
        }
    }
}

internal fun resolveButtonAppearance(
    theme: AyanTheme,
    style: AyanButtonStyle,
    tone: AyanButtonTone,
    size: AyanButtonSize,
    state: ButtonState,
): ButtonAppearance {
    val colors = resolveButtonColors(theme, style, tone, state)
    val border = resolveButtonBorder(style, size, state, colors.borderColor)
    return ButtonAppearance(
        container = colors.container,
        label = colors.label,
        icon = colors.icon,
        spinner = colors.spinner,
        border = border,
    )
}

private fun resolveButtonBorder(
    style: AyanButtonStyle,
    size: AyanButtonSize,
    state: ButtonState,
    color: Color?,
): BorderStroke? {
    if (color == null) {
        return null
    }
    if (state == ButtonState.Disabled) {
        return BorderStroke(1.dp, color)
    }

    val pressedOrLoading = state == ButtonState.Pressed || state == ButtonState.Loading
    val thickBorderWidth = if (size == AyanButtonSize.Small) {
        1.dp
    } else {
        2.dp
    }
    return when (style) {
        AyanButtonStyle.Filled if pressedOrLoading -> {
            BorderStroke(thickBorderWidth, color)
        }
        AyanButtonStyle.Outlined -> {
            val width = when {
                state == ButtonState.Focused -> {
                    2.dp
                }

                pressedOrLoading -> {
                    thickBorderWidth
                }

                else -> {
                    1.dp
                }
            }
            BorderStroke(width, color)
        }
        else -> {
            null
        }
    }
}
