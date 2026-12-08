package ir.ayantech.designsystem.sample

import androidx.annotation.StringRes
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import ir.ayantech.designsystem.compose.theme.AyanTheme
import ir.ayantech.designsystem.compose.theme.AyanTypography

internal enum class SampleScreen(@StringRes val label: Int) {
    Foundations(R.string.gallery_title),
    Colors(R.string.gallery_colors),
    Typography(R.string.gallery_typography),
    ButtonDemo(R.string.gallery_button_demo);

    companion object {
        val destinations = listOf(Colors, Typography, ButtonDemo)
    }
}

@Composable
internal fun ThemeSamplesScreen(
    screen: SampleScreen,
    darkTheme: Boolean,
    onBack: (() -> Unit)? = null,
) {
    val theme = remember(darkTheme) {
        AyanTheme(darkTheme = darkTheme, typography = AyanTypography(SampleFont))
    }
    AyanTheme(theme = theme) {
        val colors = theme.colors
        val spacing = theme.spacing
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(colors.palette.neutral01)
                .safeDrawingPadding(),
        ) {
            if (onBack != null) {
                Column(
                    modifier = Modifier
                        .heightIn(min = 48.dp)
                        .clickable(role = Role.Button, onClick = onBack)
                        .padding(spacing.spaceMedium),
                    verticalArrangement = Arrangement.Center,
                ) {
                    GalleryLabel(text = stringResource(R.string.gallery_back_to_foundations))
                }
            }
            LazyColumn(
                modifier = Modifier.fillMaxSize(),
                contentPadding = PaddingValues(
                    horizontal = spacing.space2XLarge,
                    vertical = spacing.spaceMedium,
                ),
                verticalArrangement = Arrangement.spacedBy(spacing.space3XLarge),
            ) {
                when (screen) {
                    SampleScreen.Colors -> {
                        galleryColors()
                    }

                    SampleScreen.Typography -> {
                        item("typography") {
                            GallerySection(R.string.gallery_typography) {
                                GalleryTypography()
                            }
                        }
                    }

                    SampleScreen.Foundations, SampleScreen.ButtonDemo -> {
                        error("Expected Colors or Typography.")
                    }
                }
            }
        }
    }
}
