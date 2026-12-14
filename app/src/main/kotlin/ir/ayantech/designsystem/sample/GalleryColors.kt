package ir.ayantech.designsystem.sample

import androidx.annotation.StringRes
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyListScope
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.style.TextDirection
import androidx.compose.ui.unit.dp
import ir.ayantech.designsystem.compose.theme.AyanTheme
import ir.ayantech.designsystem.compose.theme.color.ActionColorRoles
import ir.ayantech.designsystem.compose.theme.color.BackgroundColorRoles
import ir.ayantech.designsystem.compose.theme.color.BorderColorRoles
import ir.ayantech.designsystem.compose.theme.color.ColorPalette
import ir.ayantech.designsystem.compose.theme.color.Colors
import ir.ayantech.designsystem.compose.theme.color.IconColorRoles
import ir.ayantech.designsystem.compose.theme.color.LayerColorRoles
import ir.ayantech.designsystem.compose.theme.color.ServiceColorRoles
import ir.ayantech.designsystem.compose.theme.color.TextColorRoles
import java.util.Locale

internal fun LazyListScope.galleryColors() {
    ColorFamilies.forEachIndexed { index, family ->
        item(key = family.label) {
            if (index == 0) {
                GallerySection(R.string.gallery_colors) {
                    ColorFamilySwatches(family)
                }
            } else {
                ColorFamilySwatches(family)
            }
        }
    }
    item("service-colors") {
        ServiceColorSwatches()
    }
    item("text-colors") {
        GallerySection(R.string.gallery_text_colors) {
            NamedColorSwatches(LightColors.text, DarkColors.text, TextColorTokens)
        }
    }
    item("action-colors") {
        GallerySection(R.string.gallery_action_colors) {
            NamedColorSwatches(LightColors.action, DarkColors.action, ActionColorTokens)
        }
    }
    item("border-colors") {
        GallerySection(R.string.gallery_border_colors) {
            NamedColorSwatches(LightColors.border, DarkColors.border, BorderColorTokens)
        }
    }
    item("icon-colors") {
        GallerySection(R.string.gallery_icon_colors) {
            NamedColorSwatches(LightColors.icon, DarkColors.icon, IconColorTokens)
        }
    }
    item("background-colors") {
        GallerySection(R.string.gallery_background_colors) {
            NamedColorSwatches(LightColors.background, DarkColors.background, BackgroundColorTokens)
        }
    }
    item("layer-colors") {
        GallerySection(R.string.gallery_layer_colors) {
            NamedColorSwatches(LightColors.layer, DarkColors.layer, LayerColorTokens)
        }
    }
}

@Composable
internal fun ServiceColorSwatches() {
    GallerySection(R.string.gallery_service_colors) {
        NamedColorSwatches(LightColors.service, DarkColors.service, ServiceColorTokens)
    }
}

@Composable
private fun ColorFamilySwatches(family: ColorFamily) {
    val theme = AyanTheme.current
    val colors = theme.colors
    val space = theme.space
    val light = family.swatches.invoke(LightColors.palette)
    val dark = family.swatches.invoke(DarkColors.palette)
    val columnSpacing = Arrangement.spacedBy(space.medium)
    val headingStyle = theme.typography.text7Medium.copy(color = colors.palette.neutral10)

    Column(verticalArrangement = Arrangement.spacedBy(space.small)) {
        BasicText(
            text = stringResource(family.label),
            modifier = Modifier.semantics {
                heading()
            },
            style = headingStyle,
        )
        ColorModeHeaders()
        for (index in light.indices) {
            val step = String.format(Locale.ROOT, "%02d", index + 1)
            Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = columnSpacing) {
                ColorSwatch(modifier = Modifier.weight(1f), label = step, fill = light[index])
                ColorSwatch(modifier = Modifier.weight(1f), label = step, fill = dark[index])
            }
        }
    }
}

@Composable
private fun <T> NamedColorSwatches(light: T, dark: T, tokens: List<Pair<String, (T) -> Color>>) {
    val theme = AyanTheme.current
    val colors = theme.colors
    val space = theme.space
    val columnSpacing = Arrangement.spacedBy(space.medium)
    val labelStyle = theme.typography.text7Medium.copy(
        color = colors.palette.neutral10,
        textDirection = TextDirection.Ltr,
    )

    Column(verticalArrangement = Arrangement.spacedBy(space.small)) {
        ColorModeHeaders()
        for ((label, color) in tokens) {
            Column {
                BasicText(text = label, style = labelStyle)
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = columnSpacing) {
                    ColorSwatch(modifier = Modifier.weight(1f), label = null, fill = color.invoke(light))
                    ColorSwatch(modifier = Modifier.weight(1f), label = null, fill = color.invoke(dark))
                }
            }
        }
    }
}

