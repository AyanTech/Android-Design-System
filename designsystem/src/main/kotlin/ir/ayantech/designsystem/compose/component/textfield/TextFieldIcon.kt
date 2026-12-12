package ir.ayantech.designsystem.compose.component.textfield

import androidx.compose.ui.graphics.painter.Painter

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
