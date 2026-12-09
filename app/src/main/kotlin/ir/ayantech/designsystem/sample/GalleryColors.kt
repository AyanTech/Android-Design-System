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
import ir.ayantech.designsystem.compose.theme.color.AyanActionColorRoles
import ir.ayantech.designsystem.compose.theme.color.AyanBackgroundColorRoles
import ir.ayantech.designsystem.compose.theme.color.AyanBorderColorRoles
import ir.ayantech.designsystem.compose.theme.color.AyanColorPalette
import ir.ayantech.designsystem.compose.theme.color.AyanColors
import ir.ayantech.designsystem.compose.theme.color.AyanIconColorRoles
import ir.ayantech.designsystem.compose.theme.color.AyanLayerColorRoles
import ir.ayantech.designsystem.compose.theme.color.AyanServiceColorRoles
import ir.ayantech.designsystem.compose.theme.color.AyanTextColorRoles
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
    val spacing = theme.spacing
    val light = family.swatches.invoke(LightColors.palette)
    val dark = family.swatches.invoke(DarkColors.palette)
    val columnSpacing = Arrangement.spacedBy(spacing.spaceMedium)
    val headingStyle = theme.typography.text7Medium.copy(color = colors.palette.neutral10)

    Column(verticalArrangement = Arrangement.spacedBy(spacing.spaceSmall)) {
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
    val spacing = theme.spacing
    val columnSpacing = Arrangement.spacedBy(spacing.spaceMedium)
    val labelStyle = theme.typography.text7Medium.copy(
        color = colors.palette.neutral10,
        textDirection = TextDirection.Ltr,
    )

    Column(verticalArrangement = Arrangement.spacedBy(spacing.spaceSmall)) {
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
    val columnSpacing = Arrangement.spacedBy(theme.spacing.spaceMedium)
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
    val shape = RoundedCornerShape(theme.radius.radiusMedium)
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
                .padding(theme.spacing.spaceSmall),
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
    val swatches: (AyanColorPalette) -> List<Color>,
)

private val LightColors = AyanColors(darkTheme = false)

private val DarkColors = AyanColors(darkTheme = true)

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
    "\$text-gray 1" to AyanTextColorRoles::gray1,
    "\$text-gray 2" to AyanTextColorRoles::gray2,
    "\$text-gray 3" to AyanTextColorRoles::gray3,
    "\$text-helpertext" to AyanTextColorRoles::helperText,
    "\$text-white" to AyanTextColorRoles::white,
    "\$text-disabled" to AyanTextColorRoles::disabled,
    "\$text-on-disabled" to AyanTextColorRoles::onDisabled,
    "\$text-on-primary" to AyanTextColorRoles::onPrimary,
    "\$text-primary" to AyanTextColorRoles::primary,
    "\$text-primary-hover" to AyanTextColorRoles::primaryHover,
    "\$text-primary-active" to AyanTextColorRoles::primaryActive,
    "\$text-primary-focused" to AyanTextColorRoles::primaryFocused,
    "\$text-secondary" to AyanTextColorRoles::secondary,
    "\$text-secondary-hover" to AyanTextColorRoles::secondaryHover,
    "\$text-secondary-active" to AyanTextColorRoles::secondaryActive,
    "\$text-secondary-focused" to AyanTextColorRoles::secondaryFocused,
    "\$text-error" to AyanTextColorRoles::error,
    "\$text-error-hover" to AyanTextColorRoles::errorHover,
    "\$text-error-focused" to AyanTextColorRoles::errorFocused,
    "\$text-error-disabled" to AyanTextColorRoles::errorDisabled,
    "\$text-warning" to AyanTextColorRoles::warning,
    "\$text-warning-hover" to AyanTextColorRoles::warningHover,
    "\$text-warning-focused" to AyanTextColorRoles::warningFocused,
    "\$text-warning-disabled" to AyanTextColorRoles::warningDisabled,
    "\$text-success" to AyanTextColorRoles::success,
    "\$text-success-hover" to AyanTextColorRoles::successHover,
    "\$text-success-focused" to AyanTextColorRoles::successFocused,
    "\$text-success-disabled" to AyanTextColorRoles::successDisabled,
    "\$text-info" to AyanTextColorRoles::info,
    "\$text-info-hover" to AyanTextColorRoles::infoHover,
    "\$text-info-disabled" to AyanTextColorRoles::infoDisabled,
    "\$text-info-focused" to AyanTextColorRoles::infoFocused,
)

