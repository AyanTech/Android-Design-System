package ir.ayantech.designsystem.compose.component.fab

import ir.ayantech.designsystem.compose.component.button.ButtonStyle
import ir.ayantech.designsystem.compose.component.button.ButtonTone
import ir.ayantech.designsystem.compose.component.button.ButtonState
import ir.ayantech.designsystem.compose.internal.button.ButtonColors
import ir.ayantech.designsystem.compose.internal.button.resolveButtonColors
import ir.ayantech.designsystem.compose.theme.AyanTheme

/** Resolves FAB ink and fill; the pressed highlight is rendered separately by the surface. */
internal fun resolveFabAppearance(
    theme: AyanTheme,
    tone: ButtonTone,
    state: ButtonState,
): ButtonColors {
    // Pressed FABs reuse the hover colors; fabSurface draws the pressed highlight using the original state.
    val colorState = if (state == ButtonState.Pressed) {
        ButtonState.Hovered
    } else {
        state
    }
    return resolveButtonColors(
        theme = theme,
        style = ButtonStyle.Filled,
        tone = tone,
        state = colorState,
    )
}
