package ir.ayantech.designsystem.compose.theme.color

import androidx.compose.runtime.Immutable

@Immutable
data class Colors(val darkTheme: Boolean = false) {
    val palette = ColorPalette(darkTheme)

    val text = TextColorRoles(palette)

    val action = ActionColorRoles(palette)

    val border = BorderColorRoles(palette)

    val icon = IconColorRoles(palette)

    val background = BackgroundColorRoles(palette)

    val layer = LayerColorRoles(palette)

    val service = ServiceColorRoles()
}
