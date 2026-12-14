package ir.ayantech.designsystem.compose.internal.textfield

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.BasicText
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import ir.ayantech.designsystem.R
import ir.ayantech.designsystem.compose.component.textfield.TextFieldMode
import ir.ayantech.designsystem.compose.component.textfield.TextFieldSize
import ir.ayantech.designsystem.compose.component.textfield.TextFieldStatus
import ir.ayantech.designsystem.compose.component.textfield.TextFieldStyle
import ir.ayantech.designsystem.compose.theme.AyanTheme
import ir.ayantech.designsystem.compose.theme.color.AyanColors

@Composable
internal fun TextFieldHelperText(
    text: String?,
    style: TextFieldStyle,
    size: TextFieldSize,
    mode: TextFieldMode,
    status: TextFieldStatus,
    topSpacing: Dp = AyanTheme.spacing.spaceSmall,
) {
    if (text == null) {
        return
    }

    val colors = AyanTheme.colors
    val activeStatus = mode == TextFieldMode.Editable &&
        status != TextFieldStatus.None

    val subdued = mode != TextFieldMode.Editable &&
        style == TextFieldStyle.Filled && size == TextFieldSize.Small

    val textColor = resolveTextFieldHelperTextColor(colors, mode, status)
    val iconColor = helperIconColor(colors, activeStatus, subdued, status)
    val semantics = if (activeStatus) {
        Modifier.clearAndSetSemantics {}
    } else {
        Modifier
    }
    TextFieldHelperTextContent(text, textColor, iconColor, semantics.padding(top = topSpacing))
}

internal fun resolveTextFieldHelperTextColor(
    colors: AyanColors,
    mode: TextFieldMode,
    status: TextFieldStatus,
): Color {
    return when {
        mode != TextFieldMode.Editable || status == TextFieldStatus.None -> {
            colors.text.helperText
        }

        status == TextFieldStatus.Error -> {
            colors.text.error
        }

        else -> {
            colors.text.success
        }
    }
}

private fun helperIconColor(
    colors: AyanColors,
    activeStatus: Boolean,
    subdued: Boolean,
    status: TextFieldStatus,
): Color {
    return when {
        subdued -> {
            colors.icon.disabled
        }

        !activeStatus -> {
            colors.icon.gray1
        }

        status == TextFieldStatus.Error -> {
            colors.icon.error
        }

        else -> {
            colors.icon.success
        }
    }
}

@Composable
internal fun TextFieldHelperTextContent(
    text: String,
    textColor: Color,
    iconColor: Color,
    modifier: Modifier = Modifier,
) {
    val spacing = AyanTheme.spacing
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(spacing.spaceSmall),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Icon(
            painter = painterResource(R.drawable.ds_text_field_helper),
            contentDescription = null,
            modifier = Modifier.size(spacing.spaceXLarge),
            tint = iconColor,
        )
        BasicText(
            text = text,
            style = AyanTheme.typography.text8Medium.copy(color = textColor),
        )
    }
}

@Preview(name = "Support – Light LTR", widthDp = 360, heightDp = 640, locale = "en")
@Composable
private fun TextFieldHelperTextLightLtrPreview() {
    TextFieldHelperTextPreview(LayoutDirection.Ltr, darkTheme = false)
}

@Preview(name = "Support – Light RTL", widthDp = 360, heightDp = 640, locale = "fa")
@Composable
private fun TextFieldHelperTextLightRtlPreview() {
    TextFieldHelperTextPreview(LayoutDirection.Rtl, darkTheme = false)
}

@Preview(name = "Support – Dark LTR", widthDp = 360, heightDp = 640, locale = "en")
@Composable
private fun TextFieldHelperTextDarkLtrPreview() {
    TextFieldHelperTextPreview(LayoutDirection.Ltr, darkTheme = true)
}

@Preview(name = "Support – Dark RTL", widthDp = 360, heightDp = 640, locale = "fa")
@Composable
private fun TextFieldHelperTextDarkRtlPreview() {
    TextFieldHelperTextPreview(LayoutDirection.Rtl, darkTheme = true)
}

@Preview(name = "Support – Large text RTL", widthDp = 320, heightDp = 640, locale = "fa", fontScale = 1.8f)
@Composable
private fun TextFieldHelperTextLargeTextPreview() {
    TextFieldHelperTextPreview(LayoutDirection.Rtl, darkTheme = false)
}

@Composable
private fun TextFieldHelperTextPreview(direction: LayoutDirection, darkTheme: Boolean) {
    CompositionLocalProvider(LocalLayoutDirection provides direction) {
        AyanTheme(theme = AyanTheme(darkTheme = darkTheme)) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(AyanTheme.colors.background.alt)
                    .verticalScroll(rememberScrollState())
                    .padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp),
            ) {
                for (style in TextFieldStyle.entries) {
                    for (mode in TextFieldMode.entries) {
                        val statuses = if (mode == TextFieldMode.Editable) {
                            TextFieldStatus.entries
                        } else {
                            listOf(TextFieldStatus.None)
                        }
                        for (status in statuses) {
                            TextFieldHelperTextPreviewSample(style, mode, status, direction)
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun TextFieldHelperTextPreviewSample(
    style: TextFieldStyle,
    mode: TextFieldMode,
    status: TextFieldStatus,
    direction: LayoutDirection,
) {
    Column {
        BasicText(
            text = "$style / Small / $mode / $status",
            style = AyanTheme.typography.text8Medium.copy(color = AyanTheme.colors.text.helperText),
        )
        TextFieldHelperText(
            text = if (direction == LayoutDirection.Rtl) {
                "متن راهنمای ورودی برای بررسی رنگ و خوانایی"
            } else {
                "Supporting text for checking color and readability"
            },
            style = style,
            size = TextFieldSize.Small,
            mode = mode,
            status = status,
        )
    }
}
