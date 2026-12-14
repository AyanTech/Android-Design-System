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
import ir.ayantech.designsystem.compose.internal.platefield.MotorcyclePlateFieldContent
import ir.ayantech.designsystem.compose.theme.AyanTheme

/** An editable motorcycle plate with a 3-digit prefix and a 5-digit serial. */
@Immutable
data class MotorcyclePlateValue(
    val prefix: String = "",
    val serial: String = "",
)

/**
 * Edits the 3- and 5-digit groups of an Iranian motorcycle plate in physical left-to-right order.
 * Display digits are always Persian, independently of the surrounding locale and layout direction.
 * [onValueChange] reports the latest plate with the edited group updated. Numeric edits accept
 * localized decimal digits and emit Latin digits. Non-digit and oversized edits are rejected.
 * Supply digit-only groups within their documented lengths for programmatic updates.
 * Read-only segments remain selectable without individual focus borders.
 * [mode] controls editing and selection. [status] and [helperText] report caller-owned validation.
 */
@Composable
fun MotorcyclePlateField(
    value: MotorcyclePlateValue,
    onValueChange: (MotorcyclePlateValue) -> Unit,
    modifier: Modifier = Modifier,
    size: TextFieldSize = TextFieldSize.Medium,
    style: TextFieldStyle = TextFieldStyle.Filled,
    mode: TextFieldMode = TextFieldMode.Editable,
    status: TextFieldStatus = TextFieldStatus.None,
    helperText: String? = null,
) {
    MotorcyclePlateFieldContent(
        value = value,
        onValueChange = onValueChange,
        size = size,
        style = style,
        mode = mode,
        status = status,
        helperText = helperText,
        modifier = modifier,
    )
}

@Preview(name = "Motorcycle plate – Light LTR", locale = "en", widthDp = 360)
@Preview(
    name = "Motorcycle plate – Dark RTL",
    locale = "fa",
    widthDp = 360,
    uiMode = Configuration.UI_MODE_NIGHT_YES,
)
@Preview(name = "Motorcycle plate – Large text RTL", locale = "fa", widthDp = 320, fontScale = 1.8f)
@Composable
private fun MotorcyclePlateFieldPreview() {
    MotorcyclePlateFieldPreviewContainer {
        for (size in TextFieldSize.entries) {
            for (style in TextFieldStyle.entries) {
                var value by remember {
                    mutableStateOf(MotorcyclePlateValue("123", "45678"))
                }
                MotorcyclePlateField(
                    value = value,
                    onValueChange = { newValue ->
                        value = newValue
                    },
                    size = size,
                    style = style,
                )
            }
        }
    }
}

@Composable
private fun MotorcyclePlateFieldPreviewContainer(content: @Composable () -> Unit) {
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
