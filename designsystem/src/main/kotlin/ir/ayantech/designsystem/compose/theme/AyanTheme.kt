package ir.ayantech.designsystem.compose.theme

import androidx.compose.material3.LocalContentColor
import androidx.compose.material3.LocalTextStyle
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.staticCompositionLocalOf
import androidx.compose.ui.graphics.Color

/**
 * Filled action colors for one visual state. Use opaque colors for the container and content.
 * Supply a content color with sufficient contrast against the container.
 */
@Immutable
data class AyanActionColors(val container: Color, val content: Color)

/**
 * Primary action colors for one theme mode.
 *
 * [enabled], [hovered], and [focused] also supply the preferred ink for outlined and text
 * actions. Filled buttons use [pressed] and [loading] for those states. Outlined and text
 * buttons use [pressedSubtleContainer] when pressed. Choose a container that contrasts
 * with the pressed button's foreground.
 */
@Immutable
data class AyanPrimaryActionPalette(
    val enabled: AyanActionColors,
    val hovered: AyanActionColors,
    val focused: AyanActionColors,
    val pressed: AyanActionColors,
    val loading: AyanActionColors,
    val pressedSubtleContainer: Color,
)

/** Supplies Ayan tokens and default text styling to [content]. Nested hosts override the parent. */
@Composable
fun AyanTheme(theme: AyanTheme, content: @Composable () -> Unit) {
    CompositionLocalProvider(
        LocalAyanTheme provides theme,
        LocalTextStyle provides theme.typography.text3Regular,
        LocalContentColor provides theme.colors.neutral10,
        content = content,
    )
}

/** Immutable design tokens for one theme mode. Construct a model for each mode you support. */
@Immutable
data class AyanTheme(
    val darkTheme: Boolean = false,
    val typography: AyanTypography = AyanTypography(),
    /** Optional app-provided colors for Primary actions in this mode. */
    val primaryActionPalette: AyanPrimaryActionPalette? = null,
) {
    val colors: AyanColors = AyanColors(darkTheme)

    val radius: AyanRadius = AyanRadius

    val spacing: AyanSpacing = AyanSpacing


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