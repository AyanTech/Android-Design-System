package ir.ayantech.designsystem.sample

import android.content.res.Configuration
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.tooling.preview.PreviewParameter
import androidx.compose.ui.tooling.preview.PreviewParameterProvider

@Preview(name = "Text Area usage - Light LTR", widthDp = 431, heightDp = 860, locale = "en")
@Preview(name = "Text Area usage - Light RTL", widthDp = 431, heightDp = 860, locale = "fa")
@Preview(
    name = "Text Area usage - Dark LTR",
    widthDp = 431,
    heightDp = 860,
    locale = "en",
    uiMode = Configuration.UI_MODE_NIGHT_YES,
)
@Preview(
    name = "Text Area usage - Dark RTL",
    widthDp = 431,
    heightDp = 860,
    locale = "fa",
    uiMode = Configuration.UI_MODE_NIGHT_YES,
)
@Preview(
    name = "Text Area usage - Large font RTL",
    widthDp = 320,
    heightDp = 860,
    locale = "fa",
    fontScale = 1.8f,
)
@Composable
private fun TextAreaUsagePreview() {
    TextAreaDemo(darkTheme = isSystemInDarkTheme())
}

internal data class TextAreaPreviewCase(val state: TextAreaGalleryState, val filled: Boolean)

internal class TextAreaPreviewProvider : PreviewParameterProvider<TextAreaPreviewCase> {
    override val values = sequenceOf(
        TextAreaPreviewCase(TextAreaGalleryState.Default, filled = false),
        TextAreaPreviewCase(TextAreaGalleryState.Default, filled = true),
        TextAreaPreviewCase(TextAreaGalleryState.Error, filled = false),
        TextAreaPreviewCase(TextAreaGalleryState.Error, filled = true),
        TextAreaPreviewCase(TextAreaGalleryState.Success, filled = false),
        TextAreaPreviewCase(TextAreaGalleryState.Success, filled = true),
        TextAreaPreviewCase(TextAreaGalleryState.ReadOnly, filled = false),
        TextAreaPreviewCase(TextAreaGalleryState.ReadOnly, filled = true),
        TextAreaPreviewCase(TextAreaGalleryState.Disabled, filled = false),
        TextAreaPreviewCase(TextAreaGalleryState.Disabled, filled = true),
    )
}

@Preview(name = "Text Area states - Light LTR", widthDp = 431, heightDp = 340, locale = "en")
@Preview(name = "Text Area states - Light RTL", widthDp = 431, heightDp = 340, locale = "fa")
@Preview(
    name = "Text Area states - Dark LTR",
    widthDp = 431,
    heightDp = 340,
    locale = "en",
    uiMode = Configuration.UI_MODE_NIGHT_YES,
)
@Preview(
    name = "Text Area states - Dark RTL",
    widthDp = 431,
    heightDp = 340,
    locale = "fa",
    uiMode = Configuration.UI_MODE_NIGHT_YES,
)
@Composable
private fun TextAreaStatePreview(
    @PreviewParameter(TextAreaPreviewProvider::class) case: TextAreaPreviewCase,
) {
    TextAreaSpecimen(state = case.state, filled = case.filled, dark = isSystemInDarkTheme())
}

@Preview(name = "Text Area width - 320 dp", widthDp = 368, heightDp = 340, locale = "en")
@Preview(name = "Text Area width - 383 dp", widthDp = 431, heightDp = 340, locale = "en")
@Preview(name = "Text Area width - Full width", widthDp = 528, heightDp = 340, locale = "en")
@Preview(
    name = "Text Area width - Large font RTL",
    widthDp = 368,
    heightDp = 620,
    locale = "fa",
    fontScale = 1.8f,
    uiMode = Configuration.UI_MODE_NIGHT_YES,
)
@Composable
private fun TextAreaWidthPreview() {
    TextAreaSpecimen(
        state = TextAreaGalleryState.Default,
        filled = true,
        dark = isSystemInDarkTheme(),
        width = null,
    )
}
