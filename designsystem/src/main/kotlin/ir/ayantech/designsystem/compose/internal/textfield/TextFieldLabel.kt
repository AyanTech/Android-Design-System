package ir.ayantech.designsystem.compose.internal.textfield

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.runtime.State
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.AlignmentLine
import androidx.compose.ui.layout.FirstBaseline
import androidx.compose.ui.layout.Layout
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.constrainHeight
import androidx.compose.ui.unit.sp
import ir.ayantech.designsystem.compose.component.textfield.TextFieldSize
import kotlin.math.roundToInt

private const val LABEL_ANIMATION_DURATION_MILLIS = 180

@Composable
internal fun AnimatedFloatingLabel(
    modifier: Modifier,
    size: TextFieldSize,
    label: String,
    labelFloats: Boolean,
    labelStyle: TextStyle,
    innerTextField: @Composable () -> Unit,
) {
    val labelProgress = animateFloatAsState(
        targetValue = if (labelFloats) {
            1f
        } else {
            0f
        },
        animationSpec = tween(durationMillis = LABEL_ANIMATION_DURATION_MILLIS),
        label = "Text field floating label",
    )
    FloatingLabelLayout(
        modifier = modifier,
        size = size,
        labelProgress = {
            labelProgress.value
        },
    ) {
        Box(modifier = Modifier.fillMaxWidth(), propagateMinConstraints = true) {
            innerTextField.invoke()
        }
        FloatingLabelText(
            label = label,
            labelStyle = labelStyle,
            labelProgress = labelProgress,
        )
    }
}

@Composable
private fun FloatingLabelText(
    label: String,
    labelStyle: TextStyle,
    labelProgress: State<Float>,
) {
    BasicText(
        text = label,
        modifier = Modifier.fillMaxWidth().clearAndSetSemantics {},
        style = labelStyle.copy(lineHeight = (20f - 4f * labelProgress.value).sp),
    )
}

@Composable
internal fun FloatingLabelLayout(
    modifier: Modifier,
    size: TextFieldSize,
    labelProgress: () -> Float,
    content: @Composable () -> Unit,
) {
    Layout(content = content, modifier = modifier) { measurables, constraints ->
        val contentConstraints = constraints.copy(minHeight = 0)
        val input = measurables[0].measure(contentConstraints)
        val height = size.height.roundToPx()
        val title = measurables[1].measure(contentConstraints)
        val progress = labelProgress()
        val titleBaseline = title[FirstBaseline].takeUnless { baseline ->
            baseline == AlignmentLine.Unspecified
        } ?: title.height
        val inputBaseline = input[FirstBaseline].takeUnless { baseline ->
            baseline == AlignmentLine.Unspecified
        } ?: input.height
        val titleTop = (size.floatingTitleBaseline.roundToPx() - titleBaseline).coerceAtLeast(0)
        val inputTop = maxOf(
            titleTop + title.height,
            height - size.valueBottomBaseline.roundToPx() - inputBaseline,
        )
        val floatingHeight = maxOf(height, inputTop + input.height)
        val restingHeight = maxOf(height, input.height, title.height)
        val measuredHeight = constraints.constrainHeight(
            (restingHeight + (floatingHeight - restingHeight) * progress).roundToInt(),
        )
        val centeredTitleTop = (measuredHeight - title.height) / 2
        val centeredInputTop = (measuredHeight - input.height) / 2
        layout(input.width, measuredHeight) {
            input.placeRelative(
                0,
                (centeredInputTop + (inputTop - centeredInputTop) * progress).roundToInt(),
            )
            title.placeRelative(
                0,
                (centeredTitleTop + (titleTop - centeredTitleTop) * progress).roundToInt(),
            )
        }
    }
}
