# Ayan Android Design System

Shared Jetpack Compose theme and components for Ayan Android projects. The
`:designsystem` module provides colors, typography, corner radii, spacing, and
buttons. The `:app` module hosts a sample gallery and supplies its own font.

## Build and verify

Install Android SDK Platform 37 and set `ANDROID_HOME` or configure `sdk.dir`
in your local `local.properties`. Use the committed Gradle Wrapper. The project
uses Gradle 9.6.0, AGP 9.3.0, Kotlin 2.4.0, and Compose BOM `2025.05.01`.
The daemon configuration requests JetBrains Runtime 25. Both modules target
JVM 17 and support Android API 21 and newer.

```sh
./gradlew :designsystem:assembleDebug :designsystem:testDebugUnitTest :designsystem:lintDebug
./gradlew :app:checkDebugAarMetadata :app:assembleDebug :app:lintDebug
```

The app's debug Compose Preview dependencies use the same BOM as the other
Compose dependencies. After changing Gradle configuration, sync the project in
Android Studio before opening a Preview.

## Run the sample app

Run the `app` configuration in Android Studio on an emulator or device. With one
device connected, you can also run:

```sh
./gradlew :app:installDebug
adb shell am start -n ir.ayantech.designsystem.sample/.MainActivity
```

The app opens **Theme foundations**. Select **System**, **Light**, or **Dark**.
Open **Colors**, **Typography**, or **Button demo** from the top of the gallery
for a dedicated screen in the selected appearance.
Use **Back to theme foundations** or the system Back action to return.

- **Colors** shows Light and Dark side by side for the numbered palettes and
  named roles, with HEX values for each swatch.
- **Typography** shows the text styles for all four weights with their font
  sizes and line heights. The sample uses Light, Regular, Medium, and Bold
  IRANSansXFaNum faces.
- The main gallery also shows corner radii, spacing, and icon and stroke samples.
  **Button demo** uses the selected appearance and demonstrates button styles,
  tap handling, loading, and disabled states. Its filled Secondary button
  switches between the Gas palette and the default colors in both Light and Dark.

Open [ThemeSamplesPreview.kt](app/src/debug/kotlin/ir/ayantech/designsystem/sample/ThemeSamplesPreview.kt)
with the app's Debug variant selected. Colors, Typography, and Buttons each have
Light and Dark previews. The Dark Buttons preview uses Persian RTL. Use
**Interactive Mode** to scroll in the IDE or **Run Preview** to open an individual
preview on a device.

With the Debug app installed, open **Button gallery** from the device launcher
or run:

```sh
adb shell am start -n ir.ayantech.designsystem.sample/.ButtonGalleryActivity
```

Select Light or Dark, English or Persian, a tone, and a state to see all five sizes in Filled,
Outlined, and Text together. **Enabled** responds to real touch, keyboard,
and pointer input. **Hovered**, **Focused**, and **Pressed** hold their
respective appearances for comparison. Each specimen has a chevron at both
logical ends. Primary Loading replaces the leading chevron with the spinner
in the same slot. Other tones show the disabled fallback.

Open [ButtonMatrixPreview.kt](app/src/debug/kotlin/ir/ayantech/designsystem/sample/ButtonMatrixPreview.kt)
for the same matrix in Android Studio. Each tone has a Light and Dark preview
in English LTR and Persian RTL, with all six states. Use **Run Preview** to open
a scrollable matrix for the selected theme and language on a device.

Open [ButtonUsagePreview.kt](app/src/debug/kotlin/ir/ayantech/designsystem/sample/ButtonUsagePreview.kt)
for public API examples with text-only content, a leading icon, a trailing icon,
both icons, and a full-width wrapping label. The previews include Light,
Dark Persian RTL, and a 320 dp Persian layout at 180% font scale. Interactive
Mode exercises the counter and reset action, with Loading and Disabled examples
kept inactive.

