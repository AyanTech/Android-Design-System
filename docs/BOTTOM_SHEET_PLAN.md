# Bottom Sheet implementation

## Scope and baseline

Implement the supplied [Bottom Sheet design](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=3515-24363)
using existing theme tokens, Modal subcomponents and the installed Material 3
sheet. Preserve the current `feature/mj/bottomsheet` branch, Button contract,
public Modal API and dependency pins. No commit or push is requested.

## Design evidence

- Sample board: `3515:24363`; long Modal instance: `3515:24382`.
- The board labels content-height and full-height examples.
- Instance width 360 px, Layer 2; optional title/footer; long-text body,
  scrollbar, horizontal actions, secondary action and optional timer.
- Top instance `I3515:24382;3496:28160`: height 24 px, Large top corners.
- Indicator child `3437:24597`: 40 × 4 px, X-large radius,
  `Border/border-divider`, Light #C3C3C3.
- Additional sample frames: `3519:24182` and `3519:24204`, 360 × 825 px.
- Figma connector is installed but exposes no design-context tools here.
  Read-only browser canvas and Properties inspection supplied the evidence.

## Implementation decisions

Use Material `ModalBottomSheet` and internal remembered state with
`skipPartiallyExpanded = true`. The caller only drives visibility and callbacks.
Reuse existing Modal header/body/footer and scrollbar directly; do not introduce
a shared framework or change Button. Use Material's existing system/IME insets
and wide-window maximum rather than adding size variants absent from this board.
There is no outside-dismissal toggle: the installed Material API does not expose
one, and this design does not require a custom replacement.

## Checklist

- [x] Inspect repository guidance, component consumers, theme and build baseline.
- [x] Inspect live Figma sample, top-area properties and indicator tokens.
- [x] Implement focused API with supporting files and component-local previews.
- [x] Add a sample destination using existing Modal gallery controls/content.
- [x] Document API contracts, known parity limits and runtime controls.
- [x] Run relevant tests, build and lint after final edits.
- [x] Run device regressions and manually compare both height modes.
- [x] Review scoped diff and run `git diff --check`.

## Verification

Library/sample debug builds, test APK assembly, 119 library unit tests and both
debug lint tasks passed. Final import/formatting edits also passed incremental
build and lint. On the connected physical phone, AndroidJUnitRunner passed all
80 cases: 44 Bottom Sheet cases and 36 Modal regression cases across Light/Dark
and LTR/RTL. Bottom Sheet cases include short-to-full height changes, swipe
dismissal without an indicator, Close, disabled Back, locale preservation,
absent headers, body overflow with pinned actions, enlarged text, single-line
actions and Enter activation of the focused Close action.

```sh
./gradlew :designsystem:testDebugUnitTest :designsystem:assembleDebug :app:assembleDebug :app:assembleDebugAndroidTest :designsystem:lintDebug :app:lintDebug --offline
adb install -r app/build/outputs/apk/debug/app-debug.apk
adb install -r app/build/outputs/apk/androidTest/debug/app-debug-androidTest.apk
adb shell am instrument -w -r -e class ir.ayantech.designsystem.sample.BottomSheetTest,ir.ayantech.designsystem.sample.ModalTest ir.ayantech.designsystem.sample.test/androidx.test.runner.AndroidJUnitRunner
```

Manual runtime comparison found that Material 1.3.2's default bottom-only
content insets placed the full-height indicator beneath the status bar.
The sheet's outer modifier now reserves the safe top inset, while content
insets protect the sides and bottom. Reserving the top outside the sheet keeps
the short sheet's 24 dp indicator area unchanged. This uses the existing API; no custom inset geometry was introduced.
The sheet window also follows the active Ayan theme for status/navigation icon
contrast, rather than the phone's system theme. This prevents white status icons
on the Light full-height surface when the phone itself is in Dark mode.
`androidx.core:core:1.13.1` was already selected in the runtime graph through
Compose. It is now declared directly through the catalog for WindowCompat;
this does not upgrade the resolved version. The final safe-top implementation passed all 44 Bottom Sheet device tests again
(`OK (44 tests)`), plus 119 unit tests, library/sample builds, test APK assembly
and both lint tasks. Final preview-only surface/color improvements also passed
build and lint; runtime logic was unchanged.

Manual device review covered content-height and full-height surfaces, all four
Light/Dark × LTR/RTL combinations, long RTL body content with pinned footer,
and an editable form with the IME visible. The top indicator stays below system
UI in full height and retains its 24 dp area in content height. System icon
contrast follows the sheet theme. The form's fields and actions remained visible
above the keyboard. No phone font, display or connectivity settings were changed.
Outside taps and enabled Back both dismissed the sample after IME checks; the
keyboard was hidden before leaving the demo.
See the [runtime images](BOTTOM_SHEET.md#device-screenshots).
