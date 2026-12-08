package ir.ayantech.designsystem.compose.component.button

import androidx.compose.foundation.BorderStroke
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import ir.ayantech.designsystem.compose.theme.AyanActionColors
import ir.ayantech.designsystem.compose.theme.AyanActionPalette
import ir.ayantech.designsystem.compose.theme.AyanTheme
import ir.ayantech.designsystem.compose.theme.color.AyanColors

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
    val brand = resolveActionPalette(theme, tone)
    val brandAction = resolveActionColors(brand, state)
    val stateColors = resolveStateColors(palette, state)
    val brandForeground = if (state == ButtonState.Pressed || state == ButtonState.Loading) {
        brand?.enabled?.container
    } else {
        brandAction?.container
    }
    val border = resolveButtonBorder(
        style = style,
        size = size,
        state = state,
        filledBorderColor = colors.border.white,
        outlinedBorderColor = brandForeground ?: stateColors.border,
    )
    return if (style == AyanButtonStyle.Filled) {
        filledAppearance(colors, stateColors, brandAction, border)
    } else {
        unfilledAppearance(palette, stateColors, brand, brandForeground, state, border)
    }
}

private fun resolveActionPalette(theme: AyanTheme, tone: AyanButtonTone): AyanActionPalette? {
    return when (tone) {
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
}

private fun resolveActionColors(palette: AyanActionPalette?, state: ButtonState): AyanActionColors? {
    return when (state) {
        ButtonState.Hovered -> {
            palette?.hovered
        }

        ButtonState.Focused -> {
            palette?.focused
        }

        ButtonState.Pressed -> {
            palette?.pressed
        }

        ButtonState.Loading -> {
            palette?.loading
        }

        else -> {
            palette?.enabled
        }
    }
}

private fun resolveStateColors(palette: ButtonPalette, state: ButtonState): ButtonStateColors {
    return when (state) {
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
}

private fun resolveButtonBorder(
    style: AyanButtonStyle,
    size: AyanButtonSize,
    state: ButtonState,
    filledBorderColor: Color,
    outlinedBorderColor: Color,
): BorderStroke? {
    val pressedOrLoading = state == ButtonState.Pressed || state == ButtonState.Loading
    val thickBorderWidth = if (size == AyanButtonSize.Small) {
        1.dp
    } else {
        2.dp
    }
    return when (style) {
        AyanButtonStyle.Filled if pressedOrLoading -> {
            BorderStroke(thickBorderWidth, filledBorderColor)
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
            BorderStroke(width, outlinedBorderColor)
        }
        else -> {
            null
        }
    }
}

private fun filledAppearance(
    colors: AyanColors,
    stateColors: ButtonStateColors,
    brandAction: AyanActionColors?,
    border: BorderStroke?,
): ButtonAppearance {
    return ButtonAppearance(
        container = brandAction?.container ?: stateColors.action,
        label = brandAction?.content ?: colors.text.onPrimary,
        icon = brandAction?.content ?: colors.icon.white,
        spinner = brandAction?.content ?: colors.icon.white,
        border = border,
    )
}

private fun unfilledAppearance(
    palette: ButtonPalette,
    stateColors: ButtonStateColors,
    brand: AyanActionPalette?,
    brandForeground: Color?,
    state: ButtonState,
    border: BorderStroke?,
): ButtonAppearance {
    val container = if (state == ButtonState.Pressed) {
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
                container = colors.action.disabled,
                label = colors.text.onDisabled,
                icon = colors.icon.onDisabled,
                spinner = Color.Transparent,
                border = BorderStroke(1.dp, colors.border.gray2),
            )
        }

        AyanButtonStyle.Outlined -> {
            ButtonAppearance(
                container = Color.Transparent,
                label = colors.text.disabled,
                icon = colors.icon.disabled,
                spinner = Color.Transparent,
                border = BorderStroke(1.dp, colors.border.disabled),
            )
        }

        AyanButtonStyle.Text -> {
            ButtonAppearance(
                container = Color.Transparent,
                label = colors.text.disabled,
                icon = colors.icon.disabled,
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
                    action = colors.action.primary,
                    text = colors.text.primary,
                    icon = colors.icon.primary,
                    border = colors.border.primary,
                ),
                hovered = ButtonStateColors(
                    action = colors.action.primaryHover,
                    text = colors.text.primaryHover,
                    icon = colors.icon.primaryHover,
                    border = colors.border.primaryHover,
                ),
                focused = ButtonStateColors(
                    action = colors.action.primaryFocused,
                    text = colors.text.primaryFocused,
                    icon = colors.icon.primaryFocused,
                    border = colors.border.primaryFocused,
                ),
                pressedSubtle = colors.action.primaryPressed,
            )
        }

        AyanButtonTone.Secondary -> {
            ButtonPalette(
                enabled = ButtonStateColors(
                    action = colors.action.secondary,
                    text = colors.text.secondary,
                    icon = colors.icon.secondary,
                    border = colors.border.secondary,
                ),
                hovered = ButtonStateColors(
                    action = colors.action.secondaryHover,
                    text = colors.text.secondaryHover,
                    icon = colors.icon.secondaryHover,
                    border = colors.border.secondaryHover,
                ),
                focused = ButtonStateColors(
                    action = colors.action.secondaryFocused,
                    text = colors.text.secondaryFocused,
                    icon = colors.icon.secondaryFocused,
                    border = colors.border.secondaryFocused,
                ),
                pressedSubtle = colors.action.secondaryPressed,
            )
        }

        AyanButtonTone.Error -> {
            ButtonPalette(
                enabled = ButtonStateColors(
                    action = colors.action.error,
                    text = colors.text.error,
                    icon = colors.icon.error,
                    border = colors.border.error,
                ),
                hovered = ButtonStateColors(
                    action = colors.action.errorHover,
                    text = colors.text.errorHover,
                    icon = colors.icon.errorHover,
                    border = colors.border.errorHover,
                ),
                focused = ButtonStateColors(
                    action = colors.action.errorFocused,
                    text = colors.text.errorFocused,
                    icon = colors.icon.errorFocused,
                    border = colors.border.errorFocused,
                ),
                pressedSubtle = colors.action.errorPressed,
            )
        }

        AyanButtonTone.Warning -> {
            ButtonPalette(
                enabled = ButtonStateColors(
                    action = colors.action.warning,
                    text = colors.text.warning,
                    icon = colors.icon.warning,
                    border = colors.border.warning,
                ),
                hovered = ButtonStateColors(
                    action = colors.action.warningHover,
                    text = colors.text.warningHover,
                    icon = colors.icon.warningHover,
                    border = colors.border.warningHover,
                ),
                focused = ButtonStateColors(
                    action = colors.action.warningFocused,
                    text = colors.text.warningFocused,
                    icon = colors.icon.warningFocused,
                    border = colors.border.warningFocused,
                ),
                pressedSubtle = colors.action.warningPressed,
            )
        }

        AyanButtonTone.Success -> {
            ButtonPalette(
                enabled = ButtonStateColors(
                    action = colors.action.success,
                    text = colors.text.success,
                    icon = colors.icon.success,
                    border = colors.border.success,
                ),
                hovered = ButtonStateColors(
                    action = colors.action.successHover,
                    text = colors.text.successHover,
                    icon = colors.icon.successHover,
                    border = colors.border.successHover,
                ),
                focused = ButtonStateColors(
                    action = colors.action.successFocused,
                    text = colors.text.successFocused,
                    icon = colors.icon.successFocused,
                    border = colors.border.successFocused,
                ),
                pressedSubtle = colors.action.successPressed,
            )
        }
    }
}
