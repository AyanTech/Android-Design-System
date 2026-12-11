package ir.ayantech.designsystem.compose.component.textfield

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.HoverInteraction
import androidx.compose.foundation.interaction.FocusInteraction
import androidx.compose.foundation.interaction.Interaction
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flowOf
import kotlinx.coroutines.flow.emptyFlow
import androidx.compose.runtime.remember
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import ir.ayantech.designsystem.R
import ir.ayantech.designsystem.compose.theme.AyanTheme

internal enum class TextFieldInteraction {
    Idle,
    Hovered,
    Focused,
}

/** The eight appearances documented by the Figma Conditions table. */
enum class TextFieldSpecimenState(
    internal val populated: Boolean = false,
    internal val mode: TextFieldMode = TextFieldMode.Editable,
    internal val status: TextFieldStatus = TextFieldStatus.None,
    internal val interaction: TextFieldInteraction = TextFieldInteraction.Idle,
) {
    Default,
    Hovered(interaction = TextFieldInteraction.Hovered),
    FocusedEmpty(interaction = TextFieldInteraction.Focused),
    FocusedPopulated(populated = true, interaction = TextFieldInteraction.Focused),
    Disabled(mode = TextFieldMode.Disabled),
    ReadOnly(populated = true, mode = TextFieldMode.ReadOnly),
    Error(populated = true, status = TextFieldStatus.Error),
    Success(populated = true, status = TextFieldStatus.Success),
}

/** Renders the Text specimen with its adjacent field, icons and helper using production drawing. */
@Composable
fun TextFieldSpecimen(
    label: String,
    value: String,
    helperText: String,
    size: TextFieldSize,
    style: TextFieldStyle,
    appearance: TextFieldSpecimenState,
    modifier: Modifier = Modifier,
) {
    val initialText = if (appearance.populated) {
        value
    } else {
        ""
    }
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
            TextFieldInput(
                value = initialText,
                onValueChange = {},
                label = label,
                modifier = Modifier.weight(1f),
                style = style,
                size = size,
                mode = appearance.mode,
                status = appearance.status,
                helperText = helperText,
                leadingIcon = TextFieldIcon(painterResource(R.drawable.ds_text_field_search)),
                trailingIcon = TextFieldIcon(painterResource(R.drawable.ds_text_field_eye)),
                interactionSource = rememberSpecimenInteractions(appearance.interaction),
            )
            if (isRtl) {
                SecondaryTextFieldSpecimen(label, size, style, appearance.mode, accessoryInteraction)
            }
            TextFieldIconButton(
                icon = painterResource(R.drawable.ds_text_field_camera),
                contentDescription = null,
                iconColor = AyanTheme.colors.icon.primary,
                style = style,
                size = size,
                onClick = if (appearance.mode == TextFieldMode.Editable) {
                    {}
                } else {
                    null
                },
                interactionSource = rememberSpecimenInteractions(accessoryInteraction),
            )
        }
        TextFieldHelperText(helperText, style, size, appearance.mode, appearance.status)
    }
}

@Composable
private fun SecondaryTextFieldSpecimen(
    label: String,
    size: TextFieldSize,
    style: TextFieldStyle,
    mode: TextFieldMode,
    interaction: TextFieldInteraction,
) {
    TextFieldInput(
        value = "",
        onValueChange = {},
        label = label,
        modifier = Modifier.width(96.dp),
        style = style,
        size = size,
        mode = mode,
        status = TextFieldStatus.None,
        helperText = null,
        interactionSource = rememberSpecimenInteractions(interaction),
    )
}

@Composable
private fun rememberSpecimenInteractions(interaction: TextFieldInteraction): MutableInteractionSource {
    return remember(interaction) {
        object : MutableInteractionSource {
            override val interactions: Flow<Interaction> = when (interaction) {
                TextFieldInteraction.Focused -> {
                    flowOf(FocusInteraction.Focus())
                }

                TextFieldInteraction.Hovered -> {
                    flowOf(HoverInteraction.Enter())
                }

                TextFieldInteraction.Idle -> {
                    emptyFlow()
                }
            }

            override suspend fun emit(interaction: Interaction) {}

            override fun tryEmit(interaction: Interaction): Boolean {
                return true
            }
        }
    }
}
