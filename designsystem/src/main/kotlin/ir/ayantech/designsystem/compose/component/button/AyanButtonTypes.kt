package ir.ayantech.designsystem.compose.component.button

/** Visual treatment of a button, independent of its tone and status. */
enum class AyanButtonStyle {
    Filled,
    Outlined,
    Text,
}

/** Semantic color tone of a button. */
enum class AyanButtonTone {
    Primary,
    Secondary,
    Error,
    Warning,
    Success,
}

/** Visual size of a button; smaller sizes retain the minimum touch target. */
enum class AyanButtonSize {
    Small,
    Medium,
    Large,
    ExtraLarge,
    DoubleExtraLarge,
}

/** Caller-controlled availability; only Ready allows activation. */
enum class AyanButtonStatus {
    Ready,
    Disabled,
    Loading,
}
