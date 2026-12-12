package ir.ayantech.designsystem.compose.internal.textfield

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import ir.ayantech.designsystem.compose.component.textfield.TextFieldIcon
import ir.ayantech.designsystem.compose.component.textfield.TextFieldSize
import ir.ayantech.designsystem.compose.component.textfield.TextFieldStatus
import ir.ayantech.designsystem.compose.theme.AyanTheme

@Composable
internal fun TextFieldDecoration(
    label: String,
    size: TextFieldSize,
    fieldColors: TextFieldColors,
    focused: Boolean,
    editable: Boolean,
    status: TextFieldStatus,
    labelFloats: Boolean,
    labelStyle: TextStyle,
    leadingIcon: TextFieldIcon?,
    trailingIcon: TextFieldIcon?,
    unit: String?,
    innerTextField: @Composable () -> Unit,
) {
    val spacing = AyanTheme.spacing
    val shape = RoundedCornerShape(AyanTheme.radius.radiusMedium)
    val borderWidth = if (focused && (!editable || status != TextFieldStatus.None)) {
        2.dp
    } else {
        1.dp
    }

    Row(
        modifier = Modifier
            .heightIn(min = size.heightDp.dp)
            .background(fieldColors.container, shape)
            .border(borderWidth, fieldColors.border, shape)
            .padding(horizontal = spacing.spaceXLarge),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        if (leadingIcon != null) {
            TextFieldInlineIcon(leadingIcon, fieldColors.icon, editable)
            Spacer(Modifier.width(spacing.spaceLarge))
        }
        AnimatedFloatingLabel(
            modifier = Modifier.weight(1f),
            size = size,
            label = label,
            labelFloats = labelFloats,
            labelStyle = labelStyle,
            innerTextField = innerTextField,
        )
        if (unit != null) {
            BasicText(
                text = unit,
                modifier = Modifier.widthIn(max = spacing.space8XLarge).padding(start = spacing.spaceMedium),
                style = labelStyle.copy(textAlign = TextAlign.Start),
            )
        }
        if (trailingIcon != null) {
            Spacer(Modifier.width(spacing.spaceLarge))
            TextFieldInlineIcon(trailingIcon, fieldColors.icon, editable)
        }
    }
}
