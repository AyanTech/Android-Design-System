package ir.ayantech.designsystem.sample

import androidx.compose.runtime.Stable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import ir.ayantech.designsystem.compose.component.button.ButtonStatus
import ir.ayantech.designsystem.compose.component.modal.ModalSize

@Stable
internal class ModalDemoState {
    var backDismiss by mutableStateOf(true)

    var fullHeight by mutableStateOf(false)

    var handle by mutableStateOf(true)

    var dark by mutableStateOf(false)

    var rtl by mutableStateOf(false)

    var opened by mutableStateOf(false)

    var body by mutableStateOf(ModalDemoBodyType.ShortText)

    var title by mutableStateOf(true)

    var icon by mutableStateOf(false)

    var secondary by mutableStateOf(true)

    var timer by mutableStateOf(false)

    var actions by mutableStateOf(true)

    var vertical by mutableStateOf(false)

    var outside by mutableStateOf(true)

    var status by mutableStateOf(ButtonStatus.Ready)

    var size by mutableStateOf(ModalSize.ExtraSmall)
}
