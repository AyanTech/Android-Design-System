package ir.ayantech.designsystem.compose.component.textfield

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsFocusedAsState
import androidx.compose.foundation.interaction.collectIsHoveredAsState
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import ir.ayantech.designsystem.compose.theme.AyanTheme

/**
 * Displays the optional square action next to one or more text fields.
 *
 * Match [style] and [size] to the adjacent field. Supply a localized [contentDescription] that
 * names [onClick]. The caller controls availability with [enabled].
 */
@Composable
fun AyanTextFieldAction(
    modifier: Modifier = Modifier,
    icon: Painter,
    contentDescription: String,
    onClick: () -> Unit,
    style: AyanTextFieldStyle = AyanTextFieldStyle.Filled,
    size: AyanTextFieldSize = AyanTextFieldSize.Medium,
    enabled: Boolean = true,
) {
    TextFieldControl(
        icon = icon,
        description = contentDescription,
        iconColor = AyanTheme.colors.icon.primary,
        style = style,
        size = size,
        modifier = modifier,
        onClick = if (enabled) {
            onClick
        } else {
            null
        },
    )
}

@Composable
internal fun TextFieldControl(
    modifier: Modifier = Modifier,
    icon: Painter,
    description: String?,
    iconColor: Color,
    style: AyanTextFieldStyle,
    size: AyanTextFieldSize,
    onClick: (() -> Unit)?,
    defaultBorder: Color = AyanTheme.colors.border.gray2,
    interactionOverride: TextFieldInteraction? = null,
) {
    val interactions = remember {
        MutableInteractionSource()
    }
    val hasFocus by interactions.collectIsFocusedAsState()
    val isHovered by interactions.collectIsHoveredAsState()
    val focused = interactionOverride?.let { interaction ->
        interaction == TextFieldInteraction.Focused
    } ?: hasFocus
    val hovered = interactionOverride?.let { interaction ->
        interaction == TextFieldInteraction.Hovered
    } ?: isHovered
    val mode = if (onClick == null) {
        AyanTextFieldMode.Disabled
    } else {
        AyanTextFieldMode.Editable
    }
    val appearance = resolveTextFieldAppearance(
        colors = AyanTheme.colors,
        style = style,
        mode = mode,
        validation = AyanTextFieldValidation.None,
        focused = focused,
        hovered = hovered,
    )
    val border = if (mode == AyanTextFieldMode.Editable && !focused && !hovered) {
        defaultBorder
    } else {
        appearance.border
    }
    val shape = RoundedCornerShape(AyanTheme.radius.radiusMedium)
    Box(
        modifier = modifier
            .size(size.heightDp.dp)
            .clip(shape)
            .background(appearance.container)
            .border(1.dp, border, shape)
            .clickable(
                enabled = onClick != null && interactionOverride == null,
                role = Role.Button,
                interactionSource = interactions,
                indication = null,
            ) {
                onClick?.invoke()
            },
        contentAlignment = Alignment.Center,
    ) {
        Icon(
            painter = icon,
            contentDescription = description,
            modifier = Modifier.size(AyanTheme.spacing.space2XLarge),
            tint = if (onClick == null) {
                appearance.icon
            } else {
                iconColor
            },
        )
    }
}
