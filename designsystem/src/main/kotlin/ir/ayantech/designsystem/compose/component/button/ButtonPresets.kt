package ir.ayantech.designsystem.compose.component.button

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.painter.Painter

@Composable
fun PrimaryButton(
    modifier: Modifier = Modifier,
    label: String,
    onClick: () -> Unit,
    style: ButtonStyle = ButtonStyle.Filled,
    size: ButtonSize = ButtonSize.Medium,
    status: ButtonStatus = ButtonStatus.Ready,
    leadingIcon: Painter? = null,
    trailingIcon: Painter? = null,
) {
    Button(
        label = label,
        onClick = onClick,
        modifier = modifier,
        style = style,
        tone = ButtonTone.Primary,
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
    style: ButtonStyle = ButtonStyle.Outlined,
    size: ButtonSize = ButtonSize.Medium,
    status: ButtonStatus = ButtonStatus.Ready,
    leadingIcon: Painter? = null,
    trailingIcon: Painter? = null,
) {
    Button(
        label = label,
        onClick = onClick,
        modifier = modifier,
        style = style,
        tone = ButtonTone.Secondary,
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
    style: ButtonStyle = ButtonStyle.Filled,
    size: ButtonSize = ButtonSize.Medium,
    status: ButtonStatus = ButtonStatus.Ready,
    leadingIcon: Painter? = null,
    trailingIcon: Painter? = null,
) {
    Button(
        label = label,
        onClick = onClick,
        modifier = modifier,
        style = style,
        tone = ButtonTone.Error,
        size = size,
        status = status,
        leadingIcon = leadingIcon,
        trailingIcon = trailingIcon,
    )
}
