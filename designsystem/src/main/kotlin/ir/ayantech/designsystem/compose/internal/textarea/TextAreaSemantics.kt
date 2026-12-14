package ir.ayantech.designsystem.compose.internal.textarea

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.error
import androidx.compose.ui.semantics.semantics
import ir.ayantech.designsystem.R
import ir.ayantech.designsystem.compose.component.textarea.TextAreaStatus

@Composable
internal fun Modifier.textAreaSemantics(
    label: String,
    enabled: Boolean,
    readOnly: Boolean,
    status: TextAreaStatus,
    helperText: String?,
): Modifier {
    val errorMessage = if (enabled && !readOnly && status == TextAreaStatus.Error) {
        helperText ?: stringResource(R.string.ayan_text_area_error)
    } else {
        null
    }
    return semantics(mergeDescendants = true) {
        contentDescription = label
        if (errorMessage != null) {
            error(errorMessage)
        }
    }
}
