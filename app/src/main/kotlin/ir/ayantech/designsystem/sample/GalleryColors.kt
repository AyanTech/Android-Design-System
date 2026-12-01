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
import ir.ayantech.designsystem.compose.theme.AyanColors
import ir.ayantech.designsystem.compose.theme.AyanTheme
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
    item("text-colors") {
        GallerySection(R.string.gallery_text_colors) {
            NamedColorSwatches(TextColorTokens)
        }
    }
    item("action-colors") {
        GallerySection(R.string.gallery_action_colors) {
            NamedColorSwatches(ActionColorTokens)
        }
    }
    item("border-colors") {
        GallerySection(R.string.gallery_border_colors) {
            NamedColorSwatches(BorderColorTokens)
        }
    }
    item("icon-colors") {
        GallerySection(R.string.gallery_icon_colors) {
            NamedColorSwatches(IconColorTokens)
        }
    }
    item("background-colors") {
        GallerySection(R.string.gallery_background_colors) {
            NamedColorSwatches(BackgroundColorTokens)
        }
    }
    item("layer-colors") {
        GallerySection(R.string.gallery_layer_colors) {
            NamedColorSwatches(LayerColorTokens)
        }
    }
}

@Composable
private fun ColorFamilySwatches(family: ColorFamily) {
    val theme = AyanTheme.current
    val spacing = theme.spacing
    val light = family.swatches.invoke(LightColors)
    val dark = family.swatches.invoke(DarkColors)
    val columnSpacing = Arrangement.spacedBy(spacing.spaceMedium)
    val headingStyle = theme.typography.text7Medium.copy(color = theme.colors.neutral10)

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
                ColorSwatch(step, light[index], Modifier.weight(1f))
                ColorSwatch(step, dark[index], Modifier.weight(1f))
            }
        }
    }
}

@Composable
private fun NamedColorSwatches(tokens: List<Pair<String, (AyanColors) -> Color>>) {
    val theme = AyanTheme.current
    val spacing = theme.spacing
    val columnSpacing = Arrangement.spacedBy(spacing.spaceMedium)
    val labelStyle = theme.typography.text7Medium.copy(
        color = theme.colors.neutral10,
        textDirection = TextDirection.Ltr,
    )

    Column(verticalArrangement = Arrangement.spacedBy(spacing.spaceSmall)) {
        ColorModeHeaders()
        for ((label, color) in tokens) {
            Column {
                BasicText(text = label, style = labelStyle)
                Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = columnSpacing) {
                    ColorSwatch(null, color.invoke(LightColors), Modifier.weight(1f))
                    ColorSwatch(null, color.invoke(DarkColors), Modifier.weight(1f))
                }
            }
        }
    }
}

@Composable
private fun ColorModeHeaders() {
    val theme = AyanTheme.current
    val columnSpacing = Arrangement.spacedBy(theme.spacing.spaceMedium)
    val headingStyle = theme.typography.text7Medium.copy(color = theme.colors.neutral10)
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
private fun ColorSwatch(label: String?, fill: Color, modifier: Modifier) {
    val theme = AyanTheme.current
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
                .border(1.dp, theme.colors.neutral05, shape)
                .padding(theme.spacing.spaceSmall),
            contentAlignment = Alignment.Center,
        ) {
            if (label != null) {
                BasicText(text = label, style = labelStyle.copy(color = ink))
            }
        }
        BasicText(text = hexLabel, style = labelStyle.copy(color = theme.colors.neutral10))
    }
}

private class ColorFamily(
    @StringRes val label: Int,
    val swatches: (AyanColors) -> List<Color>,
)

private val LightColors = AyanColors(darkTheme = false)

private val DarkColors = AyanColors(darkTheme = true)

