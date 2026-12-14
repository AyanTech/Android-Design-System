package ir.ayantech.designsystem.compose.component.textfield

import android.content.res.Configuration
import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import ir.ayantech.designsystem.R
import ir.ayantech.designsystem.compose.component.helpertext.HelperText
import ir.ayantech.designsystem.compose.internal.textfield.TextFieldInput
import ir.ayantech.designsystem.compose.internal.textfield.resolveHelperIconColor
import ir.ayantech.designsystem.compose.internal.textfield.resolveHelperTextColor
import ir.ayantech.designsystem.compose.theme.AyanTheme

/**
 * Displays a single-line input that uses the current [AyanTheme].
 *
 * The caller owns [value], [mode], and [status]. [label] is localized, names the field for
 * accessibility, and animates above the value when the field is focused or contains text.
 * [helperText] can describe the input or communicate the field status.
 * [onValueChange] reports user edits; feed the accepted text back through [value] by the next frame.
 * External value changes and selection-only edits do not trigger [onValueChange].
 * Use [keyboardOptions] and [keyboardActions] to configure the IME.
 * Place fields in a row to present adjacent inputs with independent state.
 */
@Composable
fun TextField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    modifier: Modifier = Modifier,
    style: TextFieldStyle = TextFieldStyle.Filled,
    size: TextFieldSize = TextFieldSize.Medium,
    mode: TextFieldMode = TextFieldMode.Editable,
    status: TextFieldStatus = TextFieldStatus.None,
    helperText: String? = null,
    leadingIcon: TextFieldIcon? = null,
    trailingIcon: TextFieldIcon? = null,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    keyboardActions: KeyboardActions = KeyboardActions.Default,
) {
    Column(modifier = modifier) {
        TextFieldInput(
            value = value,
            onValueChange = onValueChange,
            label = label,
            style = style,
            size = size,
            mode = mode,
            status = status,
            helperText = helperText,
            leadingIcon = leadingIcon,
            trailingIcon = trailingIcon,
            keyboardOptions = keyboardOptions,
            keyboardActions = keyboardActions,
        )
        if (helperText != null) {
            val helperTextColor = resolveHelperTextColor(AyanTheme.colors, mode, status)
            val helperIconColor = resolveHelperIconColor(AyanTheme.colors, style, size, mode, status)
            val helperModifier = if (mode == TextFieldMode.Editable && status != TextFieldStatus.None) {
                Modifier.clearAndSetSemantics {}
            } else {
                Modifier
            }
            HelperText(
                text = helperText,
                textStyle = AyanTheme.typography.text8Medium.copy(color = helperTextColor),
                icon = painterResource(R.drawable.ds_text_field_helper),
                iconColor = helperIconColor,
                modifier = helperModifier.padding(top = AyanTheme.space.small),
            )
        }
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
private fun TextFieldPreview() {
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
            for (size in TextFieldSize.entries) {
                for (style in TextFieldStyle.entries) {
                    var text by rememberSaveable {
                        mutableStateOf("")
                    }
                    TextField(
                        value = text,
                        onValueChange = { newValue ->
                            text = newValue
                        },
                        label = label,
                        size = size,
                        style = style,
                    )
                }
            }
            TextField(
                value = value,
                onValueChange = {},
                label = label,
                mode = TextFieldMode.ReadOnly,
            )
            TextField(
                value = value,
                onValueChange = {},
                label = label,
                mode = TextFieldMode.Disabled,
            )
            for (status in listOf(TextFieldStatus.Error, TextFieldStatus.Success)) {
                var text by rememberSaveable {
                    mutableStateOf(value)
                }
                TextField(
                    value = text,
                    onValueChange = { newValue ->
                        text = newValue
                    },
                    label = label,
                    status = status,
                    helperText = if (isRtl) {
                        "پیام راهنمای ورودی"
                    } else {
                        "Supporting message"
                    },
                )
            }
        }
    }
}
