package ir.ayantech.designsystem.compose.component.button

import android.content.res.Configuration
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
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicText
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
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.stateDescription
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import ir.ayantech.designsystem.R
import ir.ayantech.designsystem.compose.theme.AyanTheme

/**
 * Displays a text-labeled action inside an [AyanTheme].
 *
 * [label] is localized by the caller and stays on one line, with ellipsis when width is limited.
 * [leadingIcon] and [trailingIcon] are decorative and placed at logical start and end. Use an auto-mirrored painter for directional
 * artwork. With [AyanButtonStatus.Loading], Primary shows a spinner in place of the leading
 * icon and retains the trailing icon. Other tones use their disabled appearance. [onClick]
 * runs only when [status] is Ready.
 *
 * Apply layout constraints, such as width, with [modifier]. The touch target is at least
 * 48 by 48 dp when parent constraints allow. The button uses theme colors directly for
 * its content and focus border.
 */
@Composable
fun AyanButton(
    modifier: Modifier = Modifier,
    label: String,
    onClick: () -> Unit,
    style: AyanButtonStyle = AyanButtonStyle.Filled,
    tone: AyanButtonTone = AyanButtonTone.Primary,
    size: AyanButtonSize = AyanButtonSize.Medium,
    status: AyanButtonStatus = AyanButtonStatus.Ready,
    leadingIcon: Painter? = null,
    trailingIcon: Painter? = null,
) {
    val interactionSource = remember {
        MutableInteractionSource()
    }
    val pressed by interactionSource.collectIsPressedAsState()
    val focused by interactionSource.collectIsFocusedAsState()
    val hovered by interactionSource.collectIsHoveredAsState()
    val state = resolveButtonState(status, tone, pressed, focused, hovered)
    AyanButtonContent(
        label = label,
        onClick = onClick,
        modifier = modifier,
        style = style,
        tone = tone,
        size = size,
        status = status,
        state = state,
        interactionSource = interactionSource,
        leadingIcon = leadingIcon,
        trailingIcon = trailingIcon,
    )
}

@Composable
internal fun AyanButtonContent(
    modifier: Modifier = Modifier,
    label: String,
    onClick: () -> Unit,
    style: AyanButtonStyle,
    tone: AyanButtonTone,
    size: AyanButtonSize,
    status: AyanButtonStatus,
    state: ButtonState,
    interactionSource: MutableInteractionSource,
    leadingIcon: Painter?,
    trailingIcon: Painter?,
) {
    val theme = AyanTheme.current
    val appearance = remember(theme, style, tone, size, state) {
        resolveButtonAppearance(theme, style, tone, size, state)
    }
    val metrics = remember(theme, size) {
        buttonMetrics(theme, size)
    }
    val loading = state == ButtonState.Loading
    val loadingDescription = if (loading) {
        stringResource(R.string.ayan_button_loading)
    } else {
        null
    }
    val shape = RoundedCornerShape(metrics.radius)
    val stroke = if (appearance.border != null) {
        Modifier.border(appearance.border, shape)
    } else {
        Modifier
    }
    val buttonModifier = if (loadingDescription != null) {
        modifier.semantics {
            stateDescription = loadingDescription
        }
    } else {
        modifier
    }

    Row(
        modifier = buttonModifier
            .clickable(
                interactionSource = interactionSource,
                indication = null,
                enabled = status == AyanButtonStatus.Ready,
                role = Role.Button,
                onClick = onClick,
            )
            .minimumInteractiveComponentSize()
            .heightIn(min = metrics.height)
            .background(appearance.container, shape)
            .then(stroke)
            .padding(horizontal = metrics.horizontalPadding, vertical = metrics.verticalPadding),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        if (loading) {
            Box(modifier = Modifier.size(metrics.iconSize), contentAlignment = Alignment.Center) {
                CircularProgressIndicator(
                    modifier = Modifier.size(metrics.spinnerSize).clearAndSetSemantics {},
                    color = appearance.spinner,
                    strokeWidth = metrics.spinnerStroke,
                    trackColor = Color.Transparent,
                )
            }
        } else if (leadingIcon != null) {
            Icon(
                painter = leadingIcon,
                contentDescription = null,
                modifier = Modifier.size(metrics.iconSize),
                tint = appearance.icon,
            )
        }
        BasicText(
            text = label,
            maxLines = 1,
            softWrap = false,
            overflow = TextOverflow.Ellipsis,
            modifier = Modifier.weight(1f, fill = false).padding(horizontal = metrics.labelPadding),
            style = metrics.labelStyle.copy(color = appearance.label, textAlign = TextAlign.Center),
        )
        if (trailingIcon != null) {
            Icon(
                painter = trailingIcon,
                contentDescription = null,
                modifier = Modifier.size(metrics.iconSize),
                tint = appearance.icon,
            )
        }
    }
}

@Preview(name = "Button states - Light", showBackground = true)
@Preview(
    name = "Button states - Dark",
    showBackground = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES,
)
@Composable
private fun AyanButtonPreview() {
    val theme = AyanTheme(darkTheme = isSystemInDarkTheme())
    AyanTheme(theme = theme) {
        Column(
            modifier = Modifier
                .background(theme.colors.background.default)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            AyanButton(
                label = "Continue",
                onClick = {},
            )
            AyanButton(
                label = "Secondary action",
                onClick = {},
                style = AyanButtonStyle.Outlined,
                tone = AyanButtonTone.Secondary,
            )
            AyanButton(
                label = "Cancel",
                onClick = {},
                style = AyanButtonStyle.Text,
                size = AyanButtonSize.Small,
            )
            AyanButton(
                label = "Continue",
                onClick = {},
                status = AyanButtonStatus.Loading,
            )
            AyanButton(
                label = "Continue",
                onClick = {},
                status = AyanButtonStatus.Disabled,
            )
        }
    }
}
