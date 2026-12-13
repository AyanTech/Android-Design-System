package ir.ayantech.designsystem.compose.internal.button

import androidx.compose.ui.graphics.Color
import ir.ayantech.designsystem.compose.component.button.ButtonStyle
import ir.ayantech.designsystem.compose.component.button.ButtonTone
import ir.ayantech.designsystem.compose.component.button.ButtonState
import ir.ayantech.designsystem.compose.theme.AyanActionColors
import ir.ayantech.designsystem.compose.theme.AyanActionPalette
import ir.ayantech.designsystem.compose.theme.AyanActionPaletteSet
import ir.ayantech.designsystem.compose.theme.AyanActionPalettes
import ir.ayantech.designsystem.compose.theme.AyanTheme
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class ButtonColorsTest {
    @Test
    fun lightPrimaryFilledUsesDefaultColors() {
        val theme = AyanTheme()

        val colors = resolveButtonColors(
            theme = theme,
            style = ButtonStyle.Filled,
            tone = ButtonTone.Primary,
            state = ButtonState.Enabled,
        )

        assertEquals(Color(0xFF2ECC6D), colors.container)
        assertEquals(Color.White, colors.label)
        assertEquals(Color.White, colors.icon)
        assertEquals(Color.White, colors.spinner)
        assertEquals(Color.White, requireNotNull(colors.borderColor))
    }

    @Test
    fun darkSecondaryFilledUsesDarkColors() {
        val theme = AyanTheme(darkTheme = true)

        val colors = resolveButtonColors(
            theme = theme,
            style = ButtonStyle.Filled,
            tone = ButtonTone.Secondary,
            state = ButtonState.Enabled,
        )

        assertEquals(Color(0xFFBBEFFF), colors.container)
        assertEquals(Color(0xFF0D0D0D), colors.label)
        assertEquals(Color(0xFF0D0D0D), colors.icon)
        assertEquals(Color(0xFF0D0D0D), colors.spinner)
        assertEquals(Color(0xFF0D0D0D), requireNotNull(colors.borderColor))
    }

    @Test
    fun hoveredErrorFilledUsesHoverContainer() {
        val theme = AyanTheme()

        val colors = resolveButtonColors(
            theme = theme,
            style = ButtonStyle.Filled,
            tone = ButtonTone.Error,
            state = ButtonState.Hovered,
        )

        assertEquals(Color(0xFF800F09), colors.container)
        assertEquals(Color.White, colors.label)
        assertEquals(Color.White, colors.icon)
        assertEquals(Color.White, colors.spinner)
        assertEquals(Color.White, requireNotNull(colors.borderColor))
    }

    @Test
    fun pressedSuccessTextUsesSubtleContainerAndEnabledInk() {
        val theme = AyanTheme()

        val colors = resolveButtonColors(
            theme = theme,
            style = ButtonStyle.Text,
            tone = ButtonTone.Success,
            state = ButtonState.Pressed,
        )

        assertEquals(Color(0xFFB6E5DB), colors.container)
        assertEquals(Color(0xFF44BBA3), colors.label)
        assertEquals(Color(0xFF44BBA3), colors.icon)
        assertEquals(Color(0xFF44BBA3), colors.spinner)
        assertEquals(Color(0xFF44BBA3), requireNotNull(colors.borderColor))
    }

    @Test
    fun disabledFilledUsesSharedDisabledColors() {
        val theme = customTheme()

        val colors = resolveButtonColors(
            theme = theme,
            style = ButtonStyle.Filled,
            tone = ButtonTone.Primary,
            state = ButtonState.Disabled,
        )

        assertEquals(Color(0xFFE7E7E7), colors.container)
        assertEquals(Color(0xFF9E9E9E), colors.label)
        assertEquals(Color(0xFF9E9E9E), colors.icon)
        assertEquals(Color.Transparent, colors.spinner)
        assertEquals(Color(0xFFB6B6B6), requireNotNull(colors.borderColor))
    }

    @Test
    fun disabledOutlinedKeepsTransparentContainerAndDisabledBorder() {
        val theme = AyanTheme()

        val colors = resolveButtonColors(
            theme = theme,
            style = ButtonStyle.Outlined,
            tone = ButtonTone.Secondary,
            state = ButtonState.Disabled,
        )

        assertEquals(Color.Transparent, colors.container)
        assertEquals(Color(0xFFC3C3C3), colors.label)
        assertEquals(Color(0xFFC3C3C3), colors.icon)
        assertEquals(Color.Transparent, colors.spinner)
        assertEquals(Color(0xFFC3C3C3), requireNotNull(colors.borderColor))
    }

    @Test
    fun disabledTextHasNoBorderColor() {
        val theme = AyanTheme()

        val colors = resolveButtonColors(
            theme = theme,
            style = ButtonStyle.Text,
            tone = ButtonTone.Error,
            state = ButtonState.Disabled,
        )

        assertEquals(Color.Transparent, colors.container)
        assertEquals(Color(0xFFC3C3C3), colors.label)
        assertEquals(Color(0xFFC3C3C3), colors.icon)
        assertEquals(Color.Transparent, colors.spinner)
        assertNull(colors.borderColor)
    }

    @Test
    fun loadingPrimaryFilledUsesDedicatedBrandLoadingColors() {
        val theme = customTheme()

        val colors = resolveButtonColors(
            theme = theme,
            style = ButtonStyle.Filled,
            tone = ButtonTone.Primary,
            state = ButtonState.Loading,
        )

        assertEquals(Color.Magenta, colors.container)
        assertEquals(Color.Green, colors.label)
        assertEquals(Color.Green, colors.icon)
        assertEquals(Color.Green, colors.spinner)
        assertEquals(Color.White, requireNotNull(colors.borderColor))
    }

    @Test
    fun pressedPrimaryFilledUsesDedicatedBrandPressedColors() {
        val theme = customTheme()

        val colors = resolveButtonColors(
            theme = theme,
            style = ButtonStyle.Filled,
            tone = ButtonTone.Primary,
            state = ButtonState.Pressed,
        )

        assertEquals(Color.Cyan, colors.container)
        assertEquals(Color.Red, colors.label)
        assertEquals(Color.Red, colors.icon)
        assertEquals(Color.Red, colors.spinner)
        assertEquals(Color.White, requireNotNull(colors.borderColor))
    }

    @Test
    fun pressedPrimaryOutlinedKeepsEnabledBrandInk() {
        val theme = customTheme()

        val colors = resolveButtonColors(
            theme = theme,
            style = ButtonStyle.Outlined,
            tone = ButtonTone.Primary,
            state = ButtonState.Pressed,
        )

        assertEquals(Color.Yellow, colors.container)
        assertEquals(Color.Red, colors.label)
        assertEquals(Color.Red, colors.icon)
        assertEquals(Color.Red, colors.spinner)
        assertEquals(Color.Red, requireNotNull(colors.borderColor))
    }

    @Test
    fun focusedPrimaryTextUsesFocusedBrandInk() {
        val theme = customTheme()

        val colors = resolveButtonColors(
            theme = theme,
            style = ButtonStyle.Text,
            tone = ButtonTone.Primary,
            state = ButtonState.Focused,
        )

        assertEquals(Color.Transparent, colors.container)
        assertEquals(Color.Blue, colors.label)
        assertEquals(Color.Blue, colors.icon)
        assertEquals(Color.Blue, colors.spinner)
        assertEquals(Color.Blue, requireNotNull(colors.borderColor))
    }

    @Test
    fun missingDarkBrandFallsBackToDefaultDarkPrimary() {
        val theme = customTheme(darkTheme = true)

        val colors = resolveButtonColors(
            theme = theme,
            style = ButtonStyle.Filled,
            tone = ButtonTone.Primary,
            state = ButtonState.Enabled,
        )

        assertEquals(Color(0xFFCAF3DA), colors.container)
        assertEquals(Color(0xFF0D0D0D), colors.label)
        assertEquals(Color(0xFF0D0D0D), colors.icon)
        assertEquals(Color(0xFF0D0D0D), colors.spinner)
        assertEquals(Color(0xFF0D0D0D), requireNotNull(colors.borderColor))
    }

    @Test
    fun primaryOverrideDoesNotChangeSecondaryDefaults() {
        val theme = customTheme()

        val colors = resolveButtonColors(
            theme = theme,
            style = ButtonStyle.Filled,
            tone = ButtonTone.Secondary,
            state = ButtonState.Enabled,
        )

        assertEquals(Color(0xFF00B8F0), colors.container)
        assertEquals(Color.White, colors.label)
        assertEquals(Color.White, colors.icon)
        assertEquals(Color.White, colors.spinner)
        assertEquals(Color.White, requireNotNull(colors.borderColor))
    }

    @Test
    fun focusedDefaultWarningOutlinedKeepsEnabledSpinnerInk() {
        val theme = AyanTheme()

        val colors = resolveButtonColors(
            theme = theme,
            style = ButtonStyle.Outlined,
            tone = ButtonTone.Warning,
            state = ButtonState.Focused,
        )

        assertEquals(Color.Transparent, colors.container)
        assertEquals(Color(0xFF332500), colors.label)
        assertEquals(Color(0xFF332500), colors.icon)
        assertEquals(Color(0xFFFFB805), colors.spinner)
        assertEquals(Color(0xFF332500), requireNotNull(colors.borderColor))
    }

    @Test
    fun darkSecondaryUsesItsConfiguredPalette() {
        val action = AyanActionColors(Color.Blue, Color.Yellow)
        val palette = AyanActionPalette(
            enabled = action,
            hovered = action,
            focused = action,
            pressed = action,
            pressedSubtleContainer = Color.Transparent,
        )
        val theme = AyanTheme(
            darkTheme = true,
            actionPalettes = AyanActionPalettes(
                secondary = AyanActionPaletteSet(dark = palette),
            ),
        )

        val colors = resolveButtonColors(
            theme = theme,
            style = ButtonStyle.Filled,
            tone = ButtonTone.Secondary,
            state = ButtonState.Enabled,
        )

        assertEquals(Color.Blue, colors.container)
        assertEquals(Color.Yellow, colors.label)
        assertEquals(Color.Yellow, colors.icon)
        assertEquals(Color.Yellow, colors.spinner)
        assertEquals(Color(0xFF0D0D0D), requireNotNull(colors.borderColor))
    }

    private fun customTheme(darkTheme: Boolean = false): AyanTheme {
        val palette = AyanActionPalette(
            enabled = AyanActionColors(Color.Red, Color.White),
            hovered = AyanActionColors(Color.Green, Color.Black),
            focused = AyanActionColors(Color.Blue, Color.Yellow),
            pressed = AyanActionColors(Color.Cyan, Color.Red),
            loading = AyanActionColors(Color.Magenta, Color.Green),
            pressedSubtleContainer = Color.Yellow,
        )
        return AyanTheme(
            darkTheme = darkTheme,
            actionPalettes = AyanActionPalettes(
                primary = AyanActionPaletteSet(light = palette),
            ),
        )
    }
}