private val ColorFamilies = listOf(
    ColorFamily(R.string.gallery_primary) { colors ->
        listOf(
            colors.primary01, colors.primary02, colors.primary03, colors.primary04,
            colors.primary05, colors.primary06, colors.primary07, colors.primary08,
            colors.primary09, colors.primary10,
        )
    },
    ColorFamily(R.string.gallery_secondary) { colors ->
        listOf(
            colors.secondary01, colors.secondary02, colors.secondary03, colors.secondary04,
            colors.secondary05, colors.secondary06, colors.secondary07, colors.secondary08,
            colors.secondary09, colors.secondary10,
        )
    },
    ColorFamily(R.string.gallery_tertiary) { colors ->
        listOf(
            colors.tertiary01, colors.tertiary02, colors.tertiary03, colors.tertiary04,
            colors.tertiary05, colors.tertiary06, colors.tertiary07, colors.tertiary08,
            colors.tertiary09, colors.tertiary10,
        )
    },
    ColorFamily(R.string.gallery_info) { colors ->
        listOf(
            colors.info01, colors.info02, colors.info03, colors.info04,
            colors.info05, colors.info06, colors.info07, colors.info08,
            colors.info09, colors.info10,
        )
    },
    ColorFamily(R.string.gallery_warning) { colors ->
        listOf(
            colors.warning01, colors.warning02, colors.warning03, colors.warning04,
            colors.warning05, colors.warning06, colors.warning07, colors.warning08,
            colors.warning09, colors.warning10,
        )
    },
    ColorFamily(R.string.gallery_error) { colors ->
        listOf(
            colors.error01, colors.error02, colors.error03, colors.error04,
            colors.error05, colors.error06, colors.error07, colors.error08,
            colors.error09, colors.error10,
        )
    },
    ColorFamily(R.string.gallery_success) { colors ->
        listOf(
            colors.success01, colors.success02, colors.success03, colors.success04,
            colors.success05, colors.success06, colors.success07, colors.success08,
            colors.success09, colors.success10,
        )
    },
    ColorFamily(R.string.gallery_neutral) { colors ->
        listOf(
            colors.neutral01, colors.neutral02, colors.neutral03, colors.neutral04,
            colors.neutral05, colors.neutral06, colors.neutral07, colors.neutral08,
            colors.neutral09, colors.neutral10,
        )
    },
)

private val TextColorTokens = listOf(
    "\$text-gray 1" to AyanColors::textGray1,
    "\$text-gray 2" to AyanColors::textGray2,
    "\$text-gray 3" to AyanColors::textGray3,
    "\$text-helpertext" to AyanColors::textHelperText,
    "\$text-white" to AyanColors::textWhite,
    "\$text-disabled" to AyanColors::textDisabled,
    "\$text-on-disabled" to AyanColors::textOnDisabled,
    "\$text-on-primary" to AyanColors::textOnPrimary,
    "\$text-primary" to AyanColors::textPrimary,
    "\$text-primary-hover" to AyanColors::textPrimaryHover,
    "\$text-primary-active" to AyanColors::textPrimaryActive,
    "\$text-primary-focused" to AyanColors::textPrimaryFocused,
    "\$text-secondary" to AyanColors::textSecondary,
    "\$text-secondary-hover" to AyanColors::textSecondaryHover,
    "\$text-secondary-active" to AyanColors::textSecondaryActive,
    "\$text-secondary-focused" to AyanColors::textSecondaryFocused,
    "\$text-error" to AyanColors::textError,
    "\$text-error-hover" to AyanColors::textErrorHover,
    "\$text-error-focused" to AyanColors::textErrorFocused,
    "\$text-error-disabled" to AyanColors::textErrorDisabled,
    "\$text-warning" to AyanColors::textWarning,
    "\$text-warning-hover" to AyanColors::textWarningHover,
    "\$text-warning-focused" to AyanColors::textWarningFocused,
    "\$text-warning-disabled" to AyanColors::textWarningDisabled,
    "\$text-success" to AyanColors::textSuccess,
    "\$text-success-hover" to AyanColors::textSuccessHover,
    "\$text-success-focused" to AyanColors::textSuccessFocused,
    "\$text-success-disabled" to AyanColors::textSuccessDisabled,
    "\$text-info" to AyanColors::textInfo,
    "\$text-info-hover" to AyanColors::textInfoHover,
    "\$text-info-disabled" to AyanColors::textInfoDisabled,
    "\$text-info-focused" to AyanColors::textInfoFocused,
)

