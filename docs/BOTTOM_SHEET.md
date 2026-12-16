# Bottom Sheet

`BottomSheet` is a caller-controlled modal bottom sheet inside `AyanTheme`.
It uses the installed Material 3 sheet for animation, nested scrolling, swipe
dismissal, focus isolation, system insets and IME handling. No dependency upgrade
is required.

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

## Contract

- The caller owns visibility, localized content, business actions and availability.
  Remove the sheet from composition after dismissal.
- `Content` fits short content and constrains long content to the usable window.
  `Full` fills the usable height. Both open expanded without an intermediate
  half-expanded stop.
- Close, outside taps and swipe down request dismissal. Back also requests
  dismissal unless `dismissOnBackPress` is false; this flag only controls Back.
- Null `title` removes the title row and Close. `leadingIcon` is decorative.
- `showDragHandle` controls the visual indicator. Hiding it retains the 24 dp
  top area and does not disable swipe gestures.
- Body scrolling, scrollbar activity and footer separation reuse the Modal
  implementation. Header and footer stay fixed; their combined content must
  fit the usable height. Avoid nested vertical scrolling in the body slot.
- Buttons preserve their existing single-line behavior. Compose horizontal or
  vertical actions in the footer; the caller owns their spacing and callbacks.
- Safe drawing insets keep content clear of system UI and the keyboard. System
  bar icon contrast follows the active Ayan theme, including runtime theme changes.
  On wide windows,
  the existing Material sheet width limit is retained (640 dp).

## Design

[Bottom Sheet samples](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=3515-24363).

The live Figma Properties panel shows content-height and full-height samples,
Layer 2 backgrounds and the same Modal title/body/footer instances. The top
area is 24 px high with Large top corners; its centered indicator is 40 × 4 px,
X-large radius, and `Border/border-divider` (#C3C3C3 in Light). The implementation
uses matching dp values and semantic roles, with 12 dp top corners. Description
text, 16 dp horizontal padding, footer spacing and fading scrollbar are shared
with Modal. The Android Close target remains at least 48 dp.

The direct Figma design-context tool was unavailable in this session. Inspection
used the live read-only canvas and Properties panel. Dark bindings and exact
font/asset parity retain the existing theme and Modal verification limits.
The sample's image/illustration slots remain app-owned placeholders.

## Preview and runtime sample

`BottomSheet.kt` contains Light, Dark, RTL and enlarged-font previews beside
the primary composable. Open **Bottom Sheet demo** in the sample app for both
heights, indicator visibility, all seven body examples, optional title/icon,
horizontal/vertical footers, secondary action, timer, Ready/Loading/Disabled,
Back dismissal, Light/Dark and LTR/RTL controls. The form exercises keyboard
focus and IME resizing.

See [the task checklist and actual verification](BOTTOM_SHEET_PLAN.md).

## Verified checks

119 library unit tests and all 44 Bottom Sheet device cases pass. The 36 Modal
regressions also passed after sharing gallery controls. Library/sample Debug
builds, test APK assembly and both Debug lint tasks pass. Manual phone checks
covered both heights, four appearance/direction modes, long content, keyboard
focus and actions above the IME. Commands are recorded in [the plan](BOTTOM_SHEET_PLAN.md#verification).

## Device screenshots

| English Light, content height | English Dark, full height | Persian Light, long body | Persian Dark, full height |
| --- | --- | --- | --- |
| [Image](screenshots/bottom-sheet-english-light.png) | [Image](screenshots/bottom-sheet-english-dark.png) | [Image](screenshots/bottom-sheet-persian-light.png) | [Image](screenshots/bottom-sheet-persian-dark.png) |
