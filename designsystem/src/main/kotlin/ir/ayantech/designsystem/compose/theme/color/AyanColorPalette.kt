package ir.ayantech.designsystem.compose.theme.color

import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color

/** Numbered Figma Color Option Tokens resolved for the active theme. */
@Immutable
class AyanColorPalette internal constructor(private val darkTheme: Boolean) {
    val primary01 = color(light = 0xFFFCFEFD, dark = 0xFF15421F)

    val primary02 = color(light = 0xFFF2FCF6, dark = 0xFF1D5729)

    val primary03 = color(light = 0xFFE1F8EA, dark = 0xFF358C4A)

    val primary04 = color(light = 0xFFCAF3DA, dark = 0xFF2ECC6D)

    val primary05 = color(light = 0xFFACECC6, dark = 0xFF5DDA8F)

    val primary06 = color(light = 0xFF88E4AD, dark = 0xFF88E4AD)

    val primary07 = color(light = 0xFF5DDA8F, dark = 0xFFACECC6)

    val primary08 = color(light = 0xFF2ECC6D, dark = 0xFFCAF3DA)

    val primary09 = color(light = 0xFF358C4A, dark = 0xFFE1F8EA)

    val primary10 = color(light = 0xFF15421F, dark = 0xFFFCFEFD)


    val secondary01 = color(light = 0xFFFBFEFF, dark = 0xFF002733)

    val secondary02 = color(light = 0xFFEEFBFF, dark = 0xFF003748)

    val secondary03 = color(light = 0xFFD9F6FF, dark = 0xFF006787)

    val secondary04 = color(light = 0xFFBBEFFF, dark = 0xFF00B8F0)

    val secondary05 = color(light = 0xFF95E6FF, dark = 0xFF30CFFF)

    val secondary06 = color(light = 0xFF67DCFF, dark = 0xFF67DCFF)

    val secondary07 = color(light = 0xFF30CFFF, dark = 0xFF95E6FF)

    val secondary08 = color(light = 0xFF00B8F0, dark = 0xFFBBEFFF)

    val secondary09 = color(light = 0xFF006787, dark = 0xFFD9F6FF)

    val secondary10 = color(light = 0xFF002733, dark = 0xFFFBFEFF)


    val tertiary01 = color(light = 0xFFFFFDFB, dark = 0xFF331B00)

    val tertiary02 = color(light = 0xFFFFF8EF, dark = 0xFF4A2800)

    val tertiary03 = color(light = 0xFFFFEFDC, dark = 0xFF904D00)

    val tertiary04 = color(light = 0xFFFFE2C1, dark = 0xFFFF8A05)

    val tertiary05 = color(light = 0xFFFFD19D, dark = 0xFFFFA640)

    val tertiary06 = color(light = 0xFFFFBD72, dark = 0xFFFFBD72)

    val tertiary07 = color(light = 0xFFFFA640, dark = 0xFFFFD19D)

    val tertiary08 = color(light = 0xFFFF8A05, dark = 0xFFFFE2C1)

    val tertiary09 = color(light = 0xFF904D00, dark = 0xFFFFEFDC)

    val tertiary10 = color(light = 0xFF331B00, dark = 0xFFFFFDFB)


    val info01 = color(light = 0xFFE8F1FE, dark = 0xFF001840)

    val info02 = color(light = 0xFFBAD5FC, dark = 0xFF003273)

    val info03 = color(light = 0xFFA4C7FA, dark = 0xFF014EAB)

    val info04 = color(light = 0xFF8DB8F8, dark = 0xFF016BE7)

    val info05 = color(light = 0xFF77AAF5, dark = 0xFF488BEF)

    val info06 = color(light = 0xFF609BF2, dark = 0xFF609BF2)

    val info07 = color(light = 0xFF488BEF, dark = 0xFF77AAF5)

    val info08 = color(light = 0xFF016BE7, dark = 0xFF8DB8F8)

