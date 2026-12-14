# Button branch merge verification · 2026-12-14

## Baseline and scope

Reviewed merge `eab44a8` on `feature/mj/button`, with parents `83a2a77`
(button API/theme rename) and `3b36f7f` (master, text and plate fields).
The checkout was clean before verification. No branch, commit, push, or remote
change was made.

The five component families are Button, Icon Button, FAB/Extended FAB,
TextField/NumberField, and CarPlateField/MotorcyclePlateField. This pass tests
merge preservation and samples the live Figma design. It does not replace the
full variant audits and design decisions recorded in [PLAN](../PLAN.md) and
[the plate audit](PLATE_FIELDS_AUDIT.md).

## Merge defects corrected

| Severity | Finding | Correction |
| --- | --- | --- |
| Blocker | Master reintroduced the old Ayan-prefixed button, icon-button, FAB and specimen sources beside the renamed implementations. They called helpers with incompatible enum types or removed names, preventing compilation. | Removed the obsolete copies; retained the complete implementations and names from `83a2a77`. Removed three empty obsolete theme files. |
| Blocker | Text, number and plate code still referenced `AyanColors`, `AyanTypography`, `AyanTheme.spacing`, and old spacing/radius property names. | Migrated the new code and existing tests to the equivalent renamed tokens, without changing token values or component logic. |
| Blocker | `MainActivity` lost the Context, Configuration, Locale and SharedPreferences edit imports needed by the merged locale handling. `ThemeSamplesScreen` referenced an undefined spacing variable. | Restored the imports and used the existing `space` local. |
| Blocker | The debug manifest omitted `PlateFieldsGalleryActivity`. The documented launcher and direct activity launch could not reach the plate gallery. | Restored the master's debug activity declaration. |

## Source preservation

- All existing button-side Kotlin library renderers, metrics, token declarations,
  and tests are byte-identical to the first parent. Added field resource strings
  are the only changes to existing library paths relative to that parent.
- All 22 text/number/plate implementation files match master after normalizing
  only the theme API renames. No input, layout, validation, or callback logic was
  dropped from those files.
- No tracked first-parent file is missing. Missing second-parent paths are the
  completed Ayan-prefix renames, with their replacements present.
- Master contains 80 unit test cases; all 80 remain and pass. Older PLAN entries
  contain historical counts and are not the current suite inventory.

## Build and tests

```sh
./gradlew :designsystem:testDebugUnitTest :designsystem:lintDebug :app:assembleDebug :app:lintDebug --console=plain
./gradlew :designsystem:assembleDebug --console=plain
git diff --check
```

The final build succeeded. Unit tests: **80 passed, 0 failed, 0 skipped**.
Library lint: 0 errors, 6 dependency/toolchain update warnings. Sample lint:
0 errors, 4 warnings (App Bundle locale splitting, two unused resources, and
missing launcher icon). The locale warning affects distributing a split App
Bundle; this verification installs the complete local Debug APK. No warning
was suppressed and no dependency/toolchain pin changed.

## Runtime procedure

Used the committed wrapper and locally signed Debug APK. No instrumentation or
screenshot-test dependencies were added. Local ADB scripts exercised real views,
read accessibility hierarchies, and captured screenshots.

- Medium_Phone: API 24, 1080 × 2400 pixels, density 420, default font scale.
- Pixel_6a: API 37, 1080 × 2400 pixels, density 420; additional plate input and
  enlarged-font checks. The original font-scale setting was restored.

Master was exported into `/tmp/ds-master-baseline`, built independently and
installed on the same API 24 emulator for the same scenarios. This preserves
the working branch and uses the actual pre-merge implementation as the visual
and behavioral baseline. System bars are excluded from pixel comparisons.

All **11 compared frames are pixel-identical** in the application content
rectangle `(0, 79)..(1080, 2274)`: Button Light, Button Disabled, Button Persian
Dark, Icon Button Light/Persian Dark, FAB Light/Persian Dark, Text/Number fields
Light/Persian Dark, and Plates Light/Persian Dark. Dynamic spinner frames were
excluded. A screenshot caught during the plate activity launch was discarded
and recaptured after the live hierarchy confirmed that the gallery was ready.
The same click/input checks passed on master and the repaired merge. The
repaired APK was restored on the API 24 emulator after comparison.

