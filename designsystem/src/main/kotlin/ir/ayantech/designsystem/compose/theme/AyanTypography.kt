package ir.ayantech.designsystem.compose.theme

import androidx.compose.runtime.Immutable
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.sp

/**
 * Figma text styles. Property names use Kotlin camel case, so Text 9_Medium is [text9Medium].
 * Text sizes and line heights use sp. [fontFamily] is supplied by the app.
 */
@Immutable
data class AyanTypography(val fontFamily: FontFamily = FontFamily.Default) {
    val text1Bold = textStyle(48, 72, FontWeight.Bold)
    val text2Bold = textStyle(40, 64, FontWeight.Bold)
    val text3Bold = textStyle(32, 48, FontWeight.Bold)
    val text4Bold = textStyle(28, 44, FontWeight.Bold)
    val text5Bold = textStyle(24, 36, FontWeight.Bold)
    val text6Bold = textStyle(20, 32, FontWeight.Bold)
    val text7Bold = textStyle(18, 28, FontWeight.Bold)
    val text8Bold = textStyle(16, 24, FontWeight.Bold)
    val text9Bold = textStyle(14, 24, FontWeight.Bold)
    val text10Bold = textStyle(13, 24, FontWeight.Bold)
    val text11Bold = textStyle(12, 24, FontWeight.Bold)
    val text12Bold = textStyle(10, 16, FontWeight.Bold)
    val text13Bold = textStyle(8, 14, FontWeight.Bold)

    val text1Medium = textStyle(32, 48, FontWeight.Medium)
    val text2Medium = textStyle(24, 36, FontWeight.Medium)
    val text3Medium = textStyle(20, 32, FontWeight.Medium)
    val text4Medium = textStyle(16, 24, FontWeight.Medium)
    val text5Medium = textStyle(14, 24, FontWeight.Medium)
    val text6Medium = textStyle(13, 24, FontWeight.Medium)
    val text7Medium = textStyle(12, 24, FontWeight.Medium)
    val text8Medium = textStyle(10, 16, FontWeight.Medium)
    val text9Medium = textStyle(8, 14, FontWeight.Medium)

    val text1Regular = textStyle(32, 48, FontWeight.Normal)
    val text2Regular = textStyle(24, 36, FontWeight.Normal)
    val text3Regular = textStyle(16, 24, FontWeight.Normal)
    val text4Regular = textStyle(14, 24, FontWeight.Normal)
    val text5Regular = textStyle(13, 24, FontWeight.Normal)
    val text6Regular = textStyle(12, 24, FontWeight.Normal)
    val text7Regular = textStyle(11, 18, FontWeight.Normal)
    val text8Regular = textStyle(10, 16, FontWeight.Normal)
    val text9Regular = textStyle(8, 14, FontWeight.Normal)

    val text1Light = textStyle(16, 24, FontWeight.Light)
    val text2Light = textStyle(14, 24, FontWeight.Light)
    val text3Light = textStyle(13, 24, FontWeight.Light)
    val text4Light = textStyle(12, 18, FontWeight.Light)
    val text5Light = textStyle(11, 18, FontWeight.Light)
    val text6Light = textStyle(10, 18, FontWeight.Light)
    val text7Light = textStyle(8, 14, FontWeight.Light)

    private fun textStyle(sizeSp: Int, lineHeightSp: Int, weight: FontWeight): TextStyle {
        return TextStyle(
            fontFamily = fontFamily,
            fontWeight = weight,
            fontSize = sizeSp.sp,
            lineHeight = lineHeightSp.sp,
            letterSpacing = 0.sp,
        )
    }
}

/** Creates the Figma type scale with the supplied app-owned font family. */
fun ayanTypography(fontFamily: FontFamily = FontFamily.Default): AyanTypography {
    return AyanTypography(fontFamily)
}
