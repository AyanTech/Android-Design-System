package ir.ayantech.designsystem.compose.theme.color

import androidx.compose.runtime.Immutable

/** Semantic color roles for screen and container backgrounds in the active theme. */
@Immutable
class AyanBackgroundColorRoles internal constructor(palette: AyanColorPalette) {
    val default = palette.neutral01

    val alt = palette.neutral02

    val hover = palette.neutral02

    val disabled = palette.neutral03

    val inverse = palette.neutral09

    val inverseHover = palette.neutral08

    val brand = palette.primary08

    val error = palette.error08
}
