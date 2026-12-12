package ir.ayantech.designsystem.compose.internal.platefield

import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.hoverable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsHoveredAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.RowScope
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.error
import androidx.compose.ui.semantics.isTraversalGroup
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.stateDescription
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import ir.ayantech.designsystem.R
import ir.ayantech.designsystem.compose.component.textfield.TextFieldMode
import ir.ayantech.designsystem.compose.component.textfield.TextFieldSize
import ir.ayantech.designsystem.compose.component.textfield.TextFieldStatus
import ir.ayantech.designsystem.compose.component.textfield.TextFieldStyle
import ir.ayantech.designsystem.compose.internal.textfield.TextFieldHelperTextContent
import ir.ayantech.designsystem.compose.internal.textfield.resolveTextFieldColors
import ir.ayantech.designsystem.compose.internal.textfield.resolveTextFieldHelperTextColor
import ir.ayantech.designsystem.compose.theme.AyanTheme

@Composable
internal fun PlateFieldLayout(
    size: TextFieldSize,
    style: TextFieldStyle,
    mode: TextFieldMode,
    status: TextFieldStatus,
    helperText: String?,
    modifier: Modifier = Modifier,
    content: @Composable RowScope.(Boolean) -> Unit,
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .plateFieldSemantics(mode, status, helperText),
    ) {
        PlateFieldRow(size, style, mode, status, content)
        PlateFieldHelperText(helperText, mode, status)
    }
}

@Composable
private fun PlateFieldRow(
    size: TextFieldSize,
    style: TextFieldStyle,
    mode: TextFieldMode,
    status: TextFieldStatus,
    content: @Composable RowScope.(Boolean) -> Unit,
) {
    val interactionSource = remember {
        MutableInteractionSource()
    }
    val hovered by interactionSource.collectIsHoveredAsState()
    val readOnly = mode == TextFieldMode.ReadOnly
    val minimumHeight = size.heightDp.dp * maxOf(1f, LocalDensity.current.fontScale)
    val segmentSpacing = if (readOnly) {
        AyanTheme.spacing.spaceNone
    } else {
        AyanTheme.spacing.spaceSmall
    }
    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .hoverable(
                    interactionSource = interactionSource,
                    enabled = mode == TextFieldMode.Editable,
                )
                .heightIn(min = minimumHeight)
                .height(IntrinsicSize.Min)
                .plateFieldSurface(style, mode, status),
            horizontalArrangement = Arrangement.spacedBy(segmentSpacing),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            PlateBadge(size, readOnly)
            content.invoke(this, hovered)
        }
    }
}

@Composable
private fun Modifier.plateFieldSurface(
    style: TextFieldStyle,
    mode: TextFieldMode,
    status: TextFieldStatus,
): Modifier {
    if (mode != TextFieldMode.ReadOnly) {
        return this
    }
    val colors = AyanTheme.colors
    val shape = RoundedCornerShape(AyanTheme.radius.radiusLarge)
    val fieldColors = resolveTextFieldColors(
        colors = colors,
        style = style,
        mode = mode,
        status = status,
        focused = false,
        hovered = false,
    )
    return clip(shape)
        .background(fieldColors.container)
        .border(1.dp, colors.border.gray1, shape)
}

@Composable
private fun Modifier.plateFieldSemantics(
    mode: TextFieldMode,
    status: TextFieldStatus,
    helperText: String?,
): Modifier {
    val errorMessage = if (mode == TextFieldMode.Editable && status == TextFieldStatus.Error) {
        helperText ?: stringResource(R.string.ayan_text_field_error)
    } else {
        null
    }
    val successMessage = if (mode == TextFieldMode.Editable && status == TextFieldStatus.Success) {
        helperText ?: stringResource(R.string.ayan_text_field_success)
    } else {
        null
    }
    return semantics {
        isTraversalGroup = true
        if (errorMessage != null) {
            liveRegion = LiveRegionMode.Polite
            error(errorMessage)
        }
        if (successMessage != null) {
            liveRegion = LiveRegionMode.Polite
            stateDescription = successMessage
        }
    }
}

@Composable
private fun PlateBadge(size: TextFieldSize, readOnly: Boolean) {
    val badge = painterResource(R.drawable.ds_plate_badge)
    val badgeWidth = when (size) {
        TextFieldSize.Small -> {
            28.dp
        }

        TextFieldSize.Medium -> {
            34.dp
        }

        TextFieldSize.Large -> {
            39.dp
        }
    }
    val background = if (readOnly) {
        Modifier.background(AyanTheme.colors.service.plate)
    } else {
        Modifier
    }
    Box(
        modifier = Modifier
            .width(badgeWidth)
            .fillMaxHeight()
            .then(background),
        contentAlignment = Alignment.Center,
    ) {
        Image(
            painter = badge,
            contentScale = ContentScale.FillBounds,
            contentDescription = null,
            modifier = Modifier.size(badgeWidth, size.heightDp.dp),
        )
    }
}

@Composable
private fun PlateFieldHelperText(text: String?, mode: TextFieldMode, status: TextFieldStatus) {
    if (text == null) {
        return
    }
    val colors = AyanTheme.colors
    val textColor = when (mode) {
        TextFieldMode.Disabled -> {
            colors.text.disabled
        }

        TextFieldMode.ReadOnly -> {
            colors.text.gray1
        }

        TextFieldMode.Editable -> {
            resolveTextFieldHelperTextColor(colors, mode, status)
        }
    }
    val iconColor = when {
        mode == TextFieldMode.Disabled -> {
            colors.icon.disabled
        }

        mode == TextFieldMode.ReadOnly -> {
            colors.text.gray1
        }

        status == TextFieldStatus.Error -> {
            colors.icon.error
        }

        status == TextFieldStatus.Success -> {
            colors.icon.success
        }

        else -> {
            colors.icon.gray1
        }
    }
    val semantics = if (mode == TextFieldMode.Editable && status != TextFieldStatus.None) {
        Modifier.clearAndSetSemantics {}
    } else {
        Modifier
    }
    TextFieldHelperTextContent(
        text = text,
        textColor = textColor,
        iconColor = iconColor,
        modifier = semantics.padding(top = AyanTheme.spacing.spaceSmall),
    )
}
