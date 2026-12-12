package ir.ayantech.designsystem.compose.internal.platefield

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.IntrinsicSize
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.unit.dp
import ir.ayantech.designsystem.R
import ir.ayantech.designsystem.compose.component.platefield.CarPlateValue
import ir.ayantech.designsystem.compose.component.platefield.MotorcyclePlateValue
import ir.ayantech.designsystem.compose.component.textfield.TextFieldMode
import ir.ayantech.designsystem.compose.component.textfield.TextFieldSize
import ir.ayantech.designsystem.compose.component.textfield.TextFieldStatus
import ir.ayantech.designsystem.compose.component.textfield.TextFieldStyle
import ir.ayantech.designsystem.compose.theme.AyanTheme

@Composable
internal fun CarPlateFieldContent(
    value: CarPlateValue,
    onValueChange: (CarPlateValue) -> Unit,
    letterOptions: List<String>,
    size: TextFieldSize,
    style: TextFieldStyle,
    mode: TextFieldMode,
    status: TextFieldStatus,
    helperText: String?,
    modifier: Modifier = Modifier,
) {
    val minimumWidths = carPlateMinimumWidths()
    PlateFieldLayout(
        size, style, mode, status, helperText, modifier,
    ) { groupHovered ->
        if (mode == TextFieldMode.ReadOnly) {
            Row(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight()
                    .padding(horizontal = AyanTheme.spacing.spaceMedium),
                horizontalArrangement = Arrangement.spacedBy(
                    AyanTheme.spacing.space6XLarge,
                    Alignment.CenterHorizontally,
                ),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                CarPlateMainSegments(
                    value,
                    onValueChange,
                    letterOptions,
                    style,
                    mode,
                    status,
                    groupHovered,
                    minimumWidths,
                )
            }
        } else {
            CarPlateInputRow(modifier = Modifier.weight(1f).fillMaxHeight()) {
                CarPlateMainSegments(
                    value, onValueChange, letterOptions, style, mode, status,
                    groupHovered, minimumWidths,
                )
                PlateDash(mode)
                CarPlateRegionSegment(
                    value, onValueChange, style, mode, status, groupHovered,
                    Modifier.width(minimumWidths.region).fillMaxHeight(),
                )
            }
        }
        if (mode == TextFieldMode.ReadOnly) {
            CarPlateRegionSegment(
                value, onValueChange, style, mode, status, groupHovered,
                Modifier.widthIn(min = 40.dp).width(IntrinsicSize.Min).fillMaxHeight(),
            )
        }
    }
}

@Composable
private fun CarPlateRegionSegment(
    value: CarPlateValue,
    onValueChange: (CarPlateValue) -> Unit,
    style: TextFieldStyle,
    mode: TextFieldMode,
    status: TextFieldStatus,
    groupHovered: Boolean,
    modifier: Modifier,
) {
    PlateDigitSegment(
        value = value.region,
        onValueChange = { region ->
            onValueChange.invoke(value.copy(region = region))
        },
        label = stringResource(R.string.ayan_plate_car_region),
        digits = CAR_PLATE_REGION_LENGTH,
        style = style,
        mode = mode,
        status = status,
        imeAction = ImeAction.Done,
        modifier = modifier,
        showRegion = true,
        groupHovered = groupHovered,
    )
}

