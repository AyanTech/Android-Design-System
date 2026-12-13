package ir.ayantech.designsystem.sample

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import ir.ayantech.designsystem.compose.component.button.Button
import ir.ayantech.designsystem.compose.component.button.ButtonSize
import ir.ayantech.designsystem.compose.component.button.ButtonStatus
import ir.ayantech.designsystem.compose.component.button.ButtonStyle
import ir.ayantech.designsystem.compose.component.button.ButtonTone
import ir.ayantech.designsystem.compose.component.button.ErrorButton
import ir.ayantech.designsystem.compose.component.button.PrimaryButton
import ir.ayantech.designsystem.compose.component.button.SecondaryButton
import ir.ayantech.designsystem.compose.theme.AyanActionColors
import ir.ayantech.designsystem.compose.theme.AyanActionPalette
import ir.ayantech.designsystem.compose.theme.AyanActionPaletteSet
import ir.ayantech.designsystem.compose.theme.AyanActionPalettes
import ir.ayantech.designsystem.compose.theme.AyanTheme
import ir.ayantech.designsystem.compose.theme.AyanTypography

@Composable
internal fun ButtonDemo(darkTheme: Boolean, onBack: (() -> Unit)? = null) {
    var tapCount by rememberSaveable {
        mutableIntStateOf(0)
    }
    var useGasPalette by rememberSaveable {
        mutableStateOf(true)
    }
    val theme = remember(darkTheme, useGasPalette) {
        AyanTheme(
            darkTheme = darkTheme,
            typography = AyanTypography(SampleFont),
            actionPalettes = if (useGasPalette) {
                GasActionPalettes
            } else {
                AyanActionPalettes()
            },
        )
    }
    val addTap = {
        tapCount += 1
    }
    val paletteToggleLabel = if (useGasPalette) {
        R.string.use_default_colors
    } else {
        R.string.use_gas_secondary_colors
    }
    AyanTheme(theme = theme) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(theme.colors.background.default)
                .safeDrawingPadding()
                .verticalScroll(rememberScrollState())
                .padding(theme.spacing.space2XLarge),
            verticalArrangement = Arrangement.spacedBy(theme.spacing.spaceSmall),
        ) {
            if (onBack != null) {
                SecondaryButton(
                    label = stringResource(R.string.gallery_back_to_foundations),
                    style = ButtonStyle.Text,
                    onClick = onBack,
                )
            }
            GallerySection(R.string.gallery_button_demo) {
                GalleryLabel(text = stringResource(R.string.tap_count, tapCount))
            }
            PrimaryButton(
                label = stringResource(R.string.add_small_tap),
                onClick = addTap,
                size = ButtonSize.Small,
                trailingIcon = painterResource(R.drawable.sample_chevron_end),
            )
            PrimaryButton(
                label = stringResource(R.string.add_tap),
                onClick = addTap,
                trailingIcon = painterResource(R.drawable.sample_chevron_end),
            )
            SecondaryButton(
                label = stringResource(paletteToggleLabel),
                style = ButtonStyle.Filled,
                onClick = {
                    useGasPalette = !useGasPalette
                },
            )
            ErrorButton(
                label = stringResource(R.string.reset_taps),
                onClick = {
                    tapCount = 0
                },
            )
            Button(
                label = stringResource(R.string.gallery_warning),
                onClick = addTap,
                tone = ButtonTone.Warning,
            )
            PrimaryButton(
                label = stringResource(R.string.loading_example),
                onClick = addTap,
                style = ButtonStyle.Outlined,
                size = ButtonSize.Large,
                status = ButtonStatus.Loading,
                trailingIcon = painterResource(R.drawable.sample_chevron_end),
            )
            Button(
                label = stringResource(R.string.loading_fallback),
                onClick = addTap,
                tone = ButtonTone.Warning,
                size = ButtonSize.ExtraLarge,
                status = ButtonStatus.Loading,
            )
            Button(
                label = stringResource(R.string.disabled_example),
                onClick = addTap,
                tone = ButtonTone.Success,
                style = ButtonStyle.Outlined,
                status = ButtonStatus.Disabled,
            )
            Button(
                label = stringResource(R.string.long_action),
                onClick = addTap,
                modifier = Modifier.fillMaxWidth(),
                tone = ButtonTone.Success,
                style = ButtonStyle.Text,
                size = ButtonSize.DoubleExtraLarge,
                trailingIcon = painterResource(R.drawable.sample_chevron_end),
            )
        }
    }
}

private val GasLightSecondaryPalette = AyanActionPalette(
    enabled = AyanActionColors(Color(0xFFFFAA33), Color(0xFF0D0D0D)),
    hovered = AyanActionColors(Color(0xFFA46000), Color.White),
    focused = AyanActionColors(Color(0xFF331E00), Color.White),
    pressed = AyanActionColors(Color(0xFFFFAA33), Color(0xFF0D0D0D)),
    pressedSubtleContainer = Color(0xFFFFFAF2),
)

private val GasDarkSecondaryPalette = AyanActionPalette(
    enabled = AyanActionColors(Color(0xFFFFEACC), Color(0xFF0D0D0D)),
    hovered = AyanActionColors(Color(0xFFFFF3E2), Color(0xFF0D0D0D)),
    focused = AyanActionColors(Color(0xFFFFFEFC), Color(0xFF0D0D0D)),
    pressed = AyanActionColors(Color(0xFFFFEACC), Color(0xFF0D0D0D)),
    pressedSubtleContainer = Color(0xFF4F2E00),
)

private val GasActionPalettes = AyanActionPalettes(
    secondary = AyanActionPaletteSet(
        light = GasLightSecondaryPalette,
        dark = GasDarkSecondaryPalette,
    ),
)
