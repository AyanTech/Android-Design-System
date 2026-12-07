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
The **Theme color sample** directly below the selector shows the active
`palette.primary02` color and its HEX value.
Open **Colors** or **Typography** from the top of the gallery for a dedicated
scrollable screen in the selected appearance. Use **Back to theme foundations**
or the system Back action to return.

- **Colors** shows Light and Dark side by side for the numbered palettes and
  named roles, with HEX values for each swatch. **Service colors** appears after
  the numbered palettes and before the text roles.
- **Typography** shows the text styles for all four weights with their font
  sizes and line heights. The sample uses Light, Regular, Medium, and Bold
  IRANSansXFaNum TTFs at weights 300, 400, 500, and 700. The bundled files match
  the designer's `Farsi numerals` files byte for byte.
- The main gallery also shows corner radii, spacing, and icon and stroke samples.
  The **Button demo** entry opens a placeholder screen. The shared button
  component is planned as separate work.

The sample's Debug and Release APKs use the shared `fake-signing.jks` and the
public development defaults in `gradle.properties`. Use these APKs for local
and non-production builds. See the [team signing policy](docs/team/Ayan-Android-Project-Policies.md#signing-configuration).

## View Compose previews in Android Studio

1. Sync the Gradle project and select the `debug` variant for `:app` in
   **Build Variants**. The preview file lives in the `app/src/debug` source set.
2. Open [ThemeSamplesPreview.kt](app/src/debug/kotlin/ir/ayantech/designsystem/sample/ThemeSamplesPreview.kt)
   and select **Split** or **Design** in the editor. The panel shows Light and
   Dark previews for **Colors**, **Service colors**, and **Typography**.
3. Start **Interactive Mode** on **Theme color sample – Interactive** and
   select **Light** or **Dark** to see the swatch and its HEX value update.
   Interactive Mode also lets you scroll through the other samples.
4. Use **Run Preview** to launch a single sample on a connected device or emulator.
   When using **Run Preview**, the device supplies the configuration for
   settings such as the preview's night mode. See the
   [Compose Preview guide](https://developer.android.com/develop/ui/compose/tooling/previews).

Run the sample app to navigate the full **Theme foundations** gallery and use
its appearance controls.

## Sample app source guide

`:app` consumes `:designsystem` and supplies the sample font, brand palettes,
navigation, and gallery. Shared theme APIs and token definitions live in
`:designsystem`.

| File | Responsibility |
| --- | --- |
| [MainActivity.kt](app/src/main/kotlin/ir/ayantech/designsystem/sample/MainActivity.kt) | `MainActivity` launches the gallery, remembers the selected screen and appearance, and handles Back navigation and system bar appearance. The file also defines `SampleFont`, the sample Light and Dark brand palettes, and the Button demo placeholder. |
| [ThemeGallery.kt](app/src/main/kotlin/ir/ayantech/designsystem/sample/ThemeGallery.kt) | `ThemeGallery` builds the **Theme foundations** screen, applies the sample theme, and shows the appearance, brand, and navigation controls. `GalleryMode` represents System, Light, and Dark. |
| [ThemeSamplesScreen.kt](app/src/main/kotlin/ir/ayantech/designsystem/sample/ThemeSamplesScreen.kt) | `SampleScreen` lists the gallery destinations. `ThemeSamplesScreen` provides the scrollable Colors and Typography screens used by both the app and IDE previews. In the app, it also shows the Back control. |
| [GalleryColors.kt](app/src/main/kotlin/ir/ayantech/designsystem/sample/GalleryColors.kt) | `galleryColors()` renders the numbered palettes and named roles with side-by-side Light and Dark swatches and HEX values. `ServiceColorSwatches()` is shared by the Colors screen and the standalone Service colors previews. |
| [ThemeGallerySamples.kt](app/src/main/kotlin/ir/ayantech/designsystem/sample/ThemeGallerySamples.kt) | Contains the composables that render typography, corner radius, spacing, icon, and stroke samples using the active theme. |
| [ThemeSamplesPreview.kt](app/src/debug/kotlin/ir/ayantech/designsystem/sample/ThemeSamplesPreview.kt) | Defines the debug-only `@Preview` entry points and reuses the gallery's Colors, Typography, and Service colors content. |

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
        val colors = AyanTheme.colors
        Text(
            text = title,
            color = colors.palette.neutral10,
            style = AyanTheme.typography.text5Bold,
        )
    }
}
```

The `compose.theme` package contains the theme host, typography, and geometry.
The `compose.theme.color` package contains `AyanColors`, the numbered palette,
and the semantic color role types. Within the host,
read the active model through `AyanTheme.current` or its companion accessors.
Nested hosts apply their own values to their content. Plain Material 3 `Text`
inherits `text3Regular` and `palette.neutral10`. Components can apply other
tokens to their own colors, typography, and shapes.

- `AyanTheme.colors` exposes 201 named roles through `text`, `action`, `border`,
  `icon`, `background`, `layer`, and `service`. With the local `colors` shown
  above, use `colors.text.disabled` for disabled text or
  `colors.palette.primary01` for a numbered base color. The palette contains
  eight families with ten steps each. Mapped roles reference the active mode's
  palette. Use `colors.service.bill` and `colors.service.plate` for service
  colors. The Service Colors table lists the same swatches and HEX values in
  Light and Dark. [Service Colors](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=7803-49260) · [Design System color tables](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=7803-45645)
- `AyanTheme.typography` exposes 38 styles. For example, Figma's Text 9 Medium
  is `text9Medium`. Font size and line height use `sp`. [Typography audit](PLAN.md#figma-typography-audit)
- `AyanTheme.radius` exposes 10 corner radii and `AyanTheme.spacing` exposes
  17 spacing tokens, all in `Dp`. For example, use
  `RoundedCornerShape(AyanTheme.radius.radiusMedium)` for a Compose shape.
  `spaceNegative4` is available for signed offsets. The sample uses
  `space2XLarge` for its screen inset. [Figma 4 Grid](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=10-20)

### Read colors in a Hook

Compose screens read `val colors = AyanTheme.colors` inside the nearest
`AyanTheme` host. For a Fragment with a `ComposeView`, install the host inside
`setContent`. A Fragment that draws native Views can create the same theme model
from its selected appearance and convert Compose colors to Android color ints.

```kotlin
import android.content.res.Configuration
import android.widget.TextView
import androidx.compose.ui.graphics.toArgb
import ir.ayantech.designsystem.compose.theme.AyanTheme

