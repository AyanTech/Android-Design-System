package ir.ayantech.designsystem.compose.component.textfield

import org.junit.Assert.assertEquals
import org.junit.Test

class NumberFieldValidationTest {
    @Test
    fun keepsPersianAndLatinDigitsInTheirOriginalScript() {
        val events = mutableListOf<String>()

        validateAndDispatchNumberFieldValueChange("12۳۴", events::add)

        assertEquals(listOf("12۳۴"), events)
    }

    @Test
    fun mixedPasteDoesNotEmitOrReplaceThePreviousValue() {
        val events = mutableListOf<String>()
        var value = "12"

        validateAndDispatchNumberFieldValueChange("۳a") { proposedValue ->
            value = proposedValue
            events.add(proposedValue)
        }

        assertEquals(emptyList<String>(), events)
        assertEquals("12", value)
    }

    @Test
    fun clearingTheNumberKeepsAnEmptyValue() {
        val events = mutableListOf<String>()

        validateAndDispatchNumberFieldValueChange("", events::add)

        assertEquals(listOf(""), events)
    }

    @Test
    fun rejectsNegativeNumbers() {
        val events = mutableListOf<String>()

        validateAndDispatchNumberFieldValueChange("-12", events::add)

        assertEquals(emptyList<String>(), events)
    }

    @Test
    fun rejectsDecimalNumbers() {
        val events = mutableListOf<String>()

        validateAndDispatchNumberFieldValueChange("12.5", events::add)

        assertEquals(emptyList<String>(), events)
    }
}
