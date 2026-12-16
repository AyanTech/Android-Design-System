# Motorcycle Plate Field

[Back to README](../README.md)

Use inside `AyanTheme`. The app owns values, localized content, and callbacks.

## Usage

```kotlin
import ir.ayantech.designsystem.compose.component.platefield.MotorcyclePlateField

MotorcyclePlateField(value = motorcyclePlate, onValueChange = onMotorcyclePlateChange)
```

Use `MotorcyclePlateValue` for the controlled value.
Both plate fields support Filled/Outlined, Small/Medium/Large (40/48/56 dp minimum heights), and
Editable/ReadOnly/Disabled. Pass `status` (None/Error/Success) and localized
`helperText` for validation feedback.

Accepts Persian, Arabic, and Latin digits; returns Latin digits and displays Persian.
Leading zeroes are preserved. Invalid or overlong segment edits are rejected.
Plate order stays fixed in RTL/LTR. Your app handles validation.

Screenshots show car and motorcycle plates.

## Optional parameters

| Parameter | Default | Description |
| --- | --- | --- |
| `modifier` | `Modifier` | Layout, sizing, and placement in the parent. |
| `size` | `TextFieldSize.Medium` | Visual size; text-bearing heights are minimums. |
| `style` | `TextFieldStyle.Filled` | Filled or Outlined appearance. |
| `mode` | `TextFieldMode.Editable` | Editable, ReadOnly, or Disabled behavior. |
| `status` | `TextFieldStatus.None` | None, Error, or Success validation appearance; the app validates values. |
| `helperText` | `null` | Supporting or validation message; null hides it. |

## Screenshots

| Language | Light | Dark |
| --- | --- | --- |
| English LTR | <img src="screenshots/plate-fields-english-light.png" alt="Motorcycle Plate Field, English LTR, Light" width="300"> | <img src="screenshots/plate-fields-english-dark.png" alt="Motorcycle Plate Field, English LTR, Dark" width="300"> |
| Persian RTL | <img src="screenshots/plate-fields-persian-light.png" alt="Motorcycle Plate Field, Persian RTL, Light" width="300"> | <img src="screenshots/plate-fields-persian-dark.png" alt="Motorcycle Plate Field, Persian RTL, Dark" width="300"> |
