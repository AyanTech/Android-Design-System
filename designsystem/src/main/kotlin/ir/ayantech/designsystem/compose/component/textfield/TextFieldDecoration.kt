package ir.ayantech.designsystem.compose.component.textfield

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicText
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import ir.ayantech.designsystem.compose.theme.AyanTheme

@Composable
internal fun TextFieldDecoration(
    label: String,
    size: TextFieldSize,
    appearance: TextFieldAppearance,
    focused: Boolean,
    editable: Boolean,
    validation: TextFieldValidation,
    labelFloats: Boolean,
    labelStyle: TextStyle,
    leadingIcon: TextFieldIcon?,
    trailingIcon: TextFieldIcon?,
    unit: String?,
    innerTextField: @Composable () -> Unit,
) {
    val spacing = AyanTheme.spacing
    val shape = RoundedCornerShape(AyanTheme.radius.radiusMedium)
    val borderWidth = if (focused && (!editable || validation != TextFieldValidation.None)) {
        2.dp
    } else {
        1.dp
    }

    Row(
        modifier = Modifier
            .heightIn(min = size.heightDp.dp)
            .background(appearance.container, shape)
            .border(borderWidth, appearance.border, shape)
            .padding(
                start = if (leadingIcon == null) {
                    spacing.spaceXLarge
                } else {
                    spacing.spaceSmall
                },
                end = if (trailingIcon == null) {
                    spacing.spaceXLarge
                } else {
                    spacing.spaceSmall
                },
            ),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        if (leadingIcon != null) {
            TextFieldInlineIcon(leadingIcon, appearance.icon, editable)
        }
        AnimatedTextFieldValue(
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
            TextFieldInlineIcon(trailingIcon, appearance.icon, editable)
        }
    }
}

@Composable
private fun TextFieldInlineIcon(icon: TextFieldIcon, tint: Color, enabled: Boolean) {
    val action = icon.onClick
    val actionModifier = if (action == null) {
        Modifier
    } else {
        Modifier
            .clip(RoundedCornerShape(AyanTheme.radius.radiusMedium))
            .clickable(enabled = enabled, role = Role.Button, onClick = action)
    }
    val spacing = AyanTheme.spacing
    Box(
        modifier = Modifier.width(spacing.space5XLarge)
            .heightIn(min = spacing.space4XLarge)
            .then(actionModifier),
        contentAlignment = Alignment.Center,
    ) {
        Icon(
            painter = icon.painter,
            contentDescription = icon.contentDescription,
            modifier = Modifier.size(spacing.space2XLarge),
            tint = tint,
        )
    }
}
