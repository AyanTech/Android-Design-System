# Button

[Back to README](../README.md)

Use inside `AyanTheme`. The app owns values, localized content, and callbacks.

## Usage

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
    status = ButtonStatus.Loading,
)
```

Use `Button` when choosing style and tone independently:

```kotlin
Button(
    label = retryLabel,
    onClick = onRetry,
    style = ButtonStyle.Text,
    tone = ButtonTone.Warning,
)
```

Disabled and Loading block clicks. Primary Loading shows a spinner; other tones
use disabled visuals. Labels stay on one line and ellipsize at constrained widths. Heights can grow with font scaling. Allow at least 48 × 48 dp for touch.

## Optional parameters

| Parameter | Default | Description |
| --- | --- | --- |
| `modifier` | `Modifier` | Layout, sizing, and placement in the parent. |
| `style` | `ButtonStyle.Filled` | Filled, Outlined, or Text appearance. |
| `tone` | `ButtonTone.Primary` | Semantic action color tone. |
| `size` | `ButtonSize.Medium` | Visual size; text-bearing heights are minimums. |
| `status` | `ButtonStatus.Ready` | Ready, Disabled, or Loading; only Ready permits activation. |
| `leadingIcon` | `null` | Optional icon at logical start. |
| `trailingIcon` | `null` | Optional icon at logical end. |

## Screenshots

| Language | Light | Dark |
| --- | --- | --- |
| English LTR | <img src="screenshots/buttons-light.png" alt="Button, English LTR, Light" width="300"> | <img src="screenshots/buttons-dark.png" alt="Button, English LTR, Dark" width="300"> |
| Persian RTL | <img src="screenshots/buttons-persian-light.png" alt="Button, Persian RTL, Light" width="300"> | <img src="screenshots/buttons-persian-dark.png" alt="Button, Persian RTL, Dark" width="300"> |
