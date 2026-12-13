package ir.ayantech.designsystem.sample

import androidx.annotation.StringRes
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.selection.toggleable
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.dp
import ir.ayantech.designsystem.compose.theme.ActionPalette
import ir.ayantech.designsystem.compose.theme.ActionPaletteSet
import ir.ayantech.designsystem.compose.theme.ActionPalettes
import ir.ayantech.designsystem.compose.theme.AyanTheme
import ir.ayantech.designsystem.compose.theme.Typography

internal enum class GalleryMode(@StringRes val label: Int) {
    System(R.string.gallery_mode_system),
    Light(R.string.gallery_mode_light),
    Dark(R.string.gallery_mode_dark),
}

@Composable
internal fun ThemeGallery(
    fontFamily: FontFamily,
    lightBrand: ActionPalette,
    darkBrand: ActionPalette,
    mode: GalleryMode,
    darkTheme: Boolean,
    onModeChanged: (GalleryMode) -> Unit,
    onOpenScreen: (SampleScreen) -> Unit,
) {
    var branded by rememberSaveable {
        mutableStateOf(false)
    }
    val theme = remember(darkTheme, branded, fontFamily, lightBrand, darkBrand) {
        AyanTheme(
            darkTheme = darkTheme,
            typography = Typography(fontFamily),
            actionPalettes = if (branded) {
                ActionPalettes(
                    primary = ActionPaletteSet(light = lightBrand, dark = darkBrand),
                )
            } else {
                ActionPalettes()
            },
        )
    }
    AyanTheme(theme = theme) {
        val colors = theme.colors
        val space = AyanTheme.space
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(colors.palette.neutral01)
                .safeDrawingPadding(),
            contentPadding = PaddingValues(
                start = space.x2Large,
                end = space.x2Large,
                bottom = space.x3Large,
            ),
            verticalArrangement = Arrangement.spacedBy(space.x3Large),
        ) {
            item("controls") {
                GalleryControls(
                    mode = mode,
                    branded = branded,
                    onModeChanged = onModeChanged,
                    onBrandChanged = { enabled ->
                        branded = enabled
                    },
                    onOpenScreen = onOpenScreen,
                )
            }
            galleryColors()
            item("type") {
                GallerySection(R.string.gallery_typography) {
                    GalleryTypography()
                }
            }
            item("corners") {
                GallerySection(R.string.gallery_corners) {
                    GalleryCorners()
                }
            }
            item("space") {
                GallerySection(R.string.gallery_spacing) {
                    GallerySpacing()
                }
            }

            item("icon-and-stroke") {
                GallerySection(R.string.gallery_icons_and_strokes) {
                    GalleryIconAndStrokes()
                }
            }
        }
    }
}

@Composable
private fun GalleryControls(
    mode: GalleryMode,
    branded: Boolean,
    onModeChanged: (GalleryMode) -> Unit,
    onBrandChanged: (Boolean) -> Unit,
    onOpenScreen: (SampleScreen) -> Unit,
) {
    val space = AyanTheme.space
    val colors = AyanTheme.colors
    Column(
        modifier = Modifier.fillMaxWidth().padding(top = space.medium),
    ) {
        BasicText(
            text = stringResource(R.string.gallery_title),
            modifier = Modifier.semantics {
                heading()
            },
            style = AyanTheme.typography.text5Bold.copy(color = colors.palette.neutral10),
        )
        GalleryAppearanceControls(mode = mode, onModeChanged = onModeChanged)
        FlowRow(horizontalArrangement = Arrangement.spacedBy(space.medium)) {
            Box(
                modifier = Modifier
                    .heightIn(min = 48.dp)
                    .toggleable(value = branded, role = Role.Switch, onValueChange = onBrandChanged)
                    .padding(horizontal = space.small),
                contentAlignment = Alignment.CenterStart,
            ) {
                val label = if (branded) {
                    R.string.gallery_sample_brand_active
                } else {
                    R.string.gallery_sample_brand
                }
                GalleryLabel(text = stringResource(label))
            }
            for (destination in SampleScreen.destinations) {
                Box(
                    modifier = Modifier
                        .heightIn(min = 48.dp)
                        .clickable(role = Role.Button) {
                            onOpenScreen.invoke(destination)
                        }
                        .padding(horizontal = space.small),
                    contentAlignment = Alignment.CenterStart,
                ) {
                    GalleryLabel(text = stringResource(destination.label))
                }
            }
        }
    }
}

@Composable
internal fun GalleryAppearanceControls(
    mode: GalleryMode,
    onModeChanged: (GalleryMode) -> Unit,
) {
    val space = AyanTheme.space
    val colors = AyanTheme.colors
    val controlShape = RoundedCornerShape(AyanTheme.radius.medium)
    Column(modifier = Modifier.fillMaxWidth()) {
        FlowRow(
            modifier = Modifier.selectableGroup(),
            horizontalArrangement = Arrangement.spacedBy(space.small),
            verticalArrangement = Arrangement.spacedBy(space.small),
        ) {
            for (option in GalleryMode.entries) {
                val selected = option == mode
                Box(
                    modifier = Modifier
                        .heightIn(min = 48.dp)
                        .clip(controlShape)
                        .selectable(selected = selected, role = Role.RadioButton) {
                            onModeChanged.invoke(option)
                        }
                        .padding(horizontal = space.large, vertical = space.small),
                    contentAlignment = Alignment.Center,
                ) {
                    val indicator = if (selected) {
                        Modifier.background(colors.palette.neutral03, controlShape)
                    } else {
                        Modifier.border(1.dp, colors.palette.neutral05, controlShape)
                    }
                    val labelPadding = Modifier.padding(
                        horizontal = space.medium,
                        vertical = space.small,
                    )
                    BasicText(
                        text = stringResource(option.label),
                        modifier = indicator.then(labelPadding),
                        style = AyanTheme.typography.text7Medium.copy(color = colors.palette.neutral10),
                    )
                }
            }
        }
        ColorSwatch(
            label = stringResource(R.string.gallery_theme_color_sample),
            fill = colors.palette.primary02,
            modifier = Modifier.fillMaxWidth(),
        )
    }
}

@Composable
internal fun GallerySection(@StringRes title: Int, content: @Composable () -> Unit) {
    val colors = AyanTheme.colors
    Column(verticalArrangement = Arrangement.spacedBy(AyanTheme.space.medium)) {
        BasicText(
            text = stringResource(title),
            modifier = Modifier.semantics {
                heading()
            },
            style = AyanTheme.typography.text3Medium.copy(color = colors.palette.neutral10),
        )
        content.invoke()
    }
}

@Composable
internal fun GalleryLabel(modifier: Modifier = Modifier, text: String) {
    val colors = AyanTheme.colors
    BasicText(
        text = text,
        modifier = modifier,
        style = AyanTheme.typography.text4Regular.copy(color = colors.palette.neutral10),
    )
}
