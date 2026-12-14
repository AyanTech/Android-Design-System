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
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import ir.ayantech.designsystem.R
import ir.ayantech.designsystem.compose.component.textfield.TextFieldMode
import ir.ayantech.designsystem.compose.component.textfield.TextFieldSize
import ir.ayantech.designsystem.compose.component.textfield.TextFieldStatus
import ir.ayantech.designsystem.compose.component.textfield.TextFieldStyle
import ir.ayantech.designsystem.compose.component.helpertext.HelperText
import ir.ayantech.designsystem.compose.internal.textfield.resolveTextFieldColors
import ir.ayantech.designsystem.compose.theme.AyanTheme

@Composable
internal fun PlateFieldLayout(
    size: TextFieldSize,
    style: TextFieldStyle,
    mode: TextFieldMode,
    status: TextFieldStatus,
    helperText: String?,
    modifier: Modifier = Modifier,
    minimumContentHeight: Dp = 0.dp,
    content: @Composable RowScope.(Boolean) -> Unit,
) {
    Column(
        modifier = modifier
            .fillMaxWidth()
            .plateFieldSemantics(mode, status, helperText),
    ) {
        PlateFieldRow(size, style, mode, status, minimumContentHeight, content)
        if (helperText != null) {
            val helperColors = resolvePlateHelperColors(AyanTheme.colors, mode, status)
            HelperText(
                text = helperText,
                textStyle = AyanTheme.typography.text8Medium.copy(color = helperColors.text),
                icon = painterResource(R.drawable.ds_text_field_helper),
                iconColor = helperColors.icon,
                modifier = Modifier
                    .plateHelperSemantics(mode, status)
                    .padding(top = AyanTheme.space.small),
            )
        }
    }
}

@Composable
private fun PlateFieldRow(
    size: TextFieldSize,
    style: TextFieldStyle,
    mode: TextFieldMode,
    status: TextFieldStatus,
    minimumContentHeight: Dp,
    content: @Composable RowScope.(Boolean) -> Unit,
) {
    val interactionSource = remember {
        MutableInteractionSource()
    }
    val hovered by interactionSource.collectIsHoveredAsState()
    val readOnly = mode == TextFieldMode.ReadOnly
    val segmentSpacing = if (readOnly) {
        AyanTheme.space.none
    } else {
        AyanTheme.space.small
    }
    CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Ltr) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .hoverable(
                    interactionSource = interactionSource,
                    enabled = mode == TextFieldMode.Editable,
                )
                .heightIn(min = maxOf(size.height, minimumContentHeight))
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
    val shape = RoundedCornerShape(AyanTheme.radius.large)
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
            modifier = Modifier.size(badgeWidth, size.height),
        )
    }
}
