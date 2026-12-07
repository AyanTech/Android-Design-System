package ir.ayantech.designsystem.compose.component.button

import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.painter.Painter

/** Interaction or caller status shown by a debug button specimen. */
enum class AyanButtonSpecimenState(
    internal val status: AyanButtonStatus,
    internal val appearance: ButtonState?,
) {
    Enabled(AyanButtonStatus.Ready, null),
    Hovered(AyanButtonStatus.Ready, ButtonState.Hovered),
    Focused(AyanButtonStatus.Ready, ButtonState.Focused),
    Pressed(AyanButtonStatus.Ready, ButtonState.Pressed),
    Disabled(AyanButtonStatus.Disabled, null),
    Loading(AyanButtonStatus.Loading, null),
}

/** Displays a stable interaction snapshot for visual comparison in Debug builds. */
@Composable
fun AyanButtonSpecimen(
    label: String,
    onClick: () -> Unit,
    style: AyanButtonStyle,
    tone: AyanButtonTone,
    size: AyanButtonSize,
    state: AyanButtonSpecimenState,
    modifier: Modifier = Modifier,
    leadingIcon: Painter? = null,
    trailingIcon: Painter? = null,
) {
    val appearance = state.appearance
    if (appearance == null) {
        AyanButton(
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
        AyanButtonContent(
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
