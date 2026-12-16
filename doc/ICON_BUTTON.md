# Icon Button

[Back to README](../README.md)

Use inside `AyanTheme`. The app owns values, localized content, and callbacks.

## Usage

```kotlin
import ir.ayantech.designsystem.compose.component.iconbutton.IconButton

IconButton(
    icon = continueIcon,
    contentDescription = continueLabel,
    onClick = onContinue,
)
```

Supports `ButtonStyle`, `ButtonTone`, `ButtonSize`, and `ButtonStatus`, like
[Button](BUTTON.md). Disabled and Loading block activation.
Supply a localized description; null hides the action from accessibility services.
Use auto-mirrored painters for directional icons and allow a 48 × 48 dp touch target.

## Optional parameters

| Parameter | Default | Description |
| --- | --- | --- |
| `modifier` | `Modifier` | Layout, sizing, and placement in the parent. |
| `contentDescription` | `null` | Localized action name; null hides the action from accessibility services. |
| `style` | `ButtonStyle.Filled` | Filled, Outlined, or Text appearance. |
| `tone` | `ButtonTone.Primary` | Semantic action color tone. |
| `size` | `ButtonSize.Medium` | Visual size; text-bearing heights are minimums. |
| `status` | `ButtonStatus.Ready` | Ready, Disabled, or Loading; only Ready permits activation. |

## Screenshots

| Language | Light | Dark |
| --- | --- | --- |
| English LTR | <img src="screenshots/icon-buttons-light.png" alt="Icon Button, English LTR, Light" width="300"> | <img src="screenshots/icon-buttons-dark.png" alt="Icon Button, English LTR, Dark" width="300"> |
