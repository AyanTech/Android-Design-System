package ir.ayantech.designsystem.sample

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.BasicText
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.selected
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import ir.ayantech.designsystem.compose.component.button.AyanButton
import ir.ayantech.designsystem.compose.component.button.AyanButtonSize
import ir.ayantech.designsystem.compose.component.button.AyanButtonStyle
import ir.ayantech.designsystem.compose.component.platefield.CarPlateField
import ir.ayantech.designsystem.compose.component.platefield.CarPlateValue
import ir.ayantech.designsystem.compose.component.platefield.MotorcyclePlateField
import ir.ayantech.designsystem.compose.component.platefield.MotorcyclePlateValue
import ir.ayantech.designsystem.compose.component.platefield.PlateFieldSpecimen
import ir.ayantech.designsystem.compose.component.textfield.TextFieldSize
import ir.ayantech.designsystem.compose.component.textfield.TextFieldSpecimenState
import ir.ayantech.designsystem.compose.component.textfield.TextFieldStyle
import ir.ayantech.designsystem.compose.theme.AyanTheme
import ir.ayantech.designsystem.compose.theme.AyanTypography

private val specimenLabels = mapOf(
    TextFieldSpecimenState.Default to R.string.plate_gallery_default,
    TextFieldSpecimenState.Hovered to R.string.plate_gallery_hovered,
    TextFieldSpecimenState.FocusedEmpty to R.string.plate_gallery_focused_empty,
    TextFieldSpecimenState.FocusedPopulated to R.string.plate_gallery_focused_populated,
    TextFieldSpecimenState.Disabled to R.string.plate_gallery_disabled,
    TextFieldSpecimenState.ReadOnly to R.string.plate_gallery_read_only,
    TextFieldSpecimenState.Error to R.string.plate_gallery_error,
    TextFieldSpecimenState.Success to R.string.plate_gallery_success,
)

@Composable
internal fun PlateFieldsGallery(
    initialPersian: Boolean,
    initialDark: Boolean = false,
    initialStyle: TextFieldStyle = TextFieldStyle.Filled,
    onThemeChanged: (Boolean) -> Unit = {},
) {
    var persian by rememberSaveable {
        mutableStateOf(initialPersian)
    }
    var dark by rememberSaveable {
        mutableStateOf(initialDark)
    }
    var size by rememberSaveable {
        mutableStateOf(TextFieldSize.Medium)
    }
    var style by rememberSaveable {
        mutableStateOf(initialStyle)
    }
    var showHelper by rememberSaveable {
        mutableStateOf(true)
    }
    SideEffect {
        onThemeChanged.invoke(dark)
    }
    val theme = remember(dark) {
        AyanTheme(darkTheme = dark, typography = AyanTypography(SampleFont))
    }
    ButtonGalleryLocale(persian) {
        AyanTheme(theme = theme) {
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(theme.colors.background.alt)
                    .safeDrawingPadding()
                    .imePadding(),
                contentAlignment = Alignment.TopCenter,
            ) {
                Column(
                    modifier = Modifier
                        .widthIn(max = 480.dp)
                        .fillMaxWidth()
                        .verticalScroll(rememberScrollState())
                        .padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    BasicText(
                        text = stringResource(R.string.plate_gallery_title),
                        style = AyanTheme.typography.text4Bold.copy(color = AyanTheme.colors.text.gray3),
                    )
                    FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        PlateGalleryOption("English", !persian) {
                            persian = false
                        }
                        PlateGalleryOption("فارسی", persian) {
                            persian = true
                        }
                        PlateGalleryOption(stringResource(R.string.plate_gallery_light), !dark) {
                            dark = false
                        }
                        PlateGalleryOption(stringResource(R.string.plate_gallery_dark), dark) {
                            dark = true
                        }
                    }
                    FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        for ((index, fieldSize) in TextFieldSize.entries.withIndex()) {
                            val sizeLabel = stringResource(R.string.plate_gallery_size, 40 + index * 8)
                            PlateGalleryOption(sizeLabel, size == fieldSize) {
                                size = fieldSize
                            }
                        }
                    }
                    FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                        PlateGalleryOption(stringResource(R.string.plate_gallery_filled), style == TextFieldStyle.Filled) {
                            style = TextFieldStyle.Filled
                        }
                        PlateGalleryOption(stringResource(R.string.plate_gallery_outlined), style == TextFieldStyle.Outlined) {
                            style = TextFieldStyle.Outlined
                        }
                        PlateGalleryOption(stringResource(R.string.plate_gallery_helper), showHelper) {
                            showHelper = !showHelper
                        }
                    }
                    InteractivePlateFields(size, style, showHelper)
                    for ((appearance, label) in specimenLabels) {
                        val helperText = if (showHelper) {
                            stringResource(
                                when (appearance) {
                                    TextFieldSpecimenState.Error -> {
                                        R.string.plate_gallery_invalid_plate
                                    }

                                    TextFieldSpecimenState.Success -> {
                                        R.string.plate_gallery_valid_plate
                                    }

                                    else -> {
                                        R.string.plate_gallery_example_helper
                                    }
                                },
                            )
                        } else {
                            null
                        }
                        BasicText(
                            text = stringResource(label),
                            style = AyanTheme.typography.text7Bold.copy(color = AyanTheme.colors.text.gray3),
                        )
                        PlateFieldSpecimen(appearance, size, style, helperText = helperText)
                        PlateFieldSpecimen(appearance, size, style, helperText = helperText, motorcycle = true)
                    }
                }
            }
        }
    }
}

