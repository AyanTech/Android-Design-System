package ir.ayantech.designsystem.sample

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview

@Preview(name = "Colors – Light", widthDp = 390, heightDp = 860)
@Composable
private fun ColorsLightPreview() {
    ThemeSamplesScreen(screen = SampleScreen.Colors, darkTheme = false)
}

@Preview(name = "Colors – Dark", widthDp = 390, heightDp = 860)
@Composable
private fun ColorsDarkPreview() {
    ThemeSamplesScreen(screen = SampleScreen.Colors, darkTheme = true)
}

@Preview(name = "Typography – Light", widthDp = 390, heightDp = 860)
@Composable
private fun TypographyLightPreview() {
    ThemeSamplesScreen(screen = SampleScreen.Typography, darkTheme = false)
}

@Preview(name = "Typography – Dark", widthDp = 390, heightDp = 860)
@Composable
private fun TypographyDarkPreview() {
    ThemeSamplesScreen(screen = SampleScreen.Typography, darkTheme = true)
}
