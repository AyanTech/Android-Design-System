package ir.ayantech.designsystem.compose.theme

import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.LocalTextStyle
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color
import ir.ayantech.designsystem.compose.theme.color.AyanColors

/**
 * Filled action colors for one visual state. Use opaque colors for the container and content.
 * Supply a content color with sufficient contrast against the container.
 */
@Immutable
data class AyanActionColors(val container: Color, val content: Color)

/**
 * Action colors for one tone in one theme mode.
 *
 * [enabled], [hovered], and [focused] also supply the preferred ink for outlined and text
 * actions. Filled buttons use [pressed] and, for Primary buttons, [loading]. Outlined and text
 * buttons use [pressedSubtleContainer] when pressed. Choose a container that contrasts
 * with the pressed button's foreground.
 */
@Immutable
data class AyanPrimaryActionPalette(
    val enabled: AyanActionColors,
    val hovered: AyanActionColors,
    val focused: AyanActionColors,
    val pressed: AyanActionColors,
    val loading: AyanActionColors = pressed,
    val pressedSubtleContainer: Color,
)

/** App-provided action colors for any supported button tone. */
typealias AyanActionPalette = AyanPrimaryActionPalette

/** Optional Light and Dark action palettes for one tone. */
@Immutable
data class AyanActionPaletteSet(
    val light: AyanActionPalette? = null,
    val dark: AyanActionPalette? = null,
)

/** App-provided action palettes indexed by tone. */
@Immutable
data class AyanActionPalettes(
    val primary: AyanActionPaletteSet? = null,
    val secondary: AyanActionPaletteSet? = null,
    val error: AyanActionPaletteSet? = null,
    val warning: AyanActionPaletteSet? = null,
    val success: AyanActionPaletteSet? = null,
)

/** Supplies Ayan tokens and default text styling to [content]. Nested hosts override the parent. */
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
 * [actionPalettes] supplies overrides for that appearance. Missing palettes use the
 * built-in colors for the selected appearance.
 */
@Immutable
data class AyanTheme(
    val darkTheme: Boolean = false,
    val typography: AyanTypography = AyanTypography(),
    val actionPalettes: AyanActionPalettes = AyanActionPalettes(),
) {
    val colors: AyanColors = AyanColors(darkTheme)

    val radius: AyanRadius = AyanRadius

    val spacing: AyanSpacing = AyanSpacing

    internal val resolvedPrimaryActionPalette = resolvePalette(actionPalettes.primary)

    internal val resolvedSecondaryActionPalette = resolvePalette(actionPalettes.secondary)

    internal val resolvedErrorActionPalette = resolvePalette(actionPalettes.error)

    internal val resolvedWarningActionPalette = resolvePalette(actionPalettes.warning)

    internal val resolvedSuccessActionPalette = resolvePalette(actionPalettes.success)

    private fun resolvePalette(paletteSet: AyanActionPaletteSet?): AyanActionPalette? {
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

        val colors: AyanColors
            @Composable get() {
                return current.colors
            }

        val typography: AyanTypography
            @Composable get() {
                return current.typography
            }

        val radius: AyanRadius
            @Composable get() {
                return current.radius
            }

        val spacing: AyanSpacing
            @Composable get() {
                return current.spacing
            }

    }
}

private val LocalAyanTheme = staticCompositionLocalOf<AyanTheme> {
    error("Wrap UI in AyanTheme.")
}