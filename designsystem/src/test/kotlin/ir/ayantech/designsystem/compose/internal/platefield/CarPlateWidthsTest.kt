package ir.ayantech.designsystem.compose.internal.platefield

import org.junit.Assert.assertEquals
import org.junit.Test

class CarPlateWidthsTest {
    @Test
    fun `ample space keeps numeric groups equal`() {
        val minimums = listOf(30, 45, 60)

        val widths = distributeCarPlateWidths(minimums, 300)

        assertEquals(listOf(100, 100, 100), widths)
    }

    @Test
    fun `wide region keeps its minimum while other groups share remaining space`() {
        val minimums = listOf(30, 45, 90)

        val widths = distributeCarPlateWidths(minimums, 210)

        assertEquals(listOf(60, 60, 90), widths)
    }

    @Test
    fun `insufficient space preserves minimums for scrolling`() {
        val minimums = listOf(30, 45, 90)

        val widths = distributeCarPlateWidths(minimums, 100)

        assertEquals(listOf(30, 45, 90), widths)
    }

    @Test
    fun `pixel remainder is distributed without losing available width`() {
        val minimums = listOf(30, 45, 60)

        val widths = distributeCarPlateWidths(minimums, 302)

        assertEquals(listOf(101, 101, 100), widths)
    }
}
