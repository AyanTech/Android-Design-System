package ir.ayantech.designsystem.compose.component.textfield

import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.foundation.text.input.toTextFieldBuffer
import org.junit.Assert.assertEquals
import org.junit.Test

class NumberFieldInputTest {
    @Test
    fun keepsPersianAndLatinDigitsInTheirOriginalScript() {
        val buffer = TextFieldState("12").toTextFieldBuffer()
        buffer.append("۳۴")

        with(wholeNumberInput) {
            buffer.transformInput()
        }

        assertEquals("12۳۴", buffer.toString())
    }

    @Test
    fun mixedPasteRestoresThePreviousValue() {
        val buffer = TextFieldState("12").toTextFieldBuffer()
        buffer.replace(0, buffer.length, "۳a")

        with(wholeNumberInput) {
            buffer.transformInput()
        }

        assertEquals("12", buffer.toString())
    }

    @Test
    fun clearingTheNumberKeepsAnEmptyValue() {
        val buffer = TextFieldState("12").toTextFieldBuffer()
        buffer.replace(0, buffer.length, "")

        with(wholeNumberInput) {
            buffer.transformInput()
        }

        assertEquals("", buffer.toString())
    }
}
