package ir.ayantech.designsystem.sample

import androidx.annotation.StringRes
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import ir.ayantech.designsystem.compose.component.button.AyanButtonSize
import ir.ayantech.designsystem.compose.component.button.AyanButtonSpecimen
import ir.ayantech.designsystem.compose.component.button.AyanButtonSpecimenState
import ir.ayantech.designsystem.compose.component.button.AyanButtonStyle
import ir.ayantech.designsystem.compose.component.button.AyanButtonTone
import ir.ayantech.designsystem.compose.theme.AyanTheme

@Composable
internal fun ButtonMatrix(
    tone: AyanButtonTone,
    state: AyanButtonSpecimenState,
    onClick: () -> Unit,
) {
    BoxWithConstraints(Modifier.fillMaxWidth()) {
        val columnsFit = maxWidth >= 348.dp && LocalDensity.current.fontScale <= 1f
        Column(verticalArrangement = Arrangement.spacedBy(4.dp)) {
            if (columnsFit) {
                Row(horizontalArrangement = Arrangement.spacedBy(2.dp)) {
                    for (style in AyanButtonStyle.entries) {
                        ButtonMatrixHeading(style.galleryLabel(), Modifier.weight(1f))
                    }
                }
            }
            for (size in AyanButtonSize.entries) {
                ButtonMatrixHeading(size.galleryLabel())
                if (columnsFit) {
                    Row(horizontalArrangement = Arrangement.spacedBy(2.dp)) {
                        for (style in AyanButtonStyle.entries) {
                            Box(Modifier.weight(1f), contentAlignment = Alignment.Center) {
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
                } else {
                    for (style in AyanButtonStyle.entries) {
                        ButtonMatrixHeading(style.galleryLabel())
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
}

@Composable
private fun ButtonMatrixSpecimen(
    tone: AyanButtonTone,
    state: AyanButtonSpecimenState,
    size: AyanButtonSize,
    style: AyanButtonStyle,
    onClick: () -> Unit,
) {
    AyanButtonSpecimen(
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
internal fun ButtonMatrixHeading(@StringRes label: Int, modifier: Modifier = Modifier) {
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
internal fun AyanButtonTone.galleryLabel(): Int {
    return when (this) {
        AyanButtonTone.Primary -> {
            R.string.gallery_primary
        }

        AyanButtonTone.Secondary -> {
            R.string.gallery_secondary
        }

        AyanButtonTone.Error -> {
            R.string.gallery_error
        }

        AyanButtonTone.Warning -> {
            R.string.gallery_warning
        }

        AyanButtonTone.Success -> {
            R.string.gallery_success
        }
    }
}

@StringRes
internal fun AyanButtonSpecimenState.galleryLabel(): Int {
    return when (this) {
        AyanButtonSpecimenState.Enabled -> {
            R.string.button_gallery_enabled
        }

        AyanButtonSpecimenState.Hovered -> {
            R.string.button_gallery_hovered
        }

        AyanButtonSpecimenState.Focused -> {
            R.string.button_gallery_focused
        }

        AyanButtonSpecimenState.Pressed -> {
            R.string.button_gallery_pressed
        }

        AyanButtonSpecimenState.Disabled -> {
            R.string.button_gallery_disabled
        }

        AyanButtonSpecimenState.Loading -> {
            R.string.button_gallery_loading
        }
    }
}

@StringRes
private fun AyanButtonStyle.galleryLabel(): Int {
    return when (this) {
        AyanButtonStyle.Filled -> {
            R.string.button_gallery_filled
        }

        AyanButtonStyle.Outlined -> {
            R.string.button_gallery_outlined
        }

        AyanButtonStyle.Text -> {
            R.string.button_gallery_text
        }
    }
}

@StringRes
private fun AyanButtonSize.galleryLabel(): Int {
    return when (this) {
        AyanButtonSize.Small -> {
            R.string.button_gallery_small
        }

        AyanButtonSize.Medium -> {
            R.string.button_gallery_medium
        }

        AyanButtonSize.Large -> {
            R.string.button_gallery_large
        }

        AyanButtonSize.ExtraLarge -> {
            R.string.button_gallery_extra_large
        }

        AyanButtonSize.DoubleExtraLarge -> {
            R.string.button_gallery_double_extra_large
        }
    }
}
