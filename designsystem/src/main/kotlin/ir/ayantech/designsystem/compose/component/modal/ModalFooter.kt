package ir.ayantech.designsystem.compose.component.modal

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.HorizontalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import ir.ayantech.designsystem.compose.theme.AyanTheme

@Composable
internal fun ModalFooter(padding: Dp, scrollable: Boolean, content: @Composable () -> Unit) {
    Box(modifier = Modifier.fillMaxWidth()) {
        Column(
            modifier = Modifier.fillMaxWidth()
                .padding(start = padding, end = padding, top = 16.dp, bottom = 24.dp),
        ) {
            content()
        }
        if (scrollable) {
            ModalFooterSeparator()
        }
    }
}


/** Overlays the footer edge without adding space to the content layout. */
@Composable
internal fun ModalFooterSeparator() {
    Box {
        Box(
            modifier = Modifier.fillMaxWidth().height(8.dp).offset(y = (-8).dp)
                .background(
                    Brush.verticalGradient(listOf(Color.Transparent, Color(0x14121212))),
                ),
        )
        HorizontalDivider(
            thickness = 1.dp,
            color = AyanTheme.current.colors.border.gray3,
        )
    }
}
