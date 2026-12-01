package ir.ayantech.designsystem.compose.component.button

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.painter.Painter

/** A Primary [AyanButton] for the main action, using Filled when [style] is omitted. */
@Composable
fun PrimaryButton(
    label: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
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

/** A Secondary [AyanButton] for a supporting action, using Outlined when [style] is omitted. */
@Composable
fun SecondaryButton(
    label: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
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

/** An Error [AyanButton] for a destructive action, using Filled when [style] is omitted. */
@Composable
fun ErrorButton(
    label: String,
    onClick: () -> Unit,
    modifier: Modifier = Modifier,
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
