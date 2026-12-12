package ir.ayantech.designsystem.compose.component.textfield

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import ir.ayantech.designsystem.R
import ir.ayantech.designsystem.compose.internal.textfield.TextFieldHelperText
import ir.ayantech.designsystem.compose.internal.textfield.TextFieldInput
import ir.ayantech.designsystem.compose.theme.AyanTheme

/** Figma condition scenarios; focus and hover activate through actual input. */
enum class TextFieldSpecimenState(
    internal val populated: Boolean = false,
    internal val mode: TextFieldMode = TextFieldMode.Editable,
    internal val status: TextFieldStatus = TextFieldStatus.None,
) {
    Default,
    Hovered,
    FocusedEmpty,
    FocusedPopulated(populated = true),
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
    var initialText by remember(appearance, value) {
        mutableStateOf(
            if (appearance.populated) {
                value
            } else {
                ""
            },
        )
    }
    val isRtl = LocalLayoutDirection.current == LayoutDirection.Rtl
    Column(modifier = modifier) {
        Row(horizontalArrangement = Arrangement.spacedBy(AyanTheme.spacing.spaceMedium)) {
            if (!isRtl) {
                SecondaryTextFieldSpecimen(label, size, style, appearance.mode)
            }
            TextFieldInput(
                value = initialText,
                onValueChange = { input ->
                    initialText = input
                },
                label = label,
                modifier = Modifier.weight(1f),
                style = style,
                size = size,
                mode = appearance.mode,
                status = appearance.status,
                helperText = helperText,
                leadingIcon = TextFieldIcon(painterResource(R.drawable.ds_text_field_search)),
                trailingIcon = TextFieldIcon(painterResource(R.drawable.ds_text_field_eye)),
            )
            if (isRtl) {
                SecondaryTextFieldSpecimen(label, size, style, appearance.mode)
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
) {
    var value by remember {
        mutableStateOf("")
    }
    TextFieldInput(
        value = value,
        onValueChange = { input ->
            value = input
        },
        label = label,
        modifier = Modifier.width(96.dp),
        style = style,
        size = size,
        mode = mode,
        status = TextFieldStatus.None,
        helperText = null,
    )
}
