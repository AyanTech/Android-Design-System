package ir.ayantech.designsystem.sample

import android.content.res.Configuration
import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import ir.ayantech.designsystem.compose.component.button.ButtonSpecimenState
import ir.ayantech.designsystem.compose.component.fab.FabSize
import ir.ayantech.designsystem.compose.component.fab.FabSpecimen
import ir.ayantech.designsystem.compose.component.fab.FabTone
import ir.ayantech.designsystem.compose.theme.AyanTheme
import ir.ayantech.designsystem.compose.theme.AyanTypography

internal val fabGalleryStates = listOf(
    ButtonSpecimenState.Enabled,
    ButtonSpecimenState.Hovered,
    ButtonSpecimenState.Focused,
    ButtonSpecimenState.Pressed,
)

@Composable
internal fun FabMatrix(
    tone: FabTone,
    state: ButtonSpecimenState,
    onClick: () -> Unit,
) {
    val label = stringResource(R.string.fab_gallery_label)
    val description = stringResource(R.string.icon_button_gallery_action)
    Column(
        modifier = Modifier.fillMaxWidth(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.spacedBy(12.dp),
    ) {
        for (size in FabSize.entries.reversed()) {
            ButtonMatrixHeading(label = size.galleryLabel())
            FlowRow(
                horizontalArrangement = Arrangement.spacedBy(24.dp, Alignment.CenterHorizontally),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                val icon = painterResource(R.drawable.sample_icon_button_chevron)
                FabSpecimen(
                    icon = icon,
                    label = null,
                    contentDescription = description,
                    onClick = onClick,
                    tone = tone,
                    size = size,
                    state = state,
                )
                FabSpecimen(
                    icon = icon,
                    label = label,
                    contentDescription = null,
                    onClick = onClick,
                    tone = tone,
                    size = size,
                    state = state,
                )
            }
        }
    }
}

internal fun FabTone.galleryLabel(): Int {
    return when (this) {
        FabTone.Primary -> {
            R.string.gallery_primary
        }

        FabTone.Secondary -> {
            R.string.gallery_secondary
        }
    }
}

private fun FabSize.galleryLabel(): Int {
    return when (this) {
        FabSize.Small -> {
            R.string.button_gallery_small
        }

        FabSize.Medium -> {
            R.string.button_gallery_medium
        }

        FabSize.Large -> {
            R.string.button_gallery_large
        }
    }
}

@Preview(name = "Floating action buttons - Light", widthDp = 390, heightDp = 1000, locale = "en")
@Preview(
    name = "Floating action buttons - Dark Persian RTL",
    widthDp = 390,
    heightDp = 1000,
    locale = "fa",
    uiMode = Configuration.UI_MODE_NIGHT_YES,
)
@Composable
private fun FabMatrixPreview() {
    val theme = AyanTheme(
        darkTheme = isSystemInDarkTheme(),
        typography = AyanTypography(SampleFont),
    )
    AyanTheme(theme = theme) {
        Column(
            modifier = Modifier
                .background(theme.colors.background.default)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            for (tone in FabTone.entries) {
                ButtonMatrixHeading(label = tone.galleryLabel())
                for (state in fabGalleryStates) {
                    ButtonMatrixHeading(label = state.galleryLabel())
                    FabMatrix(tone = tone, state = state, onClick = {})
                }
            }
        }
    }
}
