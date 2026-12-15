package ir.ayantech.designsystem.compose.internal.platefield

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.LiveRegionMode
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.semantics.error
import androidx.compose.ui.semantics.isTraversalGroup
import androidx.compose.ui.semantics.liveRegion
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.semantics.stateDescription
import ir.ayantech.designsystem.R
import ir.ayantech.designsystem.compose.component.textfield.TextFieldMode
import ir.ayantech.designsystem.compose.component.textfield.TextFieldStatus

@Composable
internal fun Modifier.plateFieldSemantics(
    mode: TextFieldMode,
    status: TextFieldStatus,
    helperText: String?,
): Modifier {
    val errorMessage = if (mode == TextFieldMode.Editable && status == TextFieldStatus.Error) {
        helperText ?: stringResource(R.string.ayan_text_field_error)
    } else {
        null
    }
    val successMessage = if (mode == TextFieldMode.Editable && status == TextFieldStatus.Success) {
        helperText ?: stringResource(R.string.ayan_text_field_success)
    } else {
        null
    }
    return semantics {
        isTraversalGroup = true
        if (errorMessage != null) {
            liveRegion = LiveRegionMode.Polite
            error(errorMessage)
        }
        if (successMessage != null) {
            liveRegion = LiveRegionMode.Polite
            stateDescription = successMessage
        }
    }
}

internal fun Modifier.plateHelperSemantics(mode: TextFieldMode, status: TextFieldStatus): Modifier {
    if (mode == TextFieldMode.Editable && status != TextFieldStatus.None) {
        return clearAndSetSemantics {}
    }
    return this
}
