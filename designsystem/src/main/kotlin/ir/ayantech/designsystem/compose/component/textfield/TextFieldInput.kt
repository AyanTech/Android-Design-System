package ir.ayantech.designsystem.compose.component.textfield

import androidx.compose.foundation.hoverable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsFocusedAsState
import androidx.compose.foundation.interaction.collectIsHoveredAsState
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.input.InputTransformation
import androidx.compose.foundation.text.input.KeyboardActionHandler
import androidx.compose.foundation.text.input.TextFieldLineLimits
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.error
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.stateDescription
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDirection
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.sp
import ir.ayantech.designsystem.R
import ir.ayantech.designsystem.compose.theme.AyanTheme

internal enum class TextFieldInteraction {
    Idle,
    Hovered,
    Focused,
}

@Composable
internal fun AyanTextFieldInput(
    modifier: Modifier = Modifier,
    state: TextFieldState,
    label: String,
    style: AyanTextFieldStyle,
    size: AyanTextFieldSize,
    mode: AyanTextFieldMode,
    validation: AyanTextFieldValidation,
    supportingText: String?,
    leadingIcon: AyanTextFieldIcon? = null,
    trailingIcon: AyanTextFieldIcon? = null,
    unit: String? = null,
    textAlign: TextAlign = TextAlign.Start,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    onKeyboardAction: KeyboardActionHandler? = null,
    inputTransformation: InputTransformation? = null,
    interactionOverride: TextFieldInteraction? = null,
) {
    val interactions = remember {
        MutableInteractionSource()
    }
    val hasFocus by interactions.collectIsFocusedAsState()
    val isHovered by interactions.collectIsHoveredAsState()
    val focused = interactionOverride?.let { interaction ->
        interaction == TextFieldInteraction.Focused
    } ?: hasFocus
    val hovered = interactionOverride?.let { interaction ->
        interaction == TextFieldInteraction.Hovered
    } ?: isHovered
    val layoutDirection = LocalLayoutDirection.current
    val appearance = resolveTextFieldAppearance(
        colors = AyanTheme.colors,
        style = style,
        mode = mode,
        validation = validation,
        focused = focused,
        hovered = hovered,
        layoutDirection = layoutDirection,
    )
    val labelFloats = focused || state.text.isNotEmpty()
    val editable = mode == AyanTextFieldMode.Editable
    val typography = AyanTheme.typography
    val labelStyle = typography.text7Medium.copy(
        color = appearance.label,
        lineHeight = 20.sp,
        textAlign = textAlign,
    )
    val inputStyle = textFieldInputStyle(appearance, textAlign, layoutDirection)

    BasicTextField(
        state = state,
        modifier = modifier
            .fillMaxWidth()
            .hoverable(interactionSource = interactions, enabled = editable)
            .textFieldSemantics(label, editable, validation, supportingText),
        enabled = mode != AyanTextFieldMode.Disabled && interactionOverride == null,
        readOnly = mode == AyanTextFieldMode.ReadOnly,
        textStyle = inputStyle,
        lineLimits = TextFieldLineLimits.SingleLine,
        interactionSource = interactions,
        cursorBrush = SolidColor(appearance.cursor),
        keyboardOptions = keyboardOptions,
        onKeyboardAction = onKeyboardAction,
        inputTransformation = inputTransformation,
        decorator = { innerTextField ->
            TextFieldDecoration(
                label = label,
                size = size,
                appearance = appearance,
                focused = focused,
                editable = editable,
                validation = validation,
                labelFloats = labelFloats,
                labelStyle = labelStyle,
                leadingIcon = leadingIcon,
                trailingIcon = trailingIcon,
                unit = unit,
                innerTextField = innerTextField,
            )
        },
    )
}

@Composable
private fun Modifier.textFieldSemantics(
    label: String,
    editable: Boolean,
    validation: AyanTextFieldValidation,
    supportingText: String?,
): Modifier {
    val errorMessage = if (editable && validation == AyanTextFieldValidation.Error) {
        supportingText ?: stringResource(R.string.ayan_text_field_error)
    } else {
        null
    }
    val successMessage = if (editable && validation == AyanTextFieldValidation.Success) {
        supportingText ?: stringResource(R.string.ayan_text_field_success)
    } else {
        null
    }
    return semantics {
        contentDescription = label
        if (errorMessage != null) {
            error(errorMessage)
        }
        if (successMessage != null) {
            stateDescription = successMessage
        }
    }
}

@Composable
private fun textFieldInputStyle(
    appearance: TextFieldAppearance,
    textAlign: TextAlign,
    layoutDirection: LayoutDirection,
): TextStyle {
    val typography = AyanTheme.typography
    val valueAlignment = when {
        textAlign != TextAlign.Start -> {
            textAlign
        }

        layoutDirection == LayoutDirection.Rtl -> {
            TextAlign.Right
        }

        else -> {
            TextAlign.Left
        }
    }
    return typography.text7Medium.copy(
        color = appearance.value,
        lineHeight = 20.sp,
        textAlign = valueAlignment,
        textDirection = TextDirection.Content,
    )
}
