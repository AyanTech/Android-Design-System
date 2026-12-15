package ir.ayantech.designsystem.compose.component.textarea

import androidx.compose.ui.graphics.Color
import ir.ayantech.designsystem.compose.theme.AyanTheme
import org.junit.Assert.assertEquals
import org.junit.Test

class TextAreaColorsTest {
    @Test
    fun defaultUsesNeutralBorderAndHelperPlaceholder() {
        // Arrange
        val theme = AyanTheme()

        // Act
        val colors = resolveTextAreaColors(
            theme = theme,
            enabled = true,
            readOnly = false,
            status = TextAreaStatus.None,
            focused = false,
            hovered = false,
        )

        // Assert
        assertEquals(Color(0xFFB6B6B6), colors.border)
        assertEquals(Color(0xFF797979), colors.label)
        assertEquals(Color(0xFF797979), colors.text)
        assertEquals(Color(0xFF9E9E9E), colors.placeholder)
        assertEquals(Color(0xFF9E9E9E), colors.helper)
        assertEquals(Color(0xFF797979), colors.helperIcon)
    }

    @Test
    fun hoverDarkensNeutralBorder() {
        // Arrange
        val theme = AyanTheme()

        // Act
        val colors = resolveTextAreaColors(
            theme = theme,
            enabled = true,
            readOnly = false,
            status = TextAreaStatus.None,
            focused = false,
            hovered = true,
        )

        // Assert
        assertEquals(Color(0xFF797979), colors.border)
        assertEquals(Color(0xFF797979), colors.label)
    }

    @Test
    fun focusTakesPrecedenceOverHover() {
        // Arrange
        val theme = AyanTheme()

        // Act
        val colors = resolveTextAreaColors(
            theme = theme,
            enabled = true,
            readOnly = false,
            status = TextAreaStatus.None,
            focused = true,
            hovered = true,
        )

        // Assert
        assertEquals(Color(0xFF2ECC6D), colors.border)
        assertEquals(Color(0xFF2ECC6D), colors.label)
        assertEquals(Color(0xFF797979), colors.icon)
        assertEquals(Color(0xFF797979), colors.text)
    }

    @Test
    fun errorRemainsVisibleDuringFocusAndHover() {
        // Arrange
        val theme = AyanTheme()

        // Act
        val colors = resolveTextAreaColors(
            theme = theme,
            enabled = true,
            readOnly = false,
            status = TextAreaStatus.Error,
            focused = true,
            hovered = true,
        )

        // Assert
        assertEquals(Color(0xFFE51B10), colors.border)
        assertEquals(Color(0xFFE51B10), colors.label)
        assertEquals(Color(0xFFE51B10), colors.helper)
        assertEquals(Color(0xFF797979), colors.icon)
        assertEquals(Color(0xFFE51B10), colors.helperIcon)
    }

    @Test
    fun successRemainsVisibleDuringFocus() {
        // Arrange
        val theme = AyanTheme()

        // Act
        val colors = resolveTextAreaColors(
            theme = theme,
            enabled = true,
            readOnly = false,
            status = TextAreaStatus.Success,
            focused = true,
            hovered = false,
        )

        // Assert
        assertEquals(Color(0xFF44BBA3), colors.border)
        assertEquals(Color(0xFF44BBA3), colors.label)
        assertEquals(Color(0xFF44BBA3), colors.helper)
        assertEquals(Color(0xFF797979), colors.icon)
        assertEquals(Color(0xFF44BBA3), colors.helperIcon)
    }

    @Test
    fun disabledSuppressesErrorAndInteractionColors() {
        // Arrange
        val theme = AyanTheme()

        // Act
        val colors = resolveTextAreaColors(
            theme = theme,
            enabled = false,
            readOnly = false,
            status = TextAreaStatus.Error,
            focused = true,
            hovered = true,
        )

        // Assert
        assertEquals(Color(0xFFC3C3C3), colors.border)
        assertEquals(Color(0xFFC3C3C3), colors.label)
        assertEquals(Color(0xFFC3C3C3), colors.text)
        assertEquals(Color(0xFF9E9E9E), colors.helper)
        assertEquals(Color(0xFF797979), colors.helperIcon)
    }

