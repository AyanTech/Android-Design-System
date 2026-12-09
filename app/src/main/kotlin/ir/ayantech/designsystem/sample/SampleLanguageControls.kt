package ir.ayantech.designsystem.sample

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.heightIn
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.selection.selectable
import androidx.compose.foundation.selection.selectableGroup
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.unit.dp
import androidx.core.os.ConfigurationCompat
import ir.ayantech.designsystem.compose.theme.AyanTheme

@Composable
internal fun SampleLanguageControls(onLanguageChanged: (String) -> Unit) {
    val language = ConfigurationCompat.getLocales(LocalConfiguration.current)[0]?.language
    Row(
        modifier = Modifier.selectableGroup(),
        horizontalArrangement = Arrangement.spacedBy(AyanTheme.spacing.spaceSmall),
    ) {
        for ((tag, label) in listOf(
            "en" to R.string.sample_language_english,
            "fa" to R.string.sample_language_persian
        )) {
            Box(
                modifier = Modifier
                    .heightIn(min = 48.dp)
                    .selectable(selected = language == tag, role = Role.RadioButton) {
                        onLanguageChanged(tag)
                    }
                    .background(
                        if (language == tag) {
                            AyanTheme.colors.palette.neutral03
                        } else {
                            Color.Transparent
                        },
                    )
                    .padding(horizontal = 16.dp),
                contentAlignment = Alignment.Center,
            ) {
                GalleryLabel(text = stringResource(label))
            }
        }
    }
}
