package ir.ayantech.designsystem.sample

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import ir.ayantech.designsystem.compose.component.button.ButtonStyle
import ir.ayantech.designsystem.compose.component.button.SecondaryButton
import ir.ayantech.designsystem.compose.component.textarea.TextArea
import ir.ayantech.designsystem.compose.component.textarea.TextAreaStatus
import ir.ayantech.designsystem.compose.theme.AyanTheme
import ir.ayantech.designsystem.compose.theme.Typography

@Composable
internal fun TextAreaDemo(darkTheme: Boolean, onBack: (() -> Unit)? = null) {
    val theme = remember(darkTheme) {
        AyanTheme(darkTheme = darkTheme, typography = Typography(SampleFont))
    }
    AyanTheme(theme = theme) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(theme.colors.background.default)
                .safeDrawingPadding()
                .verticalScroll(rememberScrollState())
                .padding(theme.space.x2Large),
            verticalArrangement = Arrangement.spacedBy(theme.space.xLarge),
        ) {
            if (onBack != null) {
                SecondaryButton(
                    label = stringResource(R.string.gallery_back_to_foundations),
                    style = ButtonStyle.Text,
                    onClick = onBack,
                )
            }
            GalleryLabel(text = stringResource(R.string.gallery_text_area_demo))
            EditableTextAreaSample()
            ValidationTextAreaSample(status = TextAreaStatus.Error)
            ValidationTextAreaSample(status = TextAreaStatus.Success)
            InactiveTextAreaSamples()
        }
    }
}

@Composable
private fun EditableTextAreaSample() {
    var value by rememberSaveable {
        mutableStateOf("")
    }
    TextArea(
        value = value,
        onValueChange = { updatedValue ->
            value = updatedValue
        },
        label = stringResource(R.string.text_area_label),
        leadingIcon = painterResource(R.drawable.sample_text_area_search),
        trailingIcon = painterResource(R.drawable.sample_text_area_info),
        placeholder = stringResource(R.string.text_area_placeholder),
        helperText = stringResource(R.string.text_area_helper),
        helperIcon = painterResource(R.drawable.sample_text_area_helper),
        maxLength = 100,
    )
}

@Composable
private fun ValidationTextAreaSample(status: TextAreaStatus) {
    var value by rememberSaveable {
        mutableStateOf("")
    }
    val helper = when (status) {
        TextAreaStatus.Error -> {
            R.string.text_area_error
        }

        TextAreaStatus.Success -> {
            R.string.text_area_success
        }

        TextAreaStatus.None -> {
            R.string.text_area_helper
        }
    }
    TextArea(
        value = value,
        onValueChange = { updatedValue ->
            value = updatedValue
        },
        label = stringResource(R.string.text_area_label),
        leadingIcon = painterResource(R.drawable.sample_text_area_search),
        trailingIcon = painterResource(R.drawable.sample_text_area_info),
        helperText = stringResource(helper),
        helperIcon = painterResource(R.drawable.sample_text_area_helper),
        status = status,
    )
}

@Composable
private fun InactiveTextAreaSamples() {
    TextArea(
        value = stringResource(R.string.text_area_sample),
        onValueChange = {},
        label = stringResource(R.string.text_area_read_only),
        leadingIcon = painterResource(R.drawable.sample_text_area_search),
        trailingIcon = painterResource(R.drawable.sample_text_area_info),
        readOnly = true,
    )
    TextArea(
        value = "",
        onValueChange = {},
        label = stringResource(R.string.text_area_disabled),
        leadingIcon = painterResource(R.drawable.sample_text_area_search),
        trailingIcon = painterResource(R.drawable.sample_text_area_info),
        placeholder = stringResource(R.string.text_area_placeholder),
        enabled = false,
    )
}
