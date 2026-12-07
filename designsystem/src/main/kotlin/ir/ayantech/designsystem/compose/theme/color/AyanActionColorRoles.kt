package ir.ayantech.designsystem.compose.theme.color

import androidx.compose.runtime.Immutable

/** Semantic color roles for interactive controls in the active theme. */
@Immutable
class AyanActionColorRoles internal constructor(palette: AyanColorPalette) {
    val primary = palette.primary08

    val primaryHover = palette.primary09

    val primaryActive = palette.primary06

    val primaryFocused = palette.primary10

    val primaryPressed = palette.primary02

    val primaryColorless = palette.primary01

    val secondary = palette.secondary08

    val secondaryHover = palette.secondary09

    val secondaryFocused = palette.secondary10

    val secondaryPressed = palette.secondary02

    val tertiary = palette.neutral01

    val gray1 = palette.neutral07

    val gray2 = palette.neutral06

    val gray3 = palette.neutral05

    val gray4 = palette.neutral02

    val disabled = palette.neutral03

    val error = palette.error08

    val errorHover = palette.error09

    val errorDisabled = palette.error04

    val errorFocused = palette.error10

    val errorPressed = palette.error05

    val errorColorless = palette.error01

    val warning = palette.warning08

    val warningHover = palette.warning09

    val warningDisabled = palette.warning04

    val warningFocused = palette.warning10

    val warningPressed = palette.warning05

    val warningColorless = palette.warning01

    val success = palette.success08

    val successHover = palette.success09

    val successDisabled = palette.success04

    val successFocused = palette.success10

    val successPressed = palette.success05

    val successColorless = palette.success01

    val info = palette.info08

    val infoHover = palette.info09

    val infoDisabled = palette.info04

    val infoFocused = palette.info10

    val infoPressed = palette.info03

    val infoColorless = palette.info01
}
