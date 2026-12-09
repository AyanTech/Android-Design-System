package ir.ayantech.designsystem.compose.component.textfield

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.LayoutDirection
import ir.ayantech.designsystem.compose.theme.color.AyanColors

internal data class TextFieldAppearance(
    val container: Color,
    val border: Color,
    val label: Color,
    val value: Color,
    val icon: Color,
    val cursor: Color,
)

internal fun resolveTextFieldAppearance(
    colors: AyanColors,
    style: TextFieldStyle,
    mode: TextFieldMode,
    validation: TextFieldValidation,
    focused: Boolean,
    hovered: Boolean,
    layoutDirection: LayoutDirection = LayoutDirection.Ltr,
): TextFieldAppearance {
    val container = when (style) {
        TextFieldStyle.Filled -> {
            colors.layer.level2
        }

        TextFieldStyle.Outlined -> {
            Color.Transparent
        }
    }
    val defaultAppearance = TextFieldAppearance(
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
            defaultAppearance.copy(
                border = colors.border.disabled,
                label = textColor,
                value = textColor,
                icon = colors.icon.disabled,
            )
        }

        validation == TextFieldValidation.Error -> {
            defaultAppearance.copy(border = colors.border.error, label = colors.text.error)
        }

        validation == TextFieldValidation.Success -> {
            defaultAppearance.copy(border = colors.border.success, label = colors.text.success)
        }

        focused -> {
            defaultAppearance.copy(border = colors.border.primary, label = colors.text.primary)
        }

        hovered -> {
            defaultAppearance.copy(border = colors.border.gray1)
        }

        else -> {
            defaultAppearance
        }
    }
}
