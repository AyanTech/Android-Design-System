package ir.ayantech.designsystem.compose.component.button

import androidx.compose.foundation.BorderStroke
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance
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
    val content: Color,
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
    focused: Boolean,
): ButtonAppearance {
    val colors = theme.colors
    if (state == ButtonState.Disabled) {
        return disabledAppearance(colors, style)
    }

    val palette = buttonPalette(colors, tone)
    val brand = theme.primaryActionPalette.takeIf {
        tone == AyanButtonTone.Primary
    }
    val focusedColor = brand?.focused?.container ?: palette.focused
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
    val defaultAction = when (state) {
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
    val actionColor = if (!filled && (pressed || loading)) {
        brand?.enabled?.container ?: defaultAction
    } else {
        brandAction?.container ?: defaultAction
    }
    val container = when {
        filled -> {
            actionColor
        }

        pressed -> {
            brand?.pressedSubtleContainer ?: palette.pressedSubtle
        }

        else -> {
            Color.Transparent
        }
    }
    val backdrop = if (filled || pressed) {
        container
    } else {
        colors.background
    }
    val preferredContent = if (filled) {
        brandAction?.content ?: colors.textOnPrimary
    } else {
        actionColor
    }
    val fallbackContent = if (filled) {
        colors.neutral10
    } else {
        focusedColor
    }
    val content = contrastColor(preferredContent, fallbackContent, backdrop, minimumContrast = 4.5f)
    val border = when {
        focused && !loading -> {
            val preferredFocus = if (filled && !pressed) {
                colors.borderWhite
            } else {
                focusedColor
            }
            val focus = contrastColor(preferredFocus, colors.neutral10, backdrop, minimumContrast = 3f)
            BorderStroke(2.dp, focus)
        }

        filled && (pressed || loading) -> {
            BorderStroke(thickBorder, colors.borderWhite)
        }

        style == AyanButtonStyle.Outlined -> {
            val width = if (pressed || loading) {
                thickBorder
            } else {
                1.dp
            }
            BorderStroke(width, actionColor)
        }

        else -> {
            null
        }
    }

    return ButtonAppearance(container, content, border)
}

private fun disabledAppearance(colors: AyanColors, style: AyanButtonStyle): ButtonAppearance {
    return when (style) {
        AyanButtonStyle.Filled -> {
            ButtonAppearance(
                container = colors.actionDisabled,
                content = colors.textOnDisabled,
                border = BorderStroke(1.dp, colors.borderGray2),
            )
        }

        AyanButtonStyle.Outlined -> {
            ButtonAppearance(
                container = Color.Transparent,
                content = colors.textDisabled,
                border = BorderStroke(1.dp, colors.borderDisabled),
            )
        }

        AyanButtonStyle.Text -> {
            ButtonAppearance(Color.Transparent, colors.textDisabled)
        }
    }
}

private class ButtonPalette(
    val enabled: Color,
    val hovered: Color,
    val focused: Color,
    val pressedSubtle: Color,
)

private fun buttonPalette(colors: AyanColors, tone: AyanButtonTone): ButtonPalette {
    return when (tone) {
        AyanButtonTone.Primary -> {
            ButtonPalette(colors.actionPrimary, colors.actionPrimaryHover, colors.actionPrimaryFocused, colors.actionPrimaryPressed)
        }

        AyanButtonTone.Secondary -> {
            ButtonPalette(colors.actionSecondary, colors.actionSecondaryHover, colors.actionSecondaryFocused, colors.actionSecondaryPressed)
        }

        AyanButtonTone.Error -> {
            ButtonPalette(colors.actionError, colors.actionErrorHover, colors.actionErrorFocused, colors.actionErrorPressed)
        }

        AyanButtonTone.Warning -> {
            ButtonPalette(colors.actionWarning, colors.actionWarningHover, colors.actionWarningFocused, colors.actionWarningPressed)
        }

        AyanButtonTone.Success -> {
            ButtonPalette(colors.actionSuccess, colors.actionSuccessHover, colors.actionSuccessFocused, colors.actionSuccessPressed)
        }
    }
}

private fun contrastColor(preferred: Color, fallback: Color, backdrop: Color, minimumContrast: Float): Color {
    val backdropLuminance = backdrop.luminance()
    if (contrastRatio(preferred.luminance(), backdropLuminance) >= minimumContrast) {
        return preferred
    }
    if (contrastRatio(fallback.luminance(), backdropLuminance) >= minimumContrast) {
        return fallback
    }
    return if (contrastRatio(0f, backdropLuminance) >= minimumContrast) {
        Color.Black
    } else {
        Color.White
    }
}

private fun contrastRatio(firstLuminance: Float, secondLuminance: Float): Float {
    val lighter = maxOf(firstLuminance, secondLuminance)
    val darker = minOf(firstLuminance, secondLuminance)
    return (lighter + 0.05f) / (darker + 0.05f)
}
