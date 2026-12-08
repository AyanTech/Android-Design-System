package ir.ayantech.designsystem.compose.component.iconbutton

import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.painter.Painter
import ir.ayantech.designsystem.compose.component.button.AyanButtonSize
import ir.ayantech.designsystem.compose.component.button.AyanButtonSpecimenState
import ir.ayantech.designsystem.compose.component.button.AyanButtonStyle
import ir.ayantech.designsystem.compose.component.button.AyanButtonTone

/** Holds a visual interaction state for the debug gallery; Enabled uses real interactions. */
@Composable
fun AyanIconButtonSpecimen(
    modifier: Modifier = Modifier,
    icon: Painter,
    contentDescription: String? = null,
    onClick: () -> Unit,
    style: AyanButtonStyle,
    tone: AyanButtonTone,
    size: AyanButtonSize,
    state: AyanButtonSpecimenState,
) {
    val appearance = state.appearance
    if (appearance == null) {
        AyanIconButton(
            icon = icon,
            contentDescription = contentDescription,
            onClick = onClick,
            modifier = modifier,
            style = style,
            tone = tone,
            size = size,
            status = state.status,
        )
    } else {
        val interactionSource = remember {
            MutableInteractionSource()
        }
        AyanIconButtonContent(
            icon = icon,
            description = contentDescription,
            onClick = onClick,
            modifier = modifier,
            style = style,
            tone = tone,
            size = size,
            status = state.status,
            state = appearance,
            focused = state == AyanButtonSpecimenState.Focused,
            interactionSource = interactionSource,
        )
    }
}
