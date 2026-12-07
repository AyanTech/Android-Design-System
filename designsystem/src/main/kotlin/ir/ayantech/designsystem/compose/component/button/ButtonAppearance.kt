package ir.ayantech.designsystem.compose.component.button

import androidx.compose.foundation.BorderStroke
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import ir.ayantech.designsystem.compose.theme.AyanColors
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
    val colors = theme.colors
    if (state == ButtonState.Disabled) {
        return disabledAppearance(colors, style)
    }

    val palette = buttonPalette(colors, tone)
    val brand = when (tone) {
        AyanButtonTone.Primary -> {
            theme.resolvedPrimaryActionPalette
        }

        AyanButtonTone.Secondary -> {
            theme.resolvedSecondaryActionPalette
        }

        AyanButtonTone.Error -> {
            theme.resolvedErrorActionPalette
        }

        AyanButtonTone.Warning -> {
            theme.resolvedWarningActionPalette
        }

        AyanButtonTone.Success -> {
            theme.resolvedSuccessActionPalette
        }
    }
    val filled = style == AyanButtonStyle.Filled
    val pressed = state == ButtonState.Pressed
    val loading = state == ButtonState.Loading
    val thickBorder = if (size == AyanButtonSize.Small) {
        1.dp
    } else {
        2.dp
    }
    val brandAction = when (state) {
        ButtonState.Hovered -> {
            brand?.hovered
        }

        ButtonState.Focused -> {
            brand?.focused
        }

        ButtonState.Pressed -> {
            brand?.pressed
        }

        ButtonState.Loading -> {
            brand?.loading
        }

        else -> {
            brand?.enabled
        }
    }
    val stateColors = when (state) {
        ButtonState.Hovered -> {
            palette.hovered
        }

        ButtonState.Focused -> {
            palette.focused
        }

        else -> {
            palette.enabled
        }
    }
    val brandForeground = if (pressed || loading) {
        brand?.enabled?.container
    } else {
        brandAction?.container
    }
    val border = when {
        filled && (pressed || loading) -> {
            BorderStroke(thickBorder, colors.borderWhite)
        }

        style == AyanButtonStyle.Outlined -> {
            val width = when {
                state == ButtonState.Focused -> {
                    2.dp
                }

                pressed || loading -> {
                    thickBorder
                }

                else -> {
                    1.dp
                }
            }
            BorderStroke(width, brandForeground ?: stateColors.border)
        }

        else -> {
            null
        }
    }

    if (filled) {
        return ButtonAppearance(
            container = brandAction?.container ?: stateColors.action,
            label = brandAction?.content ?: colors.textOnPrimary,
            icon = brandAction?.content ?: colors.iconWhite,
            spinner = brandAction?.content ?: colors.iconWhite,
            border = border,
        )
    }

    val container = if (pressed) {
        brand?.pressedSubtleContainer ?: palette.pressedSubtle
    } else {
        Color.Transparent
    }
    return ButtonAppearance(
        container = container,
        label = brandForeground ?: stateColors.text,
        icon = brandForeground ?: stateColors.icon,
        spinner = brandForeground ?: palette.enabled.icon,
        border = border,
    )
}

private fun disabledAppearance(colors: AyanColors, style: AyanButtonStyle): ButtonAppearance {
    return when (style) {
        AyanButtonStyle.Filled -> {
            ButtonAppearance(
                container = colors.actionDisabled,
                label = colors.textOnDisabled,
                icon = colors.iconOnDisabled,
                spinner = Color.Transparent,
                border = BorderStroke(1.dp, colors.borderGray2),
            )
        }

        AyanButtonStyle.Outlined -> {
            ButtonAppearance(
                container = Color.Transparent,
                label = colors.textDisabled,
                icon = colors.iconDisabled,
                spinner = Color.Transparent,
                border = BorderStroke(1.dp, colors.borderDisabled),
            )
        }

        AyanButtonStyle.Text -> {
            ButtonAppearance(
                container = Color.Transparent,
                label = colors.textDisabled,
                icon = colors.iconDisabled,
                spinner = Color.Transparent,
            )
        }
    }
}

private class ButtonStateColors(
    val action: Color,
    val text: Color,
    val icon: Color,
    val border: Color,
)

