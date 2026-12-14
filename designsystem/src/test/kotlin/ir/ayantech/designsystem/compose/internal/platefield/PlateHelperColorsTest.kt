package ir.ayantech.designsystem.compose.internal.platefield

import ir.ayantech.designsystem.compose.component.textfield.TextFieldMode
import ir.ayantech.designsystem.compose.component.textfield.TextFieldStatus
import ir.ayantech.designsystem.compose.theme.color.Colors
import org.junit.Assert.assertEquals
import org.junit.Test

class PlateHelperColorsTest {
    @Test
    fun disabledIgnoresErrorAndUsesDisabledColors() {
        val colors = Colors()

        val actual = resolvePlateHelperColors(colors, TextFieldMode.Disabled, TextFieldStatus.Error)

        assertEquals(colors.text.disabled, actual.text)
        assertEquals(colors.icon.disabled, actual.icon)
    }

    @Test
    fun readOnlyIgnoresSuccessAndUsesTextGrayForBothColors() {
        val colors = Colors(darkTheme = true)

        val actual = resolvePlateHelperColors(colors, TextFieldMode.ReadOnly, TextFieldStatus.Success)

        assertEquals(colors.text.gray1, actual.text)
        assertEquals(colors.text.gray1, actual.icon)
    }

    @Test
    fun editableWithoutFeedbackUsesHelperAndNeutralIconColors() {
        val colors = Colors()

        val actual = resolvePlateHelperColors(colors, TextFieldMode.Editable, TextFieldStatus.None)

        assertEquals(colors.text.helperText, actual.text)
        assertEquals(colors.icon.gray1, actual.icon)
    }

    @Test
    fun editableErrorUsesErrorColorsInDarkTheme() {
        val colors = Colors(darkTheme = true)

        val actual = resolvePlateHelperColors(colors, TextFieldMode.Editable, TextFieldStatus.Error)

        assertEquals(colors.text.error, actual.text)
        assertEquals(colors.icon.error, actual.icon)
    }

    @Test
    fun editableSuccessUsesSuccessColors() {
        val colors = Colors()

        val actual = resolvePlateHelperColors(colors, TextFieldMode.Editable, TextFieldStatus.Success)

        assertEquals(colors.text.success, actual.text)
        assertEquals(colors.icon.success, actual.icon)
    }
}
