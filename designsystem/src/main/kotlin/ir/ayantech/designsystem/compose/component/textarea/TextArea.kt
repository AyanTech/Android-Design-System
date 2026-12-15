package ir.ayantech.designsystem.compose.component.textarea

import android.content.res.Configuration
import android.view.View
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.hoverable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.interaction.collectIsFocusedAsState
import androidx.compose.foundation.interaction.collectIsHoveredAsState
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.BasicTextField
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import ir.ayantech.designsystem.R
import ir.ayantech.designsystem.compose.component.helpertext.HelperText
import ir.ayantech.designsystem.compose.internal.textarea.textAreaSemantics
import ir.ayantech.designsystem.compose.theme.AyanTheme

/**
 * Controlled multiline input with a single-line [label] and optional [helperText].
 * The caller owns [value], [status] and localized strings; interactions are managed internally.
 *
 * Non-negative [maxLength] shows a counter and rejects oversized edits, including paste,
 * using UTF-16 length. Null hides the counter and removes the limit; zero permits empty text only.
 * External values are not truncated, but over-limit values can be shortened. Limits do not set Error.
 *
 * Disabled blocks editing and focus; [readOnly] allows selection and copying. Supply [helperText]
 * for Error. The body/surface minimums are 116/180 dp and grow with measured content.
 * Labels ellipsize visually while retaining their full accessible name. Icons are decorative
 * and follow logical start/end in LTR and RTL. See docs/TEXT_AREA.md for the full contract.
 */
@Composable
fun TextArea(
    modifier: Modifier = Modifier,
    value: String,
    onValueChange: (String) -> Unit,
    label: String,
    placeholder: String = "",
    helperText: String? = null,
    maxLength: Int? = null,
    enabled: Boolean = true,
    readOnly: Boolean = false,
    status: TextAreaStatus = TextAreaStatus.None,
    leadingIcon: Painter? = null,
    trailingIcon: Painter? = null,
    helperIcon: Painter? = null,
    keyboardOptions: KeyboardOptions = KeyboardOptions.Default,
    keyboardActions: KeyboardActions = KeyboardActions.Default,
) {
    val interactionSource = remember {
        MutableInteractionSource()
    }
    require(maxLength == null || maxLength >= 0) {
        "maxLength must be non-negative."
    }
    val counter = if (maxLength != null) {
        stringResource(R.string.ds_text_area_counter, value.length, maxLength)
    } else {
        null
    }
    val theme = AyanTheme.current
    val focused by interactionSource.collectIsFocusedAsState()
    val hovered by interactionSource.collectIsHoveredAsState()
    val colors = remember(theme, enabled, readOnly, status, focused, hovered) {
        resolveTextAreaColors(
            theme = theme,
            enabled = enabled,
            readOnly = readOnly,
            status = status,
            focused = focused,
            hovered = hovered,
        )
    }
    val inputStyle = remember(theme.typography, colors.text) {
        textAreaInputStyle(theme.typography, colors.text)
    }
    val shape = remember(theme.radius.medium) {
        RoundedCornerShape(theme.radius.medium)
    }
    val cursorBrush = remember(theme.colors.border.primary) {
        SolidColor(theme.colors.border.primary)
    }

    Column(modifier = modifier) {
        BasicTextField(
            value = value,
            onValueChange = { proposedValue ->
                if (canAcceptTextAreaEdit(value, proposedValue, maxLength)) {
                    onValueChange(proposedValue)
                }
            },
            modifier = Modifier
                .fillMaxWidth()
                .heightIn(min = 180.dp)
                .background(theme.colors.layer.level2, shape)
                .border(1.dp, colors.border, shape)
                .hoverable(interactionSource, enabled = enabled && !readOnly)
                .textAreaSemantics(label, enabled, readOnly, status, helperText),
            enabled = enabled,
            readOnly = readOnly,
            textStyle = inputStyle,
            keyboardOptions = keyboardOptions,
            keyboardActions = keyboardActions,
            interactionSource = interactionSource,
            cursorBrush = cursorBrush,
            decorationBox = { innerTextField ->
                TextAreaDecoration(
                    value = value,
                    label = label,
                    placeholder = placeholder,
                    counter = counter,
                    leadingIcon = leadingIcon,
                    trailingIcon = trailingIcon,
                    colors = colors,
                    inputStyle = inputStyle,
                    innerTextField = innerTextField,
                )
            },
        )
        if (helperText != null) {
            val helperStyle = remember(theme.typography, colors.helper) {
                theme.typography.text8Medium.copy(
                    color = colors.helper,
                    lineHeightStyle = textAreaLineHeightStyle,
                    textAlign = TextAlign.Start,
                )
            }
            HelperText(
                text = helperText,
                textStyle = helperStyle,
                icon = helperIcon,
                iconColor = colors.helperIcon,
                modifier = Modifier.fillMaxWidth().padding(top = theme.space.small),
                iconSize = 16.dp,
                verticalAlignment = Alignment.Top,
                fillTextWidth = true,
            )
        }
    }
}

@Preview(name = "Text Area - Light LTR without icons", widthDp = 383, locale = "en")
@Preview(name = "Text Area - Light RTL without icons", widthDp = 383, locale = "fa")
@Preview(
    name = "Text Area - Dark LTR without icons",
    widthDp = 383,
    locale = "en",
    uiMode = Configuration.UI_MODE_NIGHT_YES,
)
@Preview(
    name = "Text Area - Dark RTL without icons",
    widthDp = 383,
    locale = "fa",
    uiMode = Configuration.UI_MODE_NIGHT_YES,
)
@Preview(name = "Text Area - Narrow large font RTL", widthDp = 320, locale = "fa", fontScale = 1.8f)
@Composable
private fun TextAreaPreview() {
    val direction = if (LocalConfiguration.current.layoutDirection == View.LAYOUT_DIRECTION_RTL) {
        LayoutDirection.Rtl
    } else {
        LayoutDirection.Ltr
    }
    val dark = isSystemInDarkTheme()
    val theme = remember(dark) {
        AyanTheme(darkTheme = dark)
    }
    var value by rememberSaveable {
        mutableStateOf("")
    }
    CompositionLocalProvider(LocalLayoutDirection provides direction) {
        AyanTheme(theme = theme) {
            Column(
                modifier = Modifier
                    .background(theme.colors.background.default)
                    .padding(16.dp),
            ) {
                TextArea(
                    value = value,
                    onValueChange = { updatedValue ->
                        value = updatedValue
                    },
                    label = stringResource(R.string.ayan_preview_text_area_label),
                    placeholder = stringResource(R.string.ayan_preview_text_area_placeholder),
                    helperText = stringResource(R.string.ayan_preview_text_area_helper),
                    maxLength = 100,
                )
            }
        }
    }
}
