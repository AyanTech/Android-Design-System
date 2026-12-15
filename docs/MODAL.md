# Modal

`Modal` is a centered, caller-controlled Compose dialog in `AyanTheme`.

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

The caller owns visibility, localized strings, action availability and business
logic. Remove the dialog after dismissal. Close always requests dismissal;
`dismissOnBackPress` and `dismissOnClickOutside` control their respective paths.
Focus, press and hover are managed by Dialog and the existing action components.
The close action uses the library's English/Persian resources and Material
IconButton with its standard interaction indication. It renders a 24 dp glyph
in semantic `icon.black` with the standard 48 dp minimum touch target. It is
separate from the design-system IconButton and has no custom focus border.

## Layout and content

- `ModalSize` caps width at 328, 480, 640, 720 or 960 dp. Narrow windows retain
  16 dp outer margins; sizes never force horizontal overflow.
- Layer 2 surface, 12 dp corners and 36% window dim follow recorded design evidence.
- Extra Small uses 16 dp horizontal padding; larger sizes use 32 dp.
- Optional title and decorative leading icon precede the close action. Android
  retains its 48 dp touch target, so the header exceeds the 32 px Figma specimen.
- The scrollbar thumb and track animate together to full opacity while dragging,
  flinging or otherwise scrolling, and to 40% opacity at rest over 180 ms. Both
  remain visible; scrolling activity is resolved internally from ScrollState.
- The scrollbar thumb reaches the track start at scroll position zero and the
  track end at the maximum position, without extra internal end gaps.
- Header and footer stay fixed. A weighted body uses the remaining height and
  scrolls independently. There is no whole-modal scrolling fallback.
  Compose regular 14/24 sp text explicitly for the documented description style.
  Avoid nested vertical scrollers or lazy lists in the body slot.
- Compose horizontal or vertical buttons, helper text, images or custom content
  in the slots. Loading and disabled belong to the existing Button API.
- Button actions retain their original single-line contract. Long labels use
  ellipsis at constrained widths; the full label remains in accessibility semantics.
- The footer slot owns its arrangement and spacing. Use 16 dp horizontal or
  12 dp vertical action gaps. The sample uses `ButtonSize.ExtraLarge` for 48 dp
  actions. An app-owned timer is ordinary footer content.
- Bottom Sheet is a separate component and is outside this centered Modal scope.

## Preview and sample

`Modal.kt` includes Light, Dark, Persian locale and large-font previews.
Open **Modal demo** in the sample app. Controls expose each size, Light/Dark,
LTR/RTL, short/long content, footer visibility and direction, outside dismissal
and Ready/Loading/Disabled actions. The editable Notes field exercises focus and IME.
Close, Cancel and ready Continue remove the modal; Back uses standard Dialog handling.

## Design and verification limits

[Modal design](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=3502-25459).
The live ordinary Properties-panel review is recorded in [the design audit](MODAL_AUDIT.md).
Title metrics and the body inventory were inspected. Conflicting size values,
exact Close path, scrollbar details, footer shadow parity and Dark bindings remain
open. Font-scaling verification below does not certify complete Figma parity.

## Verified checks

Library/sample Debug builds and both Debug lint tasks pass. All 119 library unit
tests pass. The initial 16 device instrumentation cases covered dismissal,
scrolling/footer reachability, disabled Back and locale preservation in four
Light/Dark × LTR/RTL combinations. The Gradle UTP runner download failed with TLS;
tests were executed by installing the test APK and running AndroidJUnitRunner
with ADB. Full command and gap details are in [the plan](MODAL_PLAN.md#implementation-and-verification--2026-12-15).

```sh
./gradlew :app:assembleDebugAndroidTest :designsystem:testDebugUnitTest
./gradlew :designsystem:assembleDebug :app:assembleDebug :designsystem:lintDebug :app:lintDebug
adb install -r app/build/outputs/apk/debug/app-debug.apk
adb install -r app/build/outputs/apk/androidTest/debug/app-debug-androidTest.apk
adb shell am instrument -w -r ir.ayantech.designsystem.sample.test/androidx.test.runner.AndroidJUnitRunner
```

Manual device checks also covered outside dismissal policies, inert Disabled/Loading
actions, ready confirmation, vertical/absent footers, all five sizes on the compact
window, and text input with IME resizing.

## Device screenshots

| English Light | English Dark | Persian Light | Persian Dark |
| --- | --- | --- | --- |
| [Image](screenshots/modal-english-light.png) | [Image](screenshots/modal-english-dark.png) | [Image](screenshots/modal-persian-light.png) | [Image](screenshots/modal-persian-dark.png) |
