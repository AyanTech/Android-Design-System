package ir.ayantech.designsystem.compose.component.fab

import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsFocusedAsState
import androidx.compose.foundation.interaction.collectIsHoveredAsState
import androidx.compose.foundation.interaction.collectIsPressedAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.BasicText
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.hideFromAccessibility
import androidx.compose.ui.semantics.text
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.style.TextOverflow
import ir.ayantech.designsystem.compose.component.button.ButtonStatus
import ir.ayantech.designsystem.compose.component.button.ButtonTone
import ir.ayantech.designsystem.compose.component.button.ButtonState
import ir.ayantech.designsystem.compose.component.button.resolveButtonState
import ir.ayantech.designsystem.compose.internal.button.ButtonColors
import ir.ayantech.designsystem.compose.theme.AyanTheme

@Composable
internal fun FabInteractiveContent(
    modifier: Modifier = Modifier,
    icon: Painter,
    label: String?,
    description: String?,
    onClick: () -> Unit,
    tone: FabTone,
    size: FabSize,
) {
    val interactionSource = remember {
        MutableInteractionSource()
    }
    val pressed by interactionSource.collectIsPressedAsState()
    val focused by interactionSource.collectIsFocusedAsState()
    val hovered by interactionSource.collectIsHoveredAsState()
    val buttonTone = tone.toButtonTone()
    val state = resolveButtonState(
        ButtonStatus.Ready,
        buttonTone,
        pressed,
        focused,
        hovered,
    )
    FabContent(
        modifier = modifier,
        icon = icon,
        label = label,
        description = description,
        onClick = onClick,
        tone = tone,
        size = size,
        state = state,
        focused = focused,
        interactionSource = interactionSource,
    )
}

@Composable
internal fun FabContent(
    modifier: Modifier = Modifier,
    icon: Painter,
    label: String?,
    description: String?,
    onClick: () -> Unit,
    tone: FabTone,
    size: FabSize,
    state: ButtonState,
    focused: Boolean,
    interactionSource: MutableInteractionSource,
) {
    val theme = AyanTheme.current
    val buttonTone = tone.toButtonTone()
    val appearance = remember(theme, buttonTone, state) {
        resolveFabAppearance(theme, buttonTone, state)
    }
    val metrics = remember(theme, size) {
        fabMetrics(theme, size)
    }
    Row(
        modifier = modifier
            .clickable(
                interactionSource = interactionSource,
                indication = null,
                role = Role.Button,
                onClick = onClick,
            )
            .fabSemantics(label, description)
            .fabContainer(
                theme = theme,
                metrics = metrics,
                appearance = appearance,
                state = state,
                size = size,
                extended = label != null,
                focused = focused,
            ),
        horizontalArrangement = Arrangement.Center,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        FabIconAndLabel(
            theme = theme,
            metrics = metrics,
            appearance = appearance,
            label = label,
            icon = icon,
        )
    }
}

private fun FabTone.toButtonTone(): ButtonTone {
    return when (this) {
        FabTone.Primary -> {
            ButtonTone.Primary
        }

        FabTone.Secondary -> {
            ButtonTone.Secondary
        }
    }
}

private fun Modifier.fabSemantics(label: String?, description: String?): Modifier {
    return clearAndSetSemantics {
        if (description == null && label == null) {
            hideFromAccessibility()
        }
        if (description != null) {
            contentDescription = description
        }
        if (label != null) {
            text = AnnotatedString(label)
        }
    }
}

@Composable
private fun RowScope.FabIconAndLabel(
    theme: AyanTheme,
    metrics: FabMetrics,
    appearance: ButtonColors,
    label: String?,
    icon: Painter,
) {
    if (label != null) {
        BasicText(
            text = label,
            modifier = Modifier
                .weight(1f, fill = false)
                .padding(start = theme.spacing.spaceMedium, end = theme.spacing.spaceXLarge),
            style = theme.typography.text10Bold.copy(color = appearance.label),
            maxLines = 1,
            softWrap = false,
            overflow = TextOverflow.Ellipsis,
        )
    }
    Icon(
        painter = icon,
        contentDescription = null,
        modifier = Modifier.size(metrics.iconSize),
        tint = appearance.icon,
    )
}
