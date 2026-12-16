# Text Area

[Back to README](../README.md)

Use inside `AyanTheme`. The app owns values, localized content, and callbacks.

## Usage

```kotlin
import ir.ayantech.designsystem.compose.component.textarea.TextArea

TextArea(
    value = description,
    onValueChange = onDescriptionChange,
    label = descriptionLabel,
    placeholder = descriptionPlaceholder,
    helperText = descriptionHelper,
)
```

The caller feeds accepted edits back through `value`. `maxLength` adds a limit
and counter. Use `TextAreaStatus.Error`/`Success` with `helperText` for feedback.
`enabled = false` blocks editing and focus; `readOnly = true` allows selection
and copying. Optional icons are decorative. The container grows with text scaling.

## Optional parameters

| Parameter | Default | Description |
| --- | --- | --- |
| `modifier` | `Modifier` | Layout, sizing, and placement in the parent. |
| `placeholder` | `""` | Hint displayed when the value is empty. |
| `helperText` | `null` | Supporting or validation message; null hides it. |
| `maxLength` | `null` | Non-negative input limit and counter; null allows unlimited input and hides the counter. |
| `enabled` | `true` | False blocks editing and focus. |
| `readOnly` | `false` | True allows selection and copying without editing. |
| `status` | `TextAreaStatus.None` | None, Error, or Success validation appearance; the app validates values. |
| `leadingIcon` | `null` | Optional decorative icon in the label header. |
| `trailingIcon` | `null` | Optional decorative icon in the label header. |
| `helperIcon` | `null` | Decorative icon beside a non-null helper message. |
| `keyboardOptions` | `KeyboardOptions.Default` | Keyboard type, capitalization, and IME configuration. |
| `keyboardActions` | `KeyboardActions.Default` | Callbacks for keyboard IME actions. |

## Screenshots

| Language | Light | Dark |
| --- | --- | --- |
| English LTR | <img src="screenshots/text-area-english-light.png" alt="Text Area, English LTR, Light" width="300"> | <img src="screenshots/text-area-english-dark.png" alt="Text Area, English LTR, Dark" width="300"> |
| Persian RTL | <img src="screenshots/text-area-persian-light.png" alt="Text Area, Persian RTL, Light" width="300"> | <img src="screenshots/text-area-persian-dark.png" alt="Text Area, Persian RTL, Dark" width="300"> |
