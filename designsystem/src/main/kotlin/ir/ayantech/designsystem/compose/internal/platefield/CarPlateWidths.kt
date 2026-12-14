package ir.ayantech.designsystem.compose.internal.platefield

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import ir.ayantech.designsystem.R
import ir.ayantech.designsystem.compose.theme.AyanTheme

internal data class CarPlateMinimumWidths(
    val prefix: Dp,
    val serial: Dp,
    val region: Dp,
)

@Composable
internal fun carPlateMinimumWidths(): CarPlateMinimumWidths {
    val density = LocalDensity.current
    val numberStyle = AyanTheme.typography.text10Bold
    val countryStyle = AyanTheme.typography.text6Regular
    val groupPadding = AyanTheme.spacing.spaceMedium * 2
    val country = stringResource(R.string.ayan_plate_region_mark)
    val measurer = rememberTextMeasurer()
    return remember(density, numberStyle, countryStyle, groupPadding, country, measurer) {
        fun numberWidth(length: Int): Dp {
            val samples = "۰۱۲۳۴۵۶۷۸۹".map { digit ->
                digit.toString().repeat(length)
            } + List(length) { "_" }.joinToString(" ")
            val width = samples.maxOf { sample ->
                measurer.measure(sample, style = numberStyle, softWrap = false).size.width
            }
            return with(density) {
                width.toDp() + groupPadding + 2.dp
            }
        }
        val countryText = measurer.measure(country, style = countryStyle, softWrap = false)
        val countryWidth = with(density) {
            maxOf(20.dp, countryText.size.height.toDp())
        }
        val prefix = numberWidth(CAR_PLATE_PREFIX_LENGTH)
        CarPlateMinimumWidths(
            prefix = prefix,
            serial = numberWidth(CAR_PLATE_SERIAL_LENGTH),
            region = prefix + countryWidth + 1.dp,
        )
    }
}

internal fun distributeCarPlateWidths(minimumWidths: List<Int>, availableWidth: Int): List<Int> {
    if (availableWidth <= minimumWidths.sum()) {
        return minimumWidths
    }
    val widths = minimumWidths.toMutableList()
    val pending = minimumWidths.indices.toMutableList()
    var remaining = availableWidth
    while (pending.isNotEmpty()) {
        val share = remaining / pending.size
        val reserved = pending.filter { index ->
            minimumWidths[index] > share
        }
        if (reserved.isEmpty()) {
            val remainder = remaining % pending.size
            pending.forEachIndexed { position, index ->
                widths[index] = share + if (position < remainder) {
                    1
                } else {
                    0
                }
            }
            return widths
        }
        reserved.forEach { index ->
            remaining -= minimumWidths[index]
            pending.remove(index)
        }
    }
    return widths
}
