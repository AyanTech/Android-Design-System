package ir.ayantech.designsystem.compose.component.platefield

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.Modifier
import ir.ayantech.designsystem.compose.component.textfield.TextFieldSize
import ir.ayantech.designsystem.compose.component.textfield.TextFieldSpecimenState
import ir.ayantech.designsystem.compose.component.textfield.TextFieldStyle
import ir.ayantech.designsystem.compose.internal.platefield.CarPlateFieldContent
import ir.ayantech.designsystem.compose.internal.platefield.MotorcyclePlateFieldContent

/** Renders editable plate scenarios using actual focus and hover interactions. */
@Composable
fun PlateFieldSpecimen(
    appearance: TextFieldSpecimenState,
    size: TextFieldSize,
    style: TextFieldStyle,
    modifier: Modifier = Modifier,
    helperText: String? = null,
    motorcycle: Boolean = false,
) {
    val prefix = if (appearance.populated) {
        "12"
    } else {
        ""
    }
    val fullyPopulated = appearance.populated && appearance != TextFieldSpecimenState.FocusedPopulated
    if (motorcycle) {
        var plate by remember(appearance) {
            mutableStateOf(
                MotorcyclePlateValue(
                    prefix = if (appearance.populated) {
                        "123"
                    } else {
                        ""
                    },
                    serial = if (fullyPopulated) {
                        "45678"
                    } else {
                        ""
                    },
                ),
            )
        }
        MotorcyclePlateFieldContent(
            value = plate,
            onValueChange = { input ->
                plate = input
            },
            size = size,
            style = style,
            mode = appearance.mode,
            status = appearance.status,
            helperText = helperText,
            modifier = modifier,
        )
    } else {
        var plate by remember(appearance) {
            mutableStateOf(
                CarPlateValue(
                    prefix = prefix,
                    letter = if (fullyPopulated) {
                        "الف"
                    } else {
                        ""
                    },
                    serial = if (fullyPopulated) {
                        "345"
                    } else {
                        ""
                    },
                    region = if (fullyPopulated) {
                        "67"
                    } else {
                        ""
                    },
                ),
            )
        }
        CarPlateFieldContent(
            value = plate,
            onValueChange = { input ->
                plate = input
            },
            letterOptions = listOf("الف", "ب"),
            size = size,
            style = style,
            mode = appearance.mode,
            status = appearance.status,
            helperText = helperText,
            modifier = modifier,
        )
    }
}
