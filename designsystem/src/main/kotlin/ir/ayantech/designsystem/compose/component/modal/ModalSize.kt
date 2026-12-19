package ir.ayantech.designsystem.compose.component.modal

import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

enum class ModalSize(internal val width: Dp) {
    ExtraSmall(328.dp),
    Small(480.dp),
    Medium(640.dp),
    Large(720.dp),
    ExtraLarge(960.dp),
}
