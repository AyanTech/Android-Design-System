package ir.ayantech.designsystem.compose.component.iconbutton

import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.painter.Painter
import ir.ayantech.designsystem.compose.component.button.ButtonSize
import ir.ayantech.designsystem.compose.component.button.ButtonSpecimenState
import ir.ayantech.designsystem.compose.component.button.ButtonStyle
import ir.ayantech.designsystem.compose.component.button.ButtonTone

/** Holds a visual interaction state for the debug gallery; Enabled uses real interactions. */
@Composable
fun IconButtonSpecimen(
    modifier: Modifier = Modifier,
    icon: Painter,
    contentDescription: String? = null,
    onClick: () -> Unit,
    style: ButtonStyle,
    tone: ButtonTone,
    size: ButtonSize,
    state: ButtonSpecimenState,
) {
    val appearance = state.appearance
    if (appearance == null) {
        IconButton(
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
        IconButtonContent(
            icon = icon,
            description = contentDescription,
            onClick = onClick,
            modifier = modifier,
            style = style,
            tone = tone,
            size = size,
            status = state.status,
            state = appearance,
            focused = state == ButtonSpecimenState.Focused,
            interactionSource = interactionSource,
        )
    }
}
