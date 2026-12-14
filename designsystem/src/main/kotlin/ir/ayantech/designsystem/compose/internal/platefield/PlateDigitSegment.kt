package ir.ayantech.designsystem.compose.internal.platefield

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.border
import androidx.compose.foundation.hoverable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsFocusedAsState
import androidx.compose.foundation.interaction.collectIsHoveredAsState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.text.BasicText
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.VerticalDivider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.drawscope.rotate
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.drawText
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.OffsetMapping
import androidx.compose.ui.text.input.TransformedText
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.text.rememberTextMeasurer
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextDirection
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import ir.ayantech.designsystem.R
import ir.ayantech.designsystem.compose.component.textfield.TextFieldMode
import ir.ayantech.designsystem.compose.component.textfield.TextFieldStatus
import ir.ayantech.designsystem.compose.component.textfield.TextFieldStyle
import ir.ayantech.designsystem.compose.internal.textfield.TextFieldColors
import ir.ayantech.designsystem.compose.theme.AyanTheme

@Composable
internal fun PlateDigitSegment(
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    digits: Int,
    style: TextFieldStyle,
    mode: TextFieldMode,
    status: TextFieldStatus,
    imeAction: ImeAction,
    modifier: Modifier = Modifier,
    showRegion: Boolean = false,
    groupHovered: Boolean = false,
    readOnlyTextStyle: TextStyle = AyanTheme.typography.text4Medium,
    horizontalPadding: Dp = AyanTheme.space.small,
) {
    val interactionSource = remember {
        MutableInteractionSource()
    }
    val focused by interactionSource.collectIsFocusedAsState()
    val isHovered by interactionSource.collectIsHoveredAsState()
    val hovered = isHovered || groupHovered
    val editable = mode == TextFieldMode.Editable
    val fieldColors = plateSegmentColors(style, mode, status, focused, hovered)
    val transformation = remember {
        VisualTransformation { text ->
            val localized = displayPlateDigits(text.text)
            TransformedText(AnnotatedString(localized), OffsetMapping.Identity)
        }
    }
    val numberStyle = if (mode == TextFieldMode.ReadOnly) {
        readOnlyTextStyle
    } else {
        AyanTheme.typography.text10Bold
    }
    val inputStyle = numberStyle.copy(
        color = fieldColors.value,
        textAlign = TextAlign.Center,
        textDirection = TextDirection.Ltr,
    )
    BasicTextField(
        value = value,
        onValueChange = { input ->
            val normalized = normalizePlateSegment(input, digits)
            if (normalized != null && normalized != value) {
                onValueChange.invoke(normalized)
            }
        },
        modifier = modifier
            .hoverable(interactionSource = interactionSource, enabled = editable)
            .semantics {
                contentDescription = label
            },
        enabled = mode != TextFieldMode.Disabled,
        readOnly = mode == TextFieldMode.ReadOnly,
        singleLine = true,
        interactionSource = interactionSource,
        textStyle = inputStyle,
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number, imeAction = imeAction),
        cursorBrush = SolidColor(fieldColors.cursor),
        visualTransformation = transformation,
        decorationBox = { innerTextField ->
            val placeholder = when {
                value.isNotEmpty() -> {
                    ""
                }

                !focused -> {
                    List(digits) {
                        "_"
                    }.joinToString(" ")
                }

                else -> {
                    ""
                }
            }
            PlateDigitDecoration(
                placeholder = placeholder,
                inputStyle = inputStyle,
                mode = mode,
                fieldColors = fieldColors,
                focused = focused,
                status = status,
                showRegion = showRegion,
                horizontalPadding = horizontalPadding,
                innerTextField = innerTextField,
            )
        },
    )
}

@Composable
private fun PlateDigitDecoration(
    placeholder: String,
    inputStyle: TextStyle,
    mode: TextFieldMode,
    fieldColors: TextFieldColors,
    focused: Boolean,
    status: TextFieldStatus,
    showRegion: Boolean,
    horizontalPadding: Dp,
    innerTextField: @Composable () -> Unit,
) {
    val regionLabel = if (showRegion) {
        stringResource(R.string.ayan_plate_region_mark)
    } else {
        null
    }
    val readOnly = mode == TextFieldMode.ReadOnly
    Row(
        modifier = Modifier.plateSegmentSurface(fieldColors, mode, focused, status),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        if (regionLabel != null && readOnly) {
            VerticalDivider(
                modifier = Modifier.fillMaxHeight(),
                thickness = 1.dp,
                color = AyanTheme.colors.border.gray1,
            )
        }
        Column(
            modifier = Modifier.weight(1f).padding(horizontal = if (readOnly && !showRegion) {
                0.dp
            } else {
                horizontalPadding
            }),
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.spacedBy(AyanTheme.space.none),
        ) {
            if (regionLabel != null && readOnly) {
                // Let the country label and number keep their full measured line heights.
                BasicText(
                    text = regionLabel,
                    modifier = Modifier
                        .heightIn(min = 14.dp)
                        .clearAndSetSemantics {},
                    style = AyanTheme.typography.text5Light.copy(color = fieldColors.label),
                    maxLines = 1,
                )
            }
            val numberHeight = if (readOnly && showRegion) {
                Modifier.heightIn(min = 22.dp)
            } else {
                Modifier
            }
            Box(modifier = Modifier.fillMaxWidth().then(numberHeight), contentAlignment = Alignment.Center) {
                if (placeholder.isNotEmpty()) {
                    BasicText(
                        text = placeholder,
                        modifier = Modifier.clearAndSetSemantics {},
                        style = inputStyle,
                        softWrap = false,
                        maxLines = 1,
                    )
                }
                innerTextField.invoke()
            }
        }
        if (regionLabel != null && !readOnly) {
            VerticalDivider(
                modifier = Modifier.fillMaxHeight(),
                thickness = 1.dp,
                color = fieldColors.border,
            )
            VerticalPlateRegionMark(regionLabel, fieldColors.label)
        }
    }
}

@Composable
internal fun plateRegionMarkMinimumHeight(): Dp {
    val label = stringResource(R.string.ayan_plate_region_mark)
    val textMeasurer = rememberTextMeasurer()
    val text = textMeasurer.measure(
        text = label,
        style = AyanTheme.typography.text6Regular,
        softWrap = false,
        maxLines = 1,
    )
    val verticalPadding = AyanTheme.space.small * 2
    return with(LocalDensity.current) {
        text.size.width.toDp() + verticalPadding
    }
}

@Composable
private fun VerticalPlateRegionMark(label: String, color: Color) {
    val style = AyanTheme.typography.text6Regular.copy(color = color)
    val textMeasurer = rememberTextMeasurer()
    val text = textMeasurer.measure(label, style = style, softWrap = false, maxLines = 1)
    val density = LocalDensity.current
    val width = with(density) {
        maxOf(20.dp, text.size.height.toDp())
    }
    val height = with(density) {
        text.size.width.toDp()
    }
    Canvas(modifier = Modifier.padding(vertical = AyanTheme.space.small).size(width, height)) {
        rotate(90f) {
            drawText(
                textLayoutResult = text,
                topLeft = Offset((size.width - text.size.width) / 2f, (size.height - text.size.height) / 2f),
            )
        }
    }
}
