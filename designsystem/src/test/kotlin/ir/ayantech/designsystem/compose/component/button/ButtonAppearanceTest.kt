package ir.ayantech.designsystem.compose.component.button

import androidx.compose.foundation.BorderStroke
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import ir.ayantech.designsystem.compose.theme.AyanActionColors
import ir.ayantech.designsystem.compose.theme.AyanActionPalette
import ir.ayantech.designsystem.compose.theme.AyanActionPaletteSet
import ir.ayantech.designsystem.compose.theme.AyanActionPalettes
import ir.ayantech.designsystem.compose.theme.AyanTheme
import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class ButtonAppearanceTest {
    @Test
    fun `press takes precedence over focus and hover when ready`() {
        val state = resolveButtonState(AyanButtonStatus.Ready, AyanButtonTone.Primary, true, true, true)

        assertEquals(ButtonState.Pressed, state)
    }

    @Test
    fun `focus takes precedence over hover when ready`() {
        val state = resolveButtonState(AyanButtonStatus.Ready, AyanButtonTone.Primary, false, true, true)

        assertEquals(ButtonState.Focused, state)
    }

    @Test
    fun `disabled status takes precedence over active interactions`() {
        val state = resolveButtonState(AyanButtonStatus.Disabled, AyanButtonTone.Primary, true, true, true)

        assertEquals(ButtonState.Disabled, state)
    }

    @Test
    fun `primary loading takes precedence over active interactions`() {
        val state = resolveButtonState(AyanButtonStatus.Loading, AyanButtonTone.Primary, true, true, true)

        assertEquals(ButtonState.Loading, state)
    }

    @Test
    fun `non-primary loading uses the disabled visual state`() {
        val state = resolveButtonState(AyanButtonStatus.Loading, AyanButtonTone.Error, true, true, true)

        assertEquals(ButtonState.Disabled, state)
    }

    @Test
    fun `focused press uses the Figma pressed outline`() {
        val theme = AyanTheme()
        val state = resolveButtonState(AyanButtonStatus.Ready, AyanButtonTone.Primary, true, true, false)

        val appearance = resolveButtonAppearance(
            theme, AyanButtonStyle.Outlined, AyanButtonTone.Primary, AyanButtonSize.DoubleExtraLarge,
            state,
        )

        assertEquals(Color(0xFFF2FCF6), appearance.container)
        assertEquals(BorderStroke(2.dp, Color(0xFF2ECC6D)), appearance.border)
    }

    @Test
    fun `light Primary fill uses the Figma foreground and container tokens`() {
        val theme = AyanTheme()

        val appearance = resolveButtonAppearance(
            theme, AyanButtonStyle.Filled, AyanButtonTone.Primary, AyanButtonSize.Medium,
            ButtonState.Enabled,
        )

        assertEquals(Color(0xFF2ECC6D), appearance.container)
        assertEquals(Color.White, appearance.label)
    }

    @Test
    fun `focused Primary Filled changes the container without a stroke`() {
        val theme = AyanTheme()

        val appearance = resolveButtonAppearance(
            theme, AyanButtonStyle.Filled, AyanButtonTone.Primary, AyanButtonSize.DoubleExtraLarge,
            ButtonState.Focused,
        )

        assertEquals(Color(0xFF15421F), appearance.container)
        assertNull(appearance.border)
    }

    @Test
    fun `focused Primary Outlined uses the focused border token`() {
        val theme = AyanTheme()

        val appearance = resolveButtonAppearance(
            theme, AyanButtonStyle.Outlined, AyanButtonTone.Primary, AyanButtonSize.DoubleExtraLarge,
            ButtonState.Focused,
        )

        assertEquals(BorderStroke(2.dp, Color(0xFF15421F)), appearance.border)
    }

    @Test
    fun `focused Primary Text uses the focused foreground without a stroke`() {
        val theme = AyanTheme()

        val appearance = resolveButtonAppearance(
            theme, AyanButtonStyle.Text, AyanButtonTone.Primary, AyanButtonSize.DoubleExtraLarge,
            ButtonState.Focused,
        )

        assertEquals(Color(0xFF15421F), appearance.label)
        assertEquals(Color(0xFF15421F), appearance.icon)
        assertNull(appearance.border)
    }

    @Test
    fun `Secondary uses its own configured focus colors`() {
        val enabled = AyanActionColors(Color(0xFF3250B0), Color.White)
        val focused = AyanActionColors(Color(0xFFFFAA33), Color.Black)
        val theme = AyanTheme(
            actionPalettes = AyanActionPalettes(
                secondary = AyanActionPaletteSet(
                    light = AyanActionPalette(
                        enabled = enabled,
                        hovered = enabled,
                        focused = focused,
                        pressed = enabled,
                        pressedSubtleContainer = Color(0xFFFFF4E5),
                    ),
                ),
            ),
        )

        val appearance = resolveButtonAppearance(
            theme, AyanButtonStyle.Filled, AyanButtonTone.Secondary, AyanButtonSize.Medium,
            ButtonState.Focused,
        )

        assertEquals(focused.container, appearance.container)
        assertEquals(focused.content, appearance.label)
        assertEquals(focused.content, appearance.icon)
    }

    @Test
    fun `Warning uses its dark default when only Secondary is customized`() {
        val custom = AyanActionColors(Color(0xFF3250B0), Color.White)
        val theme = AyanTheme(
            darkTheme = true,
            actionPalettes = AyanActionPalettes(
                secondary = AyanActionPaletteSet(
                    dark = AyanActionPalette(
                        enabled = custom,
                        hovered = custom,
                        focused = custom,
                        pressed = custom,
                        pressedSubtleContainer = Color(0xFFE9EDFD),
                    ),
                ),
            ),
        )

        val appearance = resolveButtonAppearance(
            theme, AyanButtonStyle.Filled, AyanButtonTone.Warning, AyanButtonSize.Medium,
            ButtonState.Enabled,
        )

        assertEquals(AyanTheme(darkTheme = true).colors.action.warning, appearance.container)
    }

    @Test
    fun `Secondary selects the configured dark palette`() {
        val light = actionPalette(Color(0xFFFFAA33))
        val dark = actionPalette(Color(0xFFFFEACC))
        val theme = AyanTheme(
            darkTheme = true,
            actionPalettes = AyanActionPalettes(
                secondary = AyanActionPaletteSet(light = light, dark = dark),
            ),
        )

        val appearance = resolveButtonAppearance(
            theme, AyanButtonStyle.Filled, AyanButtonTone.Secondary, AyanButtonSize.Medium,
            ButtonState.Enabled,
        )

        assertEquals(Color(0xFFFFEACC), appearance.container)
    }

    @Test
    fun `Secondary uses the dark default when its palette set provides only Light`() {
        val light = actionPalette(Color(0xFFFFAA33))
        val theme = AyanTheme(
            darkTheme = true,
            actionPalettes = AyanActionPalettes(
                secondary = AyanActionPaletteSet(light = light),
            ),
        )

        val appearance = resolveButtonAppearance(
            theme, AyanButtonStyle.Filled, AyanButtonTone.Secondary, AyanButtonSize.Medium,
            ButtonState.Enabled,
        )

        assertEquals(Color(0xFFBBEFFF), appearance.container)
    }

    @Test
    fun `small branded loading uses the pressed-width stroke and loading action colors`() {
        val enabled = AyanActionColors(Color(0xFF3250B0), Color.White)
        val loading = AyanActionColors(Color(0xFF20357D), Color.White)
        val theme = AyanTheme(
            actionPalettes = AyanActionPalettes(
                primary = AyanActionPaletteSet(
                    light = AyanActionPalette(
                        enabled = enabled,
                        hovered = enabled,
                        focused = enabled,
                        pressed = enabled,
                        loading = loading,
                        pressedSubtleContainer = Color(0xFFE9EDFD),
                    ),
                ),
            ),
        )

        val appearance = resolveButtonAppearance(
            theme, AyanButtonStyle.Filled, AyanButtonTone.Primary, AyanButtonSize.Small,
            ButtonState.Loading,
        )

        assertEquals(loading.container, appearance.container)
        assertEquals(loading.content, appearance.label)
        assertEquals(loading.content, appearance.icon)
        assertEquals(loading.content, appearance.spinner)
        assertEquals(BorderStroke(1.dp, Color.White), appearance.border)
    }

    @Test
    fun pressedBrandedOutlineUsesEnabledInkAndSubtleContainer() {
        val enabled = AyanActionColors(Color(0xFF3250B0), Color.White)
        val pressed = AyanActionColors(Color(0xFF20357D), Color.Black)
        val theme = AyanTheme(
            actionPalettes = AyanActionPalettes(
                primary = AyanActionPaletteSet(
                    light = AyanActionPalette(
                        enabled = enabled,
                        hovered = enabled,
                        focused = enabled,
                        pressed = pressed,
                        pressedSubtleContainer = Color(0xFFE9EDFD),
                    ),
                ),
            ),
        )

        val appearance = resolveButtonAppearance(
            theme, AyanButtonStyle.Outlined, AyanButtonTone.Primary, AyanButtonSize.Small,
            ButtonState.Pressed,
        )

        assertEquals(Color(0xFFE9EDFD), appearance.container)
        assertEquals(Color(0xFF3250B0), appearance.label)
        assertEquals(Color(0xFF3250B0), appearance.icon)
        assertEquals(Color(0xFF3250B0), appearance.spinner)
        assertEquals(BorderStroke(1.dp, Color(0xFF3250B0)), appearance.border)
    }

    @Test
    fun loadingTextKeepsTransparentContainerAndEnabledInk() {
        val theme = AyanTheme()

        val appearance = resolveButtonAppearance(
            theme, AyanButtonStyle.Text, AyanButtonTone.Primary, AyanButtonSize.Medium,
            ButtonState.Loading,
        )

        assertEquals(Color.Transparent, appearance.container)
        assertEquals(Color(0xFF2ECC6D), appearance.label)
        assertEquals(Color(0xFF2ECC6D), appearance.icon)
        assertEquals(Color(0xFF2ECC6D), appearance.spinner)
        assertNull(appearance.border)
    }

    @Test
    fun disabledFilledIgnoresBrandPalette() {
        val theme = AyanTheme(
            actionPalettes = AyanActionPalettes(
                primary = AyanActionPaletteSet(light = actionPalette(Color.Magenta)),
            ),
        )

        val appearance = resolveButtonAppearance(
            theme, AyanButtonStyle.Filled, AyanButtonTone.Primary, AyanButtonSize.Medium,
            ButtonState.Disabled,
        )

        assertEquals(Color(0xFFE7E7E7), appearance.container)
        assertEquals(Color(0xFF9E9E9E), appearance.label)
        assertEquals(Color.Transparent, appearance.spinner)
        assertEquals(BorderStroke(1.dp, Color(0xFFB6B6B6)), appearance.border)
    }

    private fun actionPalette(container: Color): AyanActionPalette {
        val colors = AyanActionColors(container, Color.Black)
        return AyanActionPalette(
            enabled = colors,
            hovered = colors,
            focused = colors,
            pressed = colors,
            pressedSubtleContainer = Color.Transparent,
        )
    }
}
