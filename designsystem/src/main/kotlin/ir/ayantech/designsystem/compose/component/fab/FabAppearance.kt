package ir.ayantech.designsystem.compose.component.fab

import ir.ayantech.designsystem.compose.component.button.AyanButtonStyle
import ir.ayantech.designsystem.compose.component.button.AyanButtonTone
import ir.ayantech.designsystem.compose.component.button.ButtonState
import ir.ayantech.designsystem.compose.internal.button.ButtonColors
import ir.ayantech.designsystem.compose.internal.button.resolveButtonColors
import ir.ayantech.designsystem.compose.theme.AyanTheme

/** Resolves FAB ink and fill; the pressed highlight is rendered separately by the surface. */
internal fun resolveFabAppearance(
    theme: AyanTheme,
    tone: AyanButtonTone,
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
        style = AyanButtonStyle.Filled,
        tone = tone,
        state = colorState,
    )
}