private val ActionColorTokens = listOf(
    "\$action-primary" to AyanActionColorRoles::primary,
    "\$action-primary-hover" to AyanActionColorRoles::primaryHover,
    "\$action-primary-active" to AyanActionColorRoles::primaryActive,
    "\$action-primary-focused" to AyanActionColorRoles::primaryFocused,
    "\$action-Primary-pressed" to AyanActionColorRoles::primaryPressed,
    "\$action-Primary-colorless" to AyanActionColorRoles::primaryColorless,
    "\$action-secondary" to AyanActionColorRoles::secondary,
    "\$action-secondary-hover" to AyanActionColorRoles::secondaryHover,
    "\$action-secondary-focused" to AyanActionColorRoles::secondaryFocused,
    "\$action-secondary-pressed" to AyanActionColorRoles::secondaryPressed,
    "\$action-tertiay" to AyanActionColorRoles::tertiary,
    "\$action-gray 1" to AyanActionColorRoles::gray1,
    "\$action-gray 2" to AyanActionColorRoles::gray2,
    "\$action-gray 3" to AyanActionColorRoles::gray3,
    "\$action-gray 4" to AyanActionColorRoles::gray4,
    "\$action-disabled" to AyanActionColorRoles::disabled,
    "\$action-error" to AyanActionColorRoles::error,
    "\$action-error-hover" to AyanActionColorRoles::errorHover,
    "\$action-error-disabled" to AyanActionColorRoles::errorDisabled,
    "\$action-error-focused" to AyanActionColorRoles::errorFocused,
    "\$action-error-pressed" to AyanActionColorRoles::errorPressed,
    "\$action-error-colorless" to AyanActionColorRoles::errorColorless,
    "\$action-warning" to AyanActionColorRoles::warning,
    "\$action-warning-hover" to AyanActionColorRoles::warningHover,
    "\$action-warning-disabled" to AyanActionColorRoles::warningDisabled,
    "\$action-warning-focused" to AyanActionColorRoles::warningFocused,
    "\$action-warning-pressed" to AyanActionColorRoles::warningPressed,
    "\$action-warning-colorless" to AyanActionColorRoles::warningColorless,
    "\$action-success" to AyanActionColorRoles::success,
    "\$action-success-hover" to AyanActionColorRoles::successHover,
    "\$action-success-disabled" to AyanActionColorRoles::successDisabled,
    "\$action-success-focused" to AyanActionColorRoles::successFocused,
    "\$action-success-pressed" to AyanActionColorRoles::successPressed,
    "\$action-success-colorless" to AyanActionColorRoles::successColorless,
    "\$action-info" to AyanActionColorRoles::info,
    "\$action-info-hover" to AyanActionColorRoles::infoHover,
    "\$action-info-disabled" to AyanActionColorRoles::infoDisabled,
    "\$action-info-focused" to AyanActionColorRoles::infoFocused,
    "\$action-info-pressed" to AyanActionColorRoles::infoPressed,
    "\$action-info-colorless" to AyanActionColorRoles::infoColorless,
)

private val BorderColorTokens = listOf(
    "\$border-primary" to AyanBorderColorRoles::primary,
    "\$border-primary-hover" to AyanBorderColorRoles::primaryHover,
    "\$border-primary-focused" to AyanBorderColorRoles::primaryFocused,
    "\$border-secondary" to AyanBorderColorRoles::secondary,
    "\$border-secondary-hover" to AyanBorderColorRoles::secondaryHover,
    "\$border-secondary-focused" to AyanBorderColorRoles::secondaryFocused,
    "\$border-white" to AyanBorderColorRoles::white,
    "\$border-black" to AyanBorderColorRoles::black,
    "\$border-gray 1" to AyanBorderColorRoles::gray1,
    "\$border-gray 2" to AyanBorderColorRoles::gray2,
    "\$border-gray 3" to AyanBorderColorRoles::gray3,
    "\$border-disabled" to AyanBorderColorRoles::disabled,
    "\$border-on-disabled" to AyanBorderColorRoles::onDisabled,
    "\$border-divider" to AyanBorderColorRoles::divider,
    "\$border-error" to AyanBorderColorRoles::error,
    "\$border-error-hover" to AyanBorderColorRoles::errorHover,
    "\$border-error-disabled" to AyanBorderColorRoles::errorDisabled,
    "\$border-error-focused" to AyanBorderColorRoles::errorFocused,
    "\$border-warning" to AyanBorderColorRoles::warning,
    "\$border-warning-hover" to AyanBorderColorRoles::warningHover,
    "\$border-warning-disabled" to AyanBorderColorRoles::warningDisabled,
    "\$border-warning-focused" to AyanBorderColorRoles::warningFocused,
    "\$border-success" to AyanBorderColorRoles::success,
    "\$border-success-hover" to AyanBorderColorRoles::successHover,
    "\$border-success-disabled" to AyanBorderColorRoles::successDisabled,
    "\$border-success-focused" to AyanBorderColorRoles::successFocused,
    "\$border-info" to AyanBorderColorRoles::info,
    "\$border-info-hover" to AyanBorderColorRoles::infoHover,
    "\$border-info-disabled" to AyanBorderColorRoles::infoDisabled,
    "\$border-info-focused" to AyanBorderColorRoles::infoFocused,
)

