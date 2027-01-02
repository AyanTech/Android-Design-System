package ir.ayantech.designsystem.sample

import android.content.Context
import android.content.res.Configuration
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.saveable.rememberSaveableStateHolder
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.core.content.edit
import androidx.core.view.WindowCompat
import ir.ayantech.designsystem.compose.theme.ActionColors
import ir.ayantech.designsystem.compose.theme.PrimaryActionPalette
import java.util.Locale
import ir.ayantech.designsystem.R as DesignSystemResource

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
                updateSystemBars(galleryDark)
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
                                    .edit { putString("language", language) }
                                recreate()
                            },
                        )
                    }

                    SampleScreen.ButtonDemo -> {
                        ButtonDemo(darkTheme = galleryDark, onBack = navigateBack)
                    }

                    SampleScreen.BottomSheetDemo -> {
                        ModalDemo(onBack = navigateBack, bottomSheet = true)
                    }

                    SampleScreen.ModalDemo -> {
                        ModalDemo(onBack = navigateBack)
                    }

                    SampleScreen.TextAreaDemo -> {
                        TextAreaDemo(darkTheme = galleryDark, onBack = navigateBack)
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

internal val SampleFont = FontFamily(
    Font(DesignSystemResource.font.iran_sans_x_fa_num_light, weight = FontWeight.Light),
    Font(DesignSystemResource.font.iran_sans_x_fa_num_regular, weight = FontWeight.Normal),
    Font(DesignSystemResource.font.iran_sans_x_fa_num_medium, weight = FontWeight.Medium),
    Font(DesignSystemResource.font.iran_sans_x_fa_num_bold, weight = FontWeight.Bold),
)

internal val LightSamplePalette = PrimaryActionPalette(
    enabled = ActionColors(Color(0xFF3250B0), Color.White),
    hovered = ActionColors(Color(0xFF294298), Color.White),
    focused = ActionColors(Color(0xFF20357D), Color.White),
    pressed = ActionColors(Color(0xFF294298), Color.White),
    loading = ActionColors(Color(0xFF3250B0), Color.White),
    pressedSubtleContainer = Color(0xFFE9EDFD),
)

internal val DarkSamplePalette = PrimaryActionPalette(
    enabled = ActionColors(Color(0xFFAFBFFF), Color(0xFF151F49)),
    hovered = ActionColors(Color(0xFFC0CCFF), Color(0xFF151F49)),
    focused = ActionColors(Color(0xFFDCE3FF), Color(0xFF151F49)),
    pressed = ActionColors(Color(0xFFC0CCFF), Color(0xFF151F49)),
    loading = ActionColors(Color(0xFFAFBFFF), Color(0xFF151F49)),
    pressedSubtleContainer = Color(0xFF232D56),
)
