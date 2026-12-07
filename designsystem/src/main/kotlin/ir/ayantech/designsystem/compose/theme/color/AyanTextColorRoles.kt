package ir.ayantech.designsystem.compose.theme.color

import androidx.compose.runtime.Immutable

/** Semantic color roles for text and labels in the active theme. */
@Immutable
class AyanTextColorRoles internal constructor(palette: AyanColorPalette) {
    val gray1 = palette.neutral10

    val gray2 = palette.neutral08

    val gray3 = palette.neutral07

    val helperText = palette.neutral06

    val white = palette.neutral01

    val disabled = palette.neutral04

    val onDisabled = palette.neutral06

    val onPrimary = palette.neutral01

    val primary = palette.primary08

    val primaryHover = palette.primary09

    val primaryActive = palette.primary06

    val primaryFocused = palette.primary10

    val secondary = palette.secondary08

    val secondaryHover = palette.secondary09

    val secondaryActive = palette.secondary06

    val secondaryFocused = palette.secondary10

    val error = palette.error08

    val errorHover = palette.error09

    val errorFocused = palette.error10

    val errorDisabled = palette.error04

    val warning = palette.warning08

    val warningHover = palette.warning09

    val warningFocused = palette.warning10

    val warningDisabled = palette.warning04

    val success = palette.success08

    val successHover = palette.success09

    val successFocused = palette.success10

    val successDisabled = palette.success04

    val info = palette.info08

    val infoHover = palette.info09

    val infoDisabled = palette.info04

    val infoFocused = palette.info10
}