@Composable
internal fun MotorcyclePlateFieldContent(
    value: MotorcyclePlateValue,
    onValueChange: (MotorcyclePlateValue) -> Unit,
    size: TextFieldSize,
    style: TextFieldStyle,
    mode: TextFieldMode,
    status: TextFieldStatus,
    helperText: String?,
    modifier: Modifier = Modifier,
) {
    PlateFieldLayout(
        size, style, mode, status, helperText, modifier,
    ) { groupHovered ->
        Row(
            modifier = Modifier.weight(1f).fillMaxHeight().padding(
                horizontal = if (mode == TextFieldMode.ReadOnly) {
                    AyanTheme.spacing.spaceMedium
                } else {
                    AyanTheme.spacing.spaceNone
                },
            ),
            horizontalArrangement = Arrangement.spacedBy(
                if (mode == TextFieldMode.ReadOnly) {
                    AyanTheme.spacing.spaceNone
                } else {
                    AyanTheme.spacing.spaceSmall
                },
            ),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            PlateDigitSegment(
                value = value.prefix,
                onValueChange = { prefix ->
                    onValueChange.invoke(value.copy(prefix = prefix))
                },
                label = stringResource(R.string.ayan_plate_motorcycle_prefix),
                digits = MOTORCYCLE_PLATE_PREFIX_LENGTH,
                style = style,
                mode = mode,
                status = status,
                imeAction = ImeAction.Next,
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight(),
                groupHovered = groupHovered,
                horizontalPadding = AyanTheme.spacing.spaceMedium,
            )
            if (mode == TextFieldMode.ReadOnly) {
                Box(
                    modifier = Modifier.width(AyanTheme.spacing.spaceMedium).fillMaxHeight(),
                    contentAlignment = Alignment.Center,
                ) {
                    VerticalDivider(
                        modifier = Modifier.fillMaxHeight(),
                        thickness = 1.dp,
                        color = AyanTheme.colors.border.gray1,
                    )
                }
            }
            PlateDigitSegment(
                value = value.serial,
                onValueChange = { serial ->
                    onValueChange.invoke(value.copy(serial = serial))
                },
                label = stringResource(R.string.ayan_plate_motorcycle_serial),
                digits = MOTORCYCLE_PLATE_SERIAL_LENGTH,
                style = style,
                mode = mode,
                status = status,
                imeAction = ImeAction.Done,
                groupHovered = groupHovered,
                readOnlyTextStyle = AyanTheme.typography.text10Bold,
                horizontalPadding = AyanTheme.spacing.spaceMedium,
                modifier = Modifier
                    .weight(1f)
                    .fillMaxHeight(),
            )
        }
    }
}

@Composable
private fun CarPlateMainSegments(
    value: CarPlateValue,
    onValueChange: (CarPlateValue) -> Unit,
    letterOptions: List<String>,
    style: TextFieldStyle,
    mode: TextFieldMode,
    status: TextFieldStatus,
    groupHovered: Boolean,
    minimumWidths: CarPlateMinimumWidths,
) {
    val readOnly = mode == TextFieldMode.ReadOnly
    val density = LocalDensity.current
    val textMeasurer = rememberTextMeasurer()
    val numberStyle = AyanTheme.typography.text4Medium
    val prefixWidth = if (readOnly) {
        val measured = textMeasurer.measure(displayPlateDigits(value.prefix), style = numberStyle)
        Modifier.width(with(density) {
            // BasicTextField reserves 2 dp for its native cursor, including ReadOnly.
            measured.size.width.toDp() + 2.dp
        })
    } else {
        Modifier.width(minimumWidths.prefix)
    }
    val serialModifier = if (readOnly) {
        val measured = textMeasurer.measure(displayPlateDigits(value.serial), style = numberStyle)
        Modifier.width(with(density) {
            measured.size.width.toDp() + 2.dp
        })
    } else {
        Modifier.width(minimumWidths.serial)
    }
    val letterModifier = if (readOnly) {
        Modifier.width(IntrinsicSize.Min)
    } else {
        Modifier
            .widthIn(min = 48.dp)
            .width(IntrinsicSize.Max)
    }
    PlateDigitSegment(
        value = value.prefix,
        onValueChange = { prefix ->
            onValueChange.invoke(value.copy(prefix = prefix))
        },
        label = stringResource(R.string.ayan_plate_car_prefix),
        digits = CAR_PLATE_PREFIX_LENGTH,
        style = style,
        mode = mode,
        status = status,
        imeAction = ImeAction.Next,
        modifier = prefixWidth.fillMaxHeight(),
        groupHovered = groupHovered,
    )
    PlateLetterSegment(
        value = value.letter,
        options = letterOptions,
        style = style,
        mode = mode,
        status = status,
        modifier = letterModifier.fillMaxHeight(),
        groupHovered = groupHovered,
    )
    PlateDigitSegment(
        value = value.serial,
        onValueChange = { serial ->
            onValueChange.invoke(value.copy(serial = serial))
        },
        label = stringResource(R.string.ayan_plate_car_serial),
        digits = CAR_PLATE_SERIAL_LENGTH,
        style = style,
        mode = mode,
        status = status,
        imeAction = ImeAction.Next,
        modifier = serialModifier.fillMaxHeight(),
        groupHovered = groupHovered,
    )
}

@Composable
private fun PlateDash(mode: TextFieldMode) {
    val color = if (mode == TextFieldMode.Disabled) {
        AyanTheme.colors.text.disabled
    } else {
        AyanTheme.colors.text.gray1
    }
    Box(
        modifier = Modifier
            .width(12.dp)
            .height(1.dp)
            .background(color)
            .clearAndSetSemantics {},
    )
}