@Composable
private fun ColorModeHeaders() {
    val theme = AyanTheme.current
    val colors = theme.colors
    val columnSpacing = Arrangement.spacedBy(theme.space.medium)
    val headingStyle = theme.typography.text7Medium.copy(color = colors.palette.neutral10)
    Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = columnSpacing) {
        BasicText(
            text = stringResource(R.string.gallery_mode_light),
            modifier = Modifier.weight(1f),
            style = headingStyle,
        )
        BasicText(
            text = stringResource(R.string.gallery_mode_dark),
            modifier = Modifier.weight(1f),
            style = headingStyle,
        )
    }
}

@Composable
internal fun ColorSwatch(
    modifier: Modifier = Modifier,
    label: String?,
    fill: Color,
) {
    val theme = AyanTheme.current
    val colors = theme.colors
    val shape = RoundedCornerShape(theme.radius.medium)
    val hexLabel = String.format(Locale.ROOT, "#%06X", fill.toArgb() and 0xFFFFFF)
    val ink = if (fill.luminance() >= 0.179f) {
        Color.Black
    } else {
        Color.White
    }
    val labelStyle = theme.typography.text7Medium.copy(
        fontFamily = FontFamily.Monospace,
        textDirection = TextDirection.Ltr,
    )

    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 40.dp)
                .background(fill, shape)
                .border(1.dp, colors.palette.neutral05, shape)
                .padding(theme.space.small),
            contentAlignment = Alignment.Center,
        ) {
            if (label != null) {
                BasicText(text = label, style = labelStyle.copy(color = ink))
            }
        }
        BasicText(text = hexLabel, style = labelStyle.copy(color = colors.palette.neutral10))
    }
}

private class ColorFamily(
    @StringRes val label: Int,
    val swatches: (ColorPalette) -> List<Color>,
)

private val LightColors = Colors(darkTheme = false)

private val DarkColors = Colors(darkTheme = true)

private val ColorFamilies = listOf(
    ColorFamily(R.string.gallery_primary) { palette ->
        listOf(
            palette.primary01, palette.primary02, palette.primary03, palette.primary04,
            palette.primary05, palette.primary06, palette.primary07, palette.primary08,
            palette.primary09, palette.primary10,
        )
    },
    ColorFamily(R.string.gallery_secondary) { palette ->
        listOf(
            palette.secondary01, palette.secondary02, palette.secondary03, palette.secondary04,
            palette.secondary05, palette.secondary06, palette.secondary07, palette.secondary08,
            palette.secondary09, palette.secondary10,
        )
    },
    ColorFamily(R.string.gallery_tertiary) { palette ->
        listOf(
            palette.tertiary01, palette.tertiary02, palette.tertiary03, palette.tertiary04,
            palette.tertiary05, palette.tertiary06, palette.tertiary07, palette.tertiary08,
            palette.tertiary09, palette.tertiary10,
        )
    },
    ColorFamily(R.string.gallery_info) { palette ->
        listOf(
            palette.info01, palette.info02, palette.info03, palette.info04,
            palette.info05, palette.info06, palette.info07, palette.info08,
            palette.info09, palette.info10,
        )
    },
    ColorFamily(R.string.gallery_warning) { palette ->
        listOf(
            palette.warning01, palette.warning02, palette.warning03, palette.warning04,
            palette.warning05, palette.warning06, palette.warning07, palette.warning08,
            palette.warning09, palette.warning10,
        )
    },
    ColorFamily(R.string.gallery_error) { palette ->
        listOf(
            palette.error01, palette.error02, palette.error03, palette.error04,
            palette.error05, palette.error06, palette.error07, palette.error08,
            palette.error09, palette.error10,
        )
    },
    ColorFamily(R.string.gallery_success) { palette ->
        listOf(
            palette.success01, palette.success02, palette.success03, palette.success04,
            palette.success05, palette.success06, palette.success07, palette.success08,
            palette.success09, palette.success10,
        )
    },
    ColorFamily(R.string.gallery_neutral) { palette ->
        listOf(
            palette.neutral01, palette.neutral02, palette.neutral03, palette.neutral04,
            palette.neutral05, palette.neutral06, palette.neutral07, palette.neutral08,
            palette.neutral09, palette.neutral10,
        )
    },
)

