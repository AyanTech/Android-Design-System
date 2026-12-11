package ir.ayantech.designsystem.compose.component.textfield

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.semantics.Role
import ir.ayantech.designsystem.compose.theme.AyanTheme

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

@Composable
internal fun TextFieldInlineIcon(icon: TextFieldIcon, tint: Color, enabled: Boolean) {
    val action = icon.onClick
    val actionModifier = if (action == null) {
        Modifier
    } else {
        Modifier
            .clip(RoundedCornerShape(AyanTheme.radius.radiusMedium))
            .clickable(enabled = enabled, role = Role.Button, onClick = action)
    }
    val spacing = AyanTheme.spacing
    Box(
        modifier = Modifier.width(spacing.space5XLarge)
            .heightIn(min = spacing.space4XLarge)
            .then(actionModifier),
        contentAlignment = Alignment.Center,
    ) {
        Icon(
            painter = icon.painter,
            contentDescription = icon.contentDescription,
            modifier = Modifier.size(spacing.space2XLarge),
            tint = tint,
        )
    }
}
