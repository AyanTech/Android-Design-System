package ir.ayantech.designsystem.sample

import android.content.res.Configuration
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalInspectionMode
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewParameter
import androidx.compose.ui.tooling.preview.PreviewParameterProvider
import androidx.compose.ui.unit.dp
import ir.ayantech.designsystem.compose.component.button.AyanButtonSpecimenState
import ir.ayantech.designsystem.compose.component.button.AyanButtonTone
import ir.ayantech.designsystem.compose.theme.AyanTheme
import ir.ayantech.designsystem.compose.theme.AyanTypography

internal class ButtonTonePreviewProvider : PreviewParameterProvider<AyanButtonTone> {
    override val values: Sequence<AyanButtonTone> = AyanButtonTone.entries.asSequence()
}

@Preview(name = "Button matrix – Light", widthDp = 390, locale = "en")
@Composable
private fun LightButtonMatrixPreview(
    @PreviewParameter(ButtonTonePreviewProvider::class) tone: AyanButtonTone,
) {
    ButtonStatePreviews(tone = tone, dark = false, persian = false)
}

@Preview(
    name = "Button matrix – Dark",
    widthDp = 390,
    locale = "en",
    uiMode = Configuration.UI_MODE_NIGHT_YES,
)
@Composable
private fun DarkButtonMatrixPreview(
    @PreviewParameter(ButtonTonePreviewProvider::class) tone: AyanButtonTone,
) {
    ButtonStatePreviews(tone = tone, dark = true, persian = false)
}

@Preview(name = "Button matrix – Light Persian RTL", widthDp = 390, locale = "fa")
@Composable
private fun LightPersianButtonMatrixPreview(
    @PreviewParameter(ButtonTonePreviewProvider::class) tone: AyanButtonTone,
) {
    ButtonStatePreviews(tone = tone, dark = false, persian = true)
}

@Preview(
    name = "Button matrix – Dark Persian RTL",
    widthDp = 390,
    locale = "fa",
    uiMode = Configuration.UI_MODE_NIGHT_YES,
)
@Composable
private fun DarkPersianButtonMatrixPreview(
    @PreviewParameter(ButtonTonePreviewProvider::class) tone: AyanButtonTone,
) {
    ButtonStatePreviews(tone = tone, dark = true, persian = true)
}

@Composable
private fun ButtonStatePreviews(tone: AyanButtonTone, dark: Boolean, persian: Boolean) {
    val theme = remember(dark) {
        AyanTheme(darkTheme = dark, typography = AyanTypography(SampleFont))
    }
    AyanTheme(theme = theme) {
        if (LocalInspectionMode.current) {
            Column(
                modifier = Modifier.fillMaxWidth().background(theme.colors.background.default).padding(6.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                ButtonMatrixHeading(label = tone.galleryLabel())
                for (state in AyanButtonSpecimenState.entries) {
                    ButtonPreviewSection(tone, state)
                }
            }
        } else {
            ButtonGalleryLocale(persian) {
                LazyColumn(
                    modifier = Modifier.fillMaxSize()
                        .background(theme.colors.background.default)
                        .safeDrawingPadding(),
                    contentPadding = PaddingValues(6.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp),
                ) {
                    item {
                        ButtonMatrixHeading(label = tone.galleryLabel())
                    }
                    items(AyanButtonSpecimenState.entries, key = { state ->
                        state.name
                    }) { state ->
                        ButtonPreviewSection(tone, state)
                    }
                }
            }
        }
    }
}

@Composable
private fun ButtonPreviewSection(tone: AyanButtonTone, state: AyanButtonSpecimenState) {
    Column(verticalArrangement = Arrangement.spacedBy(8.dp)) {
        ButtonMatrixHeading(label = state.galleryLabel())
        ButtonMatrix(tone = tone, state = state, onClick = {})
    }
}
