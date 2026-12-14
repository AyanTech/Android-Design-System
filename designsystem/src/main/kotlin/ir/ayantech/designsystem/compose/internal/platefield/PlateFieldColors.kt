package ir.ayantech.designsystem.compose.internal.platefield

import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color
import ir.ayantech.designsystem.compose.component.textfield.TextFieldMode
import ir.ayantech.designsystem.compose.component.textfield.TextFieldStatus
import ir.ayantech.designsystem.compose.internal.textfield.resolveHelperTextColor
import ir.ayantech.designsystem.compose.theme.color.Colors

@Immutable
internal data class PlateHelperColors(
    val text: Color,
    val icon: Color,
)

internal fun resolvePlateHelperColors(
    colors: Colors,
    mode: TextFieldMode,
    status: TextFieldStatus,
): PlateHelperColors {
    val textColor = when (mode) {
        TextFieldMode.Disabled -> {
            colors.text.disabled
        }

        TextFieldMode.ReadOnly -> {
            colors.text.gray1
        }

        TextFieldMode.Editable -> {
            resolveHelperTextColor(colors, mode, status)
        }
    }
    val iconColor = when {
        mode == TextFieldMode.Disabled -> {
            colors.icon.disabled
        }

        mode == TextFieldMode.ReadOnly -> {
            colors.text.gray1
        }

        status == TextFieldStatus.Error -> {
            colors.icon.error
        }

        status == TextFieldStatus.Success -> {
            colors.icon.success
        }

        else -> {
            colors.icon.gray1
        }
    }
    return PlateHelperColors(text = textColor, icon = iconColor)
}
