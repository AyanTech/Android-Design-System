# Car Plate Field

[Back to README](../README.md)

Use inside `AyanTheme`. The app owns values, localized content, and callbacks.

## Usage

```kotlin
import ir.ayantech.designsystem.compose.component.platefield.CarPlateField
import ir.ayantech.designsystem.compose.component.platefield.CarPlateValue

val plateLetters = listOf("ب", "ج", "د", "س")
val carPlate = CarPlateValue(prefix = "12", letter = "ب", serial = "345", region = "67")

CarPlateField(
    value = carPlate,
    onValueChange = onCarPlateChange,
    letterOptions = plateLetters,
)
```

Use `CarPlateValue` for the controlled value.
Both plate fields support Filled/Outlined, Small/Medium/Large (40/48/56 dp minimum heights), and
Editable/ReadOnly/Disabled. Pass `status` (None/Error/Success) and localized
`helperText` for validation feedback.

Accepts Persian, Arabic, and Latin digits; returns Latin digits and displays Persian.
Leading zeroes are preserved. Invalid or overlong segment edits are rejected.
Plate order stays fixed in RTL/LTR. Your app handles validation.

## Letter options

`letterOptions` is a required `List<String>` reserved for the future letter
selector. The example above supplies a sample subset, not a complete list of
valid plate letters. The displayed letter comes from `value.letter`; passing
options does not select a letter or validate that value against the list.

The selector is not implemented yet: even with a non-empty list, clicking the
letter opens nothing and emits no `onValueChange`. An empty list makes the
letter segment non-interactive while numeric segments remain editable:

```kotlin
CarPlateField(
    value = carPlate,
    onValueChange = onCarPlateChange,
    letterOptions = emptyList(),
)
```

To change the displayed letter now, update the caller-owned value, for example
`carPlate.copy(letter = "ج")`, and pass the updated value back to the component.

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
| English LTR | <img src="screenshots/plate-fields-english-light.png" alt="Car Plate Field, English LTR, Light" width="300"> | <img src="screenshots/plate-fields-english-dark.png" alt="Car Plate Field, English LTR, Dark" width="300"> |
| Persian RTL | <img src="screenshots/plate-fields-persian-light.png" alt="Car Plate Field, Persian RTL, Light" width="300"> | <img src="screenshots/plate-fields-persian-dark.png" alt="Car Plate Field, Persian RTL, Dark" width="300"> |
