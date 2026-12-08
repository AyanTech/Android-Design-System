package ir.ayantech.designsystem.compose.component.textfield

import android.content.res.Configuration
import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.input.InputTransformation
import androidx.compose.foundation.text.input.KeyboardActionHandler
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import ir.ayantech.designsystem.compose.theme.AyanTheme

/**
 * Displays a single-line input that uses the current [AyanTheme].
 *
 * The caller owns [state], [mode], and [validation]. [label] is localized, names the field for
 * accessibility, and moves above the value when the field is focused or contains text.
 * [supportingText] can describe the input or communicate the validation result.
 * Apply [inputTransformation] to restrict user edits and [keyboardOptions] to configure the IME.
 * Place fields in a row to present adjacent inputs with independent state.
 */
@Composable
fun AyanTextField(
    modifier: Modifier = Modifier,
    state: TextFieldState,
    label: String,
    style: AyanTextFieldStyle = AyanTextFieldStyle.Filled,
    size: AyanTextFieldSize = AyanTextFieldSize.Medium,
    mode: AyanTextFieldMode = AyanTextFieldMode.Editable,
    validation: AyanTextFieldValidation = AyanTextFieldValidation.None,
    supportingText: String? = null,
    leadingIcon: AyanTextFieldIcon? = null,
    trailingIcon: AyanTextFieldIcon? = null,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    onKeyboardAction: KeyboardActionHandler? = null,
    inputTransformation: InputTransformation? = null,
) {
    Column(modifier = modifier) {
        AyanTextFieldInput(
            state = state,
            label = label,
            style = style,
            size = size,
            mode = mode,
            validation = validation,
            supportingText = supportingText,
            leadingIcon = leadingIcon,
            trailingIcon = trailingIcon,
            keyboardOptions = keyboardOptions,
            onKeyboardAction = onKeyboardAction,
            inputTransformation = inputTransformation,
        )
        TextFieldSupport(supportingText, style, size, mode, validation)
    }
}

@Preview(name = "TextField – Light LTR", widthDp = 360, heightDp = 780, locale = "en")
@Preview(
    name = "TextField – Dark RTL",
    widthDp = 360,
    heightDp = 780,
    locale = "fa",
    uiMode = Configuration.UI_MODE_NIGHT_YES,
)
@Preview(name = "TextField – Large text RTL", widthDp = 320, heightDp = 1000, locale = "fa", fontScale = 1.8f)
@Composable
private fun AyanTextFieldPreview() {
    AyanTheme(theme = AyanTheme(darkTheme = isSystemInDarkTheme())) {
        val isRtl = LocalLayoutDirection.current == LayoutDirection.Rtl
        val label = if (isRtl) {
            "نام و نام خانوادگی"
        } else {
            "Full name"
        }
        val value = if (isRtl) {
            "کاربر نمونه"
        } else {
            "Sample user"
        }
        Column(
            modifier = Modifier
                .background(AyanTheme.colors.background.alt)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            for (size in AyanTextFieldSize.entries) {
                for (style in AyanTextFieldStyle.entries) {
                    AyanTextField(
                        state = rememberTextFieldState(),
                        label = label,
                        size = size,
                        style = style,
                    )
                }
            }
            AyanTextField(
                state = rememberTextFieldState(value),
                label = label,
                mode = AyanTextFieldMode.ReadOnly,
            )
            AyanTextField(
                state = rememberTextFieldState(value),
                label = label,
                mode = AyanTextFieldMode.Disabled,
            )
            for (validation in listOf(AyanTextFieldValidation.Error, AyanTextFieldValidation.Success)) {
                AyanTextField(
                    state = rememberTextFieldState(value),
                    label = label,
                    validation = validation,
                    supportingText = if (isRtl) {
                        "پیام راهنمای ورودی"
                    } else {
                        "Supporting message"
                    },
                )
            }
        }
    }
}
