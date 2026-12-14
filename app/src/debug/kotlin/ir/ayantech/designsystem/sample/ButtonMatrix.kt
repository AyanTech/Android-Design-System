package ir.ayantech.designsystem.sample

import androidx.annotation.StringRes
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import ir.ayantech.designsystem.compose.component.button.ButtonSize
import ir.ayantech.designsystem.compose.component.button.ButtonSpecimen
import ir.ayantech.designsystem.compose.component.button.ButtonSpecimenState
import ir.ayantech.designsystem.compose.component.button.ButtonStyle
import ir.ayantech.designsystem.compose.component.button.ButtonTone
import ir.ayantech.designsystem.compose.theme.AyanTheme

@Composable
internal fun ButtonMatrix(
    tone: ButtonTone,
    state: ButtonSpecimenState,
    onClick: () -> Unit,
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        for (style in ButtonStyle.entries) {
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(4.dp),
            ) {
                ButtonMatrixHeading(label = style.galleryLabel())
                for (size in ButtonSize.entries) {
                    ButtonMatrixHeading(label = size.galleryLabel())
                    ButtonMatrixSpecimen(
                        onClick = onClick,
                        tone = tone,
                        state = state,
                        size = size,
                        style = style,
                    )
                }
            }
        }
    }
}

@Composable
private fun ButtonMatrixSpecimen(
    tone: ButtonTone,
    state: ButtonSpecimenState,
    size: ButtonSize,
    style: ButtonStyle,
    onClick: () -> Unit,
) {
    ButtonSpecimen(
        label = stringResource(R.string.button_gallery_action),
        onClick = onClick,
        tone = tone,
        state = state,
        size = size,
        style = style,
        leadingIcon = painterResource(R.drawable.sample_chevron_start),
        trailingIcon = painterResource(R.drawable.sample_chevron_end),
    )
}

@Composable
internal fun ButtonMatrixHeading(modifier: Modifier = Modifier, @StringRes label: Int) {
    val theme = AyanTheme.current
    BasicText(
        text = stringResource(label),
        modifier = modifier.semantics {
            heading()
        },
        style = theme.typography.text11Bold.copy(
            color = theme.colors.text.gray1,
            textAlign = TextAlign.Center,
        ),
    )
}

@StringRes
internal fun ButtonTone.galleryLabel(): Int {
    return when (this) {
        ButtonTone.Primary -> {
            R.string.gallery_primary
        }

        ButtonTone.Secondary -> {
            R.string.gallery_secondary
        }

        ButtonTone.Error -> {
            R.string.gallery_error
        }

        ButtonTone.Warning -> {
            R.string.gallery_warning
        }

        ButtonTone.Success -> {
            R.string.gallery_success
        }
    }
}

@StringRes
internal fun ButtonSpecimenState.galleryLabel(): Int {
    return when (this) {
        ButtonSpecimenState.Enabled -> {
            R.string.button_gallery_enabled
        }

        ButtonSpecimenState.Hovered -> {
            R.string.button_gallery_hovered
        }

        ButtonSpecimenState.Focused -> {
            R.string.button_gallery_focused
        }

        ButtonSpecimenState.Pressed -> {
            R.string.button_gallery_pressed
        }

        ButtonSpecimenState.Disabled -> {
            R.string.button_gallery_disabled
        }

        ButtonSpecimenState.Loading -> {
            R.string.button_gallery_loading
        }
    }
}

@StringRes
internal fun ButtonStyle.galleryLabel(): Int {
    return when (this) {
        ButtonStyle.Filled -> {
            R.string.button_gallery_filled
        }

        ButtonStyle.Outlined -> {
            R.string.button_gallery_outlined
        }

        ButtonStyle.Text -> {
            R.string.button_gallery_text
        }
    }
}

@StringRes
internal fun ButtonSize.galleryLabel(): Int {
    return when (this) {
        ButtonSize.Small -> {
            R.string.button_gallery_small
        }

        ButtonSize.Medium -> {
            R.string.button_gallery_medium
        }

        ButtonSize.Large -> {
            R.string.button_gallery_large
        }

        ButtonSize.ExtraLarge -> {
            R.string.button_gallery_extra_large
        }

        ButtonSize.DoubleExtraLarge -> {
            R.string.button_gallery_double_extra_large
        }
    }
}
