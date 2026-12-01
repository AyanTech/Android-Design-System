package ir.ayantech.designsystem.compose.component.button

import androidx.compose.foundation.BorderStroke
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.luminance
import androidx.compose.ui.unit.dp
import ir.ayantech.designsystem.compose.theme.AyanActionColors
import ir.ayantech.designsystem.compose.theme.AyanPrimaryActionPalette
import ir.ayantech.designsystem.compose.theme.AyanTheme
import org.junit.Assert.assertEquals
import org.junit.Assert.assertTrue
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
    fun `focused press keeps the subtle pressed container and a visible stroke`() {
        val theme = AyanTheme()

        val appearance = resolveButtonAppearance(
            theme, AyanButtonStyle.Outlined, AyanButtonTone.Primary, AyanButtonSize.Medium,
            ButtonState.Pressed, focused = true,
        )

        assertEquals(Color(0xFFF2FCF6), appearance.container)
        assertEquals(BorderStroke(2.dp, Color(0xFF15421F)), appearance.border)
    }

    @Test
    fun `light Primary fill uses a readable foreground on the Figma container`() {
        val theme = AyanTheme()

        val appearance = resolveButtonAppearance(
            theme, AyanButtonStyle.Filled, AyanButtonTone.Primary, AyanButtonSize.Medium,
            ButtonState.Enabled, focused = false,
        )

        assertEquals(Color(0xFF2ECC6D), appearance.container)
        val contrast = (appearance.container.luminance() + 0.05f) / (appearance.content.luminance() + 0.05f)
        assertTrue(contrast >= 4.5f)
    }

    @Test
    fun `small branded loading uses the pressed-width stroke and loading action colors`() {
        val enabled = AyanActionColors(Color(0xFF3250B0), Color.White)
        val loading = AyanActionColors(Color(0xFF20357D), Color.White)
        val theme = AyanTheme(
            primaryActionPalette = AyanPrimaryActionPalette(
                enabled = enabled,
                hovered = enabled,
                focused = enabled,
                pressed = enabled,
                loading = loading,
                pressedSubtleContainer = Color(0xFFE9EDFD),
            ),
        )

        val appearance = resolveButtonAppearance(
            theme, AyanButtonStyle.Filled, AyanButtonTone.Primary, AyanButtonSize.Small,
            ButtonState.Loading, focused = true,
        )

        assertEquals(loading.container, appearance.container)
        assertEquals(loading.content, appearance.content)
        assertEquals(BorderStroke(1.dp, Color.White), appearance.border)
    }
}
