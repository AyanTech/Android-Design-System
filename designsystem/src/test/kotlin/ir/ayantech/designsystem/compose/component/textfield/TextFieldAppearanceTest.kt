package ir.ayantech.designsystem.compose.component.textfield

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.LayoutDirection
import ir.ayantech.designsystem.compose.theme.color.AyanColors
import org.junit.Assert.assertEquals
import org.junit.Test

class TextFieldAppearanceTest {
    @Test
    fun defaultFilledUsesTheLayerAndDefaultBorderRoles() {
        val colors = AyanColors()

        val appearance = appearance(colors)

        assertEquals(colors.layer.level2, appearance.container)
        assertEquals(colors.border.gray2, appearance.border)
    }

    @Test
    fun darkOutlinedRemainsTransparent() {
        val colors = AyanColors(darkTheme = true)

        val appearance = appearance(colors, style = AyanTextFieldStyle.Outlined)

        assertEquals(Color.Transparent, appearance.container)
    }

    @Test
    fun hoverEmphasizesTheNeutralBorder() {
        val colors = AyanColors()

        val appearance = appearance(colors, hovered = true)

        assertEquals(colors.border.gray1, appearance.border)
    }

    @Test
    fun focusWinsOverHover() {
        val colors = AyanColors(darkTheme = true)

        val appearance = appearance(colors, focused = true, hovered = true)

        assertEquals(colors.border.primary, appearance.border)
        assertEquals(colors.text.primary, appearance.label)
    }

    @Test
    fun focusedErrorRetainsTheValidationColors() {
        val colors = AyanColors()

        val appearance = appearance(colors, validation = AyanTextFieldValidation.Error, focused = true)

        assertEquals(colors.border.error, appearance.border)
        assertEquals(colors.text.error, appearance.label)
    }

    @Test
    fun successUsesTheSuccessRole() {
        val colors = AyanColors()

        val appearance = appearance(colors, validation = AyanTextFieldValidation.Success)

        assertEquals(colors.border.success, appearance.border)
        assertEquals(colors.text.success, appearance.label)
    }

    @Test
    fun readOnlyPreservesADistinctPopulatedAppearance() {
        val colors = AyanColors()

        val appearance = appearance(
            colors,
            mode = AyanTextFieldMode.ReadOnly,
            focused = true,
            layoutDirection = LayoutDirection.Rtl,
        )

        assertEquals(colors.border.disabled, appearance.border)
        assertEquals(colors.text.onDisabled, appearance.value)
    }

    @Test
    fun disabledAppearanceWinsOverValidationAndInteractions() {
        val colors = AyanColors()

        val appearance = appearance(
            colors = colors,
            mode = AyanTextFieldMode.Disabled,
            validation = AyanTextFieldValidation.Error,
            focused = true,
            hovered = true,
            layoutDirection = LayoutDirection.Rtl,
        )

        assertEquals(colors.border.disabled, appearance.border)
        assertEquals(colors.text.disabled, appearance.value)
    }

    @Test
    fun ltrDisabledKeepsTheNeutralTextRole() {
        val colors = AyanColors()

        val appearance = appearance(colors, mode = AyanTextFieldMode.Disabled)

        assertEquals(colors.text.gray3, appearance.label)
        assertEquals(colors.icon.disabled, appearance.icon)
    }

    private fun appearance(
        colors: AyanColors,
        style: AyanTextFieldStyle = AyanTextFieldStyle.Filled,
        mode: AyanTextFieldMode = AyanTextFieldMode.Editable,
        validation: AyanTextFieldValidation = AyanTextFieldValidation.None,
        focused: Boolean = false,
        hovered: Boolean = false,
        layoutDirection: LayoutDirection = LayoutDirection.Ltr,
    ): TextFieldAppearance {
        return resolveTextFieldAppearance(colors, style, mode, validation, focused, hovered, layoutDirection)
    }
}