private val TextColorTokens = listOf(
    "\$text-gray 1" to TextColorRoles::gray1,
    "\$text-gray 2" to TextColorRoles::gray2,
    "\$text-gray 3" to TextColorRoles::gray3,
    "\$text-helpertext" to TextColorRoles::helperText,
    "\$text-white" to TextColorRoles::white,
    "\$text-disabled" to TextColorRoles::disabled,
    "\$text-on-disabled" to TextColorRoles::onDisabled,
    "\$text-on-primary" to TextColorRoles::onPrimary,
    "\$text-primary" to TextColorRoles::primary,
    "\$text-primary-hover" to TextColorRoles::primaryHover,
    "\$text-primary-active" to TextColorRoles::primaryActive,
    "\$text-primary-focused" to TextColorRoles::primaryFocused,
    "\$text-secondary" to TextColorRoles::secondary,
    "\$text-secondary-hover" to TextColorRoles::secondaryHover,
    "\$text-secondary-active" to TextColorRoles::secondaryActive,
    "\$text-secondary-focused" to TextColorRoles::secondaryFocused,
    "\$text-error" to TextColorRoles::error,
    "\$text-error-hover" to TextColorRoles::errorHover,
    "\$text-error-focused" to TextColorRoles::errorFocused,
    "\$text-error-disabled" to TextColorRoles::errorDisabled,
    "\$text-warning" to TextColorRoles::warning,
    "\$text-warning-hover" to TextColorRoles::warningHover,
    "\$text-warning-focused" to TextColorRoles::warningFocused,
    "\$text-warning-disabled" to TextColorRoles::warningDisabled,
    "\$text-success" to TextColorRoles::success,
    "\$text-success-hover" to TextColorRoles::successHover,
    "\$text-success-focused" to TextColorRoles::successFocused,
    "\$text-success-disabled" to TextColorRoles::successDisabled,
    "\$text-info" to TextColorRoles::info,
    "\$text-info-hover" to TextColorRoles::infoHover,
    "\$text-info-disabled" to TextColorRoles::infoDisabled,
    "\$text-info-focused" to TextColorRoles::infoFocused,
)

private val ActionColorTokens = listOf(
    "\$action-primary" to ActionColorRoles::primary,
    "\$action-primary-hover" to ActionColorRoles::primaryHover,
    "\$action-primary-active" to ActionColorRoles::primaryActive,
    "\$action-primary-focused" to ActionColorRoles::primaryFocused,
    "\$action-Primary-pressed" to ActionColorRoles::primaryPressed,
    "\$action-Primary-colorless" to ActionColorRoles::primaryColorless,
    "\$action-secondary" to ActionColorRoles::secondary,
    "\$action-secondary-hover" to ActionColorRoles::secondaryHover,
    "\$action-secondary-focused" to ActionColorRoles::secondaryFocused,
    "\$action-secondary-pressed" to ActionColorRoles::secondaryPressed,
    "\$action-tertiay" to ActionColorRoles::tertiary,
    "\$action-gray 1" to ActionColorRoles::gray1,
    "\$action-gray 2" to ActionColorRoles::gray2,
    "\$action-gray 3" to ActionColorRoles::gray3,
    "\$action-gray 4" to ActionColorRoles::gray4,
    "\$action-disabled" to ActionColorRoles::disabled,
    "\$action-error" to ActionColorRoles::error,
    "\$action-error-hover" to ActionColorRoles::errorHover,
    "\$action-error-disabled" to ActionColorRoles::errorDisabled,
    "\$action-error-focused" to ActionColorRoles::errorFocused,
    "\$action-error-pressed" to ActionColorRoles::errorPressed,
    "\$action-error-colorless" to ActionColorRoles::errorColorless,
    "\$action-warning" to ActionColorRoles::warning,
    "\$action-warning-hover" to ActionColorRoles::warningHover,
    "\$action-warning-disabled" to ActionColorRoles::warningDisabled,
    "\$action-warning-focused" to ActionColorRoles::warningFocused,
    "\$action-warning-pressed" to ActionColorRoles::warningPressed,
    "\$action-warning-colorless" to ActionColorRoles::warningColorless,
    "\$action-success" to ActionColorRoles::success,
    "\$action-success-hover" to ActionColorRoles::successHover,
    "\$action-success-disabled" to ActionColorRoles::successDisabled,
    "\$action-success-focused" to ActionColorRoles::successFocused,
    "\$action-success-pressed" to ActionColorRoles::successPressed,
    "\$action-success-colorless" to ActionColorRoles::successColorless,
    "\$action-info" to ActionColorRoles::info,
    "\$action-info-hover" to ActionColorRoles::infoHover,
    "\$action-info-disabled" to ActionColorRoles::infoDisabled,
    "\$action-info-focused" to ActionColorRoles::infoFocused,
    "\$action-info-pressed" to ActionColorRoles::infoPressed,
    "\$action-info-colorless" to ActionColorRoles::infoColorless,
)

