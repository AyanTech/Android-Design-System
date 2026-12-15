package ir.ayantech.designsystem.compose.component.helpertext

import android.content.res.Configuration
import android.view.View
import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.BasicText
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.LayoutDirection
import androidx.compose.ui.unit.dp
import ir.ayantech.designsystem.R
import ir.ayantech.designsystem.compose.theme.AyanTheme

/**
 * Displays supporting [text] and an optional decorative [icon] inside [AyanTheme].
 *
 * The caller supplies [textStyle] including its text color, [iconColor], spacing and
 * accessibility modifiers. Input components retain ownership of validation and availability.
 * [verticalAlignment] aligns the icon against multiline text. [fillTextWidth] makes
 * text occupy the remaining row width; otherwise the text retains content-based measurement.
 * Text wraps and grows with system font scaling. A null [icon] omits the icon slot.
 */
@Composable
fun HelperText(
    text: String,
    textStyle: TextStyle,
    icon: Painter?,
    iconColor: Color,
    modifier: Modifier = Modifier,
    iconSize: Dp = AyanTheme.space.xLarge,
    verticalAlignment: Alignment.Vertical = Alignment.CenterVertically,
    fillTextWidth: Boolean = false,
) {
    Row(
        modifier = modifier,
        horizontalArrangement = Arrangement.spacedBy(AyanTheme.space.small),
        verticalAlignment = verticalAlignment,
    ) {
        if (icon != null) {
            Icon(
                painter = icon,
                contentDescription = null,
                modifier = Modifier.size(iconSize),
                tint = iconColor,
            )
        }
        BasicText(
            text = text,
            modifier = if (fillTextWidth) {
                Modifier.weight(1f)
            } else {
                Modifier
            },
            style = textStyle,
        )
    }
}

@Preview(name = "Helper text - Light LTR", widthDp = 320, locale = "en")
@Preview(name = "Helper text - Light RTL", widthDp = 320, locale = "fa")
@Preview(name = "Helper text - Dark LTR", widthDp = 320, locale = "en", uiMode = Configuration.UI_MODE_NIGHT_YES)
@Preview(name = "Helper text - Dark RTL", widthDp = 320, locale = "fa", uiMode = Configuration.UI_MODE_NIGHT_YES)
@Preview(name = "Helper text - Large font RTL", widthDp = 320, locale = "fa", fontScale = 1.8f)
@Composable
private fun HelperTextPreview() {
    val dark = isSystemInDarkTheme()
    val theme = remember(dark) {
        AyanTheme(darkTheme = dark)
    }
    val direction = if (LocalConfiguration.current.layoutDirection == View.LAYOUT_DIRECTION_RTL) {
        LayoutDirection.Rtl
    } else {
        LayoutDirection.Ltr
    }
    CompositionLocalProvider(LocalLayoutDirection provides direction) {
        AyanTheme(theme = theme) {
            Column(
                modifier = Modifier.background(theme.colors.background.default).padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
            ) {
                val style = theme.typography.text8Medium.copy(color = theme.colors.text.helperText)
                val text = stringResource(R.string.ayan_preview_text_area_helper)
                HelperText(
                    text = text,
                    textStyle = style,
                    icon = painterResource(R.drawable.ds_text_field_helper),
                    iconColor = theme.colors.icon.gray1,
                )
                HelperText(
                    text = text,
                    textStyle = style,
                    icon = null,
                    iconColor = theme.colors.icon.gray1,
                    modifier = Modifier.fillMaxWidth(),
                    verticalAlignment = Alignment.Top,
                    fillTextWidth = true,
                )
            }
        }
    }
}
