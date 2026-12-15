package ir.ayantech.designsystem.compose.component.button

import android.content.res.Configuration
import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import ir.ayantech.designsystem.compose.theme.AyanTheme

/**
 * Displays a text-labeled action inside an [AyanTheme].
 *
 * [label] is localized by the caller. [maxLines] defaults to one with ellipsis; use
 * `Int.MAX_VALUE` for complete wrapping labels in constrained layouts such as modal actions.
 * [leadingIcon] and [trailingIcon] are decorative and placed at logical start and end. Use an auto-mirrored painter for directional
 * artwork. With [ButtonStatus.Loading], Primary shows a spinner in place of the leading
 * icon and retains the trailing icon. Other tones use their disabled appearance. [onClick]
 * runs only when [status] is Ready.
 *
 * Apply layout constraints, such as width, with [modifier]. The touch target is at least
 * 48 by 48 dp when parent constraints allow. The button uses theme colors directly for
 * its content and focus border.
 */
@Composable
fun Button(
    modifier: Modifier = Modifier,
    label: String,
    onClick: () -> Unit,
    style: ButtonStyle = ButtonStyle.Filled,
    tone: ButtonTone = ButtonTone.Primary,
    size: ButtonSize = ButtonSize.Medium,
    status: ButtonStatus = ButtonStatus.Ready,
    leadingIcon: Painter? = null,
    trailingIcon: Painter? = null,
    maxLines: Int = 1,
) {
    ButtonContent(
        label = label,
        onClick = onClick,
        modifier = modifier,
        style = style,
        tone = tone,
        size = size,
        status = status,
        state = null,
        leadingIcon = leadingIcon,
        trailingIcon = trailingIcon,
        maxLines = maxLines,
    )
}

@Preview(name = "Button states - Light", showBackground = true)
@Preview(
    name = "Button states - Dark",
    showBackground = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES,
)
@Composable
private fun ButtonPreview() {
    val theme = AyanTheme(darkTheme = isSystemInDarkTheme())
    AyanTheme(theme = theme) {
        Column(
            modifier = Modifier
                .background(theme.colors.background.default)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            Button(
                label = "Continue",
                onClick = {},
            )
            Button(
                label = "Secondary action",
                onClick = {},
                style = ButtonStyle.Outlined,
                tone = ButtonTone.Secondary,
            )
            Button(
                label = "Cancel",
                onClick = {},
                style = ButtonStyle.Text,
                size = ButtonSize.Small,
            )
            Button(
                label = "Continue",
                onClick = {},
                status = ButtonStatus.Loading,
            )
            Button(
                label = "Continue",
                onClick = {},
                status = ButtonStatus.Disabled,
            )
        }
    }
}