private val IconColorTokens = listOf(
    "\$icon-primary" to AyanIconColorRoles::primary,
    "\$icon-primary-hover" to AyanIconColorRoles::primaryHover,
    "\$icon-primary-active" to AyanIconColorRoles::primaryActive,
    "\$icon-primary-focused" to AyanIconColorRoles::primaryFocused,
    "\$icon-secondary" to AyanIconColorRoles::secondary,
    "\$icon-secondary-hover" to AyanIconColorRoles::secondaryHover,
    "\$icon-secondary-focused" to AyanIconColorRoles::secondaryFocused,
    "\$icon-white" to AyanIconColorRoles::white,
    "\$icon-Black" to AyanIconColorRoles::black,
    "\$icon-gray 1" to AyanIconColorRoles::gray1,
    "\$icon-gray 2" to AyanIconColorRoles::gray2,
    "\$icon-gray 3" to AyanIconColorRoles::gray3,
    "\$icon-gray 4" to AyanIconColorRoles::gray4,
    "\$icon-disabled" to AyanIconColorRoles::disabled,
    "\$icon-on-disabled" to AyanIconColorRoles::onDisabled,
    "\$icon-error" to AyanIconColorRoles::error,
    "\$icon-error-hover" to AyanIconColorRoles::errorHover,
    "\$icon-error-disabled" to AyanIconColorRoles::errorDisabled,
    "\$icon-error-focused" to AyanIconColorRoles::errorFocused,
    "\$icon-warning" to AyanIconColorRoles::warning,
    "\$icon-warning-hover" to AyanIconColorRoles::warningHover,
    "\$icon-warning-disabled" to AyanIconColorRoles::warningDisabled,
    "\$icon-warning-focused" to AyanIconColorRoles::warningFocused,
    "\$icon-success" to AyanIconColorRoles::success,
    "\$icon-success-hover" to AyanIconColorRoles::successHover,
    "\$icon-success-disabled" to AyanIconColorRoles::successDisabled,
    "\$icon-success-focused" to AyanIconColorRoles::successFocused,
    "\$icon-info" to AyanIconColorRoles::info,
    "\$icon-info-hover" to AyanIconColorRoles::infoHover,
    "\$icon-info-disabled" to AyanIconColorRoles::infoDisabled,
    "\$icon-info-focused" to AyanIconColorRoles::infoFocused,
)

private val BackgroundColorTokens = listOf(
    "\$background" to AyanBackgroundColorRoles::default,
    "\$background-alt" to AyanBackgroundColorRoles::alt,
    "\$background-hover" to AyanBackgroundColorRoles::hover,
    "\$background-disabled" to AyanBackgroundColorRoles::disabled,
    "\$background-inverse" to AyanBackgroundColorRoles::inverse,
    "\$background-inverse-hover" to AyanBackgroundColorRoles::inverseHover,
    "\$background-brand" to AyanBackgroundColorRoles::brand,
    "\$background-error" to AyanBackgroundColorRoles::error,
)

