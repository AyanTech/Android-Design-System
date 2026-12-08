package ir.ayantech.designsystem.sample

import android.content.res.Configuration
import android.os.Bundle
import android.view.View
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicText
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import androidx.core.view.WindowCompat
import ir.ayantech.designsystem.compose.component.button.AyanButtonSpecimenState
import ir.ayantech.designsystem.compose.component.button.AyanButtonTone
import ir.ayantech.designsystem.compose.component.fab.AyanFabTone
import ir.ayantech.designsystem.compose.theme.AyanTheme
import ir.ayantech.designsystem.compose.theme.AyanTypography
import java.util.Locale

class ButtonGalleryActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            var dark by rememberSaveable {
                mutableStateOf(false)
            }
            SideEffect {
                val controller = WindowCompat.getInsetsController(window, window.decorView)
                controller.isAppearanceLightStatusBars = !dark
                controller.isAppearanceLightNavigationBars = !dark
            }
            val systemPersian = LocalConfiguration.current.layoutDirection == View.LAYOUT_DIRECTION_RTL
            var persian by rememberSaveable {
                mutableStateOf(systemPersian)
            }
            ButtonGalleryLocale(persian) {
                ButtonGallery(
                    dark = dark,
                    persian = persian,
                    onModeChanged = { selected ->
                        dark = selected
                    },
                    onLanguageChanged = { selected ->
                        persian = selected
                    },
                )
            }
        }
    }
}

@Composable
internal fun ButtonGalleryLocale(persian: Boolean, content: @Composable () -> Unit) {
    val context = LocalContext.current
    val currentConfiguration = LocalConfiguration.current
    val configuration = remember(currentConfiguration, persian) {
        Configuration(currentConfiguration).apply {
            setLocale(Locale.forLanguageTag(if (persian) "fa" else "en"))
        }
    }
    val localizedContext = remember(context, configuration) {
        context.createConfigurationContext(configuration)
    }
    val direction = if (persian) {
        LayoutDirection.Rtl
    } else {
        LayoutDirection.Ltr
    }
    CompositionLocalProvider(
        LocalConfiguration provides configuration,
        LocalContext provides localizedContext,
        LocalLayoutDirection provides direction,
        content = content,
    )
}

private enum class ButtonGalleryComponent(val label: Int) {
    Text(R.string.button_gallery_text_buttons),
    Icon(R.string.button_gallery_icon_buttons),
    Fab(R.string.button_gallery_fab),
}

@Composable
private fun ButtonGallery(
    dark: Boolean,
    persian: Boolean,
    onModeChanged: (Boolean) -> Unit,
    onLanguageChanged: (Boolean) -> Unit,
) {
    var tone by rememberSaveable {
        mutableStateOf(AyanButtonTone.Primary)
    }
    var state by rememberSaveable {
        mutableStateOf(AyanButtonSpecimenState.Enabled)
    }
    var component by rememberSaveable {
        mutableStateOf(ButtonGalleryComponent.Text)
    }
    var fabTone by rememberSaveable {
        mutableStateOf(AyanFabTone.Primary)
    }
    var fabState by rememberSaveable {
        mutableStateOf(AyanButtonSpecimenState.Enabled)
    }
    var tapCount by rememberSaveable {
        mutableIntStateOf(0)
    }
    val theme = remember(dark) {
        AyanTheme(darkTheme = dark, typography = AyanTypography(SampleFont))
    }
    AyanTheme(theme = theme) {
        Column(
            modifier = Modifier.fillMaxSize()
                .background(theme.colors.background.default)
                .safeDrawingPadding()
                .verticalScroll(rememberScrollState())
                .padding(6.dp),
            verticalArrangement = Arrangement.spacedBy(4.dp),
        ) {
            BasicText(
                text = stringResource(R.string.tap_count, tapCount),
                style = theme.typography.text8Bold.copy(color = theme.colors.text.gray1),
            )
            ButtonGalleryOptions(
                options = listOf(false, true),
                selected = dark,
                label = { option ->
                    val label = if (option) {
                        R.string.gallery_mode_dark
                    } else {
                        R.string.gallery_mode_light
                    }
                    stringResource(label)
                },
                onSelected = onModeChanged,
            )
            ButtonGalleryOptions(
                options = listOf(false, true),
                selected = persian,
                label = { option ->
                    val label = if (option) {
                        R.string.button_gallery_persian
                    } else {
                        R.string.button_gallery_english
                    }
                    stringResource(label)
                },
                onSelected = onLanguageChanged,
            )
            ButtonGalleryOptions(
                options = ButtonGalleryComponent.entries,
                selected = component,
                label = { option ->
                    stringResource(option.label)
                },
                onSelected = { selected ->
                    component = selected
                },
            )
            val onClick = {
                tapCount += 1
            }
            if (component == ButtonGalleryComponent.Fab) {
                ButtonGalleryOptions(
                    options = AyanFabTone.entries,
                    selected = fabTone,
                    label = { option ->
                        stringResource(option.galleryLabel())
                    },
                    onSelected = { selected ->
                        fabTone = selected
                    },
                )
                ButtonGalleryOptions(
                    options = fabGalleryStates,
                    selected = fabState,
                    label = { option ->
                        stringResource(option.galleryLabel())
                    },
                    onSelected = { selected ->
                        fabState = selected
                    },
                )
                FabMatrix(tone = fabTone, state = fabState, onClick = onClick)
            } else {
                ButtonGalleryOptions(
                    options = AyanButtonTone.entries,
                    selected = tone,
                    label = { option ->
                        stringResource(option.galleryLabel())
                    },
                    onSelected = { selected ->
                        tone = selected
                    },
                )
                ButtonGalleryOptions(
                    options = AyanButtonSpecimenState.entries,
                    selected = state,
                    label = { option ->
                        stringResource(option.galleryLabel())
                    },
                    onSelected = { selected ->
                        state = selected
                    },
                )
                if (component == ButtonGalleryComponent.Icon) {
                    IconButtonMatrix(tone = tone, state = state, onClick = onClick)
                } else {
                    ButtonMatrix(tone = tone, state = state, onClick = onClick)
                }
            }
        }
    }
}

@Composable
private fun <T> ButtonGalleryOptions(
    options: List<T>,
    selected: T,
    label: @Composable (T) -> String,
    onSelected: (T) -> Unit,
) {
    val theme = AyanTheme.current
    FlowRow(
        modifier = Modifier.selectableGroup(),
        horizontalArrangement = Arrangement.spacedBy(4.dp),
    ) {
        for (option in options) {
            val active = option == selected
            val background = if (active) {
                theme.colors.palette.neutral03
            } else {
                theme.colors.background.default
            }
            Column(
                modifier = Modifier.heightIn(min = 48.dp)
                    .background(background, RoundedCornerShape(theme.radius.radiusMedium))
                    .selectable(selected = active, role = Role.RadioButton, onClick = {
                        onSelected(option)
                    })
                    .padding(horizontal = 8.dp),
                verticalArrangement = Arrangement.Center,
            ) {
                BasicText(
                    text = label(option),
                    style = theme.typography.text11Bold.copy(color = theme.colors.text.gray1),
                )
            }
        }
    }
}