    @Test
    fun readOnlyRetainsReadableTextAndInactiveBorder() {
        // Arrange
        val theme = AyanTheme()

        // Act
        val colors = resolveTextAreaColors(
            theme = theme,
            enabled = true,
            readOnly = true,
            status = TextAreaStatus.Error,
            focused = true,
            hovered = true,
        )

        // Assert
        assertEquals(Color(0xFFC3C3C3), colors.border)
        assertEquals(Color(0xFF9E9E9E), colors.label)
        assertEquals(Color(0xFF9E9E9E), colors.text)
        assertEquals(Color(0xFFC3C3C3), colors.counter)
        assertEquals(Color(0xFFC3C3C3), colors.icon)
        assertEquals(Color(0xFF9E9E9E), colors.helper)
    }

    @Test
    fun darkModeUsesDarkSemanticColors() {
        // Arrange
        val theme = AyanTheme(darkTheme = true)

        // Act
        val colors = resolveTextAreaColors(
            theme = theme,
            enabled = true,
            readOnly = false,
            status = TextAreaStatus.Error,
            focused = false,
            hovered = false,
        )

        // Assert
        assertEquals(Color(0xFFFBC4C1), colors.border)
        assertEquals(Color(0xFFFBC4C1), colors.helper)
        assertEquals(Color(0xFFC3C3C3), colors.text)
    }

    @Test
    fun disabledTakesPrecedenceOverReadOnlyAndSuccess() {
        // Arrange
        val theme = AyanTheme(darkTheme = false)

        // Act
        val colors = resolveTextAreaColors(
            theme = theme,
            enabled = false,
            readOnly = true,
            status = TextAreaStatus.Success,
            focused = true,
            hovered = true,
        )

        // Assert
        assertEquals(Color(0xFFC3C3C3), colors.border)
        assertEquals(Color(0xFFC3C3C3), colors.label)
        assertEquals(Color(0xFFC3C3C3), colors.text)
        assertEquals(Color(0xFFC3C3C3), colors.placeholder)
        assertEquals(Color(0xFFC3C3C3), colors.counter)
        assertEquals(Color(0xFF9E9E9E), colors.helper)
        assertEquals(Color(0xFFC3C3C3), colors.icon)
        assertEquals(Color(0xFF797979), colors.helperIcon)
    }

    @Test
    fun readOnlySuppressesSuccessAndKeepsNeutralHelperIcon() {
        // Arrange
        val theme = AyanTheme(darkTheme = false)

        // Act
        val colors = resolveTextAreaColors(
            theme = theme,
            enabled = true,
            readOnly = true,
            status = TextAreaStatus.Success,
            focused = true,
            hovered = true,
        )

        // Assert
        assertEquals(Color(0xFFC3C3C3), colors.border)
        assertEquals(Color(0xFF9E9E9E), colors.label)
        assertEquals(Color(0xFF9E9E9E), colors.text)
        assertEquals(Color(0xFF9E9E9E), colors.placeholder)
        assertEquals(Color(0xFFC3C3C3), colors.counter)
        assertEquals(Color(0xFF9E9E9E), colors.helper)
        assertEquals(Color(0xFFC3C3C3), colors.icon)
        assertEquals(Color(0xFF797979), colors.helperIcon)
    }

    @Test
    fun darkDefaultMatchesAllNeutralRoleValues() {
        // Arrange
        val theme = AyanTheme(darkTheme = true)

        // Act
        val colors = resolveTextAreaColors(
            theme = theme,
            enabled = true,
            readOnly = false,
            status = TextAreaStatus.None,
            focused = false,
            hovered = false,
        )

        // Assert
        assertEquals(Color(0xFF9E9E9E), colors.border)
        assertEquals(Color(0xFFC3C3C3), colors.label)
        assertEquals(Color(0xFFC3C3C3), colors.text)
        assertEquals(Color(0xFFB6B6B6), colors.placeholder)
        assertEquals(Color(0xFFC3C3C3), colors.counter)
        assertEquals(Color(0xFFB6B6B6), colors.helper)
        assertEquals(Color(0xFFC3C3C3), colors.icon)
        assertEquals(Color(0xFFC3C3C3), colors.helperIcon)
    }

