package ir.ayantech.designsystem.compose.component.textfield

import android.content.res.Configuration
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import ir.ayantech.designsystem.R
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
            .clickable(
                interactionSource = remember {
                    MutableInteractionSource()
                },
                indication = null,
                enabled = enabled,
                role = Role.Button,
                onClick = action,
            )
    }
    val spacing = AyanTheme.spacing
    Box(
        modifier = Modifier.width(spacing.space2XLarge)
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

@Preview(name = "Inline icons – English Light", locale = "en", showBackground = true)
@Preview(name = "Inline icons – Persian Light", locale = "fa", showBackground = true)
@Preview(
    name = "Inline icons – English Dark",
    locale = "en",
    uiMode = Configuration.UI_MODE_NIGHT_YES,
    showBackground = true,
)
@Preview(
    name = "Inline icons – Persian Dark",
    locale = "fa",
    uiMode = Configuration.UI_MODE_NIGHT_YES,
    showBackground = true,
)
@Composable
private fun TextFieldInlineIconPreview() {
    val theme = AyanTheme(darkTheme = isSystemInDarkTheme())
    AyanTheme(theme = theme) {
        val actionIcon = TextFieldIcon(
            painter = painterResource(R.drawable.ds_text_field_increment),
            contentDescription = stringResource(R.string.ayan_text_field_increment, ""),
            onClick = {},
        )
        Row(
            modifier = Modifier.background(theme.colors.layer.level2).padding(16.dp),
            horizontalArrangement = Arrangement.spacedBy(24.dp),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            TextFieldInlineIcon(
                icon = TextFieldIcon(painterResource(R.drawable.ds_text_field_search)),
                tint = theme.colors.icon.gray1,
                enabled = true,
            )
            TextFieldInlineIcon(
                icon = actionIcon,
                tint = theme.colors.icon.gray1,
                enabled = true,
            )
            TextFieldInlineIcon(
                icon = actionIcon,
                tint = theme.colors.icon.disabled,
                enabled = false,
            )
        }
    }
}