private val BorderColorTokens = listOf(
    "\$border-primary" to BorderColorRoles::primary,
    "\$border-primary-hover" to BorderColorRoles::primaryHover,
    "\$border-primary-focused" to BorderColorRoles::primaryFocused,
    "\$border-secondary" to BorderColorRoles::secondary,
    "\$border-secondary-hover" to BorderColorRoles::secondaryHover,
    "\$border-secondary-focused" to BorderColorRoles::secondaryFocused,
    "\$border-white" to BorderColorRoles::white,
    "\$border-black" to BorderColorRoles::black,
    "\$border-gray 1" to BorderColorRoles::gray1,
    "\$border-gray 2" to BorderColorRoles::gray2,
    "\$border-gray 3" to BorderColorRoles::gray3,
    "\$border-disabled" to BorderColorRoles::disabled,
    "\$border-on-disabled" to BorderColorRoles::onDisabled,
    "\$border-divider" to BorderColorRoles::divider,
    "\$border-error" to BorderColorRoles::error,
    "\$border-error-hover" to BorderColorRoles::errorHover,
    "\$border-error-disabled" to BorderColorRoles::errorDisabled,
    "\$border-error-focused" to BorderColorRoles::errorFocused,
    "\$border-warning" to BorderColorRoles::warning,
    "\$border-warning-hover" to BorderColorRoles::warningHover,
    "\$border-warning-disabled" to BorderColorRoles::warningDisabled,
    "\$border-warning-focused" to BorderColorRoles::warningFocused,
    "\$border-success" to BorderColorRoles::success,
    "\$border-success-hover" to BorderColorRoles::successHover,
    "\$border-success-disabled" to BorderColorRoles::successDisabled,
    "\$border-success-focused" to BorderColorRoles::successFocused,
    "\$border-info" to BorderColorRoles::info,
    "\$border-info-hover" to BorderColorRoles::infoHover,
    "\$border-info-disabled" to BorderColorRoles::infoDisabled,
    "\$border-info-focused" to BorderColorRoles::infoFocused,
)

private val IconColorTokens = listOf(
    "\$icon-primary" to IconColorRoles::primary,
    "\$icon-primary-hover" to IconColorRoles::primaryHover,
    "\$icon-primary-active" to IconColorRoles::primaryActive,
    "\$icon-primary-focused" to IconColorRoles::primaryFocused,
    "\$icon-secondary" to IconColorRoles::secondary,
    "\$icon-secondary-hover" to IconColorRoles::secondaryHover,
    "\$icon-secondary-focused" to IconColorRoles::secondaryFocused,
    "\$icon-white" to IconColorRoles::white,
    "\$icon-Black" to IconColorRoles::black,
    "\$icon-gray 1" to IconColorRoles::gray1,
    "\$icon-gray 2" to IconColorRoles::gray2,
    "\$icon-gray 3" to IconColorRoles::gray3,
    "\$icon-gray 4" to IconColorRoles::gray4,
    "\$icon-disabled" to IconColorRoles::disabled,
    "\$icon-on-disabled" to IconColorRoles::onDisabled,
    "\$icon-error" to IconColorRoles::error,
    "\$icon-error-hover" to IconColorRoles::errorHover,
    "\$icon-error-disabled" to IconColorRoles::errorDisabled,
    "\$icon-error-focused" to IconColorRoles::errorFocused,
    "\$icon-warning" to IconColorRoles::warning,
    "\$icon-warning-hover" to IconColorRoles::warningHover,
    "\$icon-warning-disabled" to IconColorRoles::warningDisabled,
    "\$icon-warning-focused" to IconColorRoles::warningFocused,
    "\$icon-success" to IconColorRoles::success,
    "\$icon-success-hover" to IconColorRoles::successHover,
    "\$icon-success-disabled" to IconColorRoles::successDisabled,
    "\$icon-success-focused" to IconColorRoles::successFocused,
    "\$icon-info" to IconColorRoles::info,
    "\$icon-info-hover" to IconColorRoles::infoHover,
    "\$icon-info-disabled" to IconColorRoles::infoDisabled,
    "\$icon-info-focused" to IconColorRoles::infoFocused,
)

private val BackgroundColorTokens = listOf(
    "\$background" to BackgroundColorRoles::default,
    "\$background-alt" to BackgroundColorRoles::alt,
    "\$background-hover" to BackgroundColorRoles::hover,
    "\$background-disabled" to BackgroundColorRoles::disabled,
    "\$background-inverse" to BackgroundColorRoles::inverse,
    "\$background-inverse-hover" to BackgroundColorRoles::inverseHover,
    "\$background-brand" to BackgroundColorRoles::brand,
    "\$background-error" to BackgroundColorRoles::error,
)

