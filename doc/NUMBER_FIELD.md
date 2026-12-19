# Number Field

[Back to README](../README.md)

Use inside `AyanTheme`. The app owns values, localized content, and callbacks.

## Usage

```kotlin
NumberField(
    value = quantity,
    onValueChange = onQuantityChange,
    label = quantityLabel,
    onIncrement = onIncrease,
    onDecrement = onDecrease,
)
```

Accepts digits or an empty value. Your callbacks update the value and enforce bounds.
A null step callback disables that control; ReadOnly and Disabled block both.
Use `unit` for a suffix and `incrementIcon`/`decrementIcon` for custom icons.

Use `TextFieldStyle`, `TextFieldSize`, `TextFieldMode`, and `TextFieldStatus`
as described for [Text Field](TEXT_FIELD.md). Heights are minimums and grow with text.
Screenshots show text and number fields.

## Optional parameters

| Parameter | Default | Description |
| --- | --- | --- |
| `modifier` | `Modifier` | Layout, sizing, and placement in the parent. |
| `style` | `TextFieldStyle.Filled` | Filled or Outlined appearance. |
| `size` | `TextFieldSize.Medium` | Visual size; text-bearing heights are minimums. |
| `mode` | `TextFieldMode.Editable` | Editable, ReadOnly, or Disabled behavior. |
| `status` | `TextFieldStatus.None` | None, Error, or Success validation appearance; the app validates values. |
| `helperText` | `null` | Supporting or validation message; null hides it. |
| `unit` | `null` | Optional suffix displayed beside the number. |
| `imeAction` | `ImeAction.Default` | Action shown on the numeric keyboard. |
| `keyboardActions` | `KeyboardActions.Default` | Callbacks for keyboard IME actions. |
| `incrementIcon` | `painterResource(R.drawable.ds_text_field_increment)` | Painter for the increment control. |
| `decrementIcon` | `painterResource(R.drawable.ds_text_field_decrement)` | Painter for the decrement control. |

## Screenshots

| Language | Light | Dark |
| --- | --- | --- |
| English LTR | <img src="screenshots/text-fields-english-light.png" alt="Number Field, English LTR, Light" width="300"> | <img src="screenshots/text-fields-english-dark.png" alt="Number Field, English LTR, Dark" width="300"> |
| Persian RTL | <img src="screenshots/text-fields-persian-light.png" alt="Number Field, Persian RTL, Light" width="300"> | <img src="screenshots/text-fields-persian-dark.png" alt="Number Field, Persian RTL, Dark" width="300"> |
