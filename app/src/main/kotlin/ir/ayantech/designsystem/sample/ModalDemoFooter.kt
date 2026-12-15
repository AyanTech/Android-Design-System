package ir.ayantech.designsystem.sample

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.text.BasicText
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import ir.ayantech.designsystem.compose.component.button.Button
import ir.ayantech.designsystem.compose.component.button.ButtonSize
import ir.ayantech.designsystem.compose.component.button.ButtonStatus
import ir.ayantech.designsystem.compose.component.button.ButtonStyle
import ir.ayantech.designsystem.compose.theme.AyanTheme

@Composable
internal fun ModalDemoFooter(
    vertical: Boolean,
    secondary: Boolean,
    timer: Boolean,
    status: ButtonStatus,
    onClose: () -> Unit,
) {
    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        ModalDemoActions(vertical, secondary, status, onClose)
        if (timer) {
            BasicText(
                text = stringResource(R.string.modal_demo_timer_text),
                modifier = Modifier.fillMaxWidth(),
                style = AyanTheme.current.typography.text4Regular.copy(
                    color = AyanTheme.current.colors.text.gray2,
                    textAlign = TextAlign.Center,
                ),
            )
        }
    }
}

@Composable
private fun ModalDemoActions(vertical: Boolean, secondary: Boolean, status: ButtonStatus, onClose: () -> Unit) {
    val primary: @Composable (Modifier) -> Unit = { modifier ->
        Button(
            label = stringResource(R.string.modal_demo_continue),
            onClick = onClose,
            modifier = modifier,
            size = ButtonSize.ExtraLarge,
            maxLines = Int.MAX_VALUE,
            status = status,
        )
    }
    val cancel: @Composable (Modifier) -> Unit = { modifier ->
        if (secondary) {
            Button(
                label = stringResource(R.string.modal_demo_cancel),
                onClick = onClose,
                modifier = modifier,
                size = ButtonSize.ExtraLarge,
                maxLines = Int.MAX_VALUE,
                style = ButtonStyle.Outlined,
            )
        }
    }
    if (vertical) {
        Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
            primary(Modifier.fillMaxWidth())
            cancel(Modifier.fillMaxWidth())
        }
    } else {
        Row(horizontalArrangement = Arrangement.spacedBy(16.dp)) {
            primary(Modifier.weight(1f))
            cancel(Modifier.weight(1f))
        }
    }
}