    val info09 = color(light = 0xFF014EAB, dark = 0xFFA4C7FA)

    val info10 = color(light = 0xFF001840, dark = 0xFFE8F1FE)


    val warning01 = color(light = 0xFFFFFEFB, dark = 0xFF332500)

    val warning02 = color(light = 0xFFFFFBEF, dark = 0xFF4A3500)

    val warning03 = color(light = 0xFFFFF5DC, dark = 0xFF906700)

    val warning04 = color(light = 0xFFFFEDC1, dark = 0xFFFFB805)

    val warning05 = color(light = 0xFFFFE39D, dark = 0xFFFFC940)

    val warning06 = color(light = 0xFFFFD772, dark = 0xFFFFD772)

    val warning07 = color(light = 0xFFFFC940, dark = 0xFFFFE39D)

    val warning08 = color(light = 0xFFFFB805, dark = 0xFFFFEDC1)

    val warning09 = color(light = 0xFF906700, dark = 0xFFFFF5DC)

    val warning10 = color(light = 0xFF332500, dark = 0xFFFFFEFB)


    val error01 = color(light = 0xFFFFFBFB, dark = 0xFF300603)

    val error02 = color(light = 0xFFFEF0F0, dark = 0xFF440805)

    val error03 = color(light = 0xFFFDDEDC, dark = 0xFF800F09)

    val error04 = color(light = 0xFFFBC4C1, dark = 0xFFE51B10)

    val error05 = color(light = 0xFFF8A39E, dark = 0xFFF24A41)

    val error06 = color(light = 0xFFF57A74, dark = 0xFFF57A74)

    val error07 = color(light = 0xFFF24A41, dark = 0xFFF8A39E)

    val error08 = color(light = 0xFFE51B10, dark = 0xFFFBC4C1)

    val error09 = color(light = 0xFF800F09, dark = 0xFFFDDEDC)

    val error10 = color(light = 0xFF300603, dark = 0xFFFFFBFB)


    val success01 = color(light = 0xFFFCFEFE, dark = 0xFF0E2521)

    val success02 = color(light = 0xFFF3FBF9, dark = 0xFF14362F)

    val success03 = color(light = 0xFFE5F5F2, dark = 0xFF26685B)

    val success04 = color(light = 0xFFD0EEE8, dark = 0xFF44BBA3)

    val success05 = color(light = 0xFFB6E5DB, dark = 0xFF70CBB9)

    val success06 = color(light = 0xFF96D9CC, dark = 0xFF96D9CC)

    val success07 = color(light = 0xFF70CBB9, dark = 0xFFB6E5DB)

    val success08 = color(light = 0xFF44BBA3, dark = 0xFFD0EEE8)

    val success09 = color(light = 0xFF26685B, dark = 0xFFE5F5F2)

    val success10 = color(light = 0xFF0E2521, dark = 0xFFFCFEFE)


    val neutral01 = color(light = 0xFFFFFFFF, dark = 0xFF0D0D0D)

    val neutral02 = color(light = 0xFFF5F5F5, dark = 0xFF363636)

    val neutral03 = color(light = 0xFFE7E7E7, dark = 0xFF5E5E5E)

    val neutral04 = color(light = 0xFFC3C3C3, dark = 0xFF797979)

    val neutral05 = color(light = 0xFFB6B6B6, dark = 0xFF9E9E9E)

    val neutral06 = color(light = 0xFF9E9E9E, dark = 0xFFB6B6B6)

    val neutral07 = color(light = 0xFF797979, dark = 0xFFC3C3C3)

    val neutral08 = color(light = 0xFF5E5E5E, dark = 0xFFDBDBDB)

    val neutral09 = color(light = 0xFF363636, dark = 0xFFE7E7E7)

    val neutral10 = color(light = 0xFF0D0D0D, dark = 0xFFF5F5F5)

    private fun color(light: Long, dark: Long): Color {
        return if (darkTheme) {
            Color(dark)
        } else {
            Color(light)
        }
    }
}
