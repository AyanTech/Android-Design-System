package ir.ayantech.designsystem.compose.component.modal

import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.size
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp
import ir.ayantech.designsystem.R
import ir.ayantech.designsystem.compose.theme.AyanTheme

@Composable
internal fun ModalCloseButton(onClose: () -> Unit) {
    val interactions = remember {
        MutableInteractionSource()
    }
    IconButton(onClick = onClose, interactionSource = interactions) {
        Icon(
            painter = painterResource(R.drawable.ds_modal_close),
            contentDescription = stringResource(R.string.ds_modal_close),
            modifier = Modifier.size(24.dp),
            tint = AyanTheme.current.colors.icon.black,
        )
    }
}
