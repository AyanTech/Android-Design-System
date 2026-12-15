package ir.ayantech.designsystem.compose.component.modal

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.semantics.heading
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import ir.ayantech.designsystem.compose.theme.AyanTheme

@Composable
internal fun ModalHeader(
    title: String,
    onClose: () -> Unit,
    padding: Dp,
    leadingIcon: Painter?,
) {
    Row(
        modifier = Modifier.fillMaxWidth().padding(start = padding, end = padding, bottom = 8.dp),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        if (leadingIcon != null) {
            Icon(leadingIcon, contentDescription = null, modifier = Modifier.size(24.dp))
        }
        Text(
            text = title,
            modifier = Modifier.weight(1f).semantics {
                heading()
            },
            style = AyanTheme.current.typography.text8Bold,
            color = AyanTheme.current.colors.text.gray1,
        )
        ModalCloseButton(onClose)
    }
}
