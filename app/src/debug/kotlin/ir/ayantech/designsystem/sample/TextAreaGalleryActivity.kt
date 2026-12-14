package ir.ayantech.designsystem.sample

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import androidx.core.view.WindowCompat
import ir.ayantech.designsystem.compose.component.button.Button
import ir.ayantech.designsystem.compose.component.button.ButtonSize
import ir.ayantech.designsystem.compose.component.button.ButtonStyle

class TextAreaGalleryActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val stateName = intent.getStringExtra("state")
        val state = TextAreaGalleryState.entries.firstOrNull { candidate ->
            candidate.name == stateName
        } ?: TextAreaGalleryState.Default
        val initialDark = intent.getBooleanExtra("dark", false)
        val initialPersian = intent.getBooleanExtra("persian", true)
        val filled = intent.getBooleanExtra("filled", false)
        setContent {
            var dark by rememberSaveable {
                mutableStateOf(initialDark)
            }
            var persian by rememberSaveable {
                mutableStateOf(initialPersian)
            }
            var width by rememberSaveable {
                mutableStateOf(TextAreaGalleryWidth.Design)
            }
            SideEffect {
                val controller = WindowCompat.getInsetsController(window, window.decorView)
                controller.isAppearanceLightStatusBars = !dark
                controller.isAppearanceLightNavigationBars = !dark
            }
            ButtonGalleryLocale(persian = persian) {
                TextAreaSpecimen(state = state, filled = filled, dark = dark, width = width.dp) {
                    FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        TextAreaGalleryOption(stringResource(R.string.gallery_mode_light), !dark) {
                            dark = false
                        }
                        TextAreaGalleryOption(stringResource(R.string.gallery_mode_dark), dark) {
                            dark = true
                        }
                    }
                    FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        TextAreaGalleryOption(stringResource(R.string.text_area_gallery_ltr), !persian) {
                            persian = false
                        }
                        TextAreaGalleryOption(stringResource(R.string.text_area_gallery_rtl), persian) {
                            persian = true
                        }
                    }
                    GalleryLabel(text = stringResource(R.string.text_area_gallery_width))
                    FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        for (option in TextAreaGalleryWidth.entries) {
                            val label = if (option.dp == null) {
                                stringResource(R.string.text_area_gallery_full_width)
                            } else {
                                stringResource(R.string.text_area_gallery_width_dp, option.dp.value.toInt())
                            }
                            TextAreaGalleryOption(label, width == option) {
                                width = option
                            }
                        }
                    }
                    GalleryLabel(text = stringResource(R.string.text_area_gallery_size_note))
                }
            }
        }
    }
}

private enum class TextAreaGalleryWidth(val dp: Dp?) {
    Compact(320.dp),
    Design(383.dp),
    Full(null),
}

@Composable
private fun TextAreaGalleryOption(label: String, isSelected: Boolean, onClick: () -> Unit) {
    Button(
        label = label,
        onClick = onClick,
        modifier = Modifier.semantics {
            selected = isSelected
        },
        style = if (isSelected) {
            ButtonStyle.Filled
        } else {
            ButtonStyle.Outlined
        },
        size = ButtonSize.Small,
    )
}
