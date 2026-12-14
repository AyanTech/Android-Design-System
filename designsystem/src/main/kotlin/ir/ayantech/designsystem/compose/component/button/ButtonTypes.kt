package ir.ayantech.designsystem.compose.component.button

/** Visual treatment of a button, independent of its tone and status. */
enum class ButtonStyle {
    Filled,
    Outlined,
    Text,
}

/** Semantic color tone of a button. */
enum class ButtonTone {
    Primary,
    Secondary,
    Error,
    Warning,
    Success,
}

/** Visual size of a button; smaller sizes retain the minimum touch target. */
enum class ButtonSize {
    Small,
    Medium,
    Large,
    ExtraLarge,
    DoubleExtraLarge,
}

/** Caller-controlled availability; only Ready allows activation. */
enum class ButtonStatus {
    Ready,
    Disabled,
    Loading,
}
