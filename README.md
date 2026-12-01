# Ayan Android Design System

Shared Jetpack Compose theme for Ayan Android projects. The `:designsystem`
module provides colors, typography, corner radii, and spacing. The `:app` module
hosts a sample gallery and supplies its own font.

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
Open **Colors** or **Typography** from the top of the gallery for a dedicated
scrollable screen in the selected appearance. Use **Back to theme foundations**
or the system Back action to return.

- **Colors** shows Light and Dark side by side for the numbered palettes and
  named roles, with HEX values for each swatch.
- **Typography** shows the text styles for all four weights with their font
  sizes and line heights. The sample uses Light, Regular, Medium, and Bold
  IRANSansXFaNum faces.
- The main gallery also shows corner radii, spacing, and icon and stroke samples.
  The **Button demo** entry opens a placeholder screen. The shared button
  component is planned as separate work.

Open [ThemeSamplesPreview.kt](app/src/debug/kotlin/ir/ayantech/designsystem/sample/ThemeSamplesPreview.kt)
with the app's Debug variant selected for four Android Studio previews. Colors
and Typography each have a Light and Dark preview. Use **Interactive Mode** to
scroll in the IDE or **Run Preview** to open an individual preview on a device.

The sample's Debug and Release APKs use the shared `fake-signing.jks` and the
public development defaults in `gradle.properties`. Use these APKs for local
and non-production builds. See the [team signing policy](docs/team/Ayan-Android-Project-Policies.md#signing-configuration).

## Sample app screenshots

Captured from the running Debug app on a Pixel 10 Pro XL emulator.

| Screen | Light | Dark |
| --- | --- | --- |
| Colors | <img src="docs/screenshots/colors-light.png" alt="Colors screen in Light mode, showing the Light and Dark palette columns" width="270"> | <img src="docs/screenshots/colors-dark.png" alt="Colors screen in Dark mode, showing the Light and Dark palette columns" width="270"> |
| Typography | <img src="docs/screenshots/typography-light.png" alt="Typography screen in Light mode with font sizes and line heights" width="270"> | <img src="docs/screenshots/typography-dark.png" alt="Typography screen in Dark mode with font sizes and line heights" width="270"> |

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

For planned work and verification gaps, see the [roadmap](PLAN.md). The Button
audit in that document records earlier prototypes and Figma findings.
