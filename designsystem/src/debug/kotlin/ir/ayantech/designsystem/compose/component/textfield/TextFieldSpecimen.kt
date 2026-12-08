package ir.ayantech.designsystem.compose.component.textfield

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import ir.ayantech.designsystem.R
import ir.ayantech.designsystem.compose.theme.AyanTheme

/** The eight appearances documented by the Figma Conditions table. */
enum class TextFieldSpecimenState(
    internal val populated: Boolean = false,
    internal val mode: AyanTextFieldMode = AyanTextFieldMode.Editable,
    internal val validation: AyanTextFieldValidation = AyanTextFieldValidation.None,
    internal val interaction: TextFieldInteraction = TextFieldInteraction.Idle,
) {
    Default,
    Hovered(interaction = TextFieldInteraction.Hovered),
    FocusedEmpty(interaction = TextFieldInteraction.Focused),
    FocusedPopulated(populated = true, interaction = TextFieldInteraction.Focused),
    Disabled(mode = AyanTextFieldMode.Disabled),
    ReadOnly(populated = true, mode = AyanTextFieldMode.ReadOnly),
    Error(populated = true, validation = AyanTextFieldValidation.Error),
    Success(populated = true, validation = AyanTextFieldValidation.Success),
}

/** Renders the Text specimen with its adjacent field, icons and helper using production drawing. */
@Composable
fun TextFieldSpecimen(
    label: String,
    value: String,
    supportingText: String,
    size: AyanTextFieldSize,
    style: AyanTextFieldStyle,
    appearance: TextFieldSpecimenState,
    modifier: Modifier = Modifier,
) {
    val initialText = if (appearance.populated) {
        value
    } else {
        ""
    }
    val mainState = rememberTextFieldState(initialText)
    val accessoryInteraction = if (appearance.interaction == TextFieldInteraction.Hovered) {
        TextFieldInteraction.Hovered
    } else {
        TextFieldInteraction.Idle
    }
    val isRtl = LocalLayoutDirection.current == LayoutDirection.Rtl
    Column(modifier = modifier) {
        Row(horizontalArrangement = Arrangement.spacedBy(AyanTheme.spacing.spaceMedium)) {
            if (!isRtl) {
                SecondaryTextFieldSpecimen(label, size, style, appearance.mode, accessoryInteraction)
            }
            AyanTextFieldInput(
                state = mainState,
                label = label,
                modifier = Modifier.weight(1f),
                style = style,
                size = size,
                mode = appearance.mode,
                validation = appearance.validation,
                supportingText = supportingText,
                leadingIcon = AyanTextFieldIcon(painterResource(R.drawable.ds_text_field_search)),
                trailingIcon = AyanTextFieldIcon(painterResource(R.drawable.ds_text_field_eye)),
                interactionOverride = appearance.interaction,
            )
            if (isRtl) {
                SecondaryTextFieldSpecimen(label, size, style, appearance.mode, accessoryInteraction)
            }
            TextFieldControl(
                icon = painterResource(R.drawable.ds_text_field_camera),
                description = null,
                iconColor = AyanTheme.colors.icon.primary,
                style = style,
                size = size,
                onClick = if (appearance.mode == AyanTextFieldMode.Editable) {
                    {}
                } else {
                    null
                },
                interactionOverride = accessoryInteraction,
            )
        }
        TextFieldSupport(supportingText, style, size, appearance.mode, appearance.validation)
    }
}

@Composable
private fun SecondaryTextFieldSpecimen(
    label: String,
    size: AyanTextFieldSize,
    style: AyanTextFieldStyle,
    mode: AyanTextFieldMode,
    interaction: TextFieldInteraction,
) {
    AyanTextFieldInput(
        state = rememberTextFieldState(),
        label = label,
        modifier = Modifier.width(96.dp),
        style = style,
        size = size,
        mode = mode,
        validation = AyanTextFieldValidation.None,
        supportingText = null,
        interactionOverride = interaction,
    )
}
