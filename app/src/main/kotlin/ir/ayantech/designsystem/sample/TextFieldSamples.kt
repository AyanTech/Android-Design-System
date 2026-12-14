package ir.ayantech.designsystem.sample

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import ir.ayantech.designsystem.compose.component.textfield.NumberField
import ir.ayantech.designsystem.compose.component.textfield.TextField
import ir.ayantech.designsystem.compose.component.textfield.TextFieldIconButton
import ir.ayantech.designsystem.compose.component.textfield.TextFieldIcon
import ir.ayantech.designsystem.compose.component.textfield.TextFieldMode
import ir.ayantech.designsystem.compose.component.textfield.TextFieldSize
import ir.ayantech.designsystem.compose.component.textfield.TextFieldStatus
import ir.ayantech.designsystem.compose.component.textfield.TextFieldStyle
import ir.ayantech.designsystem.compose.theme.AyanTheme
import ir.ayantech.designsystem.R as DesignSystemR

@OptIn(ExperimentalLayoutApi::class)
@Composable
internal fun TextFieldSamples() {
    var name by rememberSaveable {
        mutableStateOf("")
    }
    var category by rememberSaveable {
        mutableStateOf("")
    }
    var quantity by rememberSaveable {
        mutableStateOf("2")
    }
    val accountType = stringResource(R.string.text_field_read_only_value)
    var disabled by rememberSaveable {
        mutableStateOf("")
    }
    var email by rememberSaveable {
        mutableStateOf("name@")
    }
    var reference by rememberSaveable {
        mutableStateOf("01234")
    }

    Column(verticalArrangement = Arrangement.spacedBy(AyanTheme.spacing.spaceXLarge)) {
        val fieldGap = AyanTheme.spacing.spaceMedium
        FlowRow(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.spacedBy(fieldGap),
            verticalArrangement = Arrangement.spacedBy(fieldGap),
        ) {
            TextField(
                value = name,
                onValueChange = { newValue ->
                    name = newValue
                },
                label = stringResource(R.string.text_field_name),
                modifier = Modifier.weight(3f).widthIn(min = 144.dp),
                helperText = stringResource(R.string.text_field_name_helper),
                leadingIcon = TextFieldIcon(painterResource(DesignSystemR.drawable.ds_text_field_search)),
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Next),
            )
            Row(
                modifier = Modifier.weight(2f).widthIn(min = 152.dp),
                horizontalArrangement = Arrangement.spacedBy(fieldGap),
            ) {
                TextField(
                    value = category,
                    onValueChange = { newValue ->
                        category = newValue
                    },
                    label = stringResource(R.string.text_field_category),
                    modifier = Modifier.weight(1f),
                )
                TextFieldIconButton(
                    icon = painterResource(R.drawable.sample_clear_fields),
                    contentDescription = stringResource(R.string.text_field_clear),
                    enabled = name.isNotEmpty() || category.isNotEmpty(),
                    onClick = {
                        name = ""
                        category = ""
                    },
                )
            }
        }
        NumberField(
            value = quantity,
            onValueChange = { newValue ->
                quantity = newValue
            },
            label = stringResource(R.string.text_field_quantity),
            style = TextFieldStyle.Outlined,
            size = TextFieldSize.Large,
            unit = stringResource(R.string.text_field_quantity_unit),
            onIncrement = {
                quantity = changeSampleQuantity(quantity, step = 1)
            },
            onDecrement = if (sampleQuantity(quantity) > 0) {
                {
                    quantity = changeSampleQuantity(quantity, step = -1)
                }
            } else {
                null
            },
        )
        TextField(
            value = disabled,
            onValueChange = { newValue ->
                disabled = newValue
            },
            label = stringResource(R.string.text_field_disabled),
            size = TextFieldSize.Small,
            mode = TextFieldMode.Disabled,
        )
        TextField(
            value = accountType,
            onValueChange = {},
            label = stringResource(R.string.text_field_read_only),
            mode = TextFieldMode.ReadOnly,
            style = TextFieldStyle.Outlined,
            trailingIcon = TextFieldIcon(painterResource(DesignSystemR.drawable.ds_text_field_eye)),
        )
        TextField(
            value = email,
            onValueChange = { newValue ->
                email = newValue
            },
            label = stringResource(R.string.text_field_email),
            status = TextFieldStatus.Error,
            helperText = stringResource(R.string.text_field_email_error),
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Email),
        )
        TextField(
            value = reference,
            onValueChange = { newValue ->
                reference = newValue
            },
            label = stringResource(R.string.text_field_reference),
            status = TextFieldStatus.Success,
            helperText = stringResource(R.string.text_field_reference_success),
        )
    }
}

private fun sampleQuantity(value: String): Int {
    val digits = buildString {
        for (character in value) {
            val digit = character.digitToIntOrNull() ?: return 0
            append(digit)
        }
    }
    return digits.toIntOrNull() ?: 0
}

private fun changeSampleQuantity(value: String, step: Int): String {
    val next = (sampleQuantity(value).toLong() + step).coerceIn(0, Int.MAX_VALUE.toLong())
    return next.toString()
}
