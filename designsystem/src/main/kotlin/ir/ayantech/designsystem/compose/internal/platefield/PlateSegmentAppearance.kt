package ir.ayantech.designsystem.compose.internal.platefield

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import ir.ayantech.designsystem.compose.component.textfield.TextFieldMode
import ir.ayantech.designsystem.compose.component.textfield.TextFieldStatus
import ir.ayantech.designsystem.compose.component.textfield.TextFieldStyle
import ir.ayantech.designsystem.compose.internal.textfield.TextFieldColors
import ir.ayantech.designsystem.compose.internal.textfield.resolveTextFieldColors
import ir.ayantech.designsystem.compose.theme.AyanTheme

@Composable
internal fun plateSegmentColors(
    style: TextFieldStyle,
    mode: TextFieldMode,
    status: TextFieldStatus,
    focused: Boolean,
    hovered: Boolean,
): TextFieldColors {
    val colors = AyanTheme.colors
    val fieldColors = resolveTextFieldColors(colors, style, mode, status, focused, hovered)
    val textColor = if (mode == TextFieldMode.Disabled) {
        colors.text.disabled
    } else {
        colors.text.gray1
    }
    return fieldColors.copy(value = textColor, label = textColor, cursor = colors.text.gray1)
}

@Composable
internal fun Modifier.plateSegmentSurface(
    fieldColors: TextFieldColors,
    mode: TextFieldMode,
    focused: Boolean,
    status: TextFieldStatus,
): Modifier {
    if (mode == TextFieldMode.ReadOnly) {
        return this
    }
    val shape = RoundedCornerShape(AyanTheme.radius.radiusLarge)
    val borderWidth = if (focused && status != TextFieldStatus.None) {
        2.dp
    } else {
        1.dp
    }
    return background(fieldColors.container, shape).border(borderWidth, fieldColors.border, shape)
}
