package ir.ayantech.designsystem.sample

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import ir.ayantech.designsystem.compose.component.textarea.TextArea
import ir.ayantech.designsystem.compose.component.textarea.TextAreaStatus
import ir.ayantech.designsystem.compose.theme.AyanTheme
import ir.ayantech.designsystem.compose.theme.Typography

internal enum class TextAreaGalleryState {
    Default,
    Hovered,
    Focused,
    Error,
    Success,
    ReadOnly,
    Disabled,
}

@Composable
internal fun TextAreaSpecimen(
    state: TextAreaGalleryState,
    filled: Boolean,
    dark: Boolean,
    width: Dp? = 383.dp,
    controls: @Composable () -> Unit = {},
) {
    val theme = remember(dark) {
        AyanTheme(darkTheme = dark, typography = Typography(SampleFont))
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
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            controls()
            GalleryLabel(text = state.name)
            TextAreaSpecimenInput(state, filled, width)
        }
    }
}

@Composable
private fun TextAreaSpecimenInput(state: TextAreaGalleryState, filled: Boolean, width: Dp?) {
    val initialValue = if (filled) {
        stringResource(R.string.text_area_specimen_body).take(100)
    } else {
        ""
    }
    var value by rememberSaveable(state, filled) {
        mutableStateOf(initialValue)
    }
    val focusRequester = remember {
        FocusRequester()
    }
    LaunchedEffect(state, focusRequester) {
        if (state == TextAreaGalleryState.Focused) {
            focusRequester.requestFocus()
        }
    }
    TextArea(
        modifier = Modifier
            .focusRequester(focusRequester)
            .then(
                if (width == null) {
                    Modifier.fillMaxWidth()
                } else {
                    Modifier.width(width)
                },
            ),
        value = value,
        onValueChange = { updatedValue ->
            value = updatedValue
        },
        label = stringResource(R.string.text_area_specimen_title),
        placeholder = if (state == TextAreaGalleryState.Error || state == TextAreaGalleryState.Focused) {
            ""
        } else {
            stringResource(R.string.text_area_specimen_placeholder)
        },
        helperText = stringResource(R.string.text_area_specimen_helper),
        maxLength = 100,
        enabled = state != TextAreaGalleryState.Disabled,
        readOnly = state == TextAreaGalleryState.ReadOnly,
        status = state.status(),
        leadingIcon = painterResource(R.drawable.sample_text_area_search),
        trailingIcon = painterResource(R.drawable.sample_text_area_info),
        helperIcon = painterResource(R.drawable.sample_text_area_helper),
    )
}

private fun TextAreaGalleryState.status(): TextAreaStatus {
    return when (this) {
        TextAreaGalleryState.Error -> {
            TextAreaStatus.Error
        }

        TextAreaGalleryState.Success -> {
            TextAreaStatus.Success
        }

        else -> {
            TextAreaStatus.None
        }
    }
}
