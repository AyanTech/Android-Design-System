package ir.ayantech.designsystem.compose.component.textfield

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.sp

private const val LABEL_ANIMATION_DURATION_MILLIS = 180

@Composable
internal fun AnimatedTextFieldValue(
    modifier: Modifier,
    size: TextFieldSize,
    label: String,
    labelFloats: Boolean,
    labelStyle: TextStyle,
    innerTextField: @Composable () -> Unit,
) {
    val labelProgress by animateFloatAsState(
        targetValue = if (labelFloats) {
            1f
        } else {
            0f
        },
        animationSpec = tween(durationMillis = LABEL_ANIMATION_DURATION_MILLIS),
        label = "Text field floating label",
    )
    TextFieldValueLayout(
        modifier = modifier,
        size = size,
        labelProgress = {
            labelProgress
        },
    ) {
        Box(modifier = Modifier.fillMaxWidth(), propagateMinConstraints = true) {
            innerTextField.invoke()
        }
        BasicText(
            text = label,
            modifier = Modifier.fillMaxWidth().clearAndSetSemantics {},
            style = labelStyle.copy(lineHeight = (20f - 4f * labelProgress).sp),
        )
    }
}
