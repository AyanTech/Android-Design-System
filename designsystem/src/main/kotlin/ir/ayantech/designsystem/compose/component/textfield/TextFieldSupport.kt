package ir.ayantech.designsystem.compose.component.textfield

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.BasicText
import androidx.compose.material3.Icon
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.semantics.clearAndSetSemantics
import androidx.compose.ui.unit.Dp
import androidx.compose.ui.unit.LayoutDirection
import ir.ayantech.designsystem.R
import ir.ayantech.designsystem.compose.theme.AyanTheme

@Composable
internal fun TextFieldSupport(
    text: String?,
    style: AyanTextFieldStyle,
    size: AyanTextFieldSize,
    mode: AyanTextFieldMode,
    validation: AyanTextFieldValidation,
    topSpacing: Dp = AyanTheme.spacing.spaceSmall,
) {
    if (text == null) {
        return
    }

    val spacing = AyanTheme.spacing
    val colors = AyanTheme.colors
    val activeValidation = mode == AyanTextFieldMode.Editable &&
        validation != AyanTextFieldValidation.None
    val subdued = mode != AyanTextFieldMode.Editable &&
        style == AyanTextFieldStyle.Filled && size == AyanTextFieldSize.Small
    val textColor = when {
        subdued && LocalLayoutDirection.current == LayoutDirection.Rtl -> {
            colors.text.disabled
        }

        !activeValidation -> {
            colors.text.helperText
        }

        validation == AyanTextFieldValidation.Error -> {
            colors.text.error
        }

        else -> {
            colors.text.success
        }
    }
    val iconColor = when {
        subdued -> {
            colors.icon.disabled
        }

        !activeValidation -> {
            colors.icon.gray1
        }

        validation == AyanTextFieldValidation.Error -> {
            colors.icon.error
        }

        else -> {
            colors.icon.success
        }
    }
    val semantics = if (activeValidation) {
        Modifier.clearAndSetSemantics {}
    } else {
        Modifier
    }
    Row(
        modifier = semantics.padding(top = topSpacing),
        horizontalArrangement = Arrangement.spacedBy(spacing.spaceSmall),
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Icon(
            painter = painterResource(R.drawable.ds_text_field_helper),
            contentDescription = null,
            modifier = Modifier.size(spacing.spaceXLarge),
            tint = iconColor,
        )
        BasicText(
            text = text,
            style = AyanTheme.typography.text8Medium.copy(color = textColor),
        )
    }
}
