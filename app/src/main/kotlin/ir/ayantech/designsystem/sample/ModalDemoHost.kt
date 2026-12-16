package ir.ayantech.designsystem.sample

import androidx.compose.runtime.Composable
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import ir.ayantech.designsystem.compose.component.bottomsheet.BottomSheet
import ir.ayantech.designsystem.compose.component.bottomsheet.BottomSheetHeight
import ir.ayantech.designsystem.compose.component.modal.Modal

@Composable
internal fun ModalDemoHost(state: ModalDemoState, bottomSheet: Boolean) {
    val onClose = {
        state.opened = false
    }
    val title = if (state.title) {
        stringResource(if (bottomSheet) {
            R.string.bottom_sheet_demo_title
        } else {
            R.string.modal_demo_title
        })
    } else {
        null
    }
    val icon = if (state.icon) {
        painterResource(R.drawable.sample_text_area_info)
    } else {
        null
    }
    val footer: (@Composable () -> Unit)? = if (state.actions) {
        {
            ModalDemoFooter(state.vertical, state.secondary, state.timer, state.status, onClose)
        }
    } else {
        null
    }
    if (bottomSheet) {
        BottomSheet(
            onDismissRequest = onClose,
            height = if (state.fullHeight) {
                BottomSheetHeight.Full
            } else {
                BottomSheetHeight.Content
            },
            title = title,
            leadingIcon = icon,
            showDragHandle = state.handle,
            dismissOnBackPress = state.backDismiss,
            footer = footer,
        ) {
            ModalDemoBody(state.body)
        }
    } else {
        Modal(
            onDismissRequest = onClose,
            size = state.size,
            title = title,
            leadingIcon = icon,
            dismissOnClickOutside = state.outside,
            footer = footer,
        ) {
            ModalDemoBody(state.body)
        }
    }
}
