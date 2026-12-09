package ir.ayantech.designsystem.compose.internal.button

import androidx.compose.ui.graphics.Color
import ir.ayantech.designsystem.compose.component.button.AyanButtonStyle
import ir.ayantech.designsystem.compose.component.button.AyanButtonTone
import ir.ayantech.designsystem.compose.component.button.ButtonState
import ir.ayantech.designsystem.compose.theme.AyanActionColors
import ir.ayantech.designsystem.compose.theme.AyanActionPalette
import ir.ayantech.designsystem.compose.theme.AyanTheme
import ir.ayantech.designsystem.compose.theme.color.AyanColors

internal class ButtonColors(
    val container: Color,
    val label: Color,
    val icon: Color,
    val spinner: Color,
    val borderColor: Color? = null,
)

internal fun resolveButtonColors(
    theme: AyanTheme,
    style: AyanButtonStyle,
    tone: AyanButtonTone,
    state: ButtonState,
): ButtonColors {
    val colors = theme.colors
    if (state == ButtonState.Disabled) {
        return disabledColors(colors, style)
    }

    val palette = buttonPalette(colors, tone)
    val brand = resolveActionPalette(theme, tone)
    val brandAction = resolveBrandActionColors(brand, state)
    val stateColors = resolveStateColors(palette, state)
    val brandForeground = if (state == ButtonState.Pressed || state == ButtonState.Loading) {
        brand?.enabled?.container
    } else {
        brandAction?.container
    }
    val borderColor = if (style == AyanButtonStyle.Filled) {
        colors.border.white
    } else {
        brandForeground ?: stateColors.border
    }
    return if (style == AyanButtonStyle.Filled) {
        filledColors(colors, stateColors, brandAction, borderColor)
    } else {
        unfilledColors(palette, stateColors, brand, brandForeground, state, borderColor)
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

private fun resolveBrandActionColors(palette: AyanActionPalette?, state: ButtonState): AyanActionColors? {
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

private fun filledColors(
    colors: AyanColors,
    stateColors: ButtonStateColors,
    brandAction: AyanActionColors?,
    borderColor: Color?,
): ButtonColors {
    return ButtonColors(
        container = brandAction?.container ?: stateColors.action,
        label = brandAction?.content ?: colors.text.onPrimary,
        icon = brandAction?.content ?: colors.icon.white,
        spinner = brandAction?.content ?: colors.icon.white,
        borderColor = borderColor,
    )
}

private fun unfilledColors(
    palette: ButtonPalette,
    stateColors: ButtonStateColors,
    brand: AyanActionPalette?,
    brandForeground: Color?,
    state: ButtonState,
    borderColor: Color?,
): ButtonColors {
    val container = if (state == ButtonState.Pressed) {
        brand?.pressedSubtleContainer ?: palette.pressedSubtle
    } else {
        Color.Transparent
    }
    return ButtonColors(
        container = container,
        label = brandForeground ?: stateColors.text,
        icon = brandForeground ?: stateColors.icon,
        spinner = brandForeground ?: palette.enabled.icon,
        borderColor = borderColor,
    )
}

private fun disabledColors(colors: AyanColors, style: AyanButtonStyle): ButtonColors {
    return when (style) {
        AyanButtonStyle.Filled -> {
            ButtonColors(
                container = colors.action.disabled,
                label = colors.text.onDisabled,
                icon = colors.icon.onDisabled,
                spinner = Color.Transparent,
                borderColor = colors.border.gray2,
            )
        }

        AyanButtonStyle.Outlined -> {
            ButtonColors(
                container = Color.Transparent,
                label = colors.text.disabled,
                icon = colors.icon.disabled,
                spinner = Color.Transparent,
                borderColor = colors.border.disabled,
            )
        }

        AyanButtonStyle.Text -> {
            ButtonColors(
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
