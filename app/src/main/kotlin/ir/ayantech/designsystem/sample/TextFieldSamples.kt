package ir.ayantech.designsystem.sample

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.foundation.text.input.clearText
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.foundation.text.input.setTextAndPlaceCursorAtEnd
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import ir.ayantech.designsystem.compose.component.textfield.AyanNumberField
import ir.ayantech.designsystem.compose.component.textfield.AyanTextField
import ir.ayantech.designsystem.compose.component.textfield.AyanTextFieldAction
import ir.ayantech.designsystem.compose.component.textfield.AyanTextFieldIcon
import ir.ayantech.designsystem.compose.component.textfield.AyanTextFieldMode
import ir.ayantech.designsystem.compose.component.textfield.AyanTextFieldSize
import ir.ayantech.designsystem.compose.component.textfield.AyanTextFieldStyle
import ir.ayantech.designsystem.compose.component.textfield.AyanTextFieldValidation
import ir.ayantech.designsystem.compose.theme.AyanTheme
import ir.ayantech.designsystem.R as DesignSystemR

@OptIn(ExperimentalLayoutApi::class)
@Composable
internal fun TextFieldSamples() {
    val name = rememberTextFieldState()
    val category = rememberTextFieldState()
    val quantity = rememberTextFieldState("2")
    val accountType = rememberTextFieldState(stringResource(R.string.text_field_read_only_value))
    val disabled = rememberTextFieldState()
    val email = rememberTextFieldState("name@")
    val reference = rememberTextFieldState("01234")

    Column(verticalArrangement = Arrangement.spacedBy(AyanTheme.spacing.spaceXLarge)) {
        val fieldGap = AyanTheme.spacing.spaceMedium
        FlowRow(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(fieldGap),
            verticalArrangement = Arrangement.spacedBy(fieldGap),
        ) {
            AyanTextField(
                state = name,
                label = stringResource(R.string.text_field_name),
                modifier = Modifier.weight(3f).widthIn(min = 144.dp),
                supportingText = stringResource(R.string.text_field_name_helper),
                leadingIcon = AyanTextFieldIcon(painterResource(DesignSystemR.drawable.ds_text_field_search)),
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next),
            )
            Row(
                modifier = Modifier.weight(2f).widthIn(min = 152.dp),
                horizontalArrangement = Arrangement.spacedBy(fieldGap),
            ) {
                AyanTextField(
                    state = category,
                    label = stringResource(R.string.text_field_category),
                    modifier = Modifier.weight(1f),
                )
                AyanTextFieldAction(
                    icon = painterResource(R.drawable.sample_clear_fields),
                    contentDescription = stringResource(R.string.text_field_clear),
                    enabled = name.text.isNotEmpty() || category.text.isNotEmpty(),
                    onClick = {
                        name.clearText()
                        category.clearText()
                    },
                )
            }
        }
        AyanNumberField(
            state = quantity,
            label = stringResource(R.string.text_field_quantity),
            style = AyanTextFieldStyle.Outlined,
            size = AyanTextFieldSize.Large,
            unit = stringResource(R.string.text_field_quantity_unit),
            onIncrement = {
                changeSampleQuantity(quantity, step = 1)
            },
            onDecrement = if (sampleQuantity(quantity) > 0) {
                {
                    changeSampleQuantity(quantity, step = -1)
                }
            } else {
                null
            },
        )
        AyanTextField(
            state = disabled,
            label = stringResource(R.string.text_field_disabled),
            size = AyanTextFieldSize.Small,
            mode = AyanTextFieldMode.Disabled,
        )
        AyanTextField(
            state = accountType,
            label = stringResource(R.string.text_field_read_only),
            mode = AyanTextFieldMode.ReadOnly,
            style = AyanTextFieldStyle.Outlined,
            trailingIcon = AyanTextFieldIcon(painterResource(DesignSystemR.drawable.ds_text_field_eye)),
        )
        AyanTextField(
            state = email,
            label = stringResource(R.string.text_field_email),
            validation = AyanTextFieldValidation.Error,
            supportingText = stringResource(R.string.text_field_email_error),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
        )
        AyanTextField(
            state = reference,
            label = stringResource(R.string.text_field_reference),
            validation = AyanTextFieldValidation.Success,
            supportingText = stringResource(R.string.text_field_reference_success),
        )
    }
}

private fun sampleQuantity(state: TextFieldState): Int {
    val digits = buildString {
        for (character in state.text) {
            val digit = character.digitToIntOrNull() ?: return 0
            append(digit)
        }
    }
    return digits.toIntOrNull() ?: 0
}

private fun changeSampleQuantity(state: TextFieldState, step: Int) {
    val next = (sampleQuantity(state).toLong() + step).coerceIn(0, Int.MAX_VALUE.toLong())
    state.setTextAndPlaceCursorAtEnd(next.toString())
}
