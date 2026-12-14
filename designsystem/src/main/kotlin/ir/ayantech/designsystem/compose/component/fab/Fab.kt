package ir.ayantech.designsystem.compose.component.fab

import android.content.res.Configuration
import androidx.compose.foundation.background
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import ir.ayantech.designsystem.R
import ir.ayantech.designsystem.compose.theme.AyanTheme

/**
 * Displays an icon-only floating action inside [AyanTheme].
 *
 * [contentDescription] defaults to null, which hides the icon-only action from accessibility
 * services while retaining pointer and keyboard interaction. Supply a localized description
 * to expose the action. Use an auto-mirrored [icon]
 * when its meaning depends on layout direction. [onClick] is invoked by touch, keyboard,
 * or accessibility activation. [modifier] controls placement and parent constraints.
 * [size] sets a 40, 80, or 96 dp square. Small reserves a 48 dp touch target when space allows.
 * [tone] selects the Primary or Secondary roles from the active theme.
 */
@Composable
fun Fab(
    modifier: Modifier = Modifier,
    icon: Painter,
    contentDescription: String? = null,
    onClick: () -> Unit,
    tone: FabTone = FabTone.Primary,
    size: FabSize = FabSize.Medium,
) {
    FabInteractiveContent(
        modifier = modifier,
        icon = icon,
        label = null,
        description = contentDescription,
        onClick = onClick,
        tone = tone,
        size = size,
    )
}

/**
 * Displays a floating action with a localized [label] and a decorative trailing [icon].
 *
 * The icon follows the logical end. The label stays on one line and ellipsizes under
 * tight width constraints. [size] sets a minimum visual height of 40, 80, or 96 dp;
 * measured text can increase the height within parent constraints.
 * [modifier] controls placement and parent constraints. [tone] selects the Primary
 * or Secondary roles from the active theme. [onClick] runs when the action is activated.
 */
@Composable
fun ExtendedFab(
    modifier: Modifier = Modifier,
    label: String,
    icon: Painter,
    onClick: () -> Unit,
    tone: FabTone = FabTone.Primary,
    size: FabSize = FabSize.Medium,
) {
    FabInteractiveContent(
        modifier = modifier,
        icon = icon,
        label = label,
        description = null,
        onClick = onClick,
        tone = tone,
        size = size,
    )
}

@Preview(name = "Primary FAB - Light", showBackground = true)
@Preview(
    name = "Primary FAB - Dark",
    showBackground = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES,
)
@Composable
private fun PrimaryFabPreview() {
    FabPreview(tone = FabTone.Primary)
}

@Preview(name = "Secondary FAB - Light", showBackground = true)
@Preview(
    name = "Secondary FAB - Dark",
    showBackground = true,
    uiMode = Configuration.UI_MODE_NIGHT_YES,
)
@Composable
private fun SecondaryFabPreview() {
    FabPreview(tone = FabTone.Secondary)
}

@Composable
private fun FabPreview(tone: FabTone) {
    val theme = AyanTheme(darkTheme = isSystemInDarkTheme())
    AyanTheme(theme = theme) {
        Column(
            modifier = Modifier
                .background(theme.colors.background.default)
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            for (size in FabSize.entries) {
                Row(
                    horizontalArrangement = Arrangement.spacedBy(16.dp),
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    val icon = painterResource(R.drawable.ds_chevron_end)
                    Fab(
                        icon = icon,
                        contentDescription = "Continue",
                        onClick = {},
                        tone = tone,
                        size = size,
                    )
                    ExtendedFab(
                        label = "Continue",
                        icon = icon,
                        onClick = {},
                        tone = tone,
                        size = size,
                    )
                }
            }
        }
    }
}
