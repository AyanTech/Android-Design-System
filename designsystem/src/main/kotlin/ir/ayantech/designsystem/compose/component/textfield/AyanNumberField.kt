package ir.ayantech.designsystem.compose.component.textfield

import android.content.res.Configuration
import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.input.InputTransformation
import androidx.compose.foundation.text.input.KeyboardActionHandler
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.foundation.text.input.setTextAndPlaceCursorAtEnd
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import ir.ayantech.designsystem.R
import ir.ayantech.designsystem.compose.theme.AyanTheme

internal val wholeNumberInput = InputTransformation {
    val containsNonDigit = asCharSequence().any { character ->
        !character.isDigit()
    }
    if (containsNonDigit) {
        revertAllChanges()
    }
}

/**
 * Displays a single-line whole-number input with increment and decrement controls.
 *
 * [state] holds user-entered digits in their original script, including Persian and Latin digits.
 * An empty value is allowed. The caller supplies the localized [label], optional [unit], and
 * step callbacks. Each callback updates [state] using the caller's step and bounds. Passing null
 * for a callback disables its control. Supply digit-only text for programmatic updates.
 * The increment control is at logical start and the decrement control is at logical end.
 */
@Composable
fun AyanNumberField(
    modifier: Modifier = Modifier,
    state: TextFieldState,
    label: String,
    onIncrement: (() -> Unit)?,
    onDecrement: (() -> Unit)?,
    style: AyanTextFieldStyle = AyanTextFieldStyle.Filled,
    size: AyanTextFieldSize = AyanTextFieldSize.Medium,
    mode: AyanTextFieldMode = AyanTextFieldMode.Editable,
    validation: AyanTextFieldValidation = AyanTextFieldValidation.None,
    supportingText: String? = null,
    unit: String? = null,
    imeAction: ImeAction = ImeAction.Default,
    onKeyboardAction: KeyboardActionHandler? = null,
) {
    Column(modifier = modifier) {
        val iconColor = AyanTheme.colors.icon.gray1
        Row(
            horizontalArrangement = Arrangement.spacedBy(AyanTheme.spacing.spaceSmall),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            val editable = mode == AyanTextFieldMode.Editable
            TextFieldControl(
                icon = painterResource(R.drawable.ds_text_field_increment),
                iconColor = iconColor,
                defaultBorder = AyanTheme.colors.border.gray1,
                description = stringResource(R.string.ayan_text_field_increment, label),
                style = style,
                size = size,
                onClick = if (editable) {
                    onIncrement
                } else {
                    null
                },
            )
            AyanTextFieldInput(
                state = state,
                label = label,
                modifier = Modifier.weight(1f),
                style = style,
                size = size,
                mode = mode,
                validation = validation,
                supportingText = supportingText,
                unit = unit,
                textAlign = TextAlign.Center,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number, imeAction = imeAction),
                onKeyboardAction = onKeyboardAction,
                inputTransformation = wholeNumberInput,
            )
            TextFieldControl(
                icon = painterResource(R.drawable.ds_text_field_decrement),
                iconColor = iconColor,
                defaultBorder = AyanTheme.colors.border.gray1,
                description = stringResource(R.string.ayan_text_field_decrement, label),
                style = style,
                size = size,
                onClick = if (editable) {
                    onDecrement
                } else {
                    null
                },
            )
        }
        val spacing = AyanTheme.spacing
        val helperSpacing = if (LocalLayoutDirection.current == LayoutDirection.Rtl) {
            spacing.spaceMedium
        } else {
            spacing.spaceSmall
        }
        TextFieldSupport(supportingText, style, size, mode, validation, topSpacing = helperSpacing)
    }
}

@Preview(name = "NumberField – Light LTR", widthDp = 360, heightDp = 780, locale = "en")
@Preview(
    name = "NumberField – Dark RTL",
    widthDp = 360,
    heightDp = 780,
    locale = "fa",
    uiMode = Configuration.UI_MODE_NIGHT_YES,
)
@Preview(name = "NumberField – Large text RTL", widthDp = 320, heightDp = 1000, locale = "fa", fontScale = 1.8f)
@Composable
private fun AyanNumberFieldPreview() {
    AyanTheme(theme = AyanTheme(darkTheme = isSystemInDarkTheme())) {
        val isRtl = LocalLayoutDirection.current == LayoutDirection.Rtl
        val label = if (isRtl) {
            "تعداد"
        } else {
            "Quantity"
        }
        val unit = if (isRtl) {
            "عدد"
        } else {
            "items"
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
                    val state = rememberTextFieldState("2")
                    val quantity = state.text.toString().toIntOrNull() ?: 0
                    AyanNumberField(
                        state = state,
                        label = label,
                        unit = unit,
                        size = size,
                        style = style,
                        onIncrement = {
                            state.setTextAndPlaceCursorAtEnd((quantity.toLong() + 1).coerceAtMost(99).toString())
                        },
                        onDecrement = if (quantity > 0) {
                            {
                                state.setTextAndPlaceCursorAtEnd((quantity - 1).toString())
                            }
                        } else {
                            null
                        },
                    )
                }
            }
        }
    }
}
