package ir.ayantech.designsystem.compose.theme

import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.LocalTextStyle
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import ir.ayantech.designsystem.compose.theme.color.ColorPalette
import ir.ayantech.designsystem.compose.theme.color.Colors


@Immutable
data class ActionColors(val container: Color, val content: Color)


@Immutable
data class PrimaryActionPalette(
    val enabled: ActionColors,
    val hovered: ActionColors,
    val focused: ActionColors,
    val pressed: ActionColors,
    val loading: ActionColors = pressed,
    val pressedSubtleContainer: Color,
)

/** App-provided action colors for any supported button tone. */
typealias ActionPalette = PrimaryActionPalette

@Immutable
data class ActionPaletteSet(
    val light: ActionPalette? = null,
    val dark: ActionPalette? = null,
)

/** App-provided action palettes indexed by tone. */
@Immutable
data class ActionPalettes(
    val primary: ActionPaletteSet? = null,
    val secondary: ActionPaletteSet? = null,
    val error: ActionPaletteSet? = null,
    val warning: ActionPaletteSet? = null,
    val success: ActionPaletteSet? = null,
)

@Composable
fun AyanTheme(theme: AyanTheme, content: @Composable () -> Unit) {
    CompositionLocalProvider(
        LocalAyanTheme provides theme,
        LocalTextStyle provides theme.typography.text3Regular,
        LocalContentColor provides theme.colors.palette.neutral10,
        content = content,
    )
}

/**
 * Immutable design tokens for the appearance selected by [darkTheme].
 *
 * [colorPalette] overrides the built-in shades for the selected appearance.
 * [actionPalettes] supplies button-state colors that take precedence over those shades.
 */
@Immutable
data class AyanTheme(
    val darkTheme: Boolean = false,
    val typography: Typography = Typography(),
    val actionPalettes: ActionPalettes = ActionPalettes(),
    val colorPalette: ColorPalette? = null,
) {
    val colors: Colors = Colors(darkTheme, colorPalette)

    val radius: Radius = Radius

    val space: Space = Space

    internal val resolvedPrimaryActionPalette = resolvePalette(actionPalettes.primary)

    internal val resolvedSecondaryActionPalette = resolvePalette(actionPalettes.secondary)

    internal val resolvedErrorActionPalette = resolvePalette(actionPalettes.error)

    internal val resolvedWarningActionPalette = resolvePalette(actionPalettes.warning)

    internal val resolvedSuccessActionPalette = resolvePalette(actionPalettes.success)

    private fun resolvePalette(paletteSet: ActionPaletteSet?): ActionPalette? {
        return if (darkTheme) {
            paletteSet?.dark
        } else {
            paletteSet?.light
        }
    }

    companion object {

        val current: AyanTheme
            @Composable get() {
                return LocalAyanTheme.current
            }

        val colors: Colors
            @Composable get() {
                return current.colors
            }

        val typography: Typography
            @Composable get() {
                return current.typography
            }

        val radius: Radius
            @Composable get() {
                return current.radius
            }

        val space: Space
            @Composable get() {
                return current.space
            }

    }
}

private val LocalAyanTheme = staticCompositionLocalOf<AyanTheme> {
    error("Wrap UI in AyanTheme.")
}
