package ir.ayantech.designsystem.compose.component.button

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsFocusedAsState
import androidx.compose.foundation.interaction.collectIsHoveredAsState
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicText
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.layout.layout
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.stateDescription
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.constrainHeight
import androidx.compose.ui.unit.constrainWidth
import androidx.compose.ui.unit.dp
import ir.ayantech.designsystem.R
import ir.ayantech.designsystem.compose.theme.AyanTheme

/** The button's visual treatment, independent of its semantic tone. */
enum class AyanButtonStyle {
    Filled,
    Outlined,
    Text,
}

/** The button's semantic action palette. */
enum class AyanButtonTone {
    Primary,
    Secondary,
    Error,
    Warning,
    Success,
}

/** Visual size from Small (24 dp) through DoubleExtraLarge (56 dp) at default font scaling. */
enum class AyanButtonSize {
    Small,
    Medium,
    Large,
    ExtraLarge,
    DoubleExtraLarge,
}

/** Caller-owned availability. Loading blocks activation and shows progress for Primary actions. */
enum class AyanButtonStatus {
    Ready,
    Disabled,
    Loading,
}

/**
 * Displays a text-labeled action inside an [AyanTheme].
 *
 * [label] is localized by the caller and can wrap. [leadingIcon] and [trailingIcon] are
 * decorative and placed at logical start and end. Use an auto-mirrored painter for directional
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
    label: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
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
    label: String,
    onClick: () -> Unit,
    modifier: Modifier,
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
            .minimumButtonTarget()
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

// Reserves a 48 dp touch target around the centered visual surface when parent constraints allow.
private fun Modifier.minimumButtonTarget(): Modifier {
    return layout { measurable, constraints ->
        val surface = measurable.measure(constraints)
        val minimumSize = 48.dp.roundToPx()
        val width = constraints.constrainWidth(maxOf(surface.width, minimumSize))
        val height = constraints.constrainHeight(maxOf(surface.height, minimumSize))
        layout(width, height) {
            surface.placeRelative((width - surface.width) / 2, (height - surface.height) / 2)
        }
    }
}
