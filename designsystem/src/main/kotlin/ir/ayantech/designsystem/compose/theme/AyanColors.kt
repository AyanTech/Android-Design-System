package ir.ayantech.designsystem.compose.theme

import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color

/**
 * Figma color tokens for the mode selected by [darkTheme].
 * The semantic roles follow the Light and Dark values in the Figma Design System tables.
 */
@Immutable
data class AyanColors(val darkTheme: Boolean = false) {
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

    val textGray1 = neutral10
    val textGray2 = neutral08
    val textGray3 = neutral07
    val textHelperText = neutral06
    val textWhite = neutral01
    val textDisabled = neutral04
    val textOnDisabled = neutral06
    val textOnPrimary = neutral01
    val textPrimary = primary08
    val textPrimaryHover = primary09
    val textPrimaryActive = primary06
    val textPrimaryFocused = primary10
    val textSecondary = secondary08
    val textSecondaryHover = secondary09
    val textSecondaryActive = secondary06
    val textSecondaryFocused = secondary10
    val textError = error08
    val textErrorHover = error09
    val textErrorFocused = error10
    val textErrorDisabled = error04
    val textWarning = warning08
    val textWarningHover = warning09
    val textWarningFocused = warning10
    val textWarningDisabled = warning04
    val textSuccess = success08
    val textSuccessHover = success09
    val textSuccessFocused = success10
    val textSuccessDisabled = success04
    val textInfo = info08
    val textInfoHover = info09
    val textInfoDisabled = info04
    val textInfoFocused = info10

    val actionPrimary = primary08
    val actionPrimaryHover = primary09
    val actionPrimaryActive = primary06
    val actionPrimaryFocused = primary10
    val actionPrimaryPressed = primary02
    val actionPrimaryColorless = primary01
    val actionSecondary = secondary08
    val actionSecondaryHover = secondary09
    val actionSecondaryFocused = secondary10
    val actionSecondaryPressed = secondary02
    val actionTertiary = neutral01
    val actionGray1 = neutral07
    val actionGray2 = neutral06
    val actionGray3 = neutral05
    val actionGray4 = neutral02
    val actionDisabled = neutral03
    val actionError = error08
    val actionErrorHover = error09
    val actionErrorDisabled = error04
    val actionErrorFocused = error10
    val actionErrorPressed = error05
    val actionErrorColorless = error01
    val actionWarning = warning08
    val actionWarningHover = warning09
    val actionWarningDisabled = warning04
    val actionWarningFocused = warning10
    val actionWarningPressed = warning05
    val actionWarningColorless = warning01
    val actionSuccess = success08
    val actionSuccessHover = success09
    val actionSuccessDisabled = success04
    val actionSuccessFocused = success10
    val actionSuccessPressed = success05
    val actionSuccessColorless = success01
    val actionInfo = info08
    val actionInfoHover = info09
    val actionInfoDisabled = info04
    val actionInfoFocused = info10
    val actionInfoPressed = info03
    val actionInfoColorless = info01

    val borderPrimary = primary08
    val borderPrimaryHover = primary09
    val borderPrimaryFocused = primary10
    val borderSecondary = secondary08
    val borderSecondaryHover = secondary09
    val borderSecondaryFocused = secondary10
    val borderWhite = neutral01
    val borderBlack = neutral10
    val borderGray1 = neutral07
    val borderGray2 = neutral05
    val borderGray3 = neutral03
    val borderDisabled = neutral04
    val borderOnDisabled = neutral06
    val borderDivider = neutral04
    val borderError = error08
    val borderErrorHover = error09
    val borderErrorDisabled = error04
    val borderErrorFocused = error10
    val borderWarning = warning08
    val borderWarningHover = warning09
    val borderWarningDisabled = warning04
    val borderWarningFocused = warning10
    val borderSuccess = success08
    val borderSuccessHover = success09
    val borderSuccessDisabled = success04
    val borderSuccessFocused = success10
    val borderInfo = info08
    val borderInfoHover = info09
    val borderInfoDisabled = info04
    val borderInfoFocused = info10

