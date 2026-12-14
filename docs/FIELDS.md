# Text and Number Fields

[Back to README](../README.md)

Use inside `AyanTheme`. Your app supplies values, localized labels, and callbacks.

## Text fields

```kotlin
TextField(value = name, onValueChange = onNameChange, label = nameLabel)
```

Add validation feedback when needed:

```kotlin
TextField(
    value = email,
    onValueChange = onEmailChange,
    label = emailLabel,
    status = TextFieldStatus.Error,
    helperText = invalidEmailMessage,
)
```

| Option | Values |
| --- | --- |
| `style` | Filled (default), Outlined |
| `size` | Small (40 dp), Medium (48 dp, default), Large (56 dp) |
| `mode` | Editable (default), ReadOnly, Disabled |
| `status` | None (default), Error, Success |
| `helperText` | Localized message; null hides the row |
| `leadingIcon`, `trailingIcon` | Optional `TextFieldIcon` |
| `keyboardOptions`, `keyboardActions` | Keyboard type and IME actions |

ReadOnly allows copying; Disabled blocks editing. Your app handles validation.

### Icons and actions

For an inline action, pass a localized description:

```kotlin
TextFieldIcon(
    painter = clearIcon,
    contentDescription = clearLabel,
    onClick = onClear,
)
```

Assign to `leadingIcon` or `trailingIcon`. Omit descriptions for decorative icons.
For a separate action:

```kotlin
TextFieldIconButton(
    icon = clearIcon,
    contentDescription = clearLabel,
    onClick = onClear,
)
```

A null callback or `enabled = false` disables the action.

## Number field controls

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

## Screenshots

| Language | Light | Dark |
| --- | --- | --- |
| English LTR | <img src="screenshots/text-fields-english-light.png" alt="English LTR text and number fields, light" width="300"> | <img src="screenshots/text-fields-english-dark.png" alt="English LTR text and number fields, dark" width="300"> |
| Persian RTL | <img src="screenshots/text-fields-persian-light.png" alt="Persian RTL text and number fields, light" width="300"> | <img src="screenshots/text-fields-persian-dark.png" alt="Persian RTL text and number fields, dark" width="300"> |

Captured from the installed sample app on 2026-12-13.

[Previews](../app/src/debug/kotlin/ir/ayantech/designsystem/sample/TextFieldPreview.kt) · [Sample app](SAMPLE_APP.md)
