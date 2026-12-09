package ir.ayantech.designsystem.sample

import android.content.res.Configuration
import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.BasicText
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import ir.ayantech.designsystem.compose.component.button.AyanButton
import ir.ayantech.designsystem.compose.component.button.AyanButtonSize
import ir.ayantech.designsystem.compose.component.button.AyanButtonStatus
import ir.ayantech.designsystem.compose.component.button.AyanButtonStyle
import ir.ayantech.designsystem.compose.component.button.AyanButtonTone
import ir.ayantech.designsystem.compose.component.button.ErrorButton
import ir.ayantech.designsystem.compose.component.button.PrimaryButton
import ir.ayantech.designsystem.compose.component.button.SecondaryButton
import ir.ayantech.designsystem.compose.theme.AyanTheme
import ir.ayantech.designsystem.compose.theme.AyanTypography

@Preview(name = "Button usage – Light", widthDp = 390, heightDp = 800, locale = "en")
@Preview(
    name = "Button usage – Dark Persian RTL",
    widthDp = 390,
    heightDp = 800,
    locale = "fa",
    uiMode = Configuration.UI_MODE_NIGHT_YES,
)
@Preview(
    name = "Button usage – Large font Persian RTL",
    widthDp = 320,
    heightDp = 900,
    locale = "fa",
    fontScale = 1.8f,
)
@Composable
internal fun ButtonUsagePreview() {
    val theme = AyanTheme(
        darkTheme = isSystemInDarkTheme(),
        typography = AyanTypography(SampleFont),
    )
    var tapCount by rememberSaveable {
        mutableIntStateOf(0)
    }
    val onClick = {
        tapCount += 1
    }
    AyanTheme(theme = theme) {
        Column(
            modifier = Modifier.fillMaxSize()
                .background(theme.colors.background.default)
                .safeDrawingPadding()
                .verticalScroll(rememberScrollState())
                .padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            BasicText(
                text = stringResource(R.string.tap_count, tapCount),
                style = theme.typography.text8Bold.copy(color = theme.colors.text.gray1),
            )
            PrimaryButton(
                label = stringResource(R.string.add_tap),
                onClick = onClick,
            )
            SecondaryButton(
                label = stringResource(R.string.add_tap),
                onClick = onClick,
                leadingIcon = painterResource(R.drawable.sample_chevron_start),
            )
            ErrorButton(
                label = stringResource(R.string.reset_taps),
                onClick = {
                    tapCount = 0
                },
                trailingIcon = painterResource(R.drawable.sample_chevron_end),
            )
            AyanButton(
                label = stringResource(R.string.button_gallery_action),
                onClick = onClick,
                tone = AyanButtonTone.Warning,
                style = AyanButtonStyle.Text,
                size = AyanButtonSize.Small,
                leadingIcon = painterResource(R.drawable.sample_chevron_start),
                trailingIcon = painterResource(R.drawable.sample_chevron_end),
            )
            AyanButton(
                label = stringResource(R.string.long_action),
                onClick = onClick,
                modifier = Modifier.fillMaxWidth(),
                tone = AyanButtonTone.Success,
                style = AyanButtonStyle.Outlined,
            )
            PrimaryButton(
                label = stringResource(R.string.loading_example),
                onClick = onClick,
                status = AyanButtonStatus.Loading,
            )
            SecondaryButton(
                label = stringResource(R.string.disabled_example),
                onClick = onClick,
                status = AyanButtonStatus.Disabled,
            )
        }
    }
}