    val iconPrimary = primary08
    val iconPrimaryHover = primary09
    val iconPrimaryActive = primary06
    val iconPrimaryFocused = primary10
    val iconSecondary = secondary08
    val iconSecondaryHover = secondary09
    val iconSecondaryFocused = secondary10
    val iconWhite = neutral01
    val iconBlack = neutral10
    val iconGray1 = neutral07
    val iconGray2 = neutral05
    val iconGray3 = neutral03
    val iconGray4 = neutral02
    val iconDisabled = neutral04
    val iconOnDisabled = neutral06
    val iconError = error08
    val iconErrorHover = error09
    val iconErrorDisabled = error04
    val iconErrorFocused = error10
    val iconWarning = warning08
    val iconWarningHover = warning09
    val iconWarningDisabled = warning04
    val iconWarningFocused = warning10
    val iconSuccess = success08
    val iconSuccessHover = success09
    val iconSuccessDisabled = success04
    val iconSuccessFocused = success10
    val iconInfo = info08
    val iconInfoHover = info09
    val iconInfoDisabled = info04
    val iconInfoFocused = info10
    val iconBill = color(light = 0xFF36A9E2, dark = 0xFF36A9E2)
    val iconBillColorless = color(light = 0xFFDFF1FA, dark = 0xFFDFF1FA)
    val iconVehicle = color(light = 0xFF9C34E0, dark = 0xFF9C34E0)
    val iconVehicleColorless = color(light = 0xFFEFDEFA, dark = 0xFFEFDEFA)
    val iconBank = color(light = 0xFFFF8700, dark = 0xFFFF8700)
    val iconBankColorless = color(light = 0xFFFFECD6, dark = 0xFFFFECD6)
    val iconTravel = color(light = 0xFF29B672, dark = 0xFF29B672)
    val iconTravelColorless = color(light = 0xFFDDF3E8, dark = 0xFFDDF3E8)
    val iconIrancel = color(light = 0xFFFFBE00, dark = 0xFFFFBE00)
    val iconHamrahaval = color(light = 0xFF0095DA, dark = 0xFF0095DA)
    val iconHamrahaval2 = color(light = 0xFFE4B31E, dark = 0xFFE4B31E)
    val iconRightel = color(light = 0xFF9C0E74, dark = 0xFF9C0E74)

    val background = neutral01
    val backgroundAlt = neutral02
    val backgroundHover = neutral02
    val backgroundDisabled = neutral03
    val backgroundInverse = neutral09
    val backgroundInverseHover = neutral08
    val backgroundBrand = primary08
    val backgroundError = error08

    val layer1 = neutral02
    val layer2 = neutral01
    val layer3 = neutral02
    val layer4 = neutral01
    val layer5 = neutral02
    val layer1Hover = neutral03
    val layer2Hover = neutral03
    val layer3Hover = neutral03
    val layer4Hover = neutral03
    val layer5Hover = neutral03
    val layer1Active = neutral02
    val layer2Active = neutral02
    val layer3Active = neutral02
    val layer4Active = neutral02
    val layer5Active = neutral02
    val layer1Selected = neutral03
    val layer2Selected = neutral03
    val layer3Selected = neutral03
    val layer4Selected = neutral03
    val layer5Selected = neutral03
    val layer1SelectedHover = neutral04
    val layer2SelectedHover = neutral04
    val layer3SelectedHover = neutral04
    val layer4SelectedHover = neutral04
    val layer5SelectedHover = neutral04
    val layerDisabled = neutral05
    val layerSelectedInverse = neutral08
    val layerError = error03
    val layerErrorHover = error04
    val layerErrorFocused = error06
    val layerErrorColorless = error02
    val layerErrorPigmented = error08
    val layerWarning = warning03
    val layerWarningHover = warning04
    val layerWarningFocused = warning06
    val layerWarningColorless = warning02
    val layerWarningPigmented = warning08
    val layerInfo = info03
    val layerInfoHover = info04
    val layerInfoFocused = info06
    val layerInfoColorless = info02
    val layerInfoPigmented = info08
    val layerSuccess = success03
    val layerSuccessHover = success04
    val layerSuccessFocused = success06
    val layerSuccessColorless = success02
    val layerSuccessPigmented = success08

    // TODO: check it again later
    val layerPlate = color(light = 0xFF004A96, dark = 0xFF004A96)

    private fun color(light: Long, dark: Long): Color {
        return if (darkTheme) {
            Color(dark)
        } else {
            Color(light)
        }
    }
}
