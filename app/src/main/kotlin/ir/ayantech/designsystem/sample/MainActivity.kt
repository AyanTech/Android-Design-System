package ir.ayantech.designsystem.sample

import android.content.Context
import android.content.res.Configuration
import android.os.Bundle
import java.util.Locale
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.BasicText
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.saveable.rememberSaveableStateHolder
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.core.view.WindowCompat
import ir.ayantech.designsystem.compose.theme.AyanActionColors
import ir.ayantech.designsystem.compose.theme.AyanActionPaletteSet
import ir.ayantech.designsystem.compose.theme.AyanActionPalettes
import ir.ayantech.designsystem.compose.theme.AyanPrimaryActionPalette
import ir.ayantech.designsystem.compose.theme.AyanTheme
import ir.ayantech.designsystem.compose.theme.AyanTypography

class MainActivity : ComponentActivity() {
    override fun attachBaseContext(newBase: Context) {
        val language = newBase.getSharedPreferences("sample_settings", Context.MODE_PRIVATE)
            .getString("language", null)
        val localizedContext = if (language == null) {
            newBase
        } else {
            val locale = Locale.forLanguageTag(language)
            val configuration = Configuration(newBase.resources.configuration)
            configuration.setLocale(locale)
            configuration.setLayoutDirection(locale)
            newBase.createConfigurationContext(configuration)
        }
        super.attachBaseContext(localizedContext)
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            var screen by rememberSaveable {
                mutableStateOf(SampleScreen.Foundations)
            }
            var galleryMode by rememberSaveable {
                mutableStateOf(GalleryMode.System)
            }
            val systemDark = isSystemInDarkTheme()
            val galleryDark = when (galleryMode) {
                GalleryMode.System -> {
                    systemDark
                }

                GalleryMode.Light -> {
                    false
                }

                GalleryMode.Dark -> {
                    true
                }
            }
            val screenState = rememberSaveableStateHolder()
            val navigateBack = {
                screen = SampleScreen.Foundations
            }
            BackHandler(enabled = screen != SampleScreen.Foundations, onBack = navigateBack)
            SideEffect {
                updateSystemBars(if (screen == SampleScreen.ButtonDemo) systemDark else galleryDark)
            }
            screenState.SaveableStateProvider(screen.name) {
                when (screen) {
                    SampleScreen.Foundations -> {
                        ThemeGallery(
                            fontFamily = SampleFont,
                            lightBrand = LightSamplePalette,
                            darkBrand = DarkSamplePalette,
                            mode = galleryMode,
                            darkTheme = galleryDark,
                            onModeChanged = { selectedMode ->
                                galleryMode = selectedMode
                            },
                            onOpenScreen = { selectedScreen ->
                                screen = selectedScreen
                            },
                        )
                    }

                    SampleScreen.Colors, SampleScreen.Typography, SampleScreen.TextFields -> {
                        ThemeSamplesScreen(
                            screen = screen,
                            darkTheme = galleryDark,
                            onBack = navigateBack,
                            mode = galleryMode,
                            onModeChanged = { selectedMode ->
                                galleryMode = selectedMode
                            },
                            onLanguageChanged = { language ->
                                getSharedPreferences("sample_settings", Context.MODE_PRIVATE)
                                    .edit().putString("language", language).apply()
                                recreate()
                            },
                        )
                    }

                    SampleScreen.ButtonDemo -> {
                        ButtonDemo()
                    }
                }
            }
        }
    }

    private fun updateSystemBars(darkTheme: Boolean) {
        val controller = WindowCompat.getInsetsController(window, window.decorView)
        controller.isAppearanceLightStatusBars = !darkTheme
        controller.isAppearanceLightNavigationBars = !darkTheme
    }
}

@Composable
private fun ButtonDemo() {
    val darkTheme = isSystemInDarkTheme()
    var tapCount by rememberSaveable {
        mutableIntStateOf(0)
    }

    var useBrandPalette by rememberSaveable {
        mutableStateOf(false)
    }
    val chevron = painterResource(R.drawable.sample_chevron_end)

    val theme = remember(darkTheme, useBrandPalette) {
        AyanTheme(
            darkTheme = darkTheme,
            typography = AyanTypography(SampleFont),
            actionPalettes = if (useBrandPalette) {
                AyanActionPalettes(
                    primary = AyanActionPaletteSet(light = LightSamplePalette, dark = DarkSamplePalette),
                )
            } else {
                AyanActionPalettes()
            },
        )
    }
    AyanTheme(theme = theme) {
        val colors = theme.colors
        Column(
            modifier = Modifier
                .fillMaxSize()
                .background(colors.palette.neutral01)
                .safeDrawingPadding()
                .verticalScroll(rememberScrollState())
                .padding(AyanTheme.spacing.space2XLarge),
            verticalArrangement = Arrangement.spacedBy(AyanTheme.spacing.spaceXLarge),
        ) {
            BasicText(
                text = stringResource(R.string.app_name),
                style = AyanTheme.typography.text1Bold.copy(color = colors.palette.neutral10),
            )
            BasicText(
                text = stringResource(R.string.tap_count, tapCount),
                style = AyanTheme.typography.text3Regular.copy(color = colors.palette.neutral10),
            )
        }
    }
}

internal val SampleFont = FontFamily(
    Font(R.font.iran_sans_x_fa_num_light, weight = FontWeight.Light),
    Font(R.font.iran_sans_x_fa_num_regular, weight = FontWeight.Normal),
    Font(R.font.iran_sans_x_fa_num_medium, weight = FontWeight.Medium),
    Font(R.font.iran_sans_x_fa_num_bold, weight = FontWeight.Bold),
)

private val LightSamplePalette = AyanPrimaryActionPalette(
    enabled = AyanActionColors(Color(0xFF3250B0), Color.White),
    hovered = AyanActionColors(Color(0xFF294298), Color.White),
    focused = AyanActionColors(Color(0xFF20357D), Color.White),
    pressed = AyanActionColors(Color(0xFF294298), Color.White),
    loading = AyanActionColors(Color(0xFF3250B0), Color.White),
    pressedSubtleContainer = Color(0xFFE9EDFD),
)

private val DarkSamplePalette = AyanPrimaryActionPalette(
    enabled = AyanActionColors(Color(0xFFAFBFFF), Color(0xFF151F49)),
    hovered = AyanActionColors(Color(0xFFC0CCFF), Color(0xFF151F49)),
    focused = AyanActionColors(Color(0xFFDCE3FF), Color(0xFF151F49)),
    pressed = AyanActionColors(Color(0xFFC0CCFF), Color(0xFF151F49)),
    loading = AyanActionColors(Color(0xFFAFBFFF), Color(0xFF151F49)),
    pressedSubtleContainer = Color(0xFF232D56),
)
