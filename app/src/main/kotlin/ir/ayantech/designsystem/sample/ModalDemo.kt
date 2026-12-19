package ir.ayantech.designsystem.sample

import android.content.res.Configuration
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import ir.ayantech.designsystem.compose.component.button.Button
import ir.ayantech.designsystem.compose.component.button.ButtonStatus
import ir.ayantech.designsystem.compose.component.modal.ModalSize
import ir.ayantech.designsystem.compose.theme.AyanTheme
import ir.ayantech.designsystem.compose.theme.Typography
import java.util.Locale

@Composable
internal fun ModalDemo(onBack: () -> Unit, bottomSheet: Boolean = false) {
    val state = remember {
        ModalDemoState()
    }
    ModalDemoEnvironment(state) {
        ModalDemoControls(state, onBack, bottomSheet)
        if (state.opened) {
            ModalDemoHost(state, bottomSheet)
        }
    }
}

@Composable
private fun ModalDemoControls(state: ModalDemoState, onBack: () -> Unit, bottomSheet: Boolean) {
    Column(
        modifier = Modifier.fillMaxSize()
            .background(AyanTheme.current.colors.background.default)
            .safeDrawingPadding()
            .verticalScroll(rememberScrollState()).padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        Button(label = stringResource(R.string.modal_demo_back), onClick = onBack)
        val openLabel = if (bottomSheet) {
            R.string.bottom_sheet_demo_open
        } else {
            R.string.modal_demo_open
        }
        Button(label = stringResource(openLabel), onClick = {
            state.opened = true
        })
        Button(label = stringResource(R.string.modal_demo_dark, state.dark.toString()), onClick = {
            state.dark = !state.dark
        })
        Button(label = stringResource(R.string.modal_demo_rtl, state.rtl.toString()), onClick = {
            state.rtl = !state.rtl
        })
        ModalDemoSizeControls(state, bottomSheet)
        ModalDemoContentControls(state)
        if (!bottomSheet) {
            Button(label = stringResource(R.string.modal_demo_outside, state.outside.toString()), onClick = {
                state.outside = !state.outside
            })
        } else {
            Button(label = stringResource(R.string.bottom_sheet_demo_back, state.backDismiss.toString()), onClick = {
                state.backDismiss = !state.backDismiss
            })
        }
        Button(label = stringResource(R.string.modal_demo_status, state.status.toString()), onClick = {
            state.status = ButtonStatus.entries[(state.status.ordinal + 1) % ButtonStatus.entries.size]
        })
    }
}

@Composable
private fun ModalDemoSizeControls(state: ModalDemoState, bottomSheet: Boolean) {
    if (bottomSheet) {
        Button(label = stringResource(R.string.bottom_sheet_demo_height, state.fullHeight.toString()), onClick = {
            state.fullHeight = !state.fullHeight
        })
        Button(label = stringResource(R.string.bottom_sheet_demo_handle, state.handle.toString()), onClick = {
            state.handle = !state.handle
        })
    } else {
        Button(label = stringResource(R.string.modal_demo_size, state.size.toString()), onClick = {
            state.size = ModalSize.entries[(state.size.ordinal + 1) % ModalSize.entries.size]
        })
    }
}

@Composable
private fun ModalDemoContentControls(state: ModalDemoState) {
    Button(label = stringResource(R.string.modal_demo_content, state.body.name), onClick = {
        state.body = ModalDemoBodyType.entries[(state.body.ordinal + 1) % ModalDemoBodyType.entries.size]
    })
    Button(label = stringResource(R.string.modal_demo_header, state.title.toString()), onClick = {
        state.title = !state.title
    })
    Button(label = stringResource(R.string.modal_demo_icon, state.icon.toString()), onClick = {
        state.icon = !state.icon
    })
    Button(label = stringResource(R.string.modal_demo_footer, state.actions.toString()), onClick = {
        state.actions = !state.actions
    })
    Button(label = stringResource(R.string.modal_demo_secondary, state.secondary.toString()), onClick = {
        state.secondary = !state.secondary
    })
    Button(label = stringResource(R.string.modal_demo_timer, state.timer.toString()), onClick = {
        state.timer = !state.timer
    })
    Button(label = stringResource(R.string.modal_demo_vertical, state.vertical.toString()), onClick = {
        state.vertical = !state.vertical
    })
}

@Composable
private fun ModalDemoEnvironment(state: ModalDemoState, content: @Composable () -> Unit) {
    val base = LocalContext.current
    val currentConfiguration = LocalConfiguration.current
    val localizedConfiguration = remember(currentConfiguration, state.rtl) {
        val configuration = Configuration(currentConfiguration)
        configuration.setLocale(Locale.forLanguageTag(if (state.rtl) {
            "fa"
        } else {
            "en"
        }))
        configuration
    }
    val localizedContext = remember(base, localizedConfiguration) {
        base.createConfigurationContext(localizedConfiguration)
    }
    val direction = if (state.rtl) {
        LayoutDirection.Rtl
    } else {
        LayoutDirection.Ltr
    }
    AyanTheme(theme = AyanTheme(darkTheme = state.dark, typography = Typography(SampleFont))) {
        CompositionLocalProvider(
            LocalContext provides localizedContext,
            LocalConfiguration provides localizedConfiguration,
            LocalLayoutDirection provides direction,
            content = content,
        )
    }
}