private val ActionColorTokens = listOf(
    "\$action-primary" to AyanColors::actionPrimary,
    "\$action-primary-hover" to AyanColors::actionPrimaryHover,
    "\$action-primary-active" to AyanColors::actionPrimaryActive,
    "\$action-primary-focused" to AyanColors::actionPrimaryFocused,
    "\$action-Primary-pressed" to AyanColors::actionPrimaryPressed,
    "\$action-Primary-colorless" to AyanColors::actionPrimaryColorless,
    "\$action-secondary" to AyanColors::actionSecondary,
    "\$action-secondary-hover" to AyanColors::actionSecondaryHover,
    "\$action-secondary-focused" to AyanColors::actionSecondaryFocused,
    "\$action-secondary-pressed" to AyanColors::actionSecondaryPressed,
    "\$action-tertiay" to AyanColors::actionTertiary,
    "\$action-gray 1" to AyanColors::actionGray1,
    "\$action-gray 2" to AyanColors::actionGray2,
    "\$action-gray 3" to AyanColors::actionGray3,
    "\$action-gray 4" to AyanColors::actionGray4,
    "\$action-disabled" to AyanColors::actionDisabled,
    "\$action-error" to AyanColors::actionError,
    "\$action-error-hover" to AyanColors::actionErrorHover,
    "\$action-error-disabled" to AyanColors::actionErrorDisabled,
    "\$action-error-focused" to AyanColors::actionErrorFocused,
    "\$action-error-pressed" to AyanColors::actionErrorPressed,
    "\$action-error-colorless" to AyanColors::actionErrorColorless,
    "\$action-warning" to AyanColors::actionWarning,
    "\$action-warning-hover" to AyanColors::actionWarningHover,
    "\$action-warning-disabled" to AyanColors::actionWarningDisabled,
    "\$action-warning-focused" to AyanColors::actionWarningFocused,
    "\$action-warning-pressed" to AyanColors::actionWarningPressed,
    "\$action-warning-colorless" to AyanColors::actionWarningColorless,
    "\$action-success" to AyanColors::actionSuccess,
    "\$action-success-hover" to AyanColors::actionSuccessHover,
    "\$action-success-disabled" to AyanColors::actionSuccessDisabled,
    "\$action-success-focused" to AyanColors::actionSuccessFocused,
    "\$action-success-pressed" to AyanColors::actionSuccessPressed,
    "\$action-success-colorless" to AyanColors::actionSuccessColorless,
    "\$action-info" to AyanColors::actionInfo,
    "\$action-info-hover" to AyanColors::actionInfoHover,
    "\$action-info-disabled" to AyanColors::actionInfoDisabled,
    "\$action-info-focused" to AyanColors::actionInfoFocused,
    "\$action-info-pressed" to AyanColors::actionInfoPressed,
    "\$action-info-colorless" to AyanColors::actionInfoColorless,
)

