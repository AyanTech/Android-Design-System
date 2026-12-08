# TextField refactor verification

Checked on 2026-12-08 using the running API 37 emulator at 1344 × 2992 pixels.
The baseline APK was built from an isolated copy using the working-tree
`AyanTextField.kt` saved immediately before the file split. Other component,
resource, theme, and sample sources were kept identical.

## Visual comparison

| Scenario | Result |
| --- | --- |
| English LTR, Light, 100% font | Identical pixels |
| Persian RTL, Dark, 100% font | Identical pixels |
| Persian RTL, Light, 180% font | Identical pixels |
| English populated and focused field | Identical pixels |

The comparison covers screen content at x=0..1343, y=160..2919; system status
and navigation bars are excluded. Screenshots were also inspected for labels,
baselines, borders, icons, supporting messages, and layout direction. The sample
covers empty, populated, disabled, read-only, error, success, and number fields.
This verifies equivalence to the pre-split renderer, not a new Figma parity audit.

![Dark RTL and enlarged RTL after the refactor](screenshots/textfield-refactor-check.png)

## Component previews

`AyanTextField.kt` includes Light LTR, Dark RTL, and enlarged RTL previews.
They use the library default font and the production composable. The sample
continues to use its app-supplied font. Preview declarations compile; Android
Studio's Preview panel was not used for this runtime comparison.

## Behavior and build checks

Both APKs passed the same emulator checks: entering text, floating the focused
label, clearing text through the adjacent action, incrementing and decrementing
the number field, retaining the read-only value after attempted typing, and
rejecting typing into the disabled field. Font scale, system night mode, and
app locales were restored after the comparison.

Debug assembly and lint passed for both modules. All 18 library unit tests
passed, including the appearance and numeric input tests. `git diff --check`
passed. Hover, hardware-keyboard traversal, and TalkBack speech were not
retested during this refactor verification.
