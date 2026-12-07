package ir.ayantech.designsystem.compose.theme

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp
import org.junit.Assert.assertEquals
import org.junit.Test

class AyanThemeTest {
    @Test
    fun darkThemeModelUsesDarkColors() {
        val theme = AyanTheme(darkTheme = true)

        val colors = theme.colors

        assertEquals(Color(0xFFCAF3DA), colors.palette.primary08)
    }

    @Test
    fun copyingThemeToLightResolvesTheLightTokens() {
        val darkTheme = AyanTheme(darkTheme = true)

        val lightTheme = darkTheme.copy(darkTheme = false)

        val colors = lightTheme.colors

        assertEquals(Color(0xFF2ECC6D), colors.palette.primary08)
        assertEquals(Color(0xFFFF8A05), colors.palette.tertiary08)
        assertEquals(Color(0xFFFFFFFF), colors.palette.neutral01)
    }

    @Test
    fun numberedMediumStyleKeepsItsAuditedLayerMetrics() {
        val typography = AyanTypography(FontFamily.Serif)

        val style = typography.text9Medium

        assertEquals(FontFamily.Serif, style.fontFamily)
        assertEquals(FontWeight.Medium, style.fontWeight)
        assertEquals(8.sp, style.fontSize)
        assertEquals(14.sp, style.lineHeight)
    }

    @Test
    fun firstThreeFigmaBoldStylesKeepTheirAuditedMetrics() {
        val fontFamily = FontFamily.Serif

        val typography = ayanTypography(fontFamily)

        assertEquals(48.sp, typography.text1Bold.fontSize)
        assertEquals(72.sp, typography.text1Bold.lineHeight)
        assertEquals(FontWeight.Bold, typography.text1Bold.fontWeight)
        assertEquals(fontFamily, typography.text1Bold.fontFamily)
        assertEquals(40.sp, typography.text2Bold.fontSize)
        assertEquals(64.sp, typography.text2Bold.lineHeight)
        assertEquals(32.sp, typography.text3Bold.fontSize)
        assertEquals(48.sp, typography.text3Bold.lineHeight)
    }

    @Test
    fun lightAndRegularStylesCanHaveDifferentLineHeightsAtTheSameSize() {
        val fontFamily = FontFamily.Serif

        val scale = AyanTypography(fontFamily)

        assertEquals(12.sp, scale.text4Light.fontSize)
        assertEquals(18.sp, scale.text4Light.lineHeight)
        assertEquals(FontWeight.Light, scale.text4Light.fontWeight)
        assertEquals(12.sp, scale.text6Regular.fontSize)
        assertEquals(24.sp, scale.text6Regular.lineHeight)
        assertEquals(FontWeight.Normal, scale.text6Regular.fontWeight)
        assertEquals(0.sp, scale.text6Regular.letterSpacing)
    }

    @Test
    fun fontFamilyAppliesToTextAndTheSharedBoldScale() {
        val typography = ayanTypography(FontFamily.Serif)

        assertEquals(FontFamily.Serif, typography.text3Bold.fontFamily)
        assertEquals(FontFamily.Serif, typography.text4Regular.fontFamily)
        assertEquals(FontFamily.Serif, typography.text10Bold.fontFamily)
        assertEquals(FontWeight.Bold, typography.text10Bold.fontWeight)
        assertEquals(13.sp, typography.text10Bold.fontSize)
        assertEquals(12.sp, typography.text11Bold.fontSize)
        assertEquals(24.sp, typography.text10Bold.lineHeight)
        assertEquals(24.sp, typography.text11Bold.lineHeight)
    }
}