    @Test
    fun darkHoverUsesGrayOneInsteadOfTheDefaultBorder() {
        // Arrange
        val theme = AyanTheme(darkTheme = true)

        // Act
        val colors = resolveTextAreaColors(
            theme = theme,
            enabled = true,
            readOnly = false,
            status = TextAreaStatus.None,
            focused = false,
            hovered = true,
        )

        // Assert
        assertEquals(Color(0xFFC3C3C3), colors.border)
        assertEquals(Color(0xFFC3C3C3), colors.label)
        assertEquals(Color(0xFFC3C3C3), colors.text)
    }

    @Test
    fun darkFocusUsesPrimaryWithoutTintingTheInputOrIcons() {
        // Arrange
        val theme = AyanTheme(darkTheme = true)

        // Act
        val colors = resolveTextAreaColors(
            theme = theme,
            enabled = true,
            readOnly = false,
            status = TextAreaStatus.None,
            focused = true,
            hovered = true,
        )

        // Assert
        assertEquals(Color(0xFFCAF3DA), colors.border)
        assertEquals(Color(0xFFCAF3DA), colors.label)
        assertEquals(Color(0xFFC3C3C3), colors.text)
        assertEquals(Color(0xFFB6B6B6), colors.placeholder)
        assertEquals(Color(0xFFC3C3C3), colors.counter)
        assertEquals(Color(0xFFB6B6B6), colors.helper)
        assertEquals(Color(0xFFC3C3C3), colors.icon)
        assertEquals(Color(0xFFC3C3C3), colors.helperIcon)
    }

    @Test
    fun darkDisabledSuppressesSuccessFeedback() {
        // Arrange
        val theme = AyanTheme(darkTheme = true)

        // Act
        val colors = resolveTextAreaColors(
            theme = theme,
            enabled = false,
            readOnly = false,
            status = TextAreaStatus.Success,
            focused = true,
            hovered = true,
        )

        // Assert
        assertEquals(Color(0xFF797979), colors.border)
        assertEquals(Color(0xFF797979), colors.label)
        assertEquals(Color(0xFF797979), colors.text)
        assertEquals(Color(0xFF797979), colors.placeholder)
        assertEquals(Color(0xFF797979), colors.counter)
        assertEquals(Color(0xFFB6B6B6), colors.helper)
        assertEquals(Color(0xFF797979), colors.icon)
        assertEquals(Color(0xFFC3C3C3), colors.helperIcon)
    }

    @Test
    fun darkReadOnlyKeepsReadableTextAndADisabledCounter() {
        // Arrange
        val theme = AyanTheme(darkTheme = true)

        // Act
        val colors = resolveTextAreaColors(
            theme = theme,
            enabled = true,
            readOnly = true,
            status = TextAreaStatus.Error,
            focused = true,
            hovered = true,
        )

        // Assert
        assertEquals(Color(0xFF797979), colors.border)
        assertEquals(Color(0xFFB6B6B6), colors.label)
        assertEquals(Color(0xFFB6B6B6), colors.text)
        assertEquals(Color(0xFFB6B6B6), colors.placeholder)
        assertEquals(Color(0xFF797979), colors.counter)
        assertEquals(Color(0xFFB6B6B6), colors.helper)
        assertEquals(Color(0xFF797979), colors.icon)
        assertEquals(Color(0xFFC3C3C3), colors.helperIcon)
    }

    @Test
    fun darkSuccessUsesSemanticFeedbackAndNeutralInput() {
        // Arrange
        val theme = AyanTheme(darkTheme = true)

        // Act
        val colors = resolveTextAreaColors(
            theme = theme,
            enabled = true,
            readOnly = false,
            status = TextAreaStatus.Success,
            focused = true,
            hovered = true,
        )

        // Assert
        assertEquals(Color(0xFFD0EEE8), colors.border)
        assertEquals(Color(0xFFD0EEE8), colors.label)
        assertEquals(Color(0xFFC3C3C3), colors.text)
        assertEquals(Color(0xFFB6B6B6), colors.placeholder)
        assertEquals(Color(0xFFC3C3C3), colors.counter)
        assertEquals(Color(0xFFD0EEE8), colors.helper)
        assertEquals(Color(0xFFC3C3C3), colors.icon)
        assertEquals(Color(0xFFD0EEE8), colors.helperIcon)
    }
}
