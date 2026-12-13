package ir.ayantech.designsystem.compose.component.fab

import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsFocusedAsState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.painter.Painter
import ir.ayantech.designsystem.compose.component.button.ButtonSpecimenState

/** Pins a design state for visual comparison in the debug gallery. */
@Composable
fun FabSpecimen(
    icon: Painter,
    label: String?,
    contentDescription: String? = null,
    onClick: () -> Unit,
    tone: FabTone,
    size: FabSize,
    state: ButtonSpecimenState,
) {
    val appearance = state.appearance
    if (appearance == null) {
        FabInteractiveContent(
            icon = icon,
            label = label,
            description = contentDescription,
            onClick = onClick,
            modifier = Modifier,
            tone = tone,
            size = size,
        )
    } else {
        val interactionSource = remember {
            MutableInteractionSource()
        }
        val focused by interactionSource.collectIsFocusedAsState()
        FabContent(
            icon = icon,
            label = label,
            description = contentDescription,
            onClick = onClick,
            modifier = Modifier,
            tone = tone,
            size = size,
            state = appearance,
            focused = focused,
            interactionSource = interactionSource,
        )
    }
}
