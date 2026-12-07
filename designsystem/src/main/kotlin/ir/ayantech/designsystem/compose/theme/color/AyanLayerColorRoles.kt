package ir.ayantech.designsystem.compose.theme.color

import androidx.compose.runtime.Immutable

/** Semantic color roles for stacked surfaces and their states in the active theme. */
@Immutable
class AyanLayerColorRoles internal constructor(palette: AyanColorPalette) {
    val level1 = palette.neutral02

    val level2 = palette.neutral01

    val level3 = palette.neutral02

    val level4 = palette.neutral01

    val level5 = palette.neutral02

    val level1Hover = palette.neutral03

    val level2Hover = palette.neutral03

    val level3Hover = palette.neutral03

    val level4Hover = palette.neutral03

    val level5Hover = palette.neutral03

    val level1Active = palette.neutral02

    val level2Active = palette.neutral02

    val level3Active = palette.neutral02

    val level4Active = palette.neutral02

    val level5Active = palette.neutral02

    val level1Selected = palette.neutral03

    val level2Selected = palette.neutral03

    val level3Selected = palette.neutral03

    val level4Selected = palette.neutral03

    val level5Selected = palette.neutral03

    val level1SelectedHover = palette.neutral04

    val level2SelectedHover = palette.neutral04

    val level3SelectedHover = palette.neutral04

    val level4SelectedHover = palette.neutral04

    val level5SelectedHover = palette.neutral04

    val disabled = palette.neutral05

    val selectedInverse = palette.neutral08

    val error = palette.error03

    val errorHover = palette.error04

    val errorFocused = palette.error06

    val errorColorless = palette.error02

    val errorPigmented = palette.error08

    val warning = palette.warning03

    val warningHover = palette.warning04

    val warningFocused = palette.warning06

    val warningColorless = palette.warning02

    val warningPigmented = palette.warning08

    val info = palette.info03

    val infoHover = palette.info04

    val infoFocused = palette.info06

    val infoColorless = palette.info02

    val infoPigmented = palette.info08

    val success = palette.success03

    val successHover = palette.success04

    val successFocused = palette.success06

    val successColorless = palette.success02

    val successPigmented = palette.success08
}
