package ir.ayantech.designsystem.compose.component.fab

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.painter.Painter
import ir.ayantech.designsystem.compose.component.button.AyanButtonSpecimenState

/** Pins a design state for visual comparison in the debug gallery. */
@Composable
fun AyanFabSpecimen(
    icon: Painter,
    label: String?,
    contentDescription: String? = null,
    onClick: () -> Unit,
    tone: AyanFabTone,
    size: AyanFabSize,
    state: AyanButtonSpecimenState,
) {
    AyanFabContent(
        icon = icon,
        label = label,
        description = contentDescription,
        onClick = onClick,
        modifier = Modifier,
        tone = tone,
        size = size,
        previewState = state.appearance,
    )
}
