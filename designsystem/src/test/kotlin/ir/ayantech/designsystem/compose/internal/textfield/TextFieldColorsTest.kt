package ir.ayantech.designsystem.compose.internal.textfield

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.LayoutDirection
import ir.ayantech.designsystem.compose.component.textfield.TextFieldMode
import ir.ayantech.designsystem.compose.component.textfield.TextFieldStatus
import ir.ayantech.designsystem.compose.component.textfield.TextFieldStyle
import ir.ayantech.designsystem.compose.theme.color.AyanColors
import org.junit.Assert.assertEquals
import org.junit.Test

class TextFieldColorsTest {
    @Test
    fun defaultFilledUsesTheLayerAndDefaultBorderRoles() {
        val colors = AyanColors()

        val fieldColors = resolveColors(colors)

        assertEquals(colors.layer.level2, fieldColors.container)
        assertEquals(colors.border.gray2, fieldColors.border)
    }

    @Test
    fun darkOutlinedRemainsTransparent() {
        val colors = AyanColors(darkTheme = true)

        val fieldColors = resolveColors(colors, style = TextFieldStyle.Outlined)

        assertEquals(Color.Transparent, fieldColors.container)
    }

    @Test
    fun hoverEmphasizesTheNeutralBorder() {
        val colors = AyanColors()

        val fieldColors = resolveColors(colors, hovered = true)

        assertEquals(colors.border.gray1, fieldColors.border)
    }

    @Test
    fun focusWinsOverHover() {
        val colors = AyanColors(darkTheme = true)

        val fieldColors = resolveColors(colors, focused = true, hovered = true)

        assertEquals(colors.border.primary, fieldColors.border)
        assertEquals(colors.text.primary, fieldColors.label)
    }

    @Test
    fun focusedErrorRetainsTheStatusColors() {
        val colors = AyanColors()

        val fieldColors = resolveColors(colors, status = TextFieldStatus.Error, focused = true)

        assertEquals(colors.border.error, fieldColors.border)
        assertEquals(colors.text.error, fieldColors.label)
    }

    @Test
    fun successUsesTheSuccessRole() {
        val colors = AyanColors()

        val fieldColors = resolveColors(colors, status = TextFieldStatus.Success)

        assertEquals(colors.border.success, fieldColors.border)
        assertEquals(colors.text.success, fieldColors.label)
    }

    @Test
    fun readOnlyPreservesADistinctPopulatedAppearance() {
        val colors = AyanColors()

        val fieldColors = resolveColors(
            colors,
            mode = TextFieldMode.ReadOnly,
            focused = true,
            layoutDirection = LayoutDirection.Rtl,
        )

        assertEquals(colors.border.disabled, fieldColors.border)
        assertEquals(colors.text.onDisabled, fieldColors.value)
    }

    @Test
    fun disabledAppearanceWinsOverStatusAndInteractions() {
        val colors = AyanColors()

        val fieldColors = resolveColors(
            colors = colors,
            mode = TextFieldMode.Disabled,
            status = TextFieldStatus.Error,
            focused = true,
            hovered = true,
            layoutDirection = LayoutDirection.Rtl,
        )

        assertEquals(colors.border.disabled, fieldColors.border)
        assertEquals(colors.text.disabled, fieldColors.value)
    }

    @Test
    fun ltrDisabledKeepsTheNeutralTextRole() {
        val colors = AyanColors()

        val fieldColors = resolveColors(colors, mode = TextFieldMode.Disabled)

        assertEquals(colors.text.gray3, fieldColors.label)
        assertEquals(colors.icon.disabled, fieldColors.icon)
    }

    private fun resolveColors(
        colors: AyanColors,
        style: TextFieldStyle = TextFieldStyle.Filled,
        mode: TextFieldMode = TextFieldMode.Editable,
        status: TextFieldStatus = TextFieldStatus.None,
        focused: Boolean = false,
        hovered: Boolean = false,
        layoutDirection: LayoutDirection = LayoutDirection.Ltr,
    ): TextFieldColors {
        return resolveTextFieldColors(colors, style, mode, status, focused, hovered, layoutDirection)
    }
}
