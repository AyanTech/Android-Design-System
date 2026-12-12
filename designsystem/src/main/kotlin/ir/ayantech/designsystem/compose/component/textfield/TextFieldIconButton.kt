package ir.ayantech.designsystem.compose.component.textfield

import android.content.res.Configuration
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsFocusedAsState
import androidx.compose.foundation.interaction.collectIsHoveredAsState
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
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
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import ir.ayantech.designsystem.R
import ir.ayantech.designsystem.compose.internal.textfield.resolveTextFieldColors
import ir.ayantech.designsystem.compose.theme.AyanTheme

/**
 * Displays the optional square action next to one or more text fields.
 *
 * Match [style] and [size] to the adjacent field. Supply a localized [contentDescription] that
 * names [onClick]. The caller controls availability with [enabled]. A null callback
 * also disables the button.
 * [iconColor] and [defaultBorder] customize enabled colors. Inactive colors come from the theme.
 */
@Composable
fun TextFieldIconButton(
    icon: Painter,
    contentDescription: String?,
    onClick: (() -> Unit)?,
    modifier: Modifier = Modifier,
    style: TextFieldStyle = TextFieldStyle.Filled,
    size: TextFieldSize = TextFieldSize.Medium,
    enabled: Boolean = true,
    iconColor: Color = AyanTheme.colors.icon.primary,
    defaultBorder: Color = AyanTheme.colors.border.gray2,
) {
    val interactionSource = remember {
        MutableInteractionSource()
    }
    val focused by interactionSource.collectIsFocusedAsState()
    val hovered by interactionSource.collectIsHoveredAsState()
    val active = enabled && onClick != null
    val mode = if (active) {
        TextFieldMode.Editable
    } else {
        TextFieldMode.Disabled
    }
    val fieldColors = resolveTextFieldColors(
        colors = AyanTheme.colors,
        style = style,
        mode = mode,
        status = TextFieldStatus.None,
        focused = focused,
        hovered = hovered,
    )
    val border = if (mode == TextFieldMode.Editable && !focused && !hovered) {
        defaultBorder
    } else {
        fieldColors.border
    }
    val shape = RoundedCornerShape(AyanTheme.radius.radiusMedium)
    Box(
        modifier = modifier
            .size(size.heightDp.dp)
            .clip(shape)
            .background(fieldColors.container)
            .border(1.dp, border, shape)
            .clickable(
                enabled = active,
                role = Role.Button,
                interactionSource = interactionSource,
                indication = null,
            ) {
                onClick?.invoke()
            },
        contentAlignment = Alignment.Center,
    ) {
        Icon(
            painter = icon,
            contentDescription = contentDescription,
            modifier = Modifier.size(AyanTheme.spacing.space2XLarge),
            tint = if (!active) {
                fieldColors.icon
            } else {
                iconColor
            },
        )
    }
}

@Preview(name = "Icon button – English Light", locale = "en", showBackground = true)
@Preview(name = "Icon button – Persian Light", locale = "fa", showBackground = true)
@Preview(
    name = "Icon button – English Dark",
    locale = "en",
    uiMode = Configuration.UI_MODE_NIGHT_YES,
    showBackground = true,
)
@Preview(
    name = "Icon button – Persian Dark",
    locale = "fa",
    uiMode = Configuration.UI_MODE_NIGHT_YES,
    showBackground = true,
)
@Composable
private fun TextFieldIconButtonPreview() {
    val theme = AyanTheme(darkTheme = isSystemInDarkTheme())
    AyanTheme(theme = theme) {
        Column(
            modifier = Modifier.background(theme.colors.background.default).padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            for (style in TextFieldStyle.entries) {
                for (enabled in listOf(true, false)) {
                    Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                        for (size in TextFieldSize.entries) {
                            TextFieldIconButton(
                                icon = painterResource(R.drawable.ds_text_field_increment),
                                contentDescription = stringResource(R.string.ayan_text_field_increment, ""),
                                onClick = {},
                                style = style,
                                size = size,
                                enabled = enabled,
                            )
                        }
                    }
                }
            }
        }
    }
}
