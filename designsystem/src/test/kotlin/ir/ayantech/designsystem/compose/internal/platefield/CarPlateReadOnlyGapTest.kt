package ir.ayantech.designsystem.compose.internal.platefield

import org.junit.Assert.assertEquals
import org.junit.Test

class CarPlateReadOnlyGapTest {
    @Test
    fun ampleSpaceRetainsTheDesignGap() {
        val viewportWidth = 400
        val contentWidth = 180

        val gap = carPlateReadOnlyGap(viewportWidth, contentWidth, preferredGap = 56)

        assertEquals(56, gap)
    }

    @Test
    fun enlargedTextReducesBothGapsToKeepEverySegmentVisible() {
        val viewportWidth = 240
        val contentWidth = 201

        val gap = carPlateReadOnlyGap(viewportWidth, contentWidth, preferredGap = 56)

        assertEquals(19, gap)
    }

    @Test
    fun contentAtTheViewportWidthNeedsNoGap() {
        val viewportWidth = 240
        val contentWidth = 240

        val gap = carPlateReadOnlyGap(viewportWidth, contentWidth, preferredGap = 56)

        assertEquals(0, gap)
    }

    @Test
    fun overflowingContentNeverProducesNegativeGaps() {
        val viewportWidth = 160
        val contentWidth = 240

        val gap = carPlateReadOnlyGap(viewportWidth, contentWidth, preferredGap = 56)

        assertEquals(0, gap)
    }
}
