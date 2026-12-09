package ir.ayantech.designsystem.compose.component.textfield

import ir.ayantech.designsystem.compose.theme.color.AyanColors
import org.junit.Assert.assertEquals
import org.junit.Test

class TextFieldSupportColorTest {

    @Test
    fun disabledIgnoresErrorAndUsesHelperColor() {
        val colors = AyanColors()

        val actual = resolveTextFieldSupportTextColor(colors, TextFieldMode.Disabled, TextFieldValidation.Error)

        assertEquals(colors.text.helperText, actual)
    }

    @Test
    fun readOnlyIgnoresSuccessAndUsesHelperColorInDarkTheme() {
        val colors = AyanColors(darkTheme = true)

        val actual = resolveTextFieldSupportTextColor(colors, TextFieldMode.ReadOnly, TextFieldValidation.Success)

        assertEquals(colors.text.helperText, actual)
    }

    @Test
    fun editableErrorUsesErrorColor() {
        val colors = AyanColors()

        val actual = resolveTextFieldSupportTextColor(colors, TextFieldMode.Editable, TextFieldValidation.Error)

        assertEquals(colors.text.error, actual)
    }

    @Test
    fun editableSuccessUsesSuccessColor() {
        val colors = AyanColors()

        val actual = resolveTextFieldSupportTextColor(colors, TextFieldMode.Editable, TextFieldValidation.Success)

        assertEquals(colors.text.success, actual)
    }
}
