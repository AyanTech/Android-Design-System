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
import androidx.compose.runtime.Stable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import ir.ayantech.designsystem.compose.component.button.Button
import ir.ayantech.designsystem.compose.component.button.ButtonStatus
import ir.ayantech.designsystem.compose.component.modal.Modal
import ir.ayantech.designsystem.compose.component.modal.ModalSize
import ir.ayantech.designsystem.compose.theme.AyanTheme
import ir.ayantech.designsystem.compose.theme.Typography
import java.util.Locale

@Composable
internal fun ModalDemo(onBack: () -> Unit) {
    val state = remember {
        ModalDemoState()
    }
    ModalDemoEnvironment(state) {
        ModalDemoControls(state, onBack)
        if (state.opened) {
            Modal(
                onDismissRequest = {
                    state.opened = false
                },
                title = if (state.title) {
                    stringResource(R.string.modal_demo_title)
                } else {
                    null
                },
                leadingIcon = if (state.icon) {
                    painterResource(R.drawable.sample_text_area_info)
                } else {
                    null
                },
                size = state.size,
                dismissOnClickOutside = state.outside,
                footer = if (state.actions) {
                    {
                        ModalDemoFooter(state.vertical, state.secondary, state.timer, state.status) {
                            state.opened = false
                        }
                    }
                } else {
                    null
                },
            ) {
                ModalDemoBody(state.body)
            }
        }
    }
}

@Stable
private class ModalDemoState {
    var dark by mutableStateOf(false)

    var rtl by mutableStateOf(false)

    var opened by mutableStateOf(false)

    var body by mutableStateOf(ModalDemoBodyType.ShortText)

    var title by mutableStateOf(true)

    var icon by mutableStateOf(false)

    var secondary by mutableStateOf(true)

    var timer by mutableStateOf(false)

    var actions by mutableStateOf(true)

    var vertical by mutableStateOf(false)

    var outside by mutableStateOf(true)

    var status by mutableStateOf(ButtonStatus.Ready)

    var size by mutableStateOf(ModalSize.ExtraSmall)
}

@Composable
private fun ModalDemoControls(state: ModalDemoState, onBack: () -> Unit) {
    Column(
        modifier = Modifier.fillMaxSize()
            .background(AyanTheme.current.colors.background.default)
            .safeDrawingPadding()
            .verticalScroll(rememberScrollState()).padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        Button(label = stringResource(R.string.modal_demo_back), onClick = onBack)
        Button(label = stringResource(R.string.modal_demo_open), onClick = {
            state.opened = true
        })
        Button(label = stringResource(R.string.modal_demo_dark, state.dark.toString()), onClick = {
            state.dark = !state.dark
        })
        Button(label = stringResource(R.string.modal_demo_rtl, state.rtl.toString()), onClick = {
            state.rtl = !state.rtl
        })
        Button(label = stringResource(R.string.modal_demo_size, state.size.toString()), onClick = {
            state.size = ModalSize.entries[(state.size.ordinal + 1) % ModalSize.entries.size]
        })
        ModalDemoContentControls(state)
        Button(label = stringResource(R.string.modal_demo_outside, state.outside.toString()), onClick = {
            state.outside = !state.outside
        })
        Button(label = stringResource(R.string.modal_demo_status, state.status.toString()), onClick = {
            state.status = ButtonStatus.entries[(state.status.ordinal + 1) % ButtonStatus.entries.size]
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
