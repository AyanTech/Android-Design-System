# Car and Motorcycle Plate Fields

[Back to README](../README.md)

Use inside `AyanTheme`. Your app owns values and callbacks.

## Vehicle plate fields

```kotlin
CarPlateField(
    value = carPlate,
    onValueChange = onCarPlateChange,
    letterOptions = plateLetters,
)
```

```kotlin
MotorcyclePlateField(value = motorcyclePlate, onValueChange = onMotorcyclePlateChange)
```

Use `CarPlateValue` and `MotorcyclePlateValue` for the values.
Both support Filled/Outlined, Small/Medium/Large (40/48/56 dp), and
Editable/ReadOnly/Disabled. Pass `status` (None/Error/Success) and localized
`helperText` for validation feedback.

Accepts Persian, Arabic, and Latin digits; returns Latin digits and displays Persian.
Leading zeroes are preserved. Invalid or overlong segment edits are rejected.
Plate order stays fixed in RTL/LTR. Your app handles validation.

**Limitation:** the car letter selector is not implemented yet.

[Design audit](PLATE_FIELDS_AUDIT.md) · [Gallery and previews](SAMPLE_APP.md)

## Screenshots

| Language | Light | Dark |
| --- | --- | --- |
| English LTR | <img src="screenshots/plate-fields-english-light.png" alt="English LTR car and motorcycle plates, light" width="300"> | <img src="screenshots/plate-fields-english-dark.png" alt="English LTR car and motorcycle plates, dark" width="300"> |
| Persian RTL | <img src="screenshots/plate-fields-persian-light.png" alt="Persian RTL car and motorcycle plates, light" width="300"> | <img src="screenshots/plate-fields-persian-dark.png" alt="Persian RTL car and motorcycle plates, dark" width="300"> |

Medium Filled plates, captured from the installed sample app on 2026-12-13.

[Previews](../app/src/debug/kotlin/ir/ayantech/designsystem/sample/PlateFieldsPreview.kt) · [Sample app](SAMPLE_APP.md)