fun styleHookTitle(title: TextView) {
    val uiMode = title.resources.configuration.uiMode
    val nightMode = uiMode and Configuration.UI_MODE_NIGHT_MASK
    val theme = AyanTheme(darkTheme = nightMode == Configuration.UI_MODE_NIGHT_YES)
    val colors = theme.colors

    title.setTextColor(colors.palette.neutral10.toArgb())
    title.setBackgroundColor(colors.background.default.toArgb())
}
```

### Supply a Hook's brand colors

The host app owns the brand configuration. Keep each Hook's approved colors in
the app's resources or branding configuration and pass its action palettes to
the theme host. In Hooki, `HookDesignSystem.colorPrimary` is a resource ID.
In Compose, resolve it with `colorResource(id = designSystem.colorPrimary)`.
In a Fragment, resolve it with `ContextCompat.getColor(requireContext(), id)`
and convert the result with `Color(argb)` when building a Compose palette.

`AyanActionColors` pairs an action's container and content colors. Create an
`AyanActionPalette` with the Hook's approved `enabled`, `hovered`, `focused`,
`pressed`, and `pressedSubtleContainer` values. Set `loading` when the design
specifies a separate pair. It defaults to `pressed`. Group Light and Dark
palettes by tone with `AyanActionPaletteSet`.

```kotlin
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.font.FontFamily
import ir.ayantech.designsystem.compose.theme.AyanActionPalette
import ir.ayantech.designsystem.compose.theme.AyanActionPaletteSet
import ir.ayantech.designsystem.compose.theme.AyanActionPalettes
import ir.ayantech.designsystem.compose.theme.AyanTheme
import ir.ayantech.designsystem.compose.theme.AyanTypography

@Composable
fun HookTheme(
    darkTheme: Boolean,
    fontFamily: FontFamily,
    primaryLight: AyanActionPalette,
    primaryDark: AyanActionPalette,
    content: @Composable () -> Unit,
) {
    val theme = AyanTheme(
        darkTheme = darkTheme,
        typography = AyanTypography(fontFamily),
        actionPalettes = AyanActionPalettes(
            primary = AyanActionPaletteSet(light = primaryLight, dark = primaryDark),
        ),
    )
    AyanTheme(theme = theme, content = content)
}
```

The host can also configure `secondary`, `error`, `warning`, or `success`.
Omitted modes and tones use the corresponding defaults when an action
component resolves its palette. `AyanTheme.colors` still exposes the shared
base palette and semantic roles, including `colors.action`. A Hook that draws
its own branded action should use the brand palette supplied by its host for
that action. See the [sample brand palettes](app/src/main/kotlin/ir/ayantech/designsystem/sample/MainActivity.kt)
for concrete Light and Dark state values.

For planned work and verification gaps, see the [roadmap](PLAN.md). The Button
audit in that document records earlier prototypes and Figma findings.
