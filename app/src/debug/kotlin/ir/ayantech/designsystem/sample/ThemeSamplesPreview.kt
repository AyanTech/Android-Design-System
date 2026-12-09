package ir.ayantech.designsystem.sample

import android.content.res.Configuration
import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import ir.ayantech.designsystem.compose.theme.AyanTheme
import ir.ayantech.designsystem.compose.theme.AyanTypography

@Preview(name = "Theme color sample – Interactive", widthDp = 390)
@Composable
private fun ThemeColorSamplePreview() {
    var mode by rememberSaveable {
        mutableStateOf(GalleryMode.Light)
    }
    val systemDark = isSystemInDarkTheme()
    val darkTheme = mode == GalleryMode.Dark || (mode == GalleryMode.System && systemDark)
    val theme = remember(darkTheme) {
        AyanTheme(darkTheme = darkTheme, typography = AyanTypography(SampleFont))
    }
    AyanTheme(theme = theme) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(theme.colors.palette.neutral01)
                .safeDrawingPadding()
                .padding(theme.spacing.space2XLarge),
        ) {
            GalleryAppearanceControls(
                mode = mode,
                onModeChanged = { selectedMode ->
                    mode = selectedMode
                },
            )
        }
    }
}

@Preview(name = "Buttons – Light", widthDp = 390, heightDp = 700)
@Composable
private fun ButtonsLightPreview() {
    ButtonDemo(darkTheme = false)
}

@Preview(name = "Buttons – Dark RTL", widthDp = 390, heightDp = 700, locale = "fa")
@Composable
private fun ButtonsDarkRtlPreview() {
    ButtonDemo(darkTheme = true)
}

@Preview(name = "Colors – Light", widthDp = 390, heightDp = 860)
@Composable
private fun ColorsLightPreview() {
    ThemeSamplesScreen(screen = SampleScreen.Colors, darkTheme = false)
}

@Preview(name = "Colors – Dark", widthDp = 390, heightDp = 860)
@Composable
private fun ColorsDarkPreview() {
    ThemeSamplesScreen(screen = SampleScreen.Colors, darkTheme = true)
}

@Preview(name = "Typography – Light", widthDp = 390, heightDp = 860)
@Composable
private fun TypographyLightPreview() {
    ThemeSamplesScreen(screen = SampleScreen.Typography, darkTheme = false)
}

@Preview(name = "Typography – Dark", widthDp = 390, heightDp = 860)
@Composable
private fun TypographyDarkPreview() {
    ThemeSamplesScreen(screen = SampleScreen.Typography, darkTheme = true)
}

@Preview(name = "Service colors – Light", widthDp = 390, heightDp = 860)
@Preview(
    name = "Service colors – Dark",
    widthDp = 390,
    heightDp = 860,
    uiMode = Configuration.UI_MODE_NIGHT_YES,
)
@Composable
private fun ServiceColorsPreview() {
    val theme = AyanTheme(
        darkTheme = isSystemInDarkTheme(),
        typography = AyanTypography(SampleFont),
    )
    AyanTheme(theme = theme) {
        val colors = theme.colors
        LazyColumn(
            modifier = Modifier.background(colors.palette.neutral01),
            contentPadding = PaddingValues(theme.spacing.space2XLarge),
        ) {
            item {
                ServiceColorSwatches()
            }
        }
    }
}
