package ir.ayantech.designsystem.compose.internal.platefield

import androidx.compose.foundation.clickable
import androidx.compose.foundation.hoverable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsFocusedAsState
import androidx.compose.foundation.interaction.collectIsHoveredAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.BasicText
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.stateDescription
import androidx.compose.ui.unit.dp
import ir.ayantech.designsystem.R
import ir.ayantech.designsystem.compose.component.textfield.TextFieldMode
import ir.ayantech.designsystem.compose.component.textfield.TextFieldStatus
import ir.ayantech.designsystem.compose.component.textfield.TextFieldStyle
import ir.ayantech.designsystem.compose.theme.AyanTheme

@Composable
internal fun PlateLetterSegment(
    value: String,
    options: List<String>,
    style: TextFieldStyle,
    mode: TextFieldMode,
    status: TextFieldStatus,
    modifier: Modifier = Modifier,
    groupHovered: Boolean = false,
) {
    val enabled = mode == TextFieldMode.Editable && options.isNotEmpty()
    val interactions = remember {
        MutableInteractionSource()
    }
    val hasFocus by interactions.collectIsFocusedAsState()
    val hovered by interactions.collectIsHoveredAsState()
    val focused = hasFocus
    val fieldColors = plateSegmentColors(style, mode, status, focused, hovered || groupHovered)
    val label = stringResource(R.string.ayan_plate_car_letter)
    val letterStyle = if (mode == TextFieldMode.ReadOnly) {
        AyanTheme.typography.text4Medium
    } else {
        AyanTheme.typography.text11Bold
    }
    val textStyle = letterStyle.copy(color = fieldColors.value)
    val letterText = if (value.isEmpty() && mode != TextFieldMode.ReadOnly) {
        stringResource(R.string.ayan_plate_letter_placeholder)
    } else {
        value
    }
    val interactionModifier = if (mode == TextFieldMode.ReadOnly) {
        Modifier
    } else {
        Modifier
            .hoverable(interactionSource = interactions, enabled = enabled)
            .clickable(interactionSource = interactions, indication = null, enabled = enabled, role = Role.Button) {
                // Letter selection presentation is pending a design decision.
            }
    }
    Box(modifier = modifier) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .fillMaxHeight()
                .plateSegmentSurface(fieldColors, mode, focused, status)
                .then(interactionModifier)
                .semantics {
                    contentDescription = label
                    if (value.isNotEmpty()) {
                        stateDescription = value
                    }
                }
                .padding(horizontal = if (mode == TextFieldMode.ReadOnly) {
                    0.dp
                } else {
                    4.dp
                }),
            horizontalArrangement = Arrangement.Center,
            verticalAlignment = Alignment.CenterVertically,
        ) {
            if (mode != TextFieldMode.ReadOnly) {
                PlateLetterArrow(enabled)
            }
            BasicText(
                text = letterText,
                modifier = Modifier.clearAndSetSemantics {},
                style = textStyle,
                maxLines = 1,
            )
        }
    }
}

@Composable
private fun PlateLetterArrow(enabled: Boolean) {
    val color = if (enabled) {
        AyanTheme.colors.icon.primary
    } else {
        AyanTheme.colors.icon.disabled
    }
    Icon(
        painter = painterResource(R.drawable.ds_plate_letter_arrow),
        contentDescription = null,
        modifier = Modifier.size(16.dp),
        tint = color,
    )
}