private val BorderColorTokens = listOf(
    "\$border-primary" to AyanColors::borderPrimary,
    "\$border-primary-hover" to AyanColors::borderPrimaryHover,
    "\$border-primary-focused" to AyanColors::borderPrimaryFocused,
    "\$border-secondary" to AyanColors::borderSecondary,
    "\$border-secondary-hover" to AyanColors::borderSecondaryHover,
    "\$border-secondary-focused" to AyanColors::borderSecondaryFocused,
    "\$border-white" to AyanColors::borderWhite,
    "\$border-black" to AyanColors::borderBlack,
    "\$border-gray 1" to AyanColors::borderGray1,
    "\$border-gray 2" to AyanColors::borderGray2,
    "\$border-gray 3" to AyanColors::borderGray3,
    "\$border-disabled" to AyanColors::borderDisabled,
    "\$border-on-disabled" to AyanColors::borderOnDisabled,
    "\$border-divider" to AyanColors::borderDivider,
    "\$border-error" to AyanColors::borderError,
    "\$border-error-hover" to AyanColors::borderErrorHover,
    "\$border-error-disabled" to AyanColors::borderErrorDisabled,
    "\$border-error-focused" to AyanColors::borderErrorFocused,
    "\$border-warning" to AyanColors::borderWarning,
    "\$border-warning-hover" to AyanColors::borderWarningHover,
    "\$border-warning-disabled" to AyanColors::borderWarningDisabled,
    "\$border-warning-focused" to AyanColors::borderWarningFocused,
    "\$border-success" to AyanColors::borderSuccess,
    "\$border-success-hover" to AyanColors::borderSuccessHover,
    "\$border-success-disabled" to AyanColors::borderSuccessDisabled,
    "\$border-success-focused" to AyanColors::borderSuccessFocused,
    "\$border-info" to AyanColors::borderInfo,
    "\$border-info-hover" to AyanColors::borderInfoHover,
    "\$border-info-disabled" to AyanColors::borderInfoDisabled,
    "\$border-info-focused" to AyanColors::borderInfoFocused,
)

private val IconColorTokens = listOf(
    "\$icon-primary" to AyanColors::iconPrimary,
    "\$icon-primary-hover" to AyanColors::iconPrimaryHover,
    "\$icon-primary-active" to AyanColors::iconPrimaryActive,
    "\$icon-primary-focused" to AyanColors::iconPrimaryFocused,
    "\$icon-secondary" to AyanColors::iconSecondary,
    "\$icon-secondary-hover" to AyanColors::iconSecondaryHover,
    "\$icon-secondary-focused" to AyanColors::iconSecondaryFocused,
    "\$icon-white" to AyanColors::iconWhite,
    "\$icon-Black" to AyanColors::iconBlack,
    "\$icon-gray 1" to AyanColors::iconGray1,
    "\$icon-gray 2" to AyanColors::iconGray2,
    "\$icon-gray 3" to AyanColors::iconGray3,
    "\$icon-gray 4" to AyanColors::iconGray4,
    "\$icon-disabled" to AyanColors::iconDisabled,
    "\$icon-on-disabled" to AyanColors::iconOnDisabled,
    "\$icon-error" to AyanColors::iconError,
    "\$icon-error-hover" to AyanColors::iconErrorHover,
    "\$icon-error-disabled" to AyanColors::iconErrorDisabled,
    "\$icon-error-focused" to AyanColors::iconErrorFocused,
    "\$icon-warning" to AyanColors::iconWarning,
    "\$icon-warning-hover" to AyanColors::iconWarningHover,
    "\$icon-warning-disabled" to AyanColors::iconWarningDisabled,
    "\$icon-warning-focused" to AyanColors::iconWarningFocused,
    "\$icon-success" to AyanColors::iconSuccess,
    "\$icon-success-hover" to AyanColors::iconSuccessHover,
    "\$icon-success-disabled" to AyanColors::iconSuccessDisabled,
    "\$icon-success-focused" to AyanColors::iconSuccessFocused,
    "\$icon-info" to AyanColors::iconInfo,
    "\$icon-info-hover" to AyanColors::iconInfoHover,
    "\$icon-info-disabled" to AyanColors::iconInfoDisabled,
    "\$icon-info-focused" to AyanColors::iconInfoFocused,
    "\$icon-bill" to AyanColors::iconBill,
    "\$icon-bill-colorless" to AyanColors::iconBillColorless,
    "\$icon-vehicle" to AyanColors::iconVehicle,
    "\$icon-vehicle-colorless" to AyanColors::iconVehicleColorless,
    "\$icon-bank" to AyanColors::iconBank,
    "\$icon-bank-colorless" to AyanColors::iconBankColorless,
    "\$icon-travel" to AyanColors::iconTravel,
    "\$icon-travel-colorless" to AyanColors::iconTravelColorless,
    "\$icon-irancel" to AyanColors::iconIrancel,
    "\$icon-hamrahaval" to AyanColors::iconHamrahaval,
    "\$icon-hamrahaval 2" to AyanColors::iconHamrahaval2,
    "\$icon-rightel" to AyanColors::iconRightel,
)

