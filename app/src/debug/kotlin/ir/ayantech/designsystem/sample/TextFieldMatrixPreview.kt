package ir.ayantech.designsystem.sample

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import ir.ayantech.designsystem.compose.component.textfield.NumberField
import ir.ayantech.designsystem.compose.component.textfield.TextFieldSize
import ir.ayantech.designsystem.compose.component.textfield.TextFieldSpecimen
import ir.ayantech.designsystem.compose.component.textfield.TextFieldSpecimenState
import ir.ayantech.designsystem.compose.component.textfield.TextFieldStyle
import ir.ayantech.designsystem.compose.theme.AyanTheme
import ir.ayantech.designsystem.compose.theme.AyanTypography

@Preview(name = "Text fields – English matrix", widthDp = 480, heightDp = 3734, locale = "en")
@Composable
private fun TextFieldsEnglishMatrixPreview() {
    TextFieldMatrix(LayoutDirection.Ltr, darkTheme = false)
}

@Preview(name = "Text fields – Persian matrix", widthDp = 480, heightDp = 3734, locale = "fa")
@Composable
private fun TextFieldsPersianMatrixPreview() {
    TextFieldMatrix(LayoutDirection.Rtl, darkTheme = false)
}

@Preview(name = "Text fields – Dark matrix", widthDp = 480, heightDp = 3734, locale = "fa")
@Composable
private fun TextFieldsDarkMatrixPreview() {
    TextFieldMatrix(LayoutDirection.Rtl, darkTheme = true)
}

@Preview(name = "Number fields – English matrix", widthDp = 368, heightDp = 600, locale = "en")
@Composable
private fun NumberFieldsEnglishMatrixPreview() {
    NumberFieldMatrix(LayoutDirection.Ltr)
}

@Preview(name = "Number fields – Persian matrix", widthDp = 368, heightDp = 624, locale = "fa")
@Composable
private fun NumberFieldsPersianMatrixPreview() {
    NumberFieldMatrix(LayoutDirection.Rtl)
}

@Composable
private fun TextFieldMatrix(direction: LayoutDirection, darkTheme: Boolean) {
    MatrixSurface(direction, darkTheme) {
        val label = stringResource(R.string.text_field_specimen_title)
        val value = stringResource(R.string.text_field_specimen_value)
        val helper = stringResource(R.string.text_field_specimen_helper)
        Column(
            modifier = Modifier
                .widthIn(max = 480.dp)
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 10.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp),
        ) {
            for (size in TextFieldSize.entries) {
                for (style in TextFieldStyle.entries) {
                    for (appearance in TextFieldSpecimenState.entries) {
                        TextFieldSpecimen(label, value, helper, size, style, appearance)
                    }
                }
            }
        }
    }
}

@Composable
private fun NumberFieldMatrix(direction: LayoutDirection) {
    MatrixSurface(direction, darkTheme = false) {
        val label = stringResource(R.string.text_field_specimen_title)
        val helper = stringResource(R.string.text_field_specimen_helper)
        Column(
            modifier = Modifier
                .widthIn(max = 368.dp)
                .fillMaxWidth()
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 16.dp),
            verticalArrangement = Arrangement.spacedBy(AyanTheme.spacing.space3XLarge),
        ) {
            for (size in TextFieldSize.entries) {
                for (style in TextFieldStyle.entries) {
                    var text by rememberSaveable {
                        mutableStateOf("")
                    }
                    NumberField(
                        value = text,
                        onValueChange = { newValue ->
                            text = newValue
                        },
                        label = label,
                        size = size,
                        style = style,
                        helperText = helper,
                        onIncrement = {},
                        onDecrement = {},
                    )
                }
            }
        }
    }
}

@Composable
private fun MatrixSurface(
    direction: LayoutDirection,
    darkTheme: Boolean,
    content: @Composable () -> Unit,
) {
    val theme = remember(darkTheme) {
        AyanTheme(darkTheme = darkTheme, typography = AyanTypography(SampleFont))
    }
    AyanTheme(theme = theme) {
        CompositionLocalProvider(LocalLayoutDirection provides direction) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(theme.colors.background.alt)
                    .safeDrawingPadding(),
                contentAlignment = Alignment.TopCenter,
            ) {
                content.invoke()
            }
        }
    }
}
