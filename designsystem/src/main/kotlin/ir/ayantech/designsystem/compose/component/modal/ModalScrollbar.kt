package ir.ayantech.designsystem.compose.component.modal

import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.ScrollState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import ir.ayantech.designsystem.compose.theme.AyanTheme
import kotlin.math.min

@Composable
internal fun Modifier.modalScrollbar(state: ScrollState, padding: Dp): Modifier {
    val colors = AyanTheme.current.colors
    val rtl = LocalLayoutDirection.current == LayoutDirection.Rtl
    val scrollbarAlpha = animateFloatAsState(
        targetValue = if (state.isScrollInProgress) {
            1f
        } else {
            0.4f
        },
        animationSpec = tween(durationMillis = 180),
        label = "Modal scrollbar alpha",
    )
    return drawWithContent {
        drawContent()
        if (state.maxValue > 0) {
            val width = 8.dp.toPx()
            val top = 4.dp.toPx()
            val height = (size.height - top - 16.dp.toPx()).coerceAtLeast(0f)
            val inset = padding.toPx() / 2f
            val left = if (rtl) {
                inset
            } else {
                size.width - inset - width
            }
            val radius = CornerRadius(width / 2f)
            drawRoundRect(
                color = colors.action.disabled,
                alpha = scrollbarAlpha.value,
                topLeft = Offset(left, top),
                size = Size(width, height),
                cornerRadius = radius,
            )
            val thumbHeight = min(32.dp.toPx(), height)
            val travel = height - thumbHeight
            val position = state.value.toFloat() / state.maxValue
            drawRoundRect(
                color = colors.action.secondary,
                alpha = scrollbarAlpha.value,
                topLeft = Offset(left + 1.dp.toPx(), top + travel * position),
                size = Size(6.dp.toPx(), thumbHeight),
                cornerRadius = radius,
            )
        }
    }
}
