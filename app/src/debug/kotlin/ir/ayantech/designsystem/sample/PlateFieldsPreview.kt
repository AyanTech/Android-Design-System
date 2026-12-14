package ir.ayantech.designsystem.sample

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.BasicText
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import ir.ayantech.designsystem.compose.component.platefield.PlateFieldSpecimen
import ir.ayantech.designsystem.compose.component.textfield.TextFieldSize
import ir.ayantech.designsystem.compose.component.textfield.TextFieldSpecimenState
import ir.ayantech.designsystem.compose.component.textfield.TextFieldStyle
import ir.ayantech.designsystem.compose.theme.AyanTheme
import ir.ayantech.designsystem.compose.theme.AyanTypography

@Preview(name = "Car plates – Light", locale = "fa", widthDp = 390, heightDp = 4000, fontScale = 1.0f)
@Composable
private fun CarPlateFieldsLightPreview() {
    PlateFieldMatrix(motorcycle = false, persian = true, darkTheme = false)
}

@Preview(name = "Car plates – Dark", locale = "fa", widthDp = 390, heightDp = 4000, fontScale = 1.0f)
@Composable
private fun CarPlateFieldsDarkPreview() {
    PlateFieldMatrix(motorcycle = false, persian = true, darkTheme = true)
}

@Preview(name = "Car plates – LargeText", locale = "fa", widthDp = 320, heightDp = 800, fontScale = 1.8f)
@Composable
private fun CarPlateFieldsLargeTextPreview() {
    PlateFieldMatrix(motorcycle = false, persian = true, darkTheme = false)
}

@Preview(name = "Motorcycle plates – Light", locale = "fa", widthDp = 390, heightDp = 4000, fontScale = 1.0f)
@Composable
private fun MotorcyclePlateFieldsLightPreview() {
    PlateFieldMatrix(motorcycle = true, persian = true, darkTheme = false)
}

@Preview(name = "Motorcycle plates – Dark", locale = "fa", widthDp = 390, heightDp = 4000, fontScale = 1.0f)
@Composable
private fun MotorcyclePlateFieldsDarkPreview() {
    PlateFieldMatrix(motorcycle = true, persian = true, darkTheme = true)
}

@Preview(name = "Motorcycle plates – LargeText", locale = "fa", widthDp = 320, heightDp = 800, fontScale = 1.8f)
@Composable
private fun MotorcyclePlateFieldsLargeTextPreview() {
    PlateFieldMatrix(motorcycle = true, persian = true, darkTheme = false)
}

@Composable
private fun PlateFieldMatrix(motorcycle: Boolean, persian: Boolean, darkTheme: Boolean) {
    val theme = remember(darkTheme) {
        AyanTheme(darkTheme = darkTheme, typography = AyanTypography(SampleFont))
    }
    ButtonGalleryLocale(persian) {
        AyanTheme(theme = theme) {
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .background(theme.colors.background.alt)
                    .verticalScroll(rememberScrollState())
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                for (size in TextFieldSize.entries) {
                    for (style in TextFieldStyle.entries) {
                        BasicText(
                            text = "${size.name} · ${style.name}",
                            style = theme.typography.text7Bold.copy(color = theme.colors.text.gray3),
                        )
                        for (appearance in TextFieldSpecimenState.entries) {
                            val label = when (appearance) {
                                TextFieldSpecimenState.Default -> {
                                    R.string.plate_gallery_default
                                }
                                TextFieldSpecimenState.Hovered -> {
                                    R.string.plate_gallery_hovered
                                }
                                TextFieldSpecimenState.FocusedEmpty -> {
                                    R.string.plate_gallery_focused_empty
                                }
                                TextFieldSpecimenState.FocusedPopulated -> {
                                    R.string.plate_gallery_focused_populated
                                }
                                TextFieldSpecimenState.Disabled -> {
                                    R.string.plate_gallery_disabled
                                }
                                TextFieldSpecimenState.ReadOnly -> {
                                    R.string.plate_gallery_read_only
                                }
                                TextFieldSpecimenState.Error -> {
                                    R.string.plate_gallery_error
                                }
                                TextFieldSpecimenState.Success -> {
                                    R.string.plate_gallery_success
                                }
                            }
                            BasicText(
                                text = stringResource(label),
                                style = theme.typography.text7Bold.copy(color = theme.colors.text.gray3),
                            )
                            val helper = when (appearance) {
                                TextFieldSpecimenState.Error -> {
                                    R.string.plate_gallery_invalid_plate
                                }
                                TextFieldSpecimenState.Success -> {
                                    R.string.plate_gallery_valid_plate
                                }
                                else -> {
                                    R.string.plate_gallery_example_helper
                                }
                            }
                            PlateFieldSpecimen(
                                appearance = appearance,
                                size = size,
                                style = style,
                                helperText = stringResource(helper),
                                motorcycle = motorcycle,
                            )
                        }
                    }
                }
            }
        }
    }
}
