package ir.ayantech.designsystem.compose.component.modal

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Surface
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.unit.dp
import ir.ayantech.designsystem.compose.theme.AyanTheme
import ir.ayantech.designsystem.compose.theme.Radius

@Composable
internal fun ModalSurface(
    modifier: Modifier,
    title: String?,
    size: ModalSize,
    onDismissRequest: () -> Unit,
    footer: (@Composable () -> Unit)?,
    leadingIcon: Painter?,
    content: @Composable ColumnScope.() -> Unit,
) {
    val padding = if (size == ModalSize.ExtraSmall) {
        16.dp
    } else {
        32.dp
    }
    val scrollState = rememberScrollState()
    Surface(
        modifier = Modifier
            .padding(16.dp)
            .widthIn(max = size.width)
            .fillMaxWidth()
            .then(modifier),
        shape = RoundedCornerShape(Radius.large),
        color = AyanTheme.current.colors.layer.level2,
        contentColor = AyanTheme.current.colors.text.gray2,
    ) {
        Column(modifier = Modifier.padding(top = 24.dp)) {
            if (title != null) {
                ModalHeader(title, onDismissRequest, padding, leadingIcon)
            }
            ModalBody(
                scrollState = scrollState,
                padding = padding,
                modifier = Modifier.weight(1f, fill = false),
                content = content,
            )
            if (footer != null) {
                ModalFooter(
                    padding = padding,
                    scrollable = scrollState.maxValue > 0,
                    content = footer,
                )
            }
        }
    }
}