The sample's Debug and Release APKs use the shared `fake-signing.jks` and the
public development defaults in `gradle.properties`. Use these APKs for local
and non-production builds. See the [team signing policy](docs/team/Ayan-Android-Project-Policies.md#signing-configuration).

## Sample app screenshots

The Colors and Typography screenshots were captured from the Debug app on a
Pixel 10 Pro XL emulator.

| Screen | Light | Dark |
| --- | --- | --- |
| Colors | <img src="docs/screenshots/colors-light.png" alt="Colors screen in Light mode, showing the Light and Dark palette columns" width="270"> | <img src="docs/screenshots/colors-dark.png" alt="Colors screen in Dark mode, showing the Light and Dark palette columns" width="270"> |
| Typography | <img src="docs/screenshots/typography-light.png" alt="Typography screen in Light mode with font sizes and line heights" width="270"> | <img src="docs/screenshots/typography-dark.png" alt="Typography screen in Dark mode with font sizes and line heights" width="270"> |

The button gallery screenshots were captured on a physical Android 15 phone.
Each image pairs the Primary **Enabled** matrix on the left with **Loading** on
the right. The spinner replaces the leading chevron and the label and trailing
chevron stay in place.

| Button gallery | Light | Dark |
| --- | --- | --- |
| English (LTR) | <img src="docs/screenshots/buttons-light.png" alt="English Primary button gallery in Light mode, comparing Enabled on the left with Loading on the right" width="420"> | <img src="docs/screenshots/buttons-dark.png" alt="English Primary button gallery in Dark mode, comparing Enabled on the left with Loading on the right" width="420"> |
| Persian (RTL) | <img src="docs/screenshots/buttons-persian-light.png" alt="Persian Primary button gallery in Light mode, showing the spinner to the right of the label in Loading" width="420"> | <img src="docs/screenshots/buttons-persian-dark.png" alt="Persian Primary button gallery in Dark mode, showing the spinner to the right of the label in Loading" width="420"> |

## Use the library

Add `implementation(project(":designsystem"))` to a consumer that includes the
library as a module. Create a theme using the app's selected appearance and font.

```kotlin
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.font.FontFamily
import ir.ayantech.designsystem.compose.theme.AyanTheme
import ir.ayantech.designsystem.compose.theme.AyanTypography

@Composable
fun ThemedTitle(title: String, appFontFamily: FontFamily) {
    val theme = AyanTheme(
        darkTheme = isSystemInDarkTheme(),
        typography = AyanTypography(appFontFamily),
    )

    AyanTheme(theme = theme) {
        Text(text = title, style = AyanTheme.typography.text5Bold)
    }
}
```

The `compose.theme` package contains the public theme types. Within the host,
read the active model through `AyanTheme.current` or its companion accessors.
Nested hosts apply their own values to their content. Plain Material 3 `Text`
inherits `text3Regular` and `neutral10`. Components can apply other tokens to
their own colors, typography, and shapes.

- `AyanTheme.colors` exposes eight numbered palette families with ten steps each
  and 201 named roles across Text, Action, Border, Icon, Background, and Layer.
  Roles reference the selected mode's base color where mapped. Service icon and
  plate values are stored directly. [Design System color tables](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=7803-45645)
- `AyanTheme.typography` exposes 38 styles. For example, Figma's Text 9 Medium
  is `text9Medium`. Font size and line height use `sp`. [Typography audit](PLAN.md#figma-typography-audit)
- `AyanTheme.radius` exposes 10 corner radii and `AyanTheme.spacing` exposes
  17 spacing tokens, all in `Dp`. For example, use
  `RoundedCornerShape(AyanTheme.radius.radiusMedium)` for a Compose shape.
  `spaceNegative4` is available for signed offsets. The sample uses
  `space2XLarge` for its screen inset. [Figma 4 Grid](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=10-20)

### Buttons

Call the button composables inside `AyanTheme`. The presets fix the tone and
let the caller override the style. Each preset defaults to `Medium` and `Ready`.

| Composable | Tone | Default style | Use |
| --- | --- | --- | --- |
| `PrimaryButton` | `Primary` | `Filled` | Main action, such as Continue or Save |
| `SecondaryButton` | `Secondary` | `Outlined` | Supporting action, such as Cancel |
| `ErrorButton` | `Error` | `Filled` | Destructive action, such as Remove |

Derive `status` from the screen state. In this example, submitting takes
precedence over availability. The caller supplies localized labels.

```kotlin
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import ir.ayantech.designsystem.compose.component.button.AyanButtonStatus
import ir.ayantech.designsystem.compose.component.button.PrimaryButton
import ir.ayantech.designsystem.compose.component.button.SecondaryButton

@Composable
fun CheckoutButtons(
    continueLabel: String,
    cancelLabel: String,
    canContinue: Boolean,
    isSubmitting: Boolean,
    onContinue: () -> Unit,
    onCancel: () -> Unit,
) {
    val status = when {
        isSubmitting -> {
            AyanButtonStatus.Loading
        }

        !canContinue -> {
            AyanButtonStatus.Disabled
        }

        else -> {
            AyanButtonStatus.Ready
        }
    }

    Column {
        PrimaryButton(
            label = continueLabel,
            onClick = onContinue,
            modifier = Modifier.fillMaxWidth(),
            status = status,
        )
        SecondaryButton(label = cancelLabel, onClick = onCancel)
    }
}
```

Use `ErrorButton(label = removeLabel, onClick = onRemove)` for a destructive
action. Use `AyanButton` to choose the style and tone independently. Both are
in `ir.ayantech.designsystem.compose.component.button`.

```kotlin
import ir.ayantech.designsystem.compose.component.button.AyanButton
import ir.ayantech.designsystem.compose.component.button.AyanButtonSize
import ir.ayantech.designsystem.compose.component.button.AyanButtonStyle
import ir.ayantech.designsystem.compose.component.button.AyanButtonTone

AyanButton(
    label = retryLabel,
    onClick = onRetry,
    style = AyanButtonStyle.Text,
    tone = AyanButtonTone.Warning,
    size = AyanButtonSize.Large,
    trailingIcon = retryIcon,
)
```

| `AyanButton` parameter | Options |
| --- | --- |
| `label` | Required localized button text |
| `onClick` | Required callback for activation |
| `modifier` | Layout constraints, such as `Modifier.fillMaxWidth()` |
| `style` | `Filled` (default), `Outlined`, `Text` |
| `tone` | `Primary` (default), `Secondary`, `Error`, `Warning`, `Success` |
| `size` | `Small` (24 dp), `Medium` (32 dp, default), `Large` (40 dp), `ExtraLarge` (48 dp), `DoubleExtraLarge` (56 dp) |
| `status` | `Ready` (default), `Disabled`, `Loading` |
| `leadingIcon`, `trailingIcon` | Optional decorative `Painter` values at logical start and end |

- `Ready` enables activation. The button manages hover, focus, and press.
  `Disabled` and `Loading` block activation. Primary Loading replaces the
  leading icon with a spinner, keeps the trailing icon, and exposes a localized
  loading state. Other tones use their disabled appearance in Loading.
- The listed sizes are minimum visual heights. Labels wrap and the button can
  grow with system font scaling. The touch target is at least `48 × 48 dp`
  when parent constraints allow. Use auto-mirrored painters for directional icons.
  Create vector painters at each button call site when mixing icon sizes.
- Supply `AyanActionPalettes` on `AyanTheme` and use an `AyanActionPaletteSet`
  for each customized tone. The theme selects the `light` or `dark` entry using
  `darkTheme`. A missing entry uses the built-in color roles for that appearance.
  Disabled buttons use the shared disabled roles.
  Loading indicators use the matching Icon role. In the focused state, Filled
  changes its fill, Outlined uses its focus border, and Text changes its foreground.

Button demo shows the public API in a running screen. The roadmap records the
design decisions and verification status.
[Button demo source](app/src/main/kotlin/ir/ayantech/designsystem/sample/ButtonDemo.kt) · [Button roadmap](PLAN.md#t04-complete-the-button-against-the-accepted-theme)
