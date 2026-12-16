package ir.ayantech.designsystem.compose.component.bottomsheet

import androidx.compose.runtime.Composable
import androidx.compose.runtime.SideEffect
import androidx.compose.ui.platform.LocalView
import androidx.compose.ui.window.DialogWindowProvider
import androidx.core.view.WindowCompat
import ir.ayantech.designsystem.compose.theme.AyanTheme

@Composable
internal fun BottomSheetWindow() {
    val view = LocalView.current
    val window = (view.parent as? DialogWindowProvider)?.window
    val darkTheme = AyanTheme.current.darkTheme
    SideEffect {
        if (window != null) {
            WindowCompat.getInsetsController(window, window.decorView).apply {
                isAppearanceLightStatusBars = !darkTheme
                isAppearanceLightNavigationBars = !darkTheme
            }
        }
    }
}
