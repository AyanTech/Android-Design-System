package ir.ayantech.designsystem.compose.component.textarea

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.LineHeightStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.sp
import ir.ayantech.designsystem.compose.theme.Typography

internal val textAreaLineHeightStyle = LineHeightStyle(
    alignment = LineHeightStyle.Alignment.Center,
    trim = LineHeightStyle.Trim.None,
)

internal fun textAreaInputStyle(typography: Typography, color: Color): TextStyle {
    return typography.text7Medium.copy(
        color = color,
        lineHeight = 20.sp,
        lineHeightStyle = textAreaLineHeightStyle,
        textAlign = TextAlign.Start,
    )
}
