package ir.ayantech.designsystem.compose.component.textfield

import android.content.res.Configuration
import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import ir.ayantech.designsystem.R
import ir.ayantech.designsystem.compose.component.helpertext.HelperText
import ir.ayantech.designsystem.compose.internal.textfield.TextFieldInput
import ir.ayantech.designsystem.compose.internal.textfield.resolveHelperIconColor
import ir.ayantech.designsystem.compose.internal.textfield.resolveHelperTextColor
import ir.ayantech.designsystem.compose.internal.textfield.validateAndDispatchNumberFieldValueChange
import ir.ayantech.designsystem.compose.theme.AyanTheme

/**
 * Displays a single-line whole-number input with increment and decrement controls.
 *
 * [value] holds user-entered digits in their original script, including Persian and Latin digits.
 * An empty value is allowed. The caller supplies the localized [label], optional [unit], and
 * step callbacks. Each callback updates [value] using the caller's step and bounds. Passing null
 * for a callback disables its control. Supply digit-only text for programmatic updates.
 * [onValueChange] reports digit-only user edits, including an empty value, once per text change.
 * Feed accepted edits back through [value] by the next frame. Invalid edits are rejected in full.
 * External value changes do not invoke [onValueChange].
 * [incrementIcon] and [decrementIcon] customize the artwork without changing the actions.
 * The increment control is at logical start and the decrement control is at logical end.
 * Each enabled control invokes its corresponding caller callback once per click; the component
 * does not update the numeric value itself. Read-only and disabled modes block both callbacks.
 */

// TODO: check the component name
@Composable
fun NumberField(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    onIncrement: (() -> Unit)?,
    onDecrement: (() -> Unit)?,
    modifier: Modifier = Modifier,
    style: TextFieldStyle = TextFieldStyle.Filled,
    size: TextFieldSize = TextFieldSize.Medium,
    mode: TextFieldMode = TextFieldMode.Editable,
    status: TextFieldStatus = TextFieldStatus.None,
    helperText: String? = null,
    unit: String? = null,
    imeAction: ImeAction = ImeAction.Default,
    keyboardActions: KeyboardActions = KeyboardActions.Default,
    incrementIcon: Painter = painterResource(R.drawable.ds_text_field_increment),
    decrementIcon: Painter = painterResource(R.drawable.ds_text_field_decrement),
) {
    Column(modifier = modifier) {
        val iconColor = AyanTheme.colors.icon.gray1
        Row(
            horizontalArrangement = Arrangement.spacedBy(AyanTheme.space.small),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            val editable = mode == TextFieldMode.Editable
            TextFieldIconButton(
                icon = incrementIcon,
                iconColor = iconColor,
                defaultBorder = AyanTheme.colors.border.gray1,
                contentDescription = stringResource(R.string.ayan_text_field_increment, label),
                style = style,
                size = size,
                onClick = if (editable) {
                    onIncrement
                } else {
                    null
                },
            )
            TextFieldInput(
                value = value,
                onValueChange = { proposedValue ->
                    validateAndDispatchNumberFieldValueChange(proposedValue, onValueChange)
                },
                label = label,
                modifier = Modifier.weight(1f),
                style = style,
                size = size,
                mode = mode,
                status = status,
                helperText = helperText,
                unit = unit,
                textAlign = TextAlign.Center,
                keyboardOptions = KeyboardOptions(
                    keyboardType = KeyboardType.Number,
                    imeAction = imeAction
                ),
                keyboardActions = keyboardActions,
            )
            TextFieldIconButton(
                icon = decrementIcon,
                iconColor = iconColor,
                defaultBorder = AyanTheme.colors.border.gray1,
                contentDescription = stringResource(R.string.ayan_text_field_decrement, label),
                style = style,
                size = size,
                onClick = if (editable) {
                    onDecrement
                } else {
                    null
                },
            )
        }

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

@Preview(name = "NumberField – Light LTR", widthDp = 360, heightDp = 780, locale = "en")
@Composable
private fun NumberFieldLightPreview() {
    NumberFieldPreview(LayoutDirection.Ltr)
}

@Preview(
    name = "NumberField – Dark RTL",
    widthDp = 360,
    heightDp = 780,
    locale = "fa",
    uiMode = Configuration.UI_MODE_NIGHT_YES,
)
@Composable
private fun NumberFieldDarkPreview() {
    NumberFieldPreview(LayoutDirection.Rtl)
}

@Preview(
    name = "NumberField – Large text RTL",
    widthDp = 320,
    heightDp = 1000,
    locale = "fa",
    fontScale = 1.8f
)
@Composable
private fun NumberFieldLargeTextPreview() {
    NumberFieldPreview(LayoutDirection.Rtl)
}

// TODO: check textField sizes later
@Composable
private fun NumberFieldPreview(direction: LayoutDirection) {
    CompositionLocalProvider(LocalLayoutDirection provides direction) {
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
                for (size in TextFieldSize.entries) {
                    for (style in TextFieldStyle.entries) {
                        var text by rememberSaveable {
                            mutableStateOf("2")
                        }
                        val quantity = text.toIntOrNull() ?: 0
                        NumberField(
                            value = text,
                            onValueChange = { newValue ->
                                text = newValue
                            },
                            label = label,
                            unit = unit,
                            size = size,
                            style = style,
                            onIncrement = {
                                text = (quantity.toLong() + 1).coerceAtMost(99).toString()
                            },
                            onDecrement = if (quantity > 0) {
                                {
                                    text = (quantity - 1).toString()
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
}