private val BackgroundColorTokens = listOf(
    "\$background" to AyanColors::background,
    "\$background-alt" to AyanColors::backgroundAlt,
    "\$background-hover" to AyanColors::backgroundHover,
    "\$background-disabled" to AyanColors::backgroundDisabled,
    "\$background-inverse" to AyanColors::backgroundInverse,
    "\$background-inverse-hover" to AyanColors::backgroundInverseHover,
    "\$background-brand" to AyanColors::backgroundBrand,
    "\$background-error" to AyanColors::backgroundError,
)

private val LayerColorTokens = listOf(
    "\$layer 1" to AyanColors::layer1,
    "\$layer 2" to AyanColors::layer2,
    "\$layer 3" to AyanColors::layer3,
    "\$layer 4" to AyanColors::layer4,
    "\$layer 5" to AyanColors::layer5,
    "\$layer 1-hover" to AyanColors::layer1Hover,
    "\$layer 2-hover" to AyanColors::layer2Hover,
    "\$layer 3-hover" to AyanColors::layer3Hover,
    "\$layer 4-hover" to AyanColors::layer4Hover,
    "\$layer 5-hover" to AyanColors::layer5Hover,
    "\$layer 1-active" to AyanColors::layer1Active,
    "\$layer 2-active" to AyanColors::layer2Active,
    "\$layer 3-active" to AyanColors::layer3Active,
    "\$layer 4-active" to AyanColors::layer4Active,
    "\$layer 5-active" to AyanColors::layer5Active,
    "\$layer 1-selected" to AyanColors::layer1Selected,
    "\$layer 2-selected" to AyanColors::layer2Selected,
    "\$layer 3-selected" to AyanColors::layer3Selected,
    "\$layer 4-selected" to AyanColors::layer4Selected,
    "\$layer 5-selected" to AyanColors::layer5Selected,
    "\$layer 1-selected-hover" to AyanColors::layer1SelectedHover,
    "\$layer 2-selected-hover" to AyanColors::layer2SelectedHover,
    "\$layer 3-selected-hover" to AyanColors::layer3SelectedHover,
    "\$layer 4-selected-hover" to AyanColors::layer4SelectedHover,
    "\$layer 5-selected-hover" to AyanColors::layer5SelectedHover,
    "\$layer-disabled" to AyanColors::layerDisabled,
    "\$layer-selected-invers" to AyanColors::layerSelectedInverse,
    "\$layer-error" to AyanColors::layerError,
    "\$layer-error-hover" to AyanColors::layerErrorHover,
    "\$layer-error-focused" to AyanColors::layerErrorFocused,
    "\$layer-error-colorless" to AyanColors::layerErrorColorless,
    "\$layer-error-pigmented" to AyanColors::layerErrorPigmented,
    "\$layer-warning" to AyanColors::layerWarning,
    "\$layer-warning-hover" to AyanColors::layerWarningHover,
    "\$layer-warning-focused" to AyanColors::layerWarningFocused,
    "\$layer-warning-colorless" to AyanColors::layerWarningColorless,
    "\$layer-warning-pigmented" to AyanColors::layerWarningPigmented,
    "\$layer-info" to AyanColors::layerInfo,
    "\$layer-info-hover" to AyanColors::layerInfoHover,
    "\$layer-info-focused" to AyanColors::layerInfoFocused,
    "\$layer-info-colorless" to AyanColors::layerInfoColorless,
    "\$layer-info-pigmented" to AyanColors::layerInfoPigmented,
    "\$layer-success" to AyanColors::layerSuccess,
    "\$layer-success-hover" to AyanColors::layerSuccessHover,
    "\$layer-success-focused" to AyanColors::layerSuccessFocused,
    "\$layer-success-colorless" to AyanColors::layerSuccessColorless,
    "\$layer-success-pigmented" to AyanColors::layerSuccessPigmented,
    "\$layer-plate" to AyanColors::layerPlate,
)
