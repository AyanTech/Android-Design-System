package ir.ayantech.designsystem.compose.component.textarea

import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color
import ir.ayantech.designsystem.compose.theme.AyanTheme
import ir.ayantech.designsystem.compose.theme.color.Colors

@Immutable
internal data class TextAreaColors(
    val border: Color,
    val label: Color,
    val text: Color,
    val placeholder: Color,
    val counter: Color,
    val helper: Color,
    val icon: Color,
    val helperIcon: Color,
)

private enum class TextAreaState {
    Default,
    Hovered,
    Focused,
    Error,
    Success,
    ReadOnly,
    Disabled,
}

internal fun resolveTextAreaColors(
    theme: AyanTheme,
    enabled: Boolean,
    readOnly: Boolean,
    status: TextAreaStatus,
    focused: Boolean,
    hovered: Boolean,
): TextAreaColors {
    val colors = theme.colors
    val state = resolveTextAreaState(
        enabled = enabled,
        readOnly = readOnly,
        status = status,
        focused = focused,
        hovered = hovered,
    )
    val inactive = state == TextAreaState.Disabled || state == TextAreaState.ReadOnly
    val content = textAreaContentColor(colors, state)
    val feedback = when (state) {
        TextAreaState.Error -> {
            colors.text.error
        }

        TextAreaState.Success -> {
            colors.text.success
        }

        else -> {
            null
        }
    }
    val label = if (state == TextAreaState.Focused) {
        colors.text.primary
    } else {
        feedback ?: content
    }
    return TextAreaColors(
        border = textAreaBorderColor(colors, state),
        label = label,
        text = content,
        placeholder = if (inactive) {
            content
        } else {
            colors.text.helperText
        },
        counter = if (inactive) {
            colors.text.disabled
        } else {
            colors.text.gray3
        },
        helper = feedback ?: colors.text.helperText,
        icon = if (inactive) {
            colors.icon.disabled
        } else {
            colors.icon.gray1
        },
        helperIcon = textAreaHelperIconColor(colors, state),
    )
}

private fun resolveTextAreaState(
    enabled: Boolean,
    readOnly: Boolean,
    status: TextAreaStatus,
    focused: Boolean,
    hovered: Boolean,
): TextAreaState {
    return when {
        !enabled -> {
            TextAreaState.Disabled
        }

        readOnly -> {
            TextAreaState.ReadOnly
        }

        status == TextAreaStatus.Error -> {
            TextAreaState.Error
        }

        status == TextAreaStatus.Success -> {
            TextAreaState.Success
        }

        focused -> {
            TextAreaState.Focused
        }

        hovered -> {
            TextAreaState.Hovered
        }

        else -> {
            TextAreaState.Default
        }
    }
}

private fun textAreaBorderColor(colors: Colors, state: TextAreaState): Color {
    return when (state) {
        TextAreaState.Disabled, TextAreaState.ReadOnly -> {
            colors.border.disabled
        }

        TextAreaState.Error -> {
            colors.border.error
        }

        TextAreaState.Success -> {
            colors.border.success
        }

        TextAreaState.Focused -> {
            colors.border.primary
        }

        TextAreaState.Hovered -> {
            colors.border.gray1
        }

        TextAreaState.Default -> {
            colors.border.gray2
        }
    }
}

private fun textAreaContentColor(colors: Colors, state: TextAreaState): Color {
    return when (state) {
        TextAreaState.Disabled -> {
            colors.text.disabled
        }

        TextAreaState.ReadOnly -> {
            colors.text.onDisabled
        }

        else -> {
            colors.text.gray3
        }
    }
}

private fun textAreaHelperIconColor(colors: Colors, state: TextAreaState): Color {
    return when (state) {
        TextAreaState.Error -> {
            colors.icon.error
        }

        TextAreaState.Success -> {
            colors.icon.success
        }

        else -> {
            colors.icon.gray1
        }
    }
}
