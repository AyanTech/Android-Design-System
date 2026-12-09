package ir.ayantech.designsystem.sample

import android.content.res.Configuration
import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import ir.ayantech.designsystem.compose.component.button.AyanButtonSize
import ir.ayantech.designsystem.compose.component.button.AyanButtonSpecimenState
import ir.ayantech.designsystem.compose.component.button.AyanButtonStyle
import ir.ayantech.designsystem.compose.component.button.AyanButtonTone
import ir.ayantech.designsystem.compose.component.iconbutton.AyanIconButtonSpecimen
import ir.ayantech.designsystem.compose.theme.AyanTheme
import ir.ayantech.designsystem.compose.theme.AyanTypography

@Composable
internal fun IconButtonMatrix(
    tone: AyanButtonTone,
    state: AyanButtonSpecimenState,
    onClick: () -> Unit,
) {
    Column(
        modifier = Modifier.fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(16.dp),
    ) {
        for (style in AyanButtonStyle.entries) {
            Column(
                modifier = Modifier.fillMaxWidth(),
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.spacedBy(4.dp),
            ) {
                ButtonMatrixHeading(label = style.galleryLabel())
                for (size in AyanButtonSize.entries) {
                    ButtonMatrixHeading(label = size.galleryLabel())
                    AyanIconButtonSpecimen(
                        icon = painterResource(R.drawable.sample_icon_button_chevron),
                        contentDescription = stringResource(R.string.icon_button_gallery_action),
                        onClick = onClick,
                        style = style,
                        tone = tone,
                        size = size,
                        state = state,
                    )
                }
            }
        }
    }
}

@Preview(name = "Icon buttons - Light", widthDp = 390, heightDp = 1000, locale = "en")
@Preview(
    name = "Icon buttons - Dark Persian RTL",
    widthDp = 390,
    heightDp = 1000,
    locale = "fa",
    uiMode = Configuration.UI_MODE_NIGHT_YES,
)
@Composable
private fun IconButtonMatrixPreview() {
    val theme = AyanTheme(
        darkTheme = isSystemInDarkTheme(),
        typography = AyanTypography(SampleFont),
    )
    AyanTheme(theme = theme) {
        Column(
            modifier = Modifier
                .background(theme.colors.background.default)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            for (tone in AyanButtonTone.entries) {
                ButtonMatrixHeading(label = tone.galleryLabel())
                for (state in AyanButtonSpecimenState.entries) {
                    ButtonMatrixHeading(label = state.galleryLabel())
                    IconButtonMatrix(tone = tone, state = state, onClick = {})
                }
            }
        }
    }
}
