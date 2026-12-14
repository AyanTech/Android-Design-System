# Library Usage

[Back to README](../README.md)

## Use the library

Add `implementation(project(":designsystem"))` to your module's dependencies.
Run components inside `AyanTheme`, using your app's font and selected appearance:

```kotlin
val theme = AyanTheme(
    darkTheme = isSystemInDarkTheme(),
    typography = AyanTypography(appFontFamily),
)
AyanTheme(theme = theme) {
    PrimaryButton(label = saveLabel, onClick = onSave)
}
```

Theme tokens:

| Tokens | Example |
| --- | --- |
| Colors | `AyanTheme.colors.text.disabled` |
| Typography | `AyanTheme.typography.text9Medium` |
| Corner radii | `AyanTheme.radius.radiusMedium` |
| Spacing | `AyanTheme.spacing.space2XLarge` |

The app owns localized labels, actions, and screen state.

### Buttons

```kotlin
PrimaryButton(label = continueLabel, onClick = onContinue)
SecondaryButton(label = cancelLabel, onClick = onCancel)
ErrorButton(label = removeLabel, onClick = onRemove)
```

Primary/Error use Filled; Secondary uses Outlined. Set `status` from screen state:

```kotlin
PrimaryButton(
    label = continueLabel,
    onClick = onContinue,
    status = AyanButtonStatus.Loading,
)
```

Use `AyanButton` when choosing style and tone independently:

```kotlin
AyanButton(
    label = retryLabel,
    onClick = onRetry,
    style = AyanButtonStyle.Text,
    tone = AyanButtonTone.Warning,
)
```

| Option | Values |
| --- | --- |
| `style` | Filled, Outlined, Text |
| `tone` | Primary, Secondary, Error, Warning, Success |
| `size` | Small, Medium, Large, ExtraLarge, DoubleExtraLarge |
| `status` | Ready, Disabled, Loading |
| `leadingIcon`, `trailingIcon` | Optional decorative painters at logical start/end |

Disabled and Loading block clicks. Primary Loading shows a spinner; other tones
use disabled visuals. Labels stay on one line. Allow at least 48 × 48 dp for touch.

[Sizes and visual states](BUTTONS.md) ·
[Working example](../app/src/main/kotlin/ir/ayantech/designsystem/sample/ButtonDemo.kt)

Enabled on the left, Loading on the right.

| Language | Light | Dark |
| --- | --- | --- |
| English LTR | <img src="screenshots/buttons-light.png" alt="English LTR buttons, light" width="300"> | <img src="screenshots/buttons-dark.png" alt="English LTR buttons, dark" width="300"> |
| Persian RTL | <img src="screenshots/buttons-persian-light.png" alt="Persian RTL buttons, light" width="300"> | <img src="screenshots/buttons-persian-dark.png" alt="Persian RTL buttons, dark" width="300"> |

### Floating action buttons

Use `AyanFab` for an icon-only action or `AyanExtendedFab` for a labeled action:

```kotlin
AyanFab(icon = addIcon, contentDescription = addItemLabel, onClick = onAddItem)
AyanExtendedFab(label = addItemLabel, icon = addIcon, onClick = onAddItem)
```

Supports Primary/Secondary and Small/Medium/Large, without Disabled or Loading.
Supply a localized `contentDescription` for icon-only FABs; null hides the action
from accessibility services. Extended FAB uses its label.

[Sizes and previews](BUTTONS.md) · [Gallery](SAMPLE_APP.md)

Primary Enabled on the left, Secondary Pressed on the right.

| Language | Light | Dark |
| --- | --- | --- |
| English LTR | <img src="screenshots/fabs-light.png" alt="English LTR FAB and Extended FAB, light" width="300"> | <img src="screenshots/fabs-dark.png" alt="English LTR FAB and Extended FAB, dark" width="300"> |
| Persian RTL | <img src="screenshots/fabs-persian-light.png" alt="Persian RTL FAB and Extended FAB, light" width="300"> | <img src="screenshots/fabs-persian-dark.png" alt="Persian RTL FAB and Extended FAB, dark" width="300"> |

### Supply the app's brand colors

Pass per-tone Light/Dark action palettes to your theme:

```kotlin
val actionPalettes = AyanActionPalettes(
    primary = AyanActionPaletteSet(light = brandLight, dark = brandDark),
)
val theme = AyanTheme(
    darkTheme = isSystemInDarkTheme(),
    actionPalettes = actionPalettes,
)
```

`brandLight` and `brandDark` are app-defined `AyanActionPalette` values.
Use the complete example below to define state colors. Missing tones or modes
use defaults; disabled colors stay shared.

[Complete palette example](../app/src/main/kotlin/ir/ayantech/designsystem/sample/MainActivity.kt) ·
[Secondary override](../app/src/main/kotlin/ir/ayantech/designsystem/sample/ButtonDemo.kt)

## Icon buttons

```kotlin
AyanIconButton(
    icon = continueIcon,
    contentDescription = continueLabel,
    onClick = onContinue,
)
```

Uses `AyanButton` styles, tones, sizes, and statuses.
Supply a localized `contentDescription`; null hides the action from accessibility
services. Use auto-mirrored painters for directional icons.

Enabled on the left, Loading on the right.

| Light | Dark |
| --- | --- |
| <img src="screenshots/icon-buttons-light.png" alt="Icon Buttons, Light" width="300"> | <img src="screenshots/icon-buttons-dark.png" alt="Icon Buttons, Dark" width="300"> |
