# Ayan Android Design System

Shared Jetpack Compose theme and button for Ayan Android projects. The `:designsystem` library owns component tokens, rendering, and interactions. An app hosts the theme and supplies brand colors. The calling screen supplies the label, action, and availability.

## Package layout

The library source starts at `ir.ayantech.designsystem`.

| Package | Contents |
| --- | --- |
| `compose.theme` | The Compose theme host, colors, typography, corner radii, spacing, and layout references |
| `compose.component.button` | The button API, variant options, and internal state and token resolution |

Add each new Compose component under `compose.component.<name>` and mirror its package in previews and tests. Components read the shared theme and own their variant and interaction logic. Android View implementations can use `view.component.<name>` when introduced.

## Build and verify

Install Android SDK Platform 37 and set `ANDROID_HOME` or configure `sdk.dir` in your local `local.properties`. The Gradle Wrapper uses Gradle 9.6.0, AGP 9.3.0, and Kotlin 2.4.0. The existing Gradle Daemon configuration requests JetBrains Runtime 25. Both modules target JVM 17 and support Android API 21 and newer. The Compose BOM matches the Hooki baseline, `2025.05.01`.

```sh
./gradlew :designsystem:assembleDebug :designsystem:testDebugUnitTest :designsystem:lintDebug
```

Open [ThemeSamplesPreview.kt](app/src/debug/kotlin/ir/ayantech/designsystem/sample/ThemeSamplesPreview.kt)
in Android Studio with the app's Debug variant selected. Colors and Typography
each have Light and Dark previews. Use Interactive Mode to scroll through the
samples.

## Run the sample app

Select the `app` run configuration in Android Studio and run it on an emulator or device
(API 21 or newer). With one device connected, you can also run:

```sh
./gradlew :app:installDebug
adb shell am start -n ir.ayantech.designsystem.sample/.MainActivity
```

The sample opens **Theme foundations**. Select **System**, **Light**, or **Dark** to preview the
theme. The Colors section compares Light and Dark side by side for all eight Figma
color families, with a step number and HEX value on every swatch. **Use sample brand**
applies the sample’s Primary colors to the button. Select **Colors** or **Typography**
from the top of the gallery to open the corresponding screen in the selected
appearance. Use **Back to theme foundations** to return.
The gallery also includes the text scale, corners, spacing, layout grid, icon and stroke
samples. [Color Option Tokens](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=1526-7437)

The existing **Button demo** is available from the gallery. Tap either **Add a tap** button to
increment the counter and enable **Reset count**. The Primary loading example shows a spinner
and retains its end icon. The Secondary loading example uses disabled styling. Neither loading
example increments the counter.

Use **Use sample brand colors** to switch palettes on the same buttons. The screen follows
system light/dark mode and supports English and Persian. Use the long-label example to check
wrapping and end-icon placement at larger text and display settings.

The sample passes the Light, Regular, Medium, and Bold weights of IRANSansXFaNum
to `AyanTheme` through `fontFamily`. Consumer apps can supply a font from their own resources.

Debug and release sample APKs use the shared `fake-signing.jks` and public development
defaults in `gradle.properties`. These artifacts are for local development only.

## Use the library

For a project that includes the library as a module, add `implementation(project(":designsystem"))` to the consumer module.

```kotlin
import ir.ayantech.designsystem.compose.component.button.AyanButton
import ir.ayantech.designsystem.compose.theme.AyanTheme

AyanTheme {
    AyanButton(
        label = stringResource(R.string.continue_action),
        onClick = onContinue,
    )
}
```

Update earlier root-package imports to use `compose.theme` for theme types and factories and `compose.component.button` for the button and its options.

The defaults are `Filled`, `Primary`, `Medium`, and `Ready`. Select `Outlined` or `Text` for a different surface treatment. The button wraps its content by default and accepts normal Compose modifiers for placement and width. It reserves a 48 dp minimum interactive area within normal parent constraints. Its visual height can grow for wrapping and font scaling. Supply decorative painters through `leadingIcon` and `trailingIcon` for the logical start and end slots.

Drive `status` from screen state. `Disabled` and `Loading` block activation. Primary Loading uses a spinner at logical start, retains the label and trailing icon, and exposes a localized loading state description. The other tones render the matching disabled variant while loading. While ready, press takes visual precedence over focus and hover. A focused press retains an independent focus indicator.

