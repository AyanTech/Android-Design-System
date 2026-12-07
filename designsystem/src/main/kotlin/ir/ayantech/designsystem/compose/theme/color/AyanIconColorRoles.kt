package ir.ayantech.designsystem.compose.theme.color

import androidx.compose.runtime.Immutable

/** Semantic color roles for icons in the active theme. */
@Immutable
class AyanIconColorRoles internal constructor(palette: AyanColorPalette) {
    val primary = palette.primary08

    val primaryHover = palette.primary09

    val primaryActive = palette.primary06

    val primaryFocused = palette.primary10

    val secondary = palette.secondary08

    val secondaryHover = palette.secondary09

    val secondaryFocused = palette.secondary10

    val white = palette.neutral01

    val black = palette.neutral10

    val gray1 = palette.neutral07

    val gray2 = palette.neutral05

    val gray3 = palette.neutral03

    val gray4 = palette.neutral02

    val disabled = palette.neutral04

    val onDisabled = palette.neutral06

    val error = palette.error08

    val errorHover = palette.error09

    val errorDisabled = palette.error04

    val errorFocused = palette.error10

    val warning = palette.warning08

    val warningHover = palette.warning09

    val warningDisabled = palette.warning04

    val warningFocused = palette.warning10

    val success = palette.success08

    val successHover = palette.success09

    val successDisabled = palette.success04

    val successFocused = palette.success10

    val info = palette.info08

    val infoHover = palette.info09

    val infoDisabled = palette.info04

    val infoFocused = palette.info10
}
