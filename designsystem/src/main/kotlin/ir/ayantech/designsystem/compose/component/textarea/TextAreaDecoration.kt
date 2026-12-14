package ir.ayantech.designsystem.compose.component.textarea

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.BasicText
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import ir.ayantech.designsystem.compose.theme.AyanTheme

@Composable
internal fun TextAreaDecoration(
    value: String,
    label: String,
    placeholder: String,
    counter: String?,
    leadingIcon: Painter?,
    trailingIcon: Painter?,
    colors: TextAreaColors,
    inputStyle: TextStyle,
    innerTextField: @Composable () -> Unit,
) {
    val spacing = AyanTheme.space
    Column(
        modifier = Modifier.padding(spacing.xLarge,),
        verticalArrangement = Arrangement.spacedBy(spacing.large),
    ) {
        TextAreaHeader(
            label = label,
            counter = counter,
            leadingIcon = leadingIcon,
            trailingIcon = trailingIcon,
            labelColor = colors.label,
            counterColor = colors.counter,
            iconColor = colors.icon,
            inputStyle = inputStyle,
        )
        TextAreaBody(
            value = value,
            placeholder = placeholder,
            placeholderColor = colors.placeholder,
            inputStyle = inputStyle,
            innerTextField = innerTextField,
        )
    }
}

@Composable
private fun TextAreaHeader(
    label: String,
    counter: String?,
    leadingIcon: Painter?,
    trailingIcon: Painter?,
    labelColor: Color,
    counterColor: Color,
    iconColor: Color,
    inputStyle: TextStyle,
) {
    val theme = AyanTheme.current
    Row(
        modifier = Modifier.fillMaxWidth().heightIn(min = 24.dp),
        horizontalArrangement = Arrangement.spacedBy(theme.space.xLarge),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        TextAreaLabel(label, leadingIcon, trailingIcon, labelColor, iconColor, inputStyle)
        if (counter != null) {
            val counterStyle = remember(theme.typography, counterColor) {
                theme.typography.text4Light.copy(
                    color = counterColor,
                    lineHeightStyle = textAreaLineHeightStyle,
                )
            }
            BasicText(text = counter, style = counterStyle)
        }
    }
}

@Composable
private fun RowScope.TextAreaLabel(
    label: String,
    leadingIcon: Painter?,
    trailingIcon: Painter?,
    labelColor: Color,
    iconColor: Color,
    inputStyle: TextStyle,
) {
    val labelStyle = remember(inputStyle, labelColor) {
        inputStyle.copy(color = labelColor)
    }
    Row(
        modifier = Modifier.weight(1f),
        horizontalArrangement = Arrangement.spacedBy(AyanTheme.space.medium),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        if (leadingIcon != null) {
            Icon(
                painter = leadingIcon,
                contentDescription = null,
                modifier = Modifier.size(24.dp),
                tint = iconColor,
            )
        }
        BasicText(
            text = label,
            modifier = Modifier.weight(1f, fill = false).clearAndSetSemantics {},
            style = labelStyle,
            maxLines = 1,
            overflow = TextOverflow.Ellipsis,
        )
        if (trailingIcon != null) {
            Icon(
                painter = trailingIcon,
                contentDescription = null,
                modifier = Modifier.size(24.dp),
                tint = iconColor,
            )
        }
    }
}

@Composable
private fun TextAreaBody(
    value: String,
    placeholder: String,
    placeholderColor: Color,
    inputStyle: TextStyle,
    innerTextField: @Composable () -> Unit,
) {
    Box(
        modifier = Modifier.fillMaxWidth().heightIn(min = 116.dp),
        propagateMinConstraints = true,
    ) {
        if (value.isEmpty() && placeholder.isNotEmpty()) {
            val placeholderStyle = remember(inputStyle, placeholderColor) {
                inputStyle.copy(color = placeholderColor)
            }
            BasicText(
                text = placeholder,
                modifier = Modifier.clearAndSetSemantics {},
                style = placeholderStyle,
            )
        }
        innerTextField()
    }
}
