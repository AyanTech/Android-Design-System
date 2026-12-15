# Text Area

[Back to README](../README.md)

Use `TextArea` inside `AyanTheme` for multiline descriptions, comments, and
other free-form text. The app supplies values, localized strings, and callbacks.

## Text areas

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

The caller owns `description` and feeds accepted edits back through `value` by
the next frame. Compose owns selection, scrolling, paste, and IME composition.
The label stays in the header. A supplied placeholder is visible while the value
is empty, including during focus.

| Parameter | Contract |
| --- | --- |
| `value`, `onValueChange` | Required controlled `String` and edit callback |
| `label` | Required localized visible label and accessible name |
| `modifier` | Parent placement and width constraints; defaults to `Modifier` |
| `placeholder` | Optional localized empty-value hint; defaults to an empty string |
| `helperText` | Localized supporting or validation message; null hides the helper row |
| `maxLength` | Optional non-negative length limit; null allows unlimited input and hides the counter |
| `enabled` | Defaults to true; false blocks editing and focus |
| `readOnly` | Defaults to false; true retains selection/copying without editing |
| `status` | `TextAreaStatus.None` (default), `Error`, or `Success` |
| `leadingIcon`, `trailingIcon` | Optional decorative `Painter` values in the label header |
| `helperIcon` | Optional decorative `Painter` beside a non-null helper |
| `keyboardOptions`, `keyboardActions` | Compose keyboard configuration and IME callbacks; both default to Compose defaults |


### Validation, counters, and icons

```kotlin
import ir.ayantech.designsystem.compose.component.textarea.TextAreaStatus

TextArea(
    value = description,
    onValueChange = onDescriptionChange,
    label = descriptionLabel,
    status = TextAreaStatus.Error,
    helperText = descriptionError,
    maxLength = 100,
    leadingIcon = searchPainter,
    trailingIcon = infoPainter,
    helperIcon = helperPainter,
)
```

## Screenshots

| Language | Light | Dark |
| --- | --- | --- |
| English LTR | <img src="screenshots/text-area-english-light.png" alt="English LTR Text Area: empty Default above populated Error, Light" width="300"> | <img src="screenshots/text-area-english-dark.png" alt="English LTR Text Area: empty Default above populated Error, Dark" width="300"> |
| Persian RTL | <img src="screenshots/text-area-persian-light.png" alt="Persian RTL Text Area: empty Default above populated Error, Light" width="300"> | <img src="screenshots/text-area-persian-dark.png" alt="Persian RTL Text Area: empty Default above populated Error, Dark" width="300"> |
