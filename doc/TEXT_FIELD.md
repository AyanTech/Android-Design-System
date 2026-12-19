# Text Field

[Back to README](../README.md)

Use inside `AyanTheme`. The app owns values, localized content, and callbacks.

## Usage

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
| `leadingIcon` | `null` | Optional TextFieldIcon at logical start; can include an action. |
| `trailingIcon` | `null` | Optional TextFieldIcon at logical end; can include an action. |
| `keyboardOptions` | `KeyboardOptions.Default` | Keyboard type, capitalization, and IME configuration. |
| `keyboardActions` | `KeyboardActions.Default` | Callbacks for keyboard IME actions. |

## Screenshots

| Language | Light | Dark |
| --- | --- | --- |
| English LTR | <img src="screenshots/text-fields-english-light.png" alt="Text Field, English LTR, Light" width="300"> | <img src="screenshots/text-fields-english-dark.png" alt="Text Field, English LTR, Dark" width="300"> |
| Persian RTL | <img src="screenshots/text-fields-persian-light.png" alt="Text Field, Persian RTL, Light" width="300"> | <img src="screenshots/text-fields-persian-dark.png" alt="Text Field, Persian RTL, Dark" width="300"> |
