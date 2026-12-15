package ir.ayantech.designsystem.compose.internal.textfield

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.LayoutDirection
import ir.ayantech.designsystem.compose.component.textfield.TextFieldMode
import ir.ayantech.designsystem.compose.component.textfield.TextFieldSize
import ir.ayantech.designsystem.compose.component.textfield.TextFieldStatus
import ir.ayantech.designsystem.compose.component.textfield.TextFieldStyle
import ir.ayantech.designsystem.compose.theme.color.Colors

internal data class TextFieldColors(
    val container: Color,
    val border: Color,
    val label: Color,
    val value: Color,
    val icon: Color,
    val cursor: Color,
)

internal fun resolveTextFieldColors(
    colors: Colors,
    style: TextFieldStyle,
    mode: TextFieldMode,
    status: TextFieldStatus,
    focused: Boolean,
    hovered: Boolean,
    layoutDirection: LayoutDirection = LayoutDirection.Ltr,
): TextFieldColors {
    val container = when (style) {
        TextFieldStyle.Filled -> {
            colors.layer.level2
        }

        TextFieldStyle.Outlined -> {
            Color.Transparent
        }
    }
    val defaultColors = TextFieldColors(
        container = container,
        border = colors.border.gray2,
        label = colors.text.gray3,
        value = colors.text.gray3,
        icon = colors.icon.gray1,
        cursor = colors.text.primary,
    )
    return when {
        mode != TextFieldMode.Editable -> {
            val textColor = when {
                layoutDirection == LayoutDirection.Ltr -> {
                    colors.text.gray3
                }

                mode == TextFieldMode.ReadOnly -> {
                    colors.text.onDisabled
                }

                else -> {
                    colors.text.disabled
                }
            }
            defaultColors.copy(
                border = colors.border.disabled,
                label = textColor,
                value = textColor,
                icon = colors.icon.disabled,
            )
        }

        status == TextFieldStatus.Error -> {
            defaultColors.copy(border = colors.border.error, label = colors.text.error)
        }

        status == TextFieldStatus.Success -> {
            defaultColors.copy(border = colors.border.success, label = colors.text.success)
        }

        focused -> {
            defaultColors.copy(border = colors.border.primary, label = colors.text.primary)
        }

        hovered -> {
            defaultColors.copy(border = colors.border.gray1)
        }

        else -> {
            defaultColors
        }
    }
}

internal fun resolveHelperTextColor(
    colors: Colors,
    mode: TextFieldMode,
    status: TextFieldStatus,
): Color {
    return when {
        mode != TextFieldMode.Editable || status == TextFieldStatus.None -> {
            colors.text.helperText
        }

        status == TextFieldStatus.Error -> {
            colors.text.error
        }

        else -> {
            colors.text.success
        }
    }
}

internal fun resolveHelperIconColor(
    colors: Colors,
    style: TextFieldStyle,
    size: TextFieldSize,
    mode: TextFieldMode,
    status: TextFieldStatus,
): Color {
    val activeStatus = mode == TextFieldMode.Editable && status != TextFieldStatus.None
    val subdued = mode != TextFieldMode.Editable && style == TextFieldStyle.Filled && size == TextFieldSize.Small
    return when {
        subdued -> {
            colors.icon.disabled
        }

        !activeStatus -> {
            colors.icon.gray1
        }

        status == TextFieldStatus.Error -> {
            colors.icon.error
        }

        else -> {
            colors.icon.success
        }
    }
}
