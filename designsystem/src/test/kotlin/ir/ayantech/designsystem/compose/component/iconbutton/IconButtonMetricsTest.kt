package ir.ayantech.designsystem.compose.component.iconbutton

import androidx.compose.ui.unit.dp
import ir.ayantech.designsystem.compose.component.button.AyanButtonSize
import ir.ayantech.designsystem.compose.theme.AyanTheme
import org.junit.Assert.assertEquals
import org.junit.Test

class IconButtonMetricsTest {
    @Test
    fun smallUsesTwentyFourDpSurfaceAndSixteenDpIcon() {
        val theme = AyanTheme()

        val metrics = iconButtonMetrics(theme, AyanButtonSize.Small)

        assertEquals(24.dp, metrics.size)
        assertEquals(8.dp, metrics.radius)
        assertEquals(16.dp, metrics.iconSize)
        assertEquals(13.33.dp, metrics.spinnerSize)
        assertEquals(1.5.dp, metrics.spinnerStroke)
    }

    @Test
    fun mediumUsesThirtyTwoDpSurfaceAndTwentyFourDpIcon() {
        val theme = AyanTheme()

        val metrics = iconButtonMetrics(theme, AyanButtonSize.Medium)

        assertEquals(32.dp, metrics.size)
        assertEquals(12.dp, metrics.radius)
        assertEquals(24.dp, metrics.iconSize)
        assertEquals(20.dp, metrics.spinnerSize)
        assertEquals(2.dp, metrics.spinnerStroke)
    }

    @Test
    fun largeUsesFortyDpSurface() {
        val theme = AyanTheme()

        val metrics = iconButtonMetrics(theme, AyanButtonSize.Large)

        assertEquals(40.dp, metrics.size)
        assertEquals(12.dp, metrics.radius)
        assertEquals(24.dp, metrics.iconSize)
    }

    @Test
    fun extraLargeUsesFortyEightDpSurface() {
        val theme = AyanTheme()

        val metrics = iconButtonMetrics(theme, AyanButtonSize.ExtraLarge)

        assertEquals(48.dp, metrics.size)
        assertEquals(12.dp, metrics.radius)
        assertEquals(24.dp, metrics.iconSize)
    }

    @Test
    fun doubleExtraLargeUsesFiftySixDpSurfaceInDarkMode() {
        val theme = AyanTheme(darkTheme = true)

        val metrics = iconButtonMetrics(theme, AyanButtonSize.DoubleExtraLarge)

        assertEquals(56.dp, metrics.size)
        assertEquals(12.dp, metrics.radius)
        assertEquals(24.dp, metrics.iconSize)
        assertEquals(20.dp, metrics.spinnerSize)
    }
}
