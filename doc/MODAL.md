# Modal

[Back to README](../README.md)

Use inside `AyanTheme`. The app owns values, localized content, and callbacks.

## Usage

```kotlin
if (showModal) {
    Modal(
        onDismissRequest = {
            showModal = false
        },
        title = localizedTitle,
        footer = {
            Button(
                label = confirmLabel,
                onClick = onConfirm,
                size = ButtonSize.ExtraLarge,
            )
        },
    ) {
        Text(localizedDescription, style = AyanTheme.current.typography.text4Regular)
    }
}
```

`ModalSize` caps width at 328, 480, 640, 720, or 960 dp and preserves
16 dp margins on narrow windows. `dismissOnBackPress` and
`dismissOnClickOutside` control dismissal; Close always requests dismissal.

The caller controls visibility and removes the component after dismissal.
Header and footer stay fixed and must fit the usable height; only the body scrolls.
Avoid nested vertical scrollers in the body. The caller arranges footer actions.
Open the matching demo in the sample app for Light/Dark and LTR/RTL examples.
Exact Figma parity remains unverified.

## Optional parameters

| Parameter | Default | Description |
| --- | --- | --- |
| `modifier` | `Modifier` | Layout, sizing, and placement in the parent. |
| `size` | `ModalSize.ExtraSmall` | Maximum dialog width: ExtraSmall, Small, Medium, Large, or ExtraLarge. |
| `title` | `null` | Optional header title; null removes the title row and Close. |
| `leadingIcon` | `null` | Optional decorative icon in the header. |
| `dismissOnBackPress` | `true` | Whether Back requests dismissal. |
| `dismissOnClickOutside` | `true` | Whether tapping outside requests dismissal. |
| `footer` | `null` | Optional fixed footer slot for caller-arranged actions or content. |

## Screenshots

| Language | Light | Dark |
| --- | --- | --- |
| English LTR | <img src="screenshots/modal-english-light.png" alt="Modal, English LTR, Light" width="300"> | <img src="screenshots/modal-english-dark.png" alt="Modal, English LTR, Dark" width="300"> |
| Persian RTL | <img src="screenshots/modal-persian-light.png" alt="Modal, Persian RTL, Light" width="300"> | <img src="screenshots/modal-persian-dark.png" alt="Modal, Persian RTL, Dark" width="300"> |
