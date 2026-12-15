package ir.ayantech.designsystem.compose.component.modal

import androidx.compose.foundation.ScrollState
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ColumnScope
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.ProvideTextStyle
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.dp
import ir.ayantech.designsystem.compose.theme.AyanTheme

@Composable
internal fun ModalBody(
    scrollState: ScrollState,
    padding: Dp,
    modifier: Modifier = Modifier,
    content: @Composable ColumnScope.() -> Unit,
) {
    Column(
        modifier = modifier.modalScrollbar(scrollState, padding).verticalScroll(scrollState).padding(
            start = padding,
            end = padding + if (scrollState.maxValue > 0) {
                8.dp
            } else {
                0.dp
            },
            top = 4.dp,
            bottom = 16.dp,
        ),
        verticalArrangement = Arrangement.spacedBy(8.dp),
    ) {
        ProvideTextStyle(AyanTheme.current.typography.text4Regular) {
            content()
        }
    }
}