@Composable
private fun InteractivePlateFields(size: TextFieldSize, style: TextFieldStyle, showHelper: Boolean) {
    var carPrefix by rememberSaveable {
        mutableStateOf("")
    }
    var carLetter by rememberSaveable {
        mutableStateOf("")
    }
    var carSerial by rememberSaveable {
        mutableStateOf("")
    }
    var carRegion by rememberSaveable {
        mutableStateOf("")
    }
    var motorcyclePrefix by rememberSaveable {
        mutableStateOf("")
    }
    var motorcycleSerial by rememberSaveable {
        mutableStateOf("")
    }
    val textStyle = AyanTheme.typography.text7Bold.copy(color = AyanTheme.colors.text.gray3)
    val carHelper = if (showHelper) {
        stringResource(R.string.plate_gallery_car_helper)
    } else {
        null
    }
    val motorcycleHelper = if (showHelper) {
        stringResource(R.string.plate_gallery_motorcycle_helper)
    } else {
        null
    }
    BasicText(text = stringResource(R.string.plate_gallery_car), style = textStyle)
    CarPlateField(
        value = CarPlateValue(carPrefix, carLetter, carSerial, carRegion),
        onValueChange = { plate ->
            carPrefix = plate.prefix
            carLetter = plate.letter
            carSerial = plate.serial
            carRegion = plate.region
        },
        letterOptions = listOf("الف", "ب", "ج", "د", "س", "م"),
        size = size,
        style = style,
        helperText = carHelper,
    )
    BasicText(text = stringResource(R.string.plate_gallery_motorcycle), style = textStyle)
    MotorcyclePlateField(
        value = MotorcyclePlateValue(motorcyclePrefix, motorcycleSerial),
        onValueChange = { plate ->
            motorcyclePrefix = plate.prefix
            motorcycleSerial = plate.serial
        },
        size = size,
        style = style,
        helperText = motorcycleHelper,
    )
}

@Composable
private fun PlateGalleryOption(label: String, isSelected: Boolean, onClick: () -> Unit) {
    val style = if (isSelected) {
        AyanButtonStyle.Filled
    } else {
        AyanButtonStyle.Outlined
    }
    AyanButton(
        modifier = Modifier.semantics {
            selected = isSelected
        },
        label = label,
        onClick = onClick,
        style = style,
        size = AyanButtonSize.Small,
    )
}

@Preview(name = "Plates · Light", locale = "fa", widthDp = 472, heightDp = 2200)
@Composable
private fun PlateFieldsLightPreview() {
    PlateFieldsGallery(initialPersian = true)
}

@Preview(name = "Plates · Dark", locale = "fa", widthDp = 472, heightDp = 2200)
@Composable
private fun PlateFieldsDarkPreview() {
    PlateFieldsGallery(initialPersian = true, initialDark = true, initialStyle = TextFieldStyle.Outlined)
}

@Preview(name = "Plates · Large text", locale = "fa", widthDp = 320, heightDp = 840, fontScale = 1.8f)
@Composable
private fun PlateFieldsLargeTextPreview() {
    PlateFieldsGallery(initialPersian = true)
}
