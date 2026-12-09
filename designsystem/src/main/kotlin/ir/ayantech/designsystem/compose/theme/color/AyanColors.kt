package ir.ayantech.designsystem.compose.theme.color

import androidx.compose.runtime.Immutable

@Immutable
data class AyanColors(val darkTheme: Boolean = false) {
    val palette = AyanColorPalette(darkTheme)

    val text = AyanTextColorRoles(palette)

    val action = AyanActionColorRoles(palette)

    val border = AyanBorderColorRoles(palette)

    val icon = AyanIconColorRoles(palette)

    val background = AyanBackgroundColorRoles(palette)

    val layer = AyanLayerColorRoles(palette)

    val service = AyanServiceColorRoles()
}
