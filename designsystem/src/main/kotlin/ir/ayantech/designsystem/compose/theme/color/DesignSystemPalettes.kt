package ir.ayantech.designsystem.compose.theme.color

import androidx.compose.ui.graphics.Color

object DesignSystemPalettes {
    val Light: ColorPalette = createPalette(darkTheme = false)

    val Dark: ColorPalette = createPalette(darkTheme = true)

    private fun createPalette(darkTheme: Boolean): ColorPalette {
        fun color(light: Long, dark: Long): Color {
            return if (darkTheme) {
                Color(dark)
            } else {
                Color(light)
            }
        }

        return ColorPalette(
            primary01 = color(light = 0xFFFCFEFD, dark = 0xFF15421F),
            primary02 = color(light = 0xFFF2FCF6, dark = 0xFF1D5729),
            primary03 = color(light = 0xFFE1F8EA, dark = 0xFF358C4A),
            primary04 = color(light = 0xFFCAF3DA, dark = 0xFF2ECC6D),
            primary05 = color(light = 0xFFACECC6, dark = 0xFF5DDA8F),
            primary06 = color(light = 0xFF88E4AD, dark = 0xFF88E4AD),
            primary07 = color(light = 0xFF5DDA8F, dark = 0xFFACECC6),
            primary08 = color(light = 0xFF2ECC6D, dark = 0xFFCAF3DA),
            primary09 = color(light = 0xFF358C4A, dark = 0xFFE1F8EA),
            primary10 = color(light = 0xFF15421F, dark = 0xFFFCFEFD),

            secondary01 = color(light = 0xFFFBFEFF, dark = 0xFF002733),
            secondary02 = color(light = 0xFFEEFBFF, dark = 0xFF003748),
            secondary03 = color(light = 0xFFD9F6FF, dark = 0xFF006787),
            secondary04 = color(light = 0xFFBBEFFF, dark = 0xFF00B8F0),
            secondary05 = color(light = 0xFF95E6FF, dark = 0xFF30CFFF),
            secondary06 = color(light = 0xFF67DCFF, dark = 0xFF67DCFF),
            secondary07 = color(light = 0xFF30CFFF, dark = 0xFF95E6FF),
            secondary08 = color(light = 0xFF00B8F0, dark = 0xFFBBEFFF),
            secondary09 = color(light = 0xFF006787, dark = 0xFFD9F6FF),
            secondary10 = color(light = 0xFF002733, dark = 0xFFFBFEFF),

            tertiary01 = color(light = 0xFFFFFDFB, dark = 0xFF331B00),
            tertiary02 = color(light = 0xFFFFF8EF, dark = 0xFF4A2800),
            tertiary03 = color(light = 0xFFFFEFDC, dark = 0xFF904D00),
            tertiary04 = color(light = 0xFFFFE2C1, dark = 0xFFFF8A05),
            tertiary05 = color(light = 0xFFFFD19D, dark = 0xFFFFA640),
            tertiary06 = color(light = 0xFFFFBD72, dark = 0xFFFFBD72),
            tertiary07 = color(light = 0xFFFFA640, dark = 0xFFFFD19D),
            tertiary08 = color(light = 0xFFFF8A05, dark = 0xFFFFE2C1),
            tertiary09 = color(light = 0xFF904D00, dark = 0xFFFFEFDC),
            tertiary10 = color(light = 0xFF331B00, dark = 0xFFFFFDFB),

            info01 = color(light = 0xFFE8F1FE, dark = 0xFF001840),
            info02 = color(light = 0xFFBAD5FC, dark = 0xFF003273),
            info03 = color(light = 0xFFA4C7FA, dark = 0xFF014EAB),
            info04 = color(light = 0xFF8DB8F8, dark = 0xFF016BE7),
            info05 = color(light = 0xFF77AAF5, dark = 0xFF488BEF),
            info06 = color(light = 0xFF609BF2, dark = 0xFF609BF2),
            info07 = color(light = 0xFF488BEF, dark = 0xFF77AAF5),
            info08 = color(light = 0xFF016BE7, dark = 0xFF8DB8F8),
            info09 = color(light = 0xFF014EAB, dark = 0xFFA4C7FA),
            info10 = color(light = 0xFF001840, dark = 0xFFE8F1FE),

            warning01 = color(light = 0xFFFFFEFB, dark = 0xFF332500),
            warning02 = color(light = 0xFFFFFBEF, dark = 0xFF4A3500),
            warning03 = color(light = 0xFFFFF5DC, dark = 0xFF906700),
            warning04 = color(light = 0xFFFFEDC1, dark = 0xFFFFB805),
            warning05 = color(light = 0xFFFFE39D, dark = 0xFFFFC940),
            warning06 = color(light = 0xFFFFD772, dark = 0xFFFFD772),
            warning07 = color(light = 0xFFFFC940, dark = 0xFFFFE39D),
            warning08 = color(light = 0xFFFFB805, dark = 0xFFFFEDC1),
            warning09 = color(light = 0xFF906700, dark = 0xFFFFF5DC),
            warning10 = color(light = 0xFF332500, dark = 0xFFFFFEFB),

            error01 = color(light = 0xFFFFFBFB, dark = 0xFF300603),
            error02 = color(light = 0xFFFEF0F0, dark = 0xFF440805),
            error03 = color(light = 0xFFFDDEDC, dark = 0xFF800F09),
            error04 = color(light = 0xFFFBC4C1, dark = 0xFFE51B10),
            error05 = color(light = 0xFFF8A39E, dark = 0xFFF24A41),
            error06 = color(light = 0xFFF57A74, dark = 0xFFF57A74),
            error07 = color(light = 0xFFF24A41, dark = 0xFFF8A39E),
            error08 = color(light = 0xFFE51B10, dark = 0xFFFBC4C1),
            error09 = color(light = 0xFF800F09, dark = 0xFFFDDEDC),
            error10 = color(light = 0xFF300603, dark = 0xFFFFFBFB),

            success01 = color(light = 0xFFFCFEFE, dark = 0xFF0E2521),
            success02 = color(light = 0xFFF3FBF9, dark = 0xFF14362F),
            success03 = color(light = 0xFFE5F5F2, dark = 0xFF26685B),
            success04 = color(light = 0xFFD0EEE8, dark = 0xFF44BBA3),
            success05 = color(light = 0xFFB6E5DB, dark = 0xFF70CBB9),
            success06 = color(light = 0xFF96D9CC, dark = 0xFF96D9CC),
            success07 = color(light = 0xFF70CBB9, dark = 0xFFB6E5DB),
            success08 = color(light = 0xFF44BBA3, dark = 0xFFD0EEE8),
            success09 = color(light = 0xFF26685B, dark = 0xFFE5F5F2),
            success10 = color(light = 0xFF0E2521, dark = 0xFFFCFEFE),

            neutral01 = color(light = 0xFFFFFFFF, dark = 0xFF0D0D0D),
            neutral02 = color(light = 0xFFF5F5F5, dark = 0xFF363636),
            neutral03 = color(light = 0xFFE7E7E7, dark = 0xFF5E5E5E),
            neutral04 = color(light = 0xFFC3C3C3, dark = 0xFF797979),
            neutral05 = color(light = 0xFFB6B6B6, dark = 0xFF9E9E9E),
            neutral06 = color(light = 0xFF9E9E9E, dark = 0xFFB6B6B6),
            neutral07 = color(light = 0xFF797979, dark = 0xFFC3C3C3),
            neutral08 = color(light = 0xFF5E5E5E, dark = 0xFFDBDBDB),
            neutral09 = color(light = 0xFF363636, dark = 0xFFE7E7E7),
            neutral10 = color(light = 0xFF0D0D0D, dark = 0xFFF5F5F5),
        )
    }
}