On API 37, real Tab traversal reached the Small button; Enter increased the
counter from 0 to 1. Subsequent Icon Button, FAB and Extended FAB clicks raised
it to 4. Both plate shapes accepted numeric input and displayed `09` / `012`
as `۰۹` / `۰۱۲`, retaining the initial zeroes. The 56 dp Outlined Persian Dark
gallery remained readable with 180% font scale, including country mark,
numeric groups and supporting messages. These are sample cases, not exhaustive
keyboard or scaling coverage.
Both emulator crash buffers were empty after verification. The API 37 font
scale was confirmed restored to its original `1.0` value.

| Family | Runtime checks |
| --- | --- |
| Button | Enabled click increments exactly once; Disabled and Loading leave the counter unchanged; Light English and Dark Persian RTL; all five Filled sizes visible. |
| Icon Button | Enabled, Disabled and Loading counter behavior; exposed button descriptions and minimum interaction bounds; Light English and Dark Persian RTL. |
| FAB / Extended FAB | Both forms increment the counter; all three sizes render; Light English and Dark Persian RTL. API 24 exercises the existing software shadow path. |
| Text / Number | Typing and clearing text; increment 2 → 3 and decrement 3 → 2; read-only value remains unchanged after typing; disabled field rejects typing; error/success/helper and unit presentation; Light English and Dark Persian RTL. |
| Car / Motorcycle plate | Both galleries launch; fixed physical plate order in LTR/RTL; API 37 numeric entry retains initial zeroes; size/style/theme controls; enlarged font presentation. |

## Figma comparison and remaining limits

Read the current signed-in Figma file in Chrome. The plugin did not expose a
usable Figma read session, so browser Properties and screenshots supplied the
live design evidence.

- [Button Enabled Fill 2X-Large](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=67-1103):
  56 px height, Large radius, X-large padding, and Primary `#2ECC6D`.
- [Icon Button Small Loading Fill](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=77-20086):
  24 × 24 px, Medium radius, Small horizontal padding, 1 px white border,
  Primary `#2ECC6D`.
- [FAB board](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=84-17977):
  both forms, two tones, three sizes and Enabled/Hovered/Focused/Pressed layout.
- [Text field reference](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=3240-32607):
  48 px field row and composed adjacent fields/actions.
- [Car 40 px Filled Default](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=3986-1915):
  numeric groups, letter/arrow, badge, country mark and helper arrangement.

Exact parity with every Figma variant is **not established**:

- **Suggestion:** The existing Small spinner uses a 1.5 dp stroke; the earlier
  design audit records a 1 px glyph stroke. This pass preserves the existing
  spinner, rather than introducing a visual change during merge repair.
- **Question:** The Large Secondary Focused FAB keeps the previously requested
  96 dp nominal height, although its Figma master is 100 px.
- **Question:** The shared Medium plate badge is intentionally scaled for the
  Small/Large sizes; it does not reproduce those individual Figma paths.
- **Question:** Car letter clicks are currently a no-op, documented in
  `CarPlateField` KDoc as a future selector. This is existing behavior, not a
  merge regression; consumers cannot choose a letter through this component yet.
- Dark semantic bindings and exact equivalence between the app's static font
  and Figma's variable font retain the verification gaps in PLAN.
- Actual mouse hover, TalkBack speech, every focus/press combination, long-label
  layouts, and exhaustive Figma variant coverage were not re-certified here.

## Captured evidence

These images contain sample data only. The first four use API 24; the plate
image uses API 37 with Persian RTL, Outlined 56 dp and 180% font scale.

| Button | Icon Button | FAB and Extended FAB |
| --- | --- | --- |
| <img src="screenshots/merge-buttons-light.png" alt="Button gallery, Light" width="250"> | <img src="screenshots/merge-icons-fa-dark.png" alt="Icon Button gallery, Persian Dark" width="250"> | <img src="screenshots/merge-fabs-light.png" alt="FAB gallery, Light" width="250"> |

| Text and Number Fields | Car and Motorcycle Plates |
| --- | --- |
| <img src="screenshots/merge-fields-fa-dark.png" alt="Text and Number fields, Persian Dark" width="320"> | <img src="screenshots/merge-plates-font180.png" alt="Car and motorcycle plates at enlarged font scale" width="320"> |
