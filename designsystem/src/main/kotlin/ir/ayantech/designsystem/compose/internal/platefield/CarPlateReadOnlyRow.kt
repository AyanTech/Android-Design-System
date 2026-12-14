package ir.ayantech.designsystem.compose.internal.platefield

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.rememberScrollState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.Layout
import androidx.compose.ui.unit.Constraints
import androidx.compose.ui.unit.constrainHeight
import ir.ayantech.designsystem.compose.theme.AyanTheme
import kotlin.math.roundToInt

@Composable
internal fun CarPlateReadOnlyRow(
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit,
) {
    val preferredGap = AyanTheme.space.x6Large
    Layout(content = content, modifier = modifier.horizontalScroll(rememberScrollState())) { measurables, constraints ->
        val widths = measurables.map { measurable ->
            measurable.minIntrinsicWidth(Constraints.Infinity)
        }
        val viewportWidth = if (constraints.hasBoundedWidth) {
            constraints.maxWidth
        } else {
            constraints.minWidth
        }
        val gap = carPlateReadOnlyGap(viewportWidth, widths.sum(), preferredGap.roundToPx())
        val contentWidth = widths.sum() + gap * 2
        val width = maxOf(viewportWidth, contentWidth)
        val placeables = measurables.mapIndexed { index, measurable ->
            measurable.measure(constraints.copy(minWidth = widths[index], maxWidth = widths[index]))
        }
        val height = constraints.constrainHeight(placeables.maxOf { placeable ->
            placeable.height
        })
        layout(width, height) {
            var x = ((width - contentWidth) / 2f).roundToInt()
            placeables.forEach { placeable ->
                placeable.placeRelative(x, (height - placeable.height) / 2)
                x += placeable.width + gap
            }
        }
    }
}

internal fun carPlateReadOnlyGap(viewportWidth: Int, contentWidth: Int, preferredGap: Int): Int {
    return minOf(preferredGap, (viewportWidth - contentWidth).coerceAtLeast(0) / 2)
}