private class ButtonPalette(
    val enabled: ButtonStateColors,
    val hovered: ButtonStateColors,
    val focused: ButtonStateColors,
    val pressedSubtle: Color,
)

private fun buttonPalette(colors: AyanColors, tone: AyanButtonTone): ButtonPalette {
    return when (tone) {
        AyanButtonTone.Primary -> {
            ButtonPalette(
                enabled = ButtonStateColors(
                    action = colors.actionPrimary,
                    text = colors.textPrimary,
                    icon = colors.iconPrimary,
                    border = colors.borderPrimary,
                ),
                hovered = ButtonStateColors(
                    action = colors.actionPrimaryHover,
                    text = colors.textPrimaryHover,
                    icon = colors.iconPrimaryHover,
                    border = colors.borderPrimaryHover,
                ),
                focused = ButtonStateColors(
                    action = colors.actionPrimaryFocused,
                    text = colors.textPrimaryFocused,
                    icon = colors.iconPrimaryFocused,
                    border = colors.borderPrimaryFocused,
                ),
                pressedSubtle = colors.actionPrimaryPressed,
            )
        }

        AyanButtonTone.Secondary -> {
            ButtonPalette(
                enabled = ButtonStateColors(
                    action = colors.actionSecondary,
                    text = colors.textSecondary,
                    icon = colors.iconSecondary,
                    border = colors.borderSecondary,
                ),
                hovered = ButtonStateColors(
                    action = colors.actionSecondaryHover,
                    text = colors.textSecondaryHover,
                    icon = colors.iconSecondaryHover,
                    border = colors.borderSecondaryHover,
                ),
                focused = ButtonStateColors(
                    action = colors.actionSecondaryFocused,
                    text = colors.textSecondaryFocused,
                    icon = colors.iconSecondaryFocused,
                    border = colors.borderSecondaryFocused,
                ),
                pressedSubtle = colors.actionSecondaryPressed,
            )
        }

        AyanButtonTone.Error -> {
            ButtonPalette(
                enabled = ButtonStateColors(
                    action = colors.actionError,
                    text = colors.textError,
                    icon = colors.iconError,
                    border = colors.borderError,
                ),
                hovered = ButtonStateColors(
                    action = colors.actionErrorHover,
                    text = colors.textErrorHover,
                    icon = colors.iconErrorHover,
                    border = colors.borderErrorHover,
                ),
                focused = ButtonStateColors(
                    action = colors.actionErrorFocused,
                    text = colors.textErrorFocused,
                    icon = colors.iconErrorFocused,
                    border = colors.borderErrorFocused,
                ),
                pressedSubtle = colors.actionErrorPressed,
            )
        }

        AyanButtonTone.Warning -> {
            ButtonPalette(
                enabled = ButtonStateColors(
                    action = colors.actionWarning,
                    text = colors.textWarning,
                    icon = colors.iconWarning,
                    border = colors.borderWarning,
                ),
                hovered = ButtonStateColors(
                    action = colors.actionWarningHover,
                    text = colors.textWarningHover,
                    icon = colors.iconWarningHover,
                    border = colors.borderWarningHover,
                ),
                focused = ButtonStateColors(
                    action = colors.actionWarningFocused,
                    text = colors.textWarningFocused,
                    icon = colors.iconWarningFocused,
                    border = colors.borderWarningFocused,
                ),
                pressedSubtle = colors.actionWarningPressed,
            )
        }

        AyanButtonTone.Success -> {
            ButtonPalette(
                enabled = ButtonStateColors(
                    action = colors.actionSuccess,
                    text = colors.textSuccess,
                    icon = colors.iconSuccess,
                    border = colors.borderSuccess,
                ),
                hovered = ButtonStateColors(
                    action = colors.actionSuccessHover,
                    text = colors.textSuccessHover,
                    icon = colors.iconSuccessHover,
                    border = colors.borderSuccessHover,
                ),
                focused = ButtonStateColors(
                    action = colors.actionSuccessFocused,
                    text = colors.textSuccessFocused,
                    icon = colors.iconSuccessFocused,
                    border = colors.borderSuccessFocused,
                ),
                pressedSubtle = colors.actionSuccessPressed,
            )
        }
    }
}
