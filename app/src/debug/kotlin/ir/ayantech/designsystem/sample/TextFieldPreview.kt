package ir.ayantech.designsystem.sample

import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview

@Preview(name = "Text fields – Light", widthDp = 390, heightDp = 740, locale = "en")
@Composable
private fun TextFieldsLightPreview() {
    ThemeSamplesScreen(screen = SampleScreen.TextFields, darkTheme = false)
}

@Preview(name = "Text fields – Dark RTL", widthDp = 390, heightDp = 740, locale = "fa")
@Composable
private fun TextFieldsDarkPreview() {
    ThemeSamplesScreen(screen = SampleScreen.TextFields, darkTheme = true)
}

@Preview(name = "Text fields – Large text", widthDp = 320, heightDp = 820, locale = "fa", fontScale = 1.8f)
@Composable
private fun TextFieldsLargeTextPreview() {
    ThemeSamplesScreen(screen = SampleScreen.TextFields, darkTheme = false)
}
