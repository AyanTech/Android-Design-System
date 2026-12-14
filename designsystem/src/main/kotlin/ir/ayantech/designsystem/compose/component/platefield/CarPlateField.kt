package ir.ayantech.designsystem.compose.component.platefield

import android.content.res.Configuration
import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import ir.ayantech.designsystem.compose.component.textfield.TextFieldMode
import ir.ayantech.designsystem.compose.component.textfield.TextFieldSize
import ir.ayantech.designsystem.compose.component.textfield.TextFieldStatus
import ir.ayantech.designsystem.compose.component.textfield.TextFieldStyle
import ir.ayantech.designsystem.compose.internal.platefield.CarPlateFieldContent
import ir.ayantech.designsystem.compose.theme.AyanTheme

/** An editable car plate. In physical order, the numeric groups have 2, 3, and 2 digits. */
@Immutable
data class CarPlateValue(
    val prefix: String = "",
    val letter: String = "",
    val serial: String = "",
    val region: String = "",
)

/**
 * Edits an Iranian car plate. Its physical order, Persian digits, and country mark are locale-independent.
 * [letterOptions] is retained for the future letter selector. An empty list makes the letter
 * non-interactive. Letter clicks currently perform no action and do not emit value changes.
 * [onValueChange] reports the latest plate with the edited group updated. Numeric edits accept
 * localized decimal digits and emit Latin digits. Non-digit and oversized edits are rejected.
 * Supply digit-only groups within their documented lengths for programmatic updates.
 * Read-only segments remain selectable without individual focus borders.
 * Sizes are minimum heights. Group spacing adapts to enlarged text; content can scroll
 * horizontally when its measured minimum widths exceed the available space.
 * [mode] controls editing and selection. [status] and [helperText] report caller-owned validation.
 */
@Composable
fun CarPlateField(
    value: CarPlateValue,
    onValueChange: (CarPlateValue) -> Unit,
    letterOptions: List<String>,
    modifier: Modifier = Modifier,
    size: TextFieldSize = TextFieldSize.Medium,
    style: TextFieldStyle = TextFieldStyle.Filled,
    mode: TextFieldMode = TextFieldMode.Editable,
    status: TextFieldStatus = TextFieldStatus.None,
    helperText: String? = null,
) {
    CarPlateFieldContent(
        value = value,
        onValueChange = onValueChange,
        letterOptions = letterOptions,
        size = size,
        style = style,
        mode = mode,
        status = status,
        helperText = helperText,
        modifier = modifier,
    )
}

@Preview(name = "Car plate – Light LTR", locale = "en", widthDp = 360)
@Preview(
    name = "Car plate – Dark RTL",
    locale = "fa",
    widthDp = 360,
    uiMode = Configuration.UI_MODE_NIGHT_YES,
)
@Preview(name = "Car plate – Large text RTL", locale = "fa", widthDp = 320, fontScale = 1.8f)
@Composable
private fun CarPlateFieldPreview() {
    CarPlateFieldPreviewContainer {
        for (size in TextFieldSize.entries) {
            for (style in TextFieldStyle.entries) {
                var value by remember {
                    mutableStateOf(CarPlateValue("12", "ب", "345", "67"))
                }
                CarPlateField(
                    value = value,
                    onValueChange = { newValue ->
                        value = newValue
                    },
                    letterOptions = listOf("ب", "ج", "د", "س"),
                    size = size,
                    style = style,
                )
            }
        }
    }
}

@Composable
private fun CarPlateFieldPreviewContainer(content: @Composable () -> Unit) {
    AyanTheme(theme = AyanTheme(darkTheme = isSystemInDarkTheme())) {
        Column(
            modifier = Modifier
                .background(AyanTheme.colors.background.alt)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            content()
        }
    }
}