private val LayerColorTokens = listOf(
    "\$layer 1" to AyanLayerColorRoles::level1,
    "\$layer 2" to AyanLayerColorRoles::level2,
    "\$layer 3" to AyanLayerColorRoles::level3,
    "\$layer 4" to AyanLayerColorRoles::level4,
    "\$layer 5" to AyanLayerColorRoles::level5,
    "\$layer 1-hover" to AyanLayerColorRoles::level1Hover,
    "\$layer 2-hover" to AyanLayerColorRoles::level2Hover,
    "\$layer 3-hover" to AyanLayerColorRoles::level3Hover,
    "\$layer 4-hover" to AyanLayerColorRoles::level4Hover,
    "\$layer 5-hover" to AyanLayerColorRoles::level5Hover,
    "\$layer 1-active" to AyanLayerColorRoles::level1Active,
    "\$layer 2-active" to AyanLayerColorRoles::level2Active,
    "\$layer 3-active" to AyanLayerColorRoles::level3Active,
    "\$layer 4-active" to AyanLayerColorRoles::level4Active,
    "\$layer 5-active" to AyanLayerColorRoles::level5Active,
    "\$layer 1-selected" to AyanLayerColorRoles::level1Selected,
    "\$layer 2-selected" to AyanLayerColorRoles::level2Selected,
    "\$layer 3-selected" to AyanLayerColorRoles::level3Selected,
    "\$layer 4-selected" to AyanLayerColorRoles::level4Selected,
    "\$layer 5-selected" to AyanLayerColorRoles::level5Selected,
    "\$layer 1-selected-hover" to AyanLayerColorRoles::level1SelectedHover,
    "\$layer 2-selected-hover" to AyanLayerColorRoles::level2SelectedHover,
    "\$layer 3-selected-hover" to AyanLayerColorRoles::level3SelectedHover,
    "\$layer 4-selected-hover" to AyanLayerColorRoles::level4SelectedHover,
    "\$layer 5-selected-hover" to AyanLayerColorRoles::level5SelectedHover,
    "\$layer-disabled" to AyanLayerColorRoles::disabled,
    "\$layer-selected-invers" to AyanLayerColorRoles::selectedInverse,
    "\$layer-error" to AyanLayerColorRoles::error,
    "\$layer-error-hover" to AyanLayerColorRoles::errorHover,
    "\$layer-error-focused" to AyanLayerColorRoles::errorFocused,
    "\$layer-error-colorless" to AyanLayerColorRoles::errorColorless,
    "\$layer-error-pigmented" to AyanLayerColorRoles::errorPigmented,
    "\$layer-warning" to AyanLayerColorRoles::warning,
    "\$layer-warning-hover" to AyanLayerColorRoles::warningHover,
    "\$layer-warning-focused" to AyanLayerColorRoles::warningFocused,
    "\$layer-warning-colorless" to AyanLayerColorRoles::warningColorless,
    "\$layer-warning-pigmented" to AyanLayerColorRoles::warningPigmented,
    "\$layer-info" to AyanLayerColorRoles::info,
    "\$layer-info-hover" to AyanLayerColorRoles::infoHover,
    "\$layer-info-focused" to AyanLayerColorRoles::infoFocused,
    "\$layer-info-colorless" to AyanLayerColorRoles::infoColorless,
    "\$layer-info-pigmented" to AyanLayerColorRoles::infoPigmented,
    "\$layer-success" to AyanLayerColorRoles::success,
    "\$layer-success-hover" to AyanLayerColorRoles::successHover,
    "\$layer-success-focused" to AyanLayerColorRoles::successFocused,
    "\$layer-success-colorless" to AyanLayerColorRoles::successColorless,
    "\$layer-success-pigmented" to AyanLayerColorRoles::successPigmented,
)

private val ServiceColorTokens = listOf(
    "\$Service-bill" to AyanServiceColorRoles::bill,
    "\$Service-bill-colorless" to AyanServiceColorRoles::billColorless,
    "\$Service-vehicle" to AyanServiceColorRoles::vehicle,
    "\$Service-vehicle-colorless" to AyanServiceColorRoles::vehicleColorless,
    "\$Service-bank" to AyanServiceColorRoles::bank,
    "\$Service-bank-colorless" to AyanServiceColorRoles::bankColorless,
    "\$Service-travel" to AyanServiceColorRoles::travel,
    "\$Service-travel-colorless" to AyanServiceColorRoles::travelColorless,
    "\$Service-irancel" to AyanServiceColorRoles::irancel,
    "\$Service-rightel" to AyanServiceColorRoles::rightel,
    "\$Service-hamrahaval-01" to AyanServiceColorRoles::hamrahaval,
    "\$Service-hamrahaval-02" to AyanServiceColorRoles::hamrahaval2,
    "\$Service-plate" to AyanServiceColorRoles::plate,
)
