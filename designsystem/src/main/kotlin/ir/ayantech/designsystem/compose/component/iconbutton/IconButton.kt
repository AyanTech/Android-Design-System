package ir.ayantech.designsystem.compose.component.iconbutton

import android.content.res.Configuration
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsFocusedAsState
import androidx.compose.foundation.interaction.collectIsHoveredAsState
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.disabled
import androidx.compose.ui.semantics.hideFromAccessibility
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.stateDescription
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import ir.ayantech.designsystem.R
import ir.ayantech.designsystem.compose.component.button.ButtonSize
import ir.ayantech.designsystem.compose.component.button.ButtonStatus
import ir.ayantech.designsystem.compose.component.button.ButtonStyle
import ir.ayantech.designsystem.compose.component.button.ButtonTone
import ir.ayantech.designsystem.compose.component.button.ButtonState
import ir.ayantech.designsystem.compose.component.button.resolveButtonAppearance
import ir.ayantech.designsystem.compose.component.button.resolveButtonState
import ir.ayantech.designsystem.compose.theme.AyanTheme

/**
 * Displays an icon-only action inside [AyanTheme] using the shared button styles and tones.
 *
 * [contentDescription] describes the action in the caller's locale. Null hides the button
 * from accessibility services while retaining pointer and keyboard interaction. [icon] is decorative
 * within that accessibility node; use an auto-mirrored painter for directional artwork.
 * Primary Loading replaces the icon with a spinner. Other tones use disabled visuals.
 * Only Ready permits [onClick]. The component owns hover, focus, and press interactions.
 *
 * The five visual sizes are 24, 32, 40, 48, and 56 dp. The layout reserves at least a
 * 48 by 48 dp touch target when parent constraints allow. [modifier] controls host constraints.
 */
@Composable
fun IconButton(
    modifier: Modifier = Modifier,
    icon: Painter,
    contentDescription: String? = null,
    onClick: () -> Unit,
    style: ButtonStyle = ButtonStyle.Filled,
    tone: ButtonTone = ButtonTone.Primary,
    size: ButtonSize = ButtonSize.Medium,
    status: ButtonStatus = ButtonStatus.Ready,
) {
    IconButtonContent(
        icon = icon,
        description = contentDescription,
        onClick = onClick,
        modifier = modifier,
        style = style,
        tone = tone,
        size = size,
        status = status,
        state = null,
        focused = false,
    )
}

@Composable
internal fun IconButtonContent(
    modifier: Modifier = Modifier,
    icon: Painter,
    description: String?,
    onClick: () -> Unit,
    style: ButtonStyle,
    tone: ButtonTone,
    size: ButtonSize,
    status: ButtonStatus,
    state: ButtonState?,
    focused: Boolean,
) {
    val interactionSource = remember {
        MutableInteractionSource()
    }
    val pressed by interactionSource.collectIsPressedAsState()
    val actualFocused by interactionSource.collectIsFocusedAsState()
    val hovered by interactionSource.collectIsHoveredAsState()
    val resolvedFocused = focused || actualFocused
    val resolvedState = state ?: resolveButtonState(status, tone, pressed, actualFocused, hovered)
    val theme = AyanTheme.current
    val appearance = remember(theme, style, tone, size, resolvedState) {
        resolveButtonAppearance(theme, style, tone, size, resolvedState)
    }
    val metrics = remember(theme, size) {
        iconButtonMetrics(theme, size)
    }
    val shape = RoundedCornerShape(metrics.radius)
    val loading = resolvedState == ButtonState.Loading
    val loadingDescription = if (loading) {
        stringResource(R.string.ayan_button_loading)
    } else {
        null
    }
    val stroke = if (appearance.border != null) {
        Modifier.border(appearance.border, shape)
    } else {
        Modifier
    }
    val focusOutline = if (resolvedFocused && resolvedState == ButtonState.Pressed) {
        val focusAppearance = resolveButtonAppearance(theme, style, tone, size, ButtonState.Focused)
        val color = if (style == ButtonStyle.Filled) {
            focusAppearance.container
        } else {
            focusAppearance.icon
        }
        Modifier.border(BorderStroke(2.dp, color), shape)
    } else {
        Modifier
    }
    Box(
        modifier = modifier
            .semantics(mergeDescendants = true) {
                if (description == null) {
                    hideFromAccessibility()
                } else {
                    contentDescription = description
                }
                role = Role.Button
                if (status != ButtonStatus.Ready) {
                    disabled()
                }
                if (loadingDescription != null) {
                    stateDescription = loadingDescription
                }
            }
            .clickable(
                interactionSource = interactionSource,
                indication = null,
                enabled = status == ButtonStatus.Ready,
                role = Role.Button,
                onClick = onClick,
            )
            .then(focusOutline)
            .minimumInteractiveComponentSize()
            .size(metrics.size)
            .background(appearance.container, shape)
            .then(stroke),
        contentAlignment = Alignment.Center,
    ) {
        if (loading) {
            CircularProgressIndicator(
                modifier = Modifier
                    .size(metrics.spinnerSize)
                    .clearAndSetSemantics {},
                color = appearance.spinner,
                strokeWidth = metrics.spinnerStroke,
                trackColor = Color.Transparent,
            )
        } else {
            Icon(
                painter = icon,
                contentDescription = null,
                modifier = Modifier.size(metrics.iconSize),
                tint = appearance.icon,
            )
        }
    }
}

@Preview(name = "Icon button states - Light", showBackground = true)
@Preview(
    name = "Icon button states - Dark",
    showBackground = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES,
)
@Composable
private fun IconButtonPreview() {
    val theme = AyanTheme(darkTheme = isSystemInDarkTheme())
    val icon = painterResource(R.drawable.ds_chevron_end)
    AyanTheme(theme = theme) {
        Column(
            modifier = Modifier
                .background(theme.colors.background.default)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            for (style in ButtonStyle.entries) {
                Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                    for (status in ButtonStatus.entries) {
                        IconButton(
                            icon = icon,
                            contentDescription = "Continue",
                            onClick = {},
                            style = style,
                            status = status,
                        )
                    }
                }
            }
        }
    }
}
