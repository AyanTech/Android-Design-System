package ir.ayantech.designsystem.compose.component.bottomsheet

import android.content.res.Configuration
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.WindowInsetsSides
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.only
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.windowInsetsPadding
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.ModalBottomSheetProperties
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import ir.ayantech.designsystem.compose.component.button.Button
import ir.ayantech.designsystem.compose.theme.AyanTheme
import ir.ayantech.designsystem.compose.theme.Radius

/**
 * Caller-controlled modal bottom sheet. Remove it after [onDismissRequest].
 * Close, outside taps, swipe down and enabled Back request dismissal.
 * The body scrolls; keep the optional header and footer within the usable height.
 * Supply localized labels and existing single-line buttons in [footer].
 * Avoid nested vertical scrollers in [content]. Focus and gestures are managed internally.
 */
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun BottomSheet(
    onDismissRequest: () -> Unit,
    modifier: Modifier = Modifier,
    height: BottomSheetHeight = BottomSheetHeight.Content,
    title: String? = null,
    leadingIcon: Painter? = null,
    showDragHandle: Boolean = true,
    dismissOnBackPress: Boolean = true,
    footer: (@Composable () -> Unit)? = null,
    content: @Composable ColumnScope.() -> Unit,
) {
    val density = LocalDensity.current
    val context = LocalContext.current
    val configuration = LocalConfiguration.current
    ModalBottomSheet(
        onDismissRequest = onDismissRequest,
        modifier = Modifier
            .windowInsetsPadding(WindowInsets.safeDrawing.only(WindowInsetsSides.Top))
            .then(modifier),
        sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true),
        shape = RoundedCornerShape(topStart = Radius.large, topEnd = Radius.large),
        containerColor = AyanTheme.current.colors.layer.level2,
        contentColor = AyanTheme.current.colors.text.gray2,
        scrimColor = Color.Black.copy(alpha = 0.36f),
        tonalElevation = 0.dp,
        dragHandle = null,
        contentWindowInsets = {
            WindowInsets.safeDrawing.only(WindowInsetsSides.Horizontal + WindowInsetsSides.Bottom)
        },
        properties = ModalBottomSheetProperties(shouldDismissOnBackPress = dismissOnBackPress),
    ) {
        CompositionLocalProvider(
            LocalDensity provides density,
            LocalContext provides context,
            LocalConfiguration provides configuration,
        ) {
            BottomSheetWindow()
            BottomSheetContent(
                height = height,
                title = title,
                leadingIcon = leadingIcon,
                showDragHandle = showDragHandle,
                onDismissRequest = onDismissRequest,
                footer = footer,
                content = content
            )
        }
    }
}

@Preview(name = "Bottom Sheet Light", showBackground = true)
@Preview(
    name = "Bottom Sheet Dark",
    uiMode = Configuration.UI_MODE_NIGHT_YES,
    showBackground = true
)
@Preview(name = "Bottom Sheet RTL", locale = "fa", showBackground = true)
@Preview(
    name = "Bottom Sheet RTL Dark",
    locale = "fa",
    uiMode = Configuration.UI_MODE_NIGHT_YES,
    showBackground = true
)
@Preview(name = "Bottom Sheet large text", fontScale = 2f, widthDp = 320, showBackground = true)
@Composable
private fun BottomSheetPreview() {
    AyanTheme(theme = AyanTheme(darkTheme = androidx.compose.foundation.isSystemInDarkTheme())) {
        Surface(
            color = AyanTheme.current.colors.layer.level2,
            contentColor = AyanTheme.current.colors.text.gray2,
            shape = RoundedCornerShape(topStart = Radius.large, topEnd = Radius.large),
        ) {
            BottomSheetContent(
                height = BottomSheetHeight.Content,
                title = "Review details",
                onDismissRequest = {},
                footer = null
            ) {
                Text("A short description of the decision.")
            }
        }
    }
}

@Preview(name = "Bottom Sheet Full", widthDp = 360, heightDp = 720, showBackground = true)
@Composable
private fun BottomSheetFullPreview() {
    AyanTheme(theme = AyanTheme()) {
        Surface(
            modifier = Modifier.heightIn(max = 720.dp),
            color = AyanTheme.current.colors.layer.level2,
            contentColor = AyanTheme.current.colors.text.gray2,
            shape = RoundedCornerShape(topStart = Radius.large, topEnd = Radius.large),
        ) {
            BottomSheetContent(
                height = BottomSheetHeight.Full,
                title = "Review details",
                leadingIcon = null,
                showDragHandle = true,
                onDismissRequest = {},
                footer = {
                    Button(label = "Continue", onClick = {})
                },
            ) {
                repeat(20) {
                    Text("Scrollable information with fixed actions.")
                }
            }
        }
    }
}
