package ir.ayantech.designsystem.compose.component.textfield

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.AlignmentLine
import androidx.compose.ui.layout.FirstBaseline
import androidx.compose.ui.layout.Layout
import androidx.compose.ui.unit.constrainHeight
import androidx.compose.ui.unit.dp

@Composable
internal fun TextFieldValueLayout(
    modifier: Modifier,
    size: AyanTextFieldSize,
    labelFloats: Boolean,
    content: @Composable () -> Unit,
) {
    Layout(content = content, modifier = modifier) { measurables, constraints ->
        val contentConstraints = constraints.copy(minHeight = 0)
        val input = measurables[0].measure(contentConstraints)
        val height = size.heightDp.dp.roundToPx()
        val title = measurables.getOrNull(1)?.measure(contentConstraints)
        if (!labelFloats || title == null) {
            val measuredHeight = constraints.constrainHeight(maxOf(height, input.height))
            return@Layout layout(input.width, measuredHeight) {
                input.placeRelative(0, (measuredHeight - input.height) / 2)
            }
        }

        val titleBaseline = title[FirstBaseline].takeUnless { baseline ->
            baseline == AlignmentLine.Unspecified
        } ?: title.height
        val inputBaseline = input[FirstBaseline].takeUnless { baseline ->
            baseline == AlignmentLine.Unspecified
        } ?: input.height
        val titleTop = (size.floatingTitleBaselineDp.dp.roundToPx() - titleBaseline).coerceAtLeast(0)
        val inputTop = maxOf(
            titleTop + title.height,
            height - size.valueBottomBaselineDp.dp.roundToPx() - inputBaseline,
        )
        val measuredHeight = constraints.constrainHeight(maxOf(height, inputTop + input.height))
        layout(input.width, measuredHeight) {
            title.placeRelative(0, titleTop)
            input.placeRelative(0, inputTop)
        }
    }
}
