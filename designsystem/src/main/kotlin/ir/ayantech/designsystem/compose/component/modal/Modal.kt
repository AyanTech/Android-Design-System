package ir.ayantech.designsystem.compose.component.modal

import android.content.res.Configuration
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.heightIn
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.window.Dialog
import androidx.compose.ui.window.DialogProperties
import androidx.compose.ui.window.DialogWindowProvider
import ir.ayantech.designsystem.compose.component.button.Button
import ir.ayantech.designsystem.compose.theme.AyanTheme

/**
 * Centered, caller-controlled dialog. Remove it from composition after dismissal.
 * Body scrolls within the height remaining after the fixed title and footer.
 * Callers must keep header/footer content small enough to fit the usable window.
 * Focus stays in the dialog.
 * [onDismissRequest] handles Close, Back and permitted outside taps; it never confirms an action.
 * Null [title] omits the entire header, including Close. Body text defaults to 14/24 sp Regular.
 * Text-bearing content must wrap and grow; use `Button(maxLines = Int.MAX_VALUE)` for actions.
 * Supply localized content and compose existing buttons in [footer]. Avoid nested vertical scrollers.
 */
@Composable
fun Modal(
    onDismissRequest: () -> Unit,
    modifier: Modifier = Modifier,
    size: ModalSize = ModalSize.ExtraSmall,
    title: String? = null,
    leadingIcon: Painter? = null,
    dismissOnBackPress: Boolean = true,
    dismissOnClickOutside: Boolean = true,
    footer: (@Composable () -> Unit)? = null,
    content: @Composable ColumnScope.() -> Unit,
) {
    val density = LocalDensity.current
    val context = LocalContext.current
    val configuration = LocalConfiguration.current
    Dialog(
        onDismissRequest = onDismissRequest,
        properties = DialogProperties(
            dismissOnBackPress = dismissOnBackPress,
            dismissOnClickOutside = dismissOnClickOutside,
            usePlatformDefaultWidth = false,
        ),
    ) {
        val window = (LocalView.current.parent as? DialogWindowProvider)?.window
        SideEffect {
            window?.setDimAmount(0.36f)
        }
        CompositionLocalProvider(
            LocalDensity provides density,
            LocalContext provides context,
            LocalConfiguration provides configuration,
        ) {
            ModalSurface(modifier, title, size, onDismissRequest, footer, leadingIcon, content)
        }
    }
}

@Preview(name = "Modal Light", showBackground = true)
@Preview(name = "Modal Dark", uiMode = Configuration.UI_MODE_NIGHT_YES, showBackground = true)
@Preview(name = "Modal large text", fontScale = 1.8f, showBackground = true)
@Preview(name = "Modal RTL", locale = "fa", showBackground = true)
@Composable
private fun ModalPreview() {
    AyanTheme(theme = AyanTheme(darkTheme = androidx.compose.foundation.isSystemInDarkTheme())) {
        ModalSurface(Modifier, "Modal title", ModalSize.ExtraSmall, {}, null, null) {
            Text("A short description of the decision.", style = AyanTheme.current.typography.text4Regular)
        }
    }
}

@Preview(name = "Modal compact large text", fontScale = 2f, widthDp = 320, heightDp = 560)
@Composable
private fun ModalConstrainedPreview() {
    AyanTheme(theme = AyanTheme()) {
        ModalSurface(
            modifier = Modifier.heightIn(max = 560.dp),
            title = "Review details",
            size = ModalSize.ExtraSmall,
            onDismissRequest = {},
            leadingIcon = null,
            footer = {
                Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
                    Button(
                        label = "Confirm all entered information",
                        onClick = {},
                        modifier = Modifier.fillMaxWidth(),
                        maxLines = Int.MAX_VALUE,
                    )
                    Button(
                        label = "Return to the previous step",
                        onClick = {},
                        modifier = Modifier.fillMaxWidth(),
                        maxLines = Int.MAX_VALUE,
                    )
                }
            },
        ) {
            Text("The body scrolls while the title and actions remain fixed.")
        }
    }
}
