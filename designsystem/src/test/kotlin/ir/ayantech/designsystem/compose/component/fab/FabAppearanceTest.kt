package ir.ayantech.designsystem.compose.component.fab

import androidx.compose.ui.graphics.Color
import ir.ayantech.designsystem.compose.component.button.ButtonTone
import ir.ayantech.designsystem.compose.component.button.ButtonState
import ir.ayantech.designsystem.compose.theme.ActionColors
import ir.ayantech.designsystem.compose.theme.ActionPalette
import ir.ayantech.designsystem.compose.theme.ActionPaletteSet
import ir.ayantech.designsystem.compose.theme.ActionPalettes
import ir.ayantech.designsystem.compose.theme.AyanTheme
import org.junit.Assert.assertEquals
import org.junit.Test

class FabAppearanceTest {
    @Test
    fun pressedPrimaryUsesHoverFillAndIconColors() {
        val theme = AyanTheme()

        val appearance = resolveFabAppearance(theme, ButtonTone.Primary, ButtonState.Pressed)

        assertEquals(Color(0xFF358C4A), appearance.container)
        assertEquals(Color.White, appearance.icon)
    }

    @Test
    fun focusedPrimaryKeepsItsOwnFill() {
        val theme = AyanTheme()

        val appearance = resolveFabAppearance(theme, ButtonTone.Primary, ButtonState.Focused)

        assertEquals(Color(0xFF15421F), appearance.container)
    }

    @Test
    fun pressedSecondaryUsesCustomDarkHoverColors() {
        val enabled = ActionColors(Color.Red, Color.White)
        val hovered = ActionColors(Color.Blue, Color.Yellow)
        val theme = AyanTheme(
            darkTheme = true,
            actionPalettes = ActionPalettes(
                secondary = ActionPaletteSet(
                    dark = ActionPalette(
                        enabled = enabled,
                        hovered = hovered,
                        focused = enabled,
                        pressed = enabled,
                        pressedSubtleContainer = Color.Transparent,
                    ),
                ),
            ),
        )

        val appearance = resolveFabAppearance(theme, ButtonTone.Secondary, ButtonState.Pressed)

        assertEquals(Color.Blue, appearance.container)
        assertEquals(Color.Yellow, appearance.label)
        assertEquals(Color.Yellow, appearance.icon)
        assertEquals(Color.Yellow, appearance.spinner)
    }
}
