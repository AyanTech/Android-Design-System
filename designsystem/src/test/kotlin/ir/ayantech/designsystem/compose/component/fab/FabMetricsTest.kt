package ir.ayantech.designsystem.compose.component.fab

import androidx.compose.ui.unit.dp
import ir.ayantech.designsystem.compose.theme.AyanTheme
import org.junit.Assert.assertEquals
import org.junit.Test

class FabMetricsTest {
    @Test
    fun smallUsesFortyDpSurfaceAndTwentyFourDpIcon() {
        val theme = AyanTheme()

        val metrics = fabMetrics(theme, FabSize.Small)

        assertEquals(40.dp, metrics.size)
        assertEquals(24.dp, metrics.iconSize)
        assertEquals(16.dp, metrics.horizontalPadding)
    }

    @Test
    fun mediumUsesEightyDpSurfaceAndTwentyEightDpIcon() {
        val theme = AyanTheme()

        val metrics = fabMetrics(theme, FabSize.Medium)

        assertEquals(80.dp, metrics.size)
        assertEquals(28.dp, metrics.iconSize)
        assertEquals(24.dp, metrics.horizontalPadding)
    }

    @Test
    fun largeUsesNinetySixDpSurfaceAndThirtySixDpIcon() {
        val theme = AyanTheme()

        val metrics = fabMetrics(theme, FabSize.Large)

        assertEquals(96.dp, metrics.size)
        assertEquals(36.dp, metrics.iconSize)
        assertEquals(32.dp, metrics.horizontalPadding)
    }
}
