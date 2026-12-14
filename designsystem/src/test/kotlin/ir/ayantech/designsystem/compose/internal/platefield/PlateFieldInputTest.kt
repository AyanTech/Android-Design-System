package ir.ayantech.designsystem.compose.internal.platefield

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Test

class PlateFieldInputTest {
    @Test
    fun `mixed Persian Arabic and Latin digits normalize to Latin digits`() {
        val input = "۱٢3۴٥"

        val result = normalizePlateSegment(input, MOTORCYCLE_PLATE_SERIAL_LENGTH)

        assertEquals("12345", result)
    }

    @Test
    fun `deleting the last digit clears the group`() {
        val input = ""

        val result = normalizePlateSegment(input, CAR_PLATE_PREFIX_LENGTH)

        assertEquals("", result)
    }

    @Test
    fun `oversized car region edits are rejected without truncation`() {
        val input = "۱۲۳"

        val result = normalizePlateSegment(input, CAR_PLATE_REGION_LENGTH)

        assertNull(result)
    }

    @Test
    fun `a pasted motorcycle serial with a letter is rejected`() {
        val input = "1ب23"

        val result = normalizePlateSegment(input, MOTORCYCLE_PLATE_SERIAL_LENGTH)

        assertNull(result)
    }

    @Test
    fun `a pasted signed car serial is rejected`() {
        val input = "-12"

        val result = normalizePlateSegment(input, CAR_PLATE_SERIAL_LENGTH)

        assertNull(result)
    }

    @Test
    fun `localized display preserves zeroes and keeps one glyph per digit`() {
        val input = "00129"

        val result = displayPlateDigits(input)

        assertEquals("۰۰۱۲۹", result)
    }

    @Test
    fun `display preserves Persian digits independently of host locale`() {
        val input = "۰۹۲"

        val result = displayPlateDigits(input)

        assertEquals("۰۹۲", result)
    }

    @Test
    fun `Arabic and Latin digits display as Persian without changing non-digit characters`() {
        val input = "٠1٢-۳"

        val result = displayPlateDigits(input)

        assertEquals("۰۱۲-۳", result)
    }

}
