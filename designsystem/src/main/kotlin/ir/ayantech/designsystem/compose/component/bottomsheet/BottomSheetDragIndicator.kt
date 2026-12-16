package ir.ayantech.designsystem.compose.component.bottomsheet

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import ir.ayantech.designsystem.compose.theme.AyanTheme

@Composable
internal fun BottomSheetDragIndicator(visible: Boolean) {
    val theme = AyanTheme.current
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .height(24.dp), contentAlignment = Alignment.Center
    ) {
        if (visible) {
            Box(
                modifier = Modifier
                    .size(width = 40.dp, height = 4.dp)
                    .background(
                        theme.colors.border.divider,
                        RoundedCornerShape(theme.radius.xLarge)
                    ),
            )
        }
    }
}
