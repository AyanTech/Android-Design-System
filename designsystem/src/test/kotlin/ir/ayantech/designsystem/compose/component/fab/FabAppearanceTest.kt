package ir.ayantech.designsystem.compose.component.fab

import androidx.compose.ui.graphics.Color
import ir.ayantech.designsystem.compose.component.button.AyanButtonTone
import ir.ayantech.designsystem.compose.component.button.ButtonState
import ir.ayantech.designsystem.compose.theme.AyanActionColors
import ir.ayantech.designsystem.compose.theme.AyanActionPalette
import ir.ayantech.designsystem.compose.theme.AyanActionPaletteSet
import ir.ayantech.designsystem.compose.theme.AyanActionPalettes
import ir.ayantech.designsystem.compose.theme.AyanTheme
import org.junit.Assert.assertEquals
import org.junit.Test

class FabAppearanceTest {
    @Test
    fun pressedPrimaryUsesHoverFillAndIconColors() {
        val theme = AyanTheme()

        val appearance = resolveFabAppearance(theme, AyanButtonTone.Primary, ButtonState.Pressed)

        assertEquals(Color(0xFF358C4A), appearance.container)
        assertEquals(Color.White, appearance.icon)
    }

    @Test
    fun focusedPrimaryKeepsItsOwnFill() {
        val theme = AyanTheme()

        val appearance = resolveFabAppearance(theme, AyanButtonTone.Primary, ButtonState.Focused)

        assertEquals(Color(0xFF15421F), appearance.container)
    }

    @Test
    fun pressedSecondaryUsesCustomDarkHoverColors() {
        val enabled = AyanActionColors(Color.Red, Color.White)
        val hovered = AyanActionColors(Color.Blue, Color.Yellow)
        val theme = AyanTheme(
            darkTheme = true,
            actionPalettes = AyanActionPalettes(
                secondary = AyanActionPaletteSet(
                    dark = AyanActionPalette(
                        enabled = enabled,
                        hovered = hovered,
                        focused = enabled,
                        pressed = enabled,
                        pressedSubtleContainer = Color.Transparent,
                    ),
                ),
            ),
        )

        val appearance = resolveFabAppearance(theme, AyanButtonTone.Secondary, ButtonState.Pressed)

        assertEquals(Color.Blue, appearance.container)
        assertEquals(Color.Yellow, appearance.label)
        assertEquals(Color.Yellow, appearance.icon)
        assertEquals(Color.Yellow, appearance.spinner)
    }
}
