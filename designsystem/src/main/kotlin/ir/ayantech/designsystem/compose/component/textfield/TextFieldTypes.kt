package ir.ayantech.designsystem.compose.component.textfield

import androidx.compose.ui.graphics.painter.Painter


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

enum class TextFieldValidation {
    None,
    Error,
    Success,
}

/**
 * An optional leading or trailing field icon.
 *
 * Supply a localized [contentDescription] for meaningful icons and every [onClick] action.
 * A null description marks a decorative icon. Inline actions are disabled outside editable mode.
 */
class TextFieldIcon(
    val painter: Painter,
    val contentDescription: String? = null,
    val onClick: (() -> Unit)? = null,
) {
    init {
        require(onClick == null || !contentDescription.isNullOrBlank()) {
            "An interactive text field icon requires a content description."
        }
    }
}
