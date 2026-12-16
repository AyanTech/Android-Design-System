package ir.ayantech.designsystem.compose.component.bottomsheet

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.rememberScrollState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.unit.dp
import ir.ayantech.designsystem.compose.component.modal.ModalBody
import ir.ayantech.designsystem.compose.component.modal.ModalFooter
import ir.ayantech.designsystem.compose.component.modal.ModalHeader

@Composable
internal fun BottomSheetContent(
    height: BottomSheetHeight,
    title: String?,
    leadingIcon: Painter? = null,
    showDragHandle: Boolean = true,
    onDismissRequest: () -> Unit,
    footer: (@Composable () -> Unit)?,
    content: @Composable ColumnScope.() -> Unit,
) {
    val scrollState = rememberScrollState()
    val heightModifier = if (height == BottomSheetHeight.Full) {
        Modifier.fillMaxHeight()
    } else {
        Modifier
    }
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .then(heightModifier)
    ) {
        BottomSheetDragIndicator(showDragHandle)
        if (title != null) {
            ModalHeader(title, onDismissRequest, 16.dp, leadingIcon)
        }
        ModalBody(
            scrollState,
            16.dp,
            Modifier.weight(1f, fill = height == BottomSheetHeight.Full),
            content
        )
        if (footer != null) {
            ModalFooter(padding = 16.dp, scrollable = scrollState.maxValue > 0, content = footer)
        }
    }
}
