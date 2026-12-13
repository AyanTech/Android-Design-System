package ir.ayantech.designsystem.compose.component.button

import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.painter.Painter

enum class ButtonSpecimenState(
    internal val status: ButtonStatus,
    internal val appearance: ButtonState?,
) {
    Enabled(ButtonStatus.Ready, null),
    Hovered(ButtonStatus.Ready, ButtonState.Hovered),
    Focused(ButtonStatus.Ready, ButtonState.Focused),
    Pressed(ButtonStatus.Ready, ButtonState.Pressed),
    Disabled(ButtonStatus.Disabled, null),
    Loading(ButtonStatus.Loading, null),
}

@Composable
fun ButtonSpecimen(
    modifier: Modifier = Modifier,
    label: String,
    onClick: () -> Unit,
    style: ButtonStyle,
    tone: ButtonTone,
    size: ButtonSize,
    state: ButtonSpecimenState,
    leadingIcon: Painter? = null,
    trailingIcon: Painter? = null,
) {
    val appearance = state.appearance
    if (appearance == null) {
        Button(
            label = label,
            onClick = onClick,
            modifier = modifier,
            style = style,
            tone = tone,
            size = size,
            status = state.status,
            leadingIcon = leadingIcon,
            trailingIcon = trailingIcon,
        )
    } else {
        val interactionSource = remember {
            MutableInteractionSource()
        }
        ButtonContent(
            label = label,
            onClick = onClick,
            modifier = modifier,
            style = style,
            tone = tone,
            size = size,
            status = state.status,
            state = appearance,
            interactionSource = interactionSource,
            leadingIcon = leadingIcon,
            trailingIcon = trailingIcon,
        )
    }
}
