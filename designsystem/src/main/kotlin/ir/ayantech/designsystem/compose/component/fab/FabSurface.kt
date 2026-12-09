package ir.ayantech.designsystem.compose.component.fab

import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Paint
import android.os.Build
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.drawWithCache
import androidx.compose.ui.geometry.CornerRadius
import androidx.compose.ui.geometry.RoundRect
import androidx.compose.ui.graphics.ClipOp
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ImageBitmap
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.drawscope.clipPath
import androidx.compose.ui.graphics.drawscope.drawIntoCanvas
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.res.imageResource
import androidx.compose.ui.unit.IntOffset
import androidx.compose.ui.unit.IntSize
import androidx.compose.ui.unit.dp
import ir.ayantech.designsystem.R
import ir.ayantech.designsystem.compose.component.button.ButtonState
import ir.ayantech.designsystem.compose.internal.button.ButtonColors
import ir.ayantech.designsystem.compose.theme.AyanTheme
import kotlin.math.ceil
import kotlin.math.roundToInt

@Composable
internal fun Modifier.fabContainer(
    theme: AyanTheme,
    metrics: FabMetrics,
    appearance: ButtonColors,
    state: ButtonState,
    size: AyanFabSize,
    extended: Boolean,
    focused: Boolean,
): Modifier {
    val shape = RoundedCornerShape(theme.radius.radiusLarge)
    val containerSize = if (extended) {
        Modifier.height(metrics.size)
    } else {
        Modifier.size(metrics.size)
    }
    val focusOutline = if (focused && state == ButtonState.Pressed) {
        Modifier.border(2.dp, appearance.icon, shape)
    } else {
        Modifier
    }
    val horizontalPadding = if (extended) {
        metrics.horizontalPadding
    } else {
        0.dp
    }
    return this
        .minimumInteractiveComponentSize()
        .then(containerSize)
        .then(focusOutline)
        .fabSurface(shape, appearance.container, state, size, extended)
        .padding(horizontal = horizontalPadding)
}

@Composable
internal fun Modifier.fabSurface(
    shape: RoundedCornerShape,
    container: Color,
    state: ButtonState,
    fabSize: AyanFabSize,
    extended: Boolean,
): Modifier {
    val below = state == ButtonState.Hovered || state == ButtonState.Focused
    val surface = fabShadow(shape, below).clip(shape)
    if (state != ButtonState.Pressed) {
        return surface.background(container)
    }

    val glow = fabGlow(fabSize, extended)
    val image = ImageBitmap.imageResource(glow.drawable)
    return surface.drawWithCache {
        val imageSize = IntSize(glow.width.dp.roundToPx(), glow.height.dp.roundToPx())
        val topLeft = IntOffset(
            (size.width + glow.centerFromRight.dp.toPx() - imageSize.width / 2f).roundToInt(),
            (glow.centerFromTop.dp.toPx() - imageSize.height / 2f).roundToInt(),
        )
        onDrawWithContent {
            drawRect(container)
            if (glow.aboveContent) {
                drawContent()
            }
            drawImage(image, dstOffset = topLeft, dstSize = imageSize)
            if (!glow.aboveContent) {
                drawContent()
            }
        }
    }
}

private class FabGlow(
    val drawable: Int,
    val width: Int,
    val height: Int,
    val centerFromRight: Float,
    val centerFromTop: Float,
    val aboveContent: Boolean = true,
)

// Anchor the effect to the physical right edge so wider labels keep the highlight in place.
private fun fabGlow(size: AyanFabSize, extended: Boolean): FabGlow {
    if (extended) {
        val centerFromRight = when (size) {
            AyanFabSize.Small -> {
                -7.5f
            }

            AyanFabSize.Medium -> {
                -23.5f
            }

            AyanFabSize.Large -> {
                -22.5f
            }
        }
        val centerFromTop = when (size) {
            AyanFabSize.Small -> {
                73.5f
            }

            AyanFabSize.Medium -> {
                90.5f
            }

            AyanFabSize.Large -> {
                94.5f
            }
        }
        return FabGlow(R.drawable.ds_fab_pressed_glow_extended, 369, 317, centerFromRight, centerFromTop)
    }
    return when (size) {
        AyanFabSize.Small -> {
            FabGlow(R.drawable.ds_fab_pressed_glow_small, 104, 104, -8f, 36f)
        }

        AyanFabSize.Medium -> {
            FabGlow(R.drawable.ds_fab_pressed_glow_standard, 255, 256, -11.5f, 87f, aboveContent = false)
        }

        AyanFabSize.Large -> {
            FabGlow(R.drawable.ds_fab_pressed_glow_standard, 255, 256, -27.5f, 87f)
        }
    }
}

private fun Modifier.fabShadow(
    shape: RoundedCornerShape,
    below: Boolean,
): Modifier {
    return drawWithCache {
        val corner = shape.topStart.toPx(size, this).coerceAtMost(size.minDimension / 2f)
        val outline = Path().apply {
            addRoundRect(RoundRect(0f, 0f, size.width, size.height, CornerRadius(corner)))
        }
        val offsetX = if (below) {
            0f
        } else {
            -4.dp.toPx()
        }
        val offsetY = if (below) {
            4.dp.toPx()
        } else {
            0f
        }
        val shadowColor = if (below) {
            0x5C121212
        } else {
            0x29121212
        }
        val blur = 4.dp.toPx()
        val paint = Paint(Paint.ANTI_ALIAS_FLAG).apply {
            color = android.graphics.Color.BLACK
            setShadowLayer(blur, offsetX, offsetY, shadowColor)
        }
        // Hardware-accelerated shape shadows are supported from API 28.
        val inset = ceil(blur * 3).toInt()
        val legacyLayer = if (Build.VERSION.SDK_INT < Build.VERSION_CODES.P && size.width > 0 && size.height > 0) {
            Bitmap.createBitmap(
                ceil(size.width).toInt() + 2 * inset,
                ceil(size.height).toInt() + 2 * inset,
                Bitmap.Config.ARGB_8888,
            ).also { bitmap ->
                val canvas = Canvas(bitmap)
                canvas.translate(inset.toFloat(), inset.toFloat())
                canvas.drawRoundRect(0f, 0f, size.width, size.height, corner, corner, paint)
            }
        } else {
            null
        }
        onDrawWithContent {
            clipPath(outline, ClipOp.Difference) {
                drawIntoCanvas { canvas ->
                    if (legacyLayer == null) {
                        canvas.nativeCanvas.drawRoundRect(0f, 0f, size.width, size.height, corner, corner, paint)
                    } else {
                        canvas.nativeCanvas.drawBitmap(legacyLayer, -inset.toFloat(), -inset.toFloat(), null)
                    }
                }
            }
            drawContent()
        }
    }
}
