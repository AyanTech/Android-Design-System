package ir.ayantech.designsystem.compose.component.textfield

enum class TextFieldStyle {
    Filled,
    Outlined,
}

enum class TextFieldSize(
    internal val heightDp: Int,
    internal val floatingTitleBaselineDp: Int,
    internal val valueBottomBaselineDp: Int,
) {
    Small(40, 13, 9),
    Medium(48, 13, 9),
    Large(56, 17, 13),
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
