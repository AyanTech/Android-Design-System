package ir.ayantech.designsystem.compose.theme.color

import androidx.compose.runtime.Immutable

@Immutable
data class Colors(
    val darkTheme: Boolean = false,
    private val colorPalette: ColorPalette? = null,
) {
    val palette = colorPalette ?: if (darkTheme) {
        DesignSystemPalettes.Dark
    } else {
        DesignSystemPalettes.Light
    }

    val text = TextColorRoles(palette)

    val action = ActionColorRoles(palette)

    val border = BorderColorRoles(palette)

    val icon = IconColorRoles(palette)

    val background = BackgroundColorRoles(palette)

    val layer = LayerColorRoles(palette)

    val service = ServiceColorRoles()
}