## Shared custom theme

`AyanTheme` is an immutable model that holds colors, typography, corner radii,
and spacing. Create a model for each mode you support and pass it to the Compose
host. Inside a host, use
`AyanTheme.current` or the companion accessors such as `AyanTheme.colors`.

Plain Material 3 `Text` inherits `text3Regular` and `neutral10` from this host.
Components such as Material buttons can supply their own text defaults for their
content. Set component colors, typography, and shapes from Ayan tokens where needed.

The theme selects Light or Dark values for the Color Option Tokens in `AyanColors`.
Read numbered properties such as `AyanTheme.colors.primary08` and
`AyanTheme.colors.neutral01`. Each mode has ten steps for Primary, Secondary,
Tertiary, Info, Warning, Error, Success, and Neutral. `AyanTheme(theme = theme)` is
the Compose entry point. [Color Option Tokens](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=1526-7437)

When supplying a custom Primary palette, choose an enabled content color that
contrasts with its container and a pressed subtle container that contrasts with
the button's pressed foreground.

The gallery compares the Light and Dark values for Text, Action, Border, Icon,
Background, and Layer roles. Read them through named properties such as
`AyanTheme.colors.textGray1` and `AyanTheme.colors.actionPrimary`. Each mode
uses the matching base palette values. The supported service icon and plate
roles store their values directly. [Design System color tables](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=7803-45645)

`AyanTypography` exposes the [inspected IRANSansXVF styles](PLAN.md#figma-typography-audit)
as properties with Kotlin names. For example, Figma's `Text 9_Medium` is
`text9Medium`. Pass the app-owned font family to the typography constructor. Sizes
and line heights are in sp.

```kotlin
val theme = AyanTheme(
    darkTheme = isSystemInDarkTheme(),
    typography = AyanTypography(appFontFamily),
)

AyanTheme(theme = theme) {
    BasicText(
        text = title,
        style = AyanTheme.typography.text5Bold.copy(color = AyanTheme.colors.neutral10),
    )
    AyanButton(
        label = actionLabel,
        onClick = onAction,
        labelTextStyle = AyanTheme.typography.text9Medium,
    )
}
```

Nested hosts restore their parent's values when their content ends. Each host resolves its
own defaults and explicit overrides. `AyanTheme.radius` and `AyanTheme.spacing`
expose the shared Figma scales as direct `Dp` properties, such as `radiusMedium`
and `space2XLarge`. Pass a radius to `RoundedCornerShape` when a Compose API
expects a shape. `spaceNegative4` is a signed spacing token for offsets. The
sample uses `space2XLarge` for its screen inset. [4 Grid](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=10-20)
`AyanTheme.grids` gives the six Figma layout guide styles, including the
`xLarge` and `xLargePlus` 1366 dp references.
Use app or screen width constraints to choose an appropriate layout.

The default button shape uses the shared medium role for Small and the large role for
other sizes. When no explicit label style is supplied, the button reads
`text11Bold` for Small and `text10Bold` for the other sizes. Both use a 24 sp line
height. Migrate previous `AyanTextStyle.Text9Medium` references to
`AyanTheme.typography.text9Medium`.

## Apply brand colors

Provide one `AyanPrimaryActionPalette` per mode through
`AyanTheme.primaryActionPalette`. It customizes Primary action colors for the
button. Supply the app’s approved font through `AyanTypography`.

```kotlin
val darkTheme = isSystemInDarkTheme()
val defaults = AyanTheme(
    darkTheme = darkTheme,
    typography = AyanTypography(appFontFamily),
)
val primary = if (darkTheme) {
    appDarkPrimaryActions
} else {
    appLightPrimaryActions
}
val theme = defaults.copy(primaryActionPalette = primary)

AyanTheme(theme = theme) {
    Content()
}
```

## Token status

The [foundation audit](PLAN.md#t01-foundation-audit--2026-11-29) records the Figma
sources, [Dark test values](PLAN.md#dark-test-values), and remaining access needs.
The [historical Button audit](PLAN.md#t01-findings--2026-11-25) records the loading
indicator geometry, contrast fallback, and component details awaiting review.

Contact the Ayan Mobile team for library ownership, design alignment, and integration decisions. The repository builds an Android library, which requires no app signing.
