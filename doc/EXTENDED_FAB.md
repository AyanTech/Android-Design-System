# Extended FAB

[Back to README](../README.md)

Use inside `AyanTheme`. The app owns values, localized content, and callbacks.

## Usage

```kotlin
import ir.ayantech.designsystem.compose.component.fab.ExtendedFab

ExtendedFab(label = addItemLabel, icon = addIcon, onClick = onAddItem)
```

Supports `FabTone.Primary`/`Secondary` and `FabSize.Small`/`Medium`/`Large`.
Disabled and Loading are unsupported. Allow at least 48 × 48 dp for touch.
The label provides the accessible name. Height can grow with font scaling.

Screenshots show both FAB and Extended FAB.

## Optional parameters

| Parameter | Default | Description |
| --- | --- | --- |
| `modifier` | `Modifier` | Layout, sizing, and placement in the parent. |
| `tone` | `FabTone.Primary` | Semantic action color tone. |
| `size` | `FabSize.Medium` | Visual size; text-bearing heights are minimums. |

## Screenshots

| Language | Light | Dark |
| --- | --- | --- |
| English LTR | <img src="screenshots/fabs-light.png" alt="Extended FAB, English LTR, Light" width="300"> | <img src="screenshots/fabs-dark.png" alt="Extended FAB, English LTR, Dark" width="300"> |
| Persian RTL | <img src="screenshots/fabs-persian-light.png" alt="Extended FAB, Persian RTL, Light" width="300"> | <img src="screenshots/fabs-persian-dark.png" alt="Extended FAB, Persian RTL, Dark" width="300"> |
