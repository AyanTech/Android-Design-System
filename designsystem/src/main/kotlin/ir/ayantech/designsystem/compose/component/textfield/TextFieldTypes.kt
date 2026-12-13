package ir.ayantech.designsystem.compose.component.textfield

import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp

enum class TextFieldStyle {
    Filled,
    Outlined,
}

enum class TextFieldSize(
    internal val height: Dp,
    internal val floatingTitleBaseline: Dp,
    internal val valueBottomBaseline: Dp,
) {
    Small(40.dp, 13.dp, 9.dp),
    Medium(48.dp, 13.dp, 9.dp),
    Large(56.dp, 17.dp, 13.dp),
}

enum class TextFieldMode {
    Editable,
    ReadOnly,
    Disabled,
}

enum class TextFieldStatus {
    None,
    Error,
    Success,
}
