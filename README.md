# Ayan Android Design System

Shared Jetpack Compose theme and components for Ayan Android projects. The
`:designsystem` module provides colors, typography, corner radii, spacing, and
buttons, including floating action buttons. The `:app` module hosts a sample
gallery and supplies its own font.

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
Open **Colors**, **Typography**, or **Button demo** from the top of the gallery
for a dedicated screen in the selected appearance. Use **Back to theme foundations**
or the system Back action to return.

- **Colors** shows Light and Dark side by side for the numbered palettes and
  named roles, with HEX values for each swatch. **Service colors** appears after
  the numbered palettes and before the text roles.
- **Typography** shows the text styles for all four weights with their font
  sizes and line heights. The sample uses Light, Regular, Medium, and Bold
  IRANSansXFaNum TTFs at weights 300, 400, 500, and 700. The bundled files match
  the designer's `Farsi numerals` files byte for byte.
- The main gallery also shows corner radii, spacing, and icon and stroke samples.
  **Button demo** demonstrates button styles, tap handling, loading, and disabled
  states. Its filled Secondary button switches between the Gas palette and the
  default colors in both Light and Dark.

The sample's Debug and Release APKs use the shared `fake-signing.jks` and the
public development defaults in `gradle.properties`. Use these APKs for local
and non-production builds. See the [team signing policy](docs/team/Ayan-Android-Project-Policies.md#signing-configuration).

## View Compose previews in Android Studio

For new or deliberately revised Compose component APIs, place required parameters
first, then `modifier: Modifier = Modifier` as the first optional parameter, other
optional parameters, and a trailing composable content lambda when applicable.
`modifier` does not need to be the first parameter overall. Existing APIs may
retain their order for compatibility; document deliberate exceptions. Use named
arguments when calling existing components, whose parameter order may differ.

Open `AyanButton.kt` in Split or Design mode for local Light and Dark previews
of Filled, Outlined, Text, Loading, and Disabled buttons. The public button enums
live alongside it in `AyanButtonTypes.kt`. The sample previews below provide
the full button matrix and usage examples.

Open `AyanFab.kt` for separate Primary and Secondary previews in Light and Dark.
Each preview includes icon-only and Extended FABs in Small, Medium, and Large.
The public API and previews stay in `AyanFab.kt`; `FabContent.kt` owns internal
content and interaction handling, and `FabSurface.kt` owns surface modifiers,
focus outlines, shadows, and pressed effects.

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

With the Debug app installed, open **Button gallery** from the device launcher
or run:

```sh
adb shell am start -n ir.ayantech.designsystem.sample/.ButtonGalleryActivity
```

Select **Text buttons**, **Icon buttons**, or **FAB**, then choose Light or Dark,
English or Persian, a tone, and a state. Text and Icon Button matrices show five
sizes in Filled, Outlined, and Text groups, stacked vertically. FAB shows icon-only
and Extended forms in three sizes with Primary and Secondary tones.
**Enabled** responds to real touch, keyboard,
and pointer input. **Hovered**, **Focused**, and **Pressed** hold their
respective appearances for comparison. Each text button specimen has a chevron at both
logical ends. Primary Loading replaces the leading chevron with the spinner
in the same slot. Icon Button replaces its icon instead. Other tones show the
disabled fallback. FAB has four interaction states and no Disabled or Loading status.

Open [ButtonMatrixPreview.kt](app/src/debug/kotlin/ir/ayantech/designsystem/sample/ButtonMatrixPreview.kt)
for the same matrix in Android Studio. Each tone has a Light and Dark preview
in English LTR and Persian RTL, with all six states. Use **Run Preview** to open
a scrollable matrix for the selected theme and language on a device.

Open [ButtonUsagePreview.kt](app/src/debug/kotlin/ir/ayantech/designsystem/sample/ButtonUsagePreview.kt)
for public API examples with text-only content, a leading icon, a trailing icon,
both icons, and a full-width single-line label with ellipsis when needed.
The previews include Light,
Dark Persian RTL, and a 320 dp Persian layout at 180% font scale. Interactive
Mode exercises the counter and reset action, with Loading and Disabled examples
kept inactive.

## Text field API names

Text field APIs use the `ir.ayantech.designsystem.compose.component.textfield`
package without the `Ayan` prefix: `TextField`, `NumberField`, `TextFieldIconButton`,
`TextFieldIcon`, `TextFieldStyle`, `TextFieldSize`, `TextFieldMode`, and
`TextFieldStatus`. Update previous `Ayan`-prefixed imports and usages when
upgrading, and recompile consumers. Select this package explicitly when another
library provides the same component name.

`TextField`, `NumberField`, and `TextFieldIconButton` place required parameters before
`modifier`, which is their first optional parameter. Update positional calls that
previously passed `modifier` first and recompile consumers. Named calls retain
the same argument names.

`TextFieldIconButton` replaces the previous `TextFieldAction` name. Update imports
and calls when upgrading.

## Number field controls

`NumberField` accepts `incrementIcon` and `decrementIcon` painters. Defaults use
plus and minus artwork. These controls occupy logical start and end, respectively,
so their physical sides follow the layout direction. Changing the artwork preserves
the localized increment/decrement accessibility labels and action semantics.

`onIncrement` and `onDecrement` are caller-owned click callbacks: update the value,
enforce bounds, or observe the action there. The component does not change the value
automatically. A null callback disables its control; ReadOnly and Disabled modes
block both callbacks.

```kotlin
NumberField(
    state = quantityState,
    label = quantityLabel,
    onIncrement = {
        onIncreaseQuantity()
    },
    onDecrement = {
        onDecreaseQuantity()
    },
    incrementIcon = painterResource(R.drawable.custom_increment),
    decrementIcon = painterResource(R.drawable.custom_decrement),
)
```

The example's painters and callbacks are supplied by the consuming app.

## Vehicle plate fields

Use `CarPlateField` with `CarPlateValue` or `MotorcyclePlateField` with
`MotorcyclePlateValue` from the `compose.component.platefield` package. Both fields
are controlled through `value` and `onValueChange`.

| Field | Physical order from left to right |
| --- | --- |
| Car | Iran badge, two digits, letter selector, three digits, two-digit region code |
| Motorcycle | Iran badge, three digits, five digits |

`letterOptions` is retained for the future selector; clicking the letter currently
performs no action and does not change the supplied value. Each numeric
group supports entry and paste of Persian, Arabic, and Latin digits, preserves
leading zeroes, and emits Latin digits to the caller. An edit that exceeds the
group length or includes a non-digit is rejected. Display digits are always Persian
and the country mark is always «ایران».
The plate has one physical arrangement in every locale and layout direction;
only surrounding helper text and accessibility labels follow the host locale.
The caller owns plate validation and provides `status` and localized `helperText`.
A null `helperText` hides the helper row.

Car numeric groups reserve measured space for their full digit counts, empty
markers, padding, and native cursor. The region also reserves the measured
vertical country label. Extra width keeps numeric groups equal where possible.
When space is insufficient, the non-read-only input row scrolls horizontally
beside the badge rather than reducing groups below their content minimums.

Both fields support Filled and Outlined in 40, 48, and 56 dp sizes.
Hover applies to the whole plate; focus follows the active segment. Live numeric segments retain
the native text caret; debug specimens do not draw an artificial caret. Disabled
blocks input and letter selection. ReadOnly keeps a single outer plate border, without individual focus borders, and lets users select
and copy numeric groups. Error and Success apply their border and helper colors
across editable segments. The fields use the
[car plate](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=3986-1915)
and [motorcycle plate](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=3986-3460)
components.

See the [spacing audit](docs/PLATE_FIELDS_AUDIT.md#completed-spacing-audit--2026-12-12)
for verified motorcycle and 56 dp car measurements and Android font-scaling adaptations.

Open [CarPlateField.kt](designsystem/src/main/kotlin/ir/ayantech/designsystem/compose/component/platefield/CarPlateField.kt)
and [MotorcyclePlateField.kt](designsystem/src/main/kotlin/ir/ayantech/designsystem/compose/component/platefield/MotorcyclePlateField.kt)
for local previews covering all sizes and styles in Light LTR, Dark RTL, and
180% font scale. Each file contains its public composable, value model, and previews.
Shared text field implementation lives in `compose.internal.textfield`; plate
composition, layout, segments, and input normalization live in `compose.internal.platefield`.
The internal plate implementation reuses text field colors and helper rendering.
`CarPlateWidths.kt` owns width measurement and allocation;
`CarPlateInputLayout.kt` owns the scrollable car input layout.
`PlateDigitSegment.kt` and `PlateLetterSegment.kt` own their respective inputs;
`PlateSegmentAppearance.kt` holds their shared color and surface rules.

Open [PlateFieldsPreview.kt](app/src/debug/kotlin/ir/ayantech/designsystem/sample/PlateFieldsPreview.kt)
in Split or Design mode for separate car and motorcycle matrices. Each includes
all three sizes, both styles, and eight states, with Light, Dark,
and a narrow preview at 180% font scale. Scroll in Interactive Mode
to inspect the full matrix, including in the narrow preview.

Open [PlateFieldsGallery.kt](app/src/debug/kotlin/ir/ayantech/designsystem/sample/PlateFieldsGallery.kt)
for Light and Dark previews, plus a narrow preview at 180% font scale.
In Interactive Mode, switch size, style and helper text
to inspect the eight state specimens. With the Debug app installed, open **Plate
fields** from the launcher or run:

```sh
adb shell am start -n ir.ayantech.designsystem.sample/.PlateFieldsGalleryActivity
```

The gallery includes editable car and motorcycle examples and previews of all
states. Language controls change the gallery and helper text; the plate itself
keeps its fixed arrangement, Persian digits, country mark, and sample font.
Enlarged text adapts segment widths while preserving that same physical order.
See the [runtime design audit](docs/PLATE_FIELDS_AUDIT.md) for verification and
recorded Figma discrepancies.

## Text field label motion

Text and number fields animate their label and input positions over 180 ms when
focus or content changes. The label stays above a non-empty value and returns
to the center when the field is empty and unfocused. Initial values render in
their resolved position without an entrance animation.

## Sample app source guide

`:app` consumes `:designsystem` and supplies the sample font, brand palettes,
navigation, and gallery. Shared theme APIs and token definitions live in
`:designsystem`.

| File | Responsibility |
| --- | --- |
| [MainActivity.kt](app/src/main/kotlin/ir/ayantech/designsystem/sample/MainActivity.kt) | `MainActivity` launches the gallery, remembers the selected screen and appearance, and handles Back navigation and system bar appearance. The file also defines `SampleFont`, the sample Light and Dark brand palettes, and their theme configuration. |
| [ThemeGallery.kt](app/src/main/kotlin/ir/ayantech/designsystem/sample/ThemeGallery.kt) | `ThemeGallery` builds the **Theme foundations** screen, applies the sample theme, and shows the appearance, brand, and navigation controls. `GalleryMode` represents System, Light, and Dark. |
| [ThemeSamplesScreen.kt](app/src/main/kotlin/ir/ayantech/designsystem/sample/ThemeSamplesScreen.kt) | `SampleScreen` lists the gallery destinations. `ThemeSamplesScreen` provides the scrollable Colors and Typography screens used by both the app and IDE previews. In the app, it also shows the Back control. |
| [GalleryColors.kt](app/src/main/kotlin/ir/ayantech/designsystem/sample/GalleryColors.kt) | `galleryColors()` renders the numbered palettes and named roles with side-by-side Light and Dark swatches and HEX values. `ServiceColorSwatches()` is shared by the Colors screen and the standalone Service colors previews. |
| [ThemeGallerySamples.kt](app/src/main/kotlin/ir/ayantech/designsystem/sample/ThemeGallerySamples.kt) | Contains the composables that render typography, corner radius, spacing, icon, and stroke samples using the active theme. |
| [ThemeSamplesPreview.kt](app/src/debug/kotlin/ir/ayantech/designsystem/sample/ThemeSamplesPreview.kt) | Defines the debug-only `@Preview` entry points and reuses the gallery's Colors, Typography, and Service colors content. |
| [ButtonDemo.kt](app/src/main/kotlin/ir/ayantech/designsystem/sample/ButtonDemo.kt) | Demonstrates the public button API, tap counter, loading and disabled states, and Gas Secondary palette overrides. |
| [ButtonGalleryActivity.kt](app/src/debug/kotlin/ir/ayantech/designsystem/sample/ButtonGalleryActivity.kt) | Hosts the debug-only button matrix with appearance, language, tone, and state controls. |
| [ButtonMatrixPreview.kt](app/src/debug/kotlin/ir/ayantech/designsystem/sample/ButtonMatrixPreview.kt) | Provides button matrices across tones, states, Light/Dark, and English/Persian. |
| [ButtonUsagePreview.kt](app/src/debug/kotlin/ir/ayantech/designsystem/sample/ButtonUsagePreview.kt) | Shows public API examples, icon combinations, single-line labels, and enlarged text. |

## Sample app screenshots

The Colors and Typography screenshots were captured from the running Debug app
on a Pixel 10 Pro XL emulator.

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

The following captures show the added Icon Button and FAB families on the
Pixel 10 Pro XL emulator (API 36.1, 480 dpi, font scale 1.0). Each image pairs
two cropped gallery captures; system bars and unrelated controls are excluded.
Icon Button shows the five Filled sizes, with Primary Enabled on the left and
Primary Loading on the right. FAB shows all three sizes and both forms, with
Primary Enabled on the left and Secondary Pressed on the right.

| Added components | Light | Dark |
| --- | --- | --- |
| Icon Button · English LTR | <img src="docs/screenshots/icon-buttons-light.png" alt="Five Filled Icon Button sizes in Light mode: Primary Enabled left, Primary Loading right" width="420"> | <img src="docs/screenshots/icon-buttons-dark.png" alt="Five Filled Icon Button sizes in Dark mode: Primary Enabled left, Primary Loading right" width="420"> |
| FAB and Extended FAB · English LTR | <img src="docs/screenshots/fabs-light.png" alt="Three FAB sizes in Light mode: Primary Enabled left, Secondary Pressed right, each with icon-only and Extended forms" width="420"> | <img src="docs/screenshots/fabs-dark.png" alt="Three FAB sizes in Dark mode: Primary Enabled left, Secondary Pressed right, each with icon-only and Extended forms" width="420"> |
| FAB and Extended FAB · Persian RTL | <img src="docs/screenshots/fabs-persian-light.png" alt="Persian RTL FABs in Light mode: Primary Enabled left and Secondary Pressed right, with mirrored trailing chevrons" width="420"> | <img src="docs/screenshots/fabs-persian-dark.png" alt="Persian RTL FABs in Dark mode: Primary Enabled left and Secondary Pressed right, with mirrored trailing chevrons" width="420"> |

See the [button visual guide](docs/BUTTONS.md) for component selection, supported
states, size comparisons, capture steps, and known Figma differences. These
screenshots illustrate runtime behavior; they are not pixel-equivalence tests.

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
- Labels stay on one line and use ellipsis when the available width is too small.
  Width wraps content unless constrained by the caller. A narrow width does not
  add text lines or increase the button height. The listed sizes are minimum
  visual heights so system font scaling can still increase the height without
  clipping text. The touch target is at least `48 × 48 dp`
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

### Floating action buttons

Use `AyanFab` for an icon-only action and `AyanExtendedFab` for a labeled
action with a decorative trailing icon. Both live in
`ir.ayantech.designsystem.compose.component.fab` and use the active `AyanTheme`.
The caller supplies the painter, placement, and click callback. Icon-only FAB
`contentDescription` defaults to `null`, which hides the action from accessibility
services while retaining pointer and keyboard interaction, just like Icon Button.
Supply a localized description to expose it. Extended FAB uses its localized
label as the accessible name; a decorative icon does not need a description.

```kotlin
AyanFab(
    icon = addIcon,
    contentDescription = addItemLabel,
    onClick = onAddItem,
)
AyanExtendedFab(
    label = addItemLabel,
    icon = addIcon,
    onClick = onAddItem,
    tone = AyanFabTone.Secondary,
    size = AyanFabSize.Large,
)
```

- Primary and Secondary use the theme action roles. Compose handles hover,
  focus, and press. Press uses the hover colors with the design's clipped
  highlight.
- Small, Medium, and Large have fixed visual heights of 40, 80, and 96 dp
  within parent constraints, including Focused and Pressed states.
  The Small FAB reserves a 48 dp interaction target when space allows. The
  extended label uses the theme's 13/24 sp Bold style, wraps the button width
  to its content, and ellipsizes when constrained. Use an auto-mirrored painter
  for a directional icon.
- In the Debug **Button gallery**, select **FAB** and choose a tone and state
  to compare both forms at all sizes. **Enabled** responds to real input.
  [Compose previews](app/src/debug/kotlin/ir/ayantech/designsystem/sample/FabMatrix.kt) · [Figma FAB board](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=84-17977)

### Supply the app's brand colors

Define brand colors in the consuming app's Kotlin theme files. Compose uses
`Color(0xAARRGGBB)`: `FF` is fully opaque, followed by the red, green, and blue
channels. For example, HEX `#3250B0` becomes `Color(0xFF3250B0)`.
Use approved brand values for each state and theme mode. The blue values below
are a complete example matching the sample app, and can be replaced with the
app's own palette.

`AyanActionColors` contains a `container` color and a `content` color for text,
icons, and progress on Filled buttons. Define one `AyanActionPalette` per tone
and appearance. `loading` defaults to `pressed` when omitted.
`pressedSubtleContainer` is the pressed background for Outlined and Text buttons.
Their foreground uses the state's brand container color; on press it uses
`enabled.container`. Choose colors that remain readable on the app's surface
and on the subtle pressed background.

**1. Define the Light and Dark palettes in the app.**

```kotlin
import androidx.compose.ui.graphics.Color
import ir.ayantech.designsystem.compose.theme.AyanActionColors
import ir.ayantech.designsystem.compose.theme.AyanActionPalette
import ir.ayantech.designsystem.compose.theme.AyanActionPaletteSet
import ir.ayantech.designsystem.compose.theme.AyanActionPalettes

private val BrandLightPrimary = AyanActionPalette(
    enabled = AyanActionColors(
        container = Color(0xFF3250B0),
        content = Color.White,
    ),
    hovered = AyanActionColors(
        container = Color(0xFF294298),
        content = Color.White,
    ),
    focused = AyanActionColors(
        container = Color(0xFF20357D),
        content = Color.White,
    ),
    pressed = AyanActionColors(
        container = Color(0xFF294298),
        content = Color.White,
    ),
    loading = AyanActionColors(
        container = Color(0xFF3250B0),
        content = Color.White,
    ),
    pressedSubtleContainer = Color(0xFFE9EDFD),
)

private val BrandDarkPrimary = AyanActionPalette(
    enabled = AyanActionColors(
        container = Color(0xFFAFBFFF),
        content = Color(0xFF151F49),
    ),
    hovered = AyanActionColors(
        container = Color(0xFFC0CCFF),
        content = Color(0xFF151F49),
    ),
    focused = AyanActionColors(
        container = Color(0xFFDCE3FF),
        content = Color(0xFF151F49),
    ),
    pressed = AyanActionColors(
        container = Color(0xFFC0CCFF),
        content = Color(0xFF151F49),
    ),
    loading = AyanActionColors(
        container = Color(0xFFAFBFFF),
        content = Color(0xFF151F49),
    ),
    pressedSubtleContainer = Color(0xFF232D56),
)

private val BrandActionPalettes = AyanActionPalettes(
    primary = AyanActionPaletteSet(
        light = BrandLightPrimary,
        dark = BrandDarkPrimary,
    ),
)
```

**2. Pass the palettes to the app's theme host.**

Place this wrapper in the same Kotlin file as the palette definitions above,
or adjust their visibility if the app keeps them in separate files. The app
supplies its font family; `darkTheme` follows the system unless explicitly set.

```kotlin
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.text.font.FontFamily
import ir.ayantech.designsystem.compose.theme.AyanTheme
import ir.ayantech.designsystem.compose.theme.AyanTypography

@Composable
fun AppTheme(
    fontFamily: FontFamily,
    darkTheme: Boolean = isSystemInDarkTheme(),
    content: @Composable () -> Unit,
) {
    val theme = remember(darkTheme, fontFamily) {
        AyanTheme(
            darkTheme = darkTheme,
            typography = AyanTypography(fontFamily),
            actionPalettes = BrandActionPalettes,
        )
    }
    AyanTheme(theme = theme, content = content)
}
```

**3. Render the app's Compose content inside the wrapper.**

`PrimaryButton` automatically resolves the custom Primary palette for the
selected appearance. Callers supply screen state, localized labels, and actions.

```kotlin
import androidx.compose.runtime.Composable
import androidx.compose.ui.text.font.FontFamily
import ir.ayantech.designsystem.compose.component.button.PrimaryButton

@Composable
fun AppContent(
    fontFamily: FontFamily,
    saveLabel: String,
    onSave: () -> Unit,
) {
    AppTheme(fontFamily = fontFamily) {
        PrimaryButton(
            label = saveLabel,
            onClick = onSave,
        )
    }
}
```

To customize another tone, define its Light and Dark `AyanActionPalette` values
in the same way, then add a corresponding `AyanActionPaletteSet` to
`BrandActionPalettes` using `secondary`, `error`, `warning`, or `success`.
Missing modes and tones use the built-in defaults. Disabled buttons keep the
shared disabled roles. Action palette overrides apply to action components;
`AyanTheme.colors` continues to expose the shared base palette and semantic
roles. Read those shared roles inside the host with
`val colors = AyanTheme.colors`.

See the [sample brand palettes](app/src/main/kotlin/ir/ayantech/designsystem/sample/MainActivity.kt)
and the [Gas Secondary override](app/src/main/kotlin/ir/ayantech/designsystem/sample/ButtonDemo.kt)
for additional examples.

For planned work and verification gaps, see the [roadmap](PLAN.md). The Button
audit in that document records design findings and remaining verification gaps.

## Icon buttons

`AyanIconButton` lives in `compose.component.iconbutton`. It reuses `AyanButtonStyle`,
`AyanButtonTone`, `AyanButtonSize`, and `AyanButtonStatus` so the action vocabulary
and app-provided action palettes stay consistent with text buttons.

```kotlin
AyanIconButton(
    icon = painterResource(R.drawable.ic_continue),
    contentDescription = stringResource(R.string.continue_action),
    onClick = onContinue,
    style = AyanButtonStyle.Outlined,
    tone = AyanButtonTone.Primary,
    size = AyanButtonSize.DoubleExtraLarge,
)
```

- Filled, Outlined, and Text support Primary, Secondary, Error, Warning, and Success.
  The five square visual sizes are 24, 32, 40, 48, and 56 dp. Small uses a 16 dp
  icon and 8 dp radius; the other sizes use a 24 dp icon and 12 dp radius.
- Width and height describe the visual surface. The layout reserves at least
  48 by 48 dp for touch interaction when host constraints allow.
- Ready responds to real hover, focus, and press. Press takes precedence over
  focus and hover. A focused press also retains an outer focus outline.
- Disabled and Loading block activation. Primary Loading replaces the icon with
  a spinner; other tones use the disabled fallback. Brand palettes and missing-mode
  fallbacks follow the same rules as text buttons.
- `contentDescription` defaults to `null`, which hides the button from accessibility
  services while retaining pointer and keyboard interaction. Supply a localized,
  nonempty description to expose the action and its loading state to accessibility. The icon
  and spinner do not create separate accessibility announcements. Supply an
  auto-mirrored painter when the artwork should follow RTL.

Open `AyanIconButton.kt` for local Light and Dark previews. In the Debug app's
**Button gallery**, select **Icon buttons** to use the existing theme, language,
tone, and six-state controls. Each style groups its five sizes vertically.
`IconButtonMatrix.kt` also provides Light and Dark Persian RTL previews of the
complete tone/state matrix. The forced interaction specimens remain in the
library's Debug source set and are absent from Release.

### Shared icons

`ir.ayantech.designsystem.R.drawable.ds_chevron_start` and
`ir.ayantech.designsystem.R.drawable.ds_chevron_end` are shared 24 dp vector
resources available in both Debug and Release. Both automatically mirror in RTL.
Consumers can load it with `painterResource` and supply the appropriate localized
action description to `AyanIconButton`.

### Text field and plate gallery interactions

Text Field and plate specimens use actual focus and hover interactions and retain local
edits. Focus activates through touch or keyboard navigation; hover requires a
compatible pointer. Static previews no longer pin these appearances. Disabled,
ReadOnly, Error, and Success remain caller-owned modes/statuses.
`TextFieldIconButton` now owns its interaction source; remove the previous
optional `interactionSource` argument from callers. Button, Icon Button, and FAB galleries retain their existing interaction specimens.
