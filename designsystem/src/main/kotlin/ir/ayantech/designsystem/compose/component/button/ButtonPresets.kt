package ir.ayantech.designsystem.compose.component.button

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.painter.Painter

@Composable
fun PrimaryButton(
    modifier: Modifier = Modifier,
    label: String,
    onClick: () -> Unit,
    style: AyanButtonStyle = AyanButtonStyle.Filled,
    size: AyanButtonSize = AyanButtonSize.Medium,
    status: AyanButtonStatus = AyanButtonStatus.Ready,
    leadingIcon: Painter? = null,
    trailingIcon: Painter? = null,
) {
    AyanButton(
        label = label,
        onClick = onClick,
        modifier = modifier,
        style = style,
        tone = AyanButtonTone.Primary,
        size = size,
        status = status,
        leadingIcon = leadingIcon,
        trailingIcon = trailingIcon,
    )
}

@Composable
fun SecondaryButton(
    modifier: Modifier = Modifier,
    label: String,
    onClick: () -> Unit,
    style: AyanButtonStyle = AyanButtonStyle.Outlined,
    size: AyanButtonSize = AyanButtonSize.Medium,
    status: AyanButtonStatus = AyanButtonStatus.Ready,
    leadingIcon: Painter? = null,
    trailingIcon: Painter? = null,
) {
    AyanButton(
        label = label,
        onClick = onClick,
        modifier = modifier,
        style = style,
        tone = AyanButtonTone.Secondary,
        size = size,
        status = status,
        leadingIcon = leadingIcon,
        trailingIcon = trailingIcon,
    )
}

@Composable
fun ErrorButton(
    modifier: Modifier = Modifier,
    label: String,
    onClick: () -> Unit,
    style: AyanButtonStyle = AyanButtonStyle.Filled,
    size: AyanButtonSize = AyanButtonSize.Medium,
    status: AyanButtonStatus = AyanButtonStatus.Ready,
    leadingIcon: Painter? = null,
    trailingIcon: Painter? = null,
) {
    AyanButton(
        label = label,
        onClick = onClick,
        modifier = modifier,
        style = style,
        tone = AyanButtonTone.Error,
        size = size,
        status = status,
        leadingIcon = leadingIcon,
        trailingIcon = trailingIcon,
    )
}
