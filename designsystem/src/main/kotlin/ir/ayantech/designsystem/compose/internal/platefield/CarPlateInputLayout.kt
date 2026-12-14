package ir.ayantech.designsystem.compose.internal.platefield

import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.rememberScrollState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.Layout
import androidx.compose.ui.unit.Constraints
import androidx.compose.ui.unit.constrainHeight
import ir.ayantech.designsystem.compose.theme.AyanTheme

@Composable
internal fun CarPlateInputRow(
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit,
) {
    val gap = AyanTheme.spacing.spaceSmall
    Layout(
        content = content,
        modifier = modifier.fillMaxWidth().horizontalScroll(rememberScrollState()),
    ) { measurables, constraints ->
        val minimums = measurables.map { measurable ->
            measurable.minIntrinsicWidth(Constraints.Infinity)
        }
        val spacing = gap.roundToPx()
        val fixedWidth = minimums[1] + minimums[3] + spacing * 4
        val viewportWidth = if (constraints.hasBoundedWidth) {
            constraints.maxWidth
        } else {
            constraints.minWidth
        }
        val numericWidths = distributeCarPlateWidths(
            minimumWidths = listOf(minimums[0], minimums[2], minimums[4]),
            availableWidth = (viewportWidth - fixedWidth).coerceAtLeast(0),
        )
        val widths = listOf(numericWidths[0], minimums[1], numericWidths[1], minimums[3], numericWidths[2])
        val placeables = measurables.mapIndexed { index, measurable ->
            measurable.measure(
                constraints.copy(minWidth = widths[index], maxWidth = widths[index], minHeight = 0),
            )
        }
        val height = constraints.constrainHeight(placeables.maxOf { placeable ->
            placeable.height
        })
        layout(widths.sum() + spacing * 4, height) {
            var x = 0
            placeables.forEach { placeable ->
                placeable.placeRelative(x, (height - placeable.height) / 2)
                x += placeable.width + spacing
            }
        }
    }
}
