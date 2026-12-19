# FAB

[Back to README](../README.md)

Use inside `AyanTheme`. The app owns values, localized content, and callbacks.

## Usage

```kotlin
import ir.ayantech.designsystem.compose.component.fab.Fab

Fab(icon = addIcon, contentDescription = addItemLabel, onClick = onAddItem)
```

Supports `FabTone.Primary`/`Secondary` and `FabSize.Small`/`Medium`/`Large`.
Disabled and Loading are unsupported. Allow at least 48 × 48 dp for touch.
Supply a localized description; null hides the action from accessibility services.

Screenshots show both FAB and Extended FAB.

## Optional parameters

| Parameter | Default | Description |
| --- | --- | --- |
| `modifier` | `Modifier` | Layout, sizing, and placement in the parent. |
| `contentDescription` | `null` | Localized action name; null hides the action from accessibility services. |
| `tone` | `FabTone.Primary` | Semantic action color tone. |
| `size` | `FabSize.Medium` | Visual size; text-bearing heights are minimums. |

## Screenshots

| Language | Light | Dark |
| --- | --- | --- |
| English LTR | <img src="screenshots/fabs-light.png" alt="FAB, English LTR, Light" width="300"> | <img src="screenshots/fabs-dark.png" alt="FAB, English LTR, Dark" width="300"> |
| Persian RTL | <img src="screenshots/fabs-persian-light.png" alt="FAB, Persian RTL, Light" width="300"> | <img src="screenshots/fabs-persian-dark.png" alt="FAB, Persian RTL, Dark" width="300"> |
