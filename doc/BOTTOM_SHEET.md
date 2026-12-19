# Bottom Sheet

[Back to README](../README.md)

Use inside `AyanTheme`. The app owns values, localized content, and callbacks.

## Usage

```kotlin
if (showSheet) {
    BottomSheet(
        onDismissRequest = {
            showSheet = false
        },
        title = localizedTitle,
        height = BottomSheetHeight.Content,
        footer = {
            Button(label = confirmLabel, onClick = onConfirm)
        },
    ) {
        Text(localizedDescription)
    }
}
```

`BottomSheetHeight.Content` fits content; `Full` fills the usable height.
Both open expanded. Close, outside taps, and swipe down request dismissal.
`dismissOnBackPress` controls Back. `showDragHandle` only changes the indicator;
a null title removes the title row and Close.

The caller controls visibility and removes the component after dismissal.
Header and footer stay fixed and must fit the usable height; only the body scrolls.
Avoid nested vertical scrollers in the body. The caller arranges footer actions.
Open the matching demo in the sample app for Light/Dark and LTR/RTL examples.
Exact Figma parity remains unverified.

## Optional parameters

| Parameter | Default | Description |
| --- | --- | --- |
| `modifier` | `Modifier` | Layout, sizing, and placement in the parent. |
| `height` | `BottomSheetHeight.Content` | Content fits the body; Full fills the usable height. |
| `title` | `null` | Optional header title; null removes the title row and Close. |
| `leadingIcon` | `null` | Optional decorative icon in the header. |
| `showDragHandle` | `true` | Shows the indicator; false keeps the top area and swipe gestures. |
| `dismissOnBackPress` | `true` | Whether Back requests dismissal. |
| `footer` | `null` | Optional fixed footer slot for caller-arranged actions or content. |

## Screenshots

| Language | Light | Dark |
| --- | --- | --- |
| English LTR | <img src="screenshots/bottom-sheet-english-light.png" alt="Bottom Sheet, English LTR, Light" width="300"> | <img src="screenshots/bottom-sheet-english-dark.png" alt="Bottom Sheet, English LTR, Dark" width="300"> |
| Persian RTL | <img src="screenshots/bottom-sheet-persian-light.png" alt="Bottom Sheet, Persian RTL, Light" width="300"> | <img src="screenshots/bottom-sheet-persian-dark.png" alt="Bottom Sheet, Persian RTL, Dark" width="300"> |