private val LayerColorTokens = listOf(
    "\$layer 1" to LayerColorRoles::level1,
    "\$layer 2" to LayerColorRoles::level2,
    "\$layer 3" to LayerColorRoles::level3,
    "\$layer 4" to LayerColorRoles::level4,
    "\$layer 5" to LayerColorRoles::level5,
    "\$layer 1-hover" to LayerColorRoles::level1Hover,
    "\$layer 2-hover" to LayerColorRoles::level2Hover,
    "\$layer 3-hover" to LayerColorRoles::level3Hover,
    "\$layer 4-hover" to LayerColorRoles::level4Hover,
    "\$layer 5-hover" to LayerColorRoles::level5Hover,
    "\$layer 1-active" to LayerColorRoles::level1Active,
    "\$layer 2-active" to LayerColorRoles::level2Active,
    "\$layer 3-active" to LayerColorRoles::level3Active,
    "\$layer 4-active" to LayerColorRoles::level4Active,
    "\$layer 5-active" to LayerColorRoles::level5Active,
    "\$layer 1-selected" to LayerColorRoles::level1Selected,
    "\$layer 2-selected" to LayerColorRoles::level2Selected,
    "\$layer 3-selected" to LayerColorRoles::level3Selected,
    "\$layer 4-selected" to LayerColorRoles::level4Selected,
    "\$layer 5-selected" to LayerColorRoles::level5Selected,
    "\$layer 1-selected-hover" to LayerColorRoles::level1SelectedHover,
    "\$layer 2-selected-hover" to LayerColorRoles::level2SelectedHover,
    "\$layer 3-selected-hover" to LayerColorRoles::level3SelectedHover,
    "\$layer 4-selected-hover" to LayerColorRoles::level4SelectedHover,
    "\$layer 5-selected-hover" to LayerColorRoles::level5SelectedHover,
    "\$layer-disabled" to LayerColorRoles::disabled,
    "\$layer-selected-invers" to LayerColorRoles::selectedInverse,
    "\$layer-error" to LayerColorRoles::error,
    "\$layer-error-hover" to LayerColorRoles::errorHover,
    "\$layer-error-focused" to LayerColorRoles::errorFocused,
    "\$layer-error-colorless" to LayerColorRoles::errorColorless,
    "\$layer-error-pigmented" to LayerColorRoles::errorPigmented,
    "\$layer-warning" to LayerColorRoles::warning,
    "\$layer-warning-hover" to LayerColorRoles::warningHover,
    "\$layer-warning-focused" to LayerColorRoles::warningFocused,
    "\$layer-warning-colorless" to LayerColorRoles::warningColorless,
    "\$layer-warning-pigmented" to LayerColorRoles::warningPigmented,
    "\$layer-info" to LayerColorRoles::info,
    "\$layer-info-hover" to LayerColorRoles::infoHover,
    "\$layer-info-focused" to LayerColorRoles::infoFocused,
    "\$layer-info-colorless" to LayerColorRoles::infoColorless,
    "\$layer-info-pigmented" to LayerColorRoles::infoPigmented,
    "\$layer-success" to LayerColorRoles::success,
    "\$layer-success-hover" to LayerColorRoles::successHover,
    "\$layer-success-focused" to LayerColorRoles::successFocused,
    "\$layer-success-colorless" to LayerColorRoles::successColorless,
    "\$layer-success-pigmented" to LayerColorRoles::successPigmented,
)

private val ServiceColorTokens = listOf(
    "\$Service-bill" to ServiceColorRoles::bill,
    "\$Service-bill-colorless" to ServiceColorRoles::billColorless,
    "\$Service-vehicle" to ServiceColorRoles::vehicle,
    "\$Service-vehicle-colorless" to ServiceColorRoles::vehicleColorless,
    "\$Service-bank" to ServiceColorRoles::bank,
    "\$Service-bank-colorless" to ServiceColorRoles::bankColorless,
    "\$Service-travel" to ServiceColorRoles::travel,
    "\$Service-travel-colorless" to ServiceColorRoles::travelColorless,
    "\$Service-irancel" to ServiceColorRoles::irancel,
    "\$Service-rightel" to ServiceColorRoles::rightel,
    "\$Service-hamrahaval-01" to ServiceColorRoles::hamrahaval,
    "\$Service-hamrahaval-02" to ServiceColorRoles::hamrahaval2,
    "\$Service-plate" to ServiceColorRoles::plate,
)
