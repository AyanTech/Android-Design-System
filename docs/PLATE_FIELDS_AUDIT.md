# Vehicle Plate Fields Audit

## Scope and baseline

Reviewed on 2026-12-12 in the existing `plate-fields` worktree, based on
`c620cf1`. Existing uncommitted plate implementation and sample changes were
preserved. The reference is the Central Design System file open in Chrome:

- [Car plate component set](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=3240-31033)
- [Motorcycle plate component set](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=3240-32409)

Each set contains 48 variants: three sizes, two styles, and eight states.
Inspected the variant inventory, layer geometry, text styles, helper elements,
vector badges, and semantic/palette variable bindings. The emulator was Pixel 6a,
Android 17 / API 37, 1080 × 2400 pixels at 420 dpi.

## Fixed presentation contract

Debug specimens use actual focus and hover and retain local edits. Production
nodes own their interaction sources. No interaction source is injected by the
specimens. Public plate APIs are unchanged. Historical pinned-state screenshots
below predate this change.

The plate has one physical arrangement regardless of the host locale or layout
direction. Digits always display as Persian glyphs; the country mark stays in
Persian. A single Medium badge vector is resized to the 28 × 40, 34 × 48, and
39 × 56 dp slots, as requested. Small/Large artwork geometry therefore scales
from Medium rather than matching their individual Figma paths. Numeric callbacks
continue to emit Latin digits and preserve leading zeroes. The caller supplies
the permitted car letters and validation state.

The host may localize helper text, accessibility labels, and surrounding UI.
The sample keeps the same supplied font when switching host language. Changing
host language does not create another plate layout. Dedicated previews are
organized by plate shape and appearance rather than language-specific variants.

## Corrections

- Replaced locale-dependent display digits and the English country mark with
  fixed plate presentation. Accessibility labels remain localized.
- Applied hover to the complete plate while retaining segment-specific focus.
- Matched the separator to the 12 dp, 1 dp Figma line and its disabled color.
- Matched empty-group markers and the 16 dp letter-arrow slot.
- Matched disabled helper colors and read-only helper foreground colors without
  changing ordinary text-field support behavior.
- Matched the read-only car's centered number/letter groups and the motorcycle
  serial's 13 sp Bold style. Read-only car digit widths use measured text so the
  editable text nodes remain visible and selectable.
- Matched the actual cursor foreground to the plate's text color.
- Adapted numeric group widths and letter intrinsic width at enlarged font
  scales after finding clipping at 320 dp and 180% font scale. Default font-scale
  proportions retain the Figma geometry; enlarged text keeps the same physical
  ordering and uses measured content requirements.

## Runtime and build verification

- Reviewed both plate shapes through all eight states for 40, 48, and 56 dp,
  Filled and Outlined, Light and Dark: 192 rendered combinations. Screenshots
  were inspected across scroll positions; the gallery contained every state.
- Verified actual numeric entry, deletion, rejection of non-digits and excess
  digits, caller-provided letter selection, preservation of leading zeroes,
  and the helper visibility toggle.
- Compared populated car and motorcycle crops before and after switching the
  host from English to Persian. Both crops were pixel-identical and values
  were retained.
- Disabled input exposed disabled semantics. Read-only input rejected typing;
  long-press selection exposed the native Copy toolbar, confirmed visually.
- Rechecked the 40 dp fields at 320 dp width and 180% font scale after the
  geometry fix: full car letter, region digits and country mark, motorcycle
  groups, helper wrapping, and read-only values were visible. Default, focused,
  disabled, read-only, error, and success specimens were inspected. The gallery
  remained scrollable and the original font/display settings were restored.
- Debug assembly and lint ran for both modules. The library unit suite contains
  76 passing tests, including eight plate input/display tests. `git diff --check`
  and scoped source whitespace checks passed.

```sh
./gradlew :designsystem:assembleDebug :designsystem:testDebugUnitTest :designsystem:lintDebug :app:assembleDebug :app:lintDebug --offline
adb shell am start -n ir.ayantech.designsystem.sample/.PlateFieldsGalleryActivity
```

Temporary emulator display/font overrides were restored after verification.
No instrumentation or screenshot test suite was added. TalkBack spoken output
and physical mouse hover were not exercised; hover appearance was checked with
the debug state specimen. Unit tests cover Persian/Arabic proposed edits;
a real Persian IME/clipboard paste journey was not exercised.

## Figma discrepancies and decisions

- **Question:** [Car 40 dp Outlined Readonly](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=3986-1987)
  uses disabled foreground/border/helper colors, unlike the other car read-only
  variants. The implementation retains the consistent read-only appearance and
  selectable values rather than making this size resemble Disabled.
- **Question:** [Motorcycle 56 dp Outlined Readonly](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=3710-3303)
  has a disabled helper icon alongside ordinary read-only helper text. The
  implementation uses the consistent read-only helper foreground.
- Some focused car samples contain three prefix digits although the empty
  placeholder defines two; motorcycle examples sometimes use four serial
  digits although its placeholder defines five. Input limits stay at the
  documented 2/3/2 car groups and 3/5 motorcycle groups. Sample values do not
  override those input contracts.

These design questions remain documented for design review; the Figma file was
not edited.


## Main-checkout synchronization · 2026-12-12

The plate changes were copied into the main project checkout on
`feature/mj/textField` at `b4d19ac`, preserving its newer text-field changes.
The shared helper and color names follow that revision. Debug-only fixtures
supply interaction sources and draw their sample cursor; Release does not
reference the Debug interaction enum. The earlier runtime evidence above was
collected before this transfer. Transfer verification includes Debug and Release
library assembly, Debug app assembly, both Debug lint tasks, and 76 unit tests.

The main-checkout APK was also installed on the connected emulator. Real numeric
entry displayed Persian digits; Persian host UI and the default, hovered,
focused-empty, focused-populated, disabled, read-only, error and success samples
were checked through the gallery. The focused sample cursor is drawn by the
Debug fixture and the production component uses ordinary interaction sources.


## Package-refactor runtime regression · 2026-12-12

Installed the current Debug APK on the existing Pixel 6a emulator, Android 17
(API 37). Reopened the live Figma Text Fields conditions and Car Plate source;
the neighboring motorcycle variants were visible on the same board. This was a
focused regression pass, not a new audit of every Figma variant.

Built a temporary baseline outside the checkout using the saved source files
from immediately before the package refactor. Installed baseline and current
APKs in turn on the same emulator. Seven matching app-content captures were
pixel-identical after excluding system status/navigation bars: Medium Filled
plates in Light and Dark; Small Outlined plates in Dark; lower plate specimens
including Disabled, ReadOnly, Error, and Success; and text/number fields in
Light LTR, Dark LTR, and Dark RTL. An eighth capture used a different intermediate
scroll position and was excluded from direct comparison. See the
[before/after contact sheet](screenshots/field-package-regression.png).

Actual current-build interaction checks covered text entry and clearing; number
increment/decrement (2 → 3 → 2), non-digit rejection, unchanged read-only text,
and disabled text-field semantics; car digit groups and letter selection; rejection
of excess car/motorcycle digits; motorcycle leading zeroes; and retaining plate
values after switching the gallery language. Populated values were 12 / ب / 345 /
67 and 012 / 03456. Disabled plate specimens exposed disabled input semantics.
The current APK was reinstalled after comparison and the sample language returned
to English. No rendering or behavior changes were needed.

This pass did not recheck every size/style/state combination, enlarged system
fonts, TalkBack speech, physical pointer hover, or Persian IME/paste. Existing
unit tests cover digit normalization; the preceding package-refactor build,
lint, and 76-test results remain applicable. Temporary baseline sources and
capture scripts stayed outside the repository; no screenshot test suite was added.


## Synthetic plate caret removal · 2026-12-12

Focused-empty Debug specimens no longer draw a synthetic vertical line. Removed
the now-unused prefix modifier plumbing. Live plate inputs retain their native
text caret and its original foreground color; focus borders are unchanged.
The reference image below documents only the Debug specimen appearance.

Verification before restoring the live caret: Debug and Release library assembly,
Debug app assembly/installation, both Debug lint tasks, all 76 library unit tests,
and `git diff --check` passed. On the Pixel 6a emulator, entering 12 displayed ۱۲
and both focused-empty specimens had no synthetic line. See the
[updated focused plate specimens](screenshots/plate-no-caret.png).

After restoring the native caret, Debug/Release library assembly, both Debug lint
tasks, all 76 unit tests, and Debug installation on the emulator passed again.


## Vertical country-mark direction · 2026-12-12

Changed the editable car plate's vertical ایران mark from -90 to +90 degrees.
For this RTL label, the new rotation makes its reading order bottom-to-top,
as requested from the Figma reference. Read-only horizontal labels are unchanged.

Verification: Debug assembly and both Debug lint tasks passed. Installed and
visually checked the updated vertical mark on the Pixel 6a emulator.
`git diff --check` passed. No input logic changed.


## Read-only segment focus borders · 2026-12-12

Removed the Primary 2 dp focus border from individual read-only plate segments.
The outer plate border remains the only frame in ReadOnly, including when a
numeric group gains focus. Inputs remain enabled and read-only, preserving native
text selection and copy; editable focus borders and native carets are unchanged.
Debug assembly, both Debug lint tasks, all 76 library tests, and installation on
the Pixel 6a emulator passed. `git diff --check` passed.

On the emulator, tapped the read-only car serial: no internal green border
appeared. Typing left ۳۴۵ unchanged, and long-press selected the digits and
exposed the native Copy action. See the [focused read-only plate](screenshots/plate-readonly-focus.png).

## Read-only spacing source check

The live Figma Properties panel was inspected for the car read-only central
number/letter group, layer named `4`, in 40 px Outlined and 48 px Filled.
Both specify horizontal flow, Medium padding, and a 6X-large gap.
The 40 px group fills 372 px and hugs 40 px height; the 48 px group fills
366 px and has a fixed 48 px height. References:
[40 px variant](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=3986-1987)
and [48 px variant](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=3986-1996).

The existing 56 dp gap matches the shared 6X-large token. The code now uses
`AyanTheme.spacing.space6XLarge` directly. Dividing this gap by fontScale had
no recorded design basis and has been removed. Large-font rendering after
this correction still requires visual verification.

The following geometry remains implementation-derived or unverified against
individual Figma layers in this check: text-measured read-only widths with
2 dp allowance, the 40 dp minimum region width, the 48 dp minimum letter
width, the enlarged-font weight calculation (4 dp group allowance, 20 dp
minimum country-mark width, 2 dp and 1 dp additions), and the motorcycle
equal-weight groups. These values have not been relabeled as design tokens.
The central group's Medium padding was observed, but its correspondence to
nested Compose segment padding needs a full layer-by-layer measurement.
The 56 px car variant and motorcycle spacing variants were not measured in
this check, so a complete spacing-parity claim remains open.

## Additional geometry verification

Live Properties inspection confirmed the car 56 px Filled Readonly group
`4` uses a 6X-large gap, Medium padding, Fill width 361 px, and fixed
height 56 px. This agrees with the 40/48 px references above. The central
Row now includes the observed Medium horizontal padding.

The same 56 px car design specifies a fixed 48 px letter field in its
editable Error variant (Small horizontal padding), and a fixed 40 px
Readonly region field (Small padding and a 1 px left border).
These dimensions have a design basis. The implementation uses minimum
widths so text can grow with system font scaling.

For motorcycle 56 px Outlined Readonly, the number container fills 401 px,
uses Medium left/right padding, and has no outer gap. Its nested content
fills 385 px. The first number container fills 188.5 px. The central Divider
instance occupies an 8 px slot after its 90-degree rotation, with a 1 px
stroke. The implementation now gives the read-only numeric group Medium
horizontal padding and the separator an 8 dp slot. Equal weights preserve
the two equal number regions. Reference:
[Motorcycle Readonly](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=3710-3303).

Removed unverified 2 dp text-width allowances in car read-only numbers and
rotated country-mark measurements. Removed the fontScale-dependent reduction
of numeric padding from 4 dp to 2 dp. The enlarged-font numeric weight helper
now includes the actual two Small horizontal padding values instead of a
single arbitrary 4 dp allowance.

Remaining engineering adaptations are text measurement, content-driven
minimum widths, and enlarged-font numeric weights. Figma supplies static
geometry and no Android fontScale algorithm. These calculations are retained
for system font scaling and must not be described as Figma measurements.
The 20 dp rotated country-mark minimum, 16 sp line-height override, -2 dp
vertical stack gap, and fontScale threshold still lack independently captured
layer-level confirmation. No replacement values are invented for these.
Individual 40/48 px motorcycle layers have not yet been measured, so full
variant-by-variant spacing verification remains incomplete.

## Completed spacing audit · 2026-12-12

This check supersedes the geometry verification gaps above. Read the live
Plugin API properties of all 48 motorcycle variants and all 16 car 56 px
variants, covering both styles and every state. The geometry groups agree
across styles and states, with Readonly forming its own layout.

| Source | Verified geometry at the 440 px reference width |
| --- | --- |
| Motorcycle 40 / 48 / 56, editable and disabled | Badge 28 / 34 / 39 px; 4 px gaps; equal number surfaces 202 / 199 / 196.5 px; 8 px horizontal and vertical number padding. |
| Motorcycle Readonly, all sizes | No outer gap; 8 px horizontal number-container padding; equal inner groups 194 / 191 / 188.5 px; 8 px divider slot and 1 px stroke. |
| Car 56, editable and disabled | 39 px badge; 4 px gaps; 107 px numeric surfaces; 48 px letter surface; 4 px horizontal number/letter padding; 12 px dash. |
| Car 56 Readonly | 361 px main group with 8 px padding and 56 px gaps; 40 px region with 4 px padding. |
| Car country slot | Editable slot 20 px, Regular 12/24 text; Readonly country box 14 px with Light 11/18 text and number box 22 px with Medium 16/24 text; zero stack gap in all sizes. |
| Letter arrow | 16 px slot; centered triangle 6.666667 × 3.333333 px. |

Representative source nodes: motorcycle
[40 editable](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=3986-3460),
[40 Readonly](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=3986-3387),
[48 editable](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=3986-3558),
[48 Readonly](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=3986-3631),
[56 editable](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=3986-3200),
car [56 editable](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=3986-1326),
[56 Readonly](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=3986-1214),
and [arrow](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=4005-2110).

Corrected motorcycle numeric horizontal padding from 4 to 8 dp, restored the
country mark's 24 sp theme line height, replaced the -2 dp Readonly stack gap
with the measured text boxes and zero gap, and matched the triangle dimensions.
The 20 dp country slot scales with its text; it no longer derives its width
from an unrelated line-height minimum. Retained the previously requested
bottom-to-top country reading direction.

Figma defines static geometry at font scale 1. Android text measurement,
minimum letter/region widths, equal default car weights, and measured car
weights above font scale 1 remain explicit accessibility adaptations. The
font-scale boundary selects reference geometry versus enlarged text allocation;
it is not a Figma token. The weight calculation uses the actual 4 dp padding,
scaled 20 dp country slot, and 1 dp separator. Theme spacing is read outside
`remember`, fixing the invalid composable access in the existing weight helper.
The earlier color discrepancies and font asset difference remain documented.

Verification: Debug and Release library assembly, Debug sample assembly, both
Debug lint tasks, all 76 library unit tests, and `git diff --check` passed.

Runtime comparison caught clipped Readonly car digits after removing the old
width allowance. Restored 2 dp specifically for BasicTextField's native cursor
reservation, including Readonly; this is an Android rendering requirement,
not design padding. Verified the corrected digits on the emulator. At 180%
font scale the vertical country label also exceeded the static field height;
the minimum field height now grows with font scale so the full label can fit.
Rebuilt and installed the final APK, visually confirmed the complete vertical
mark at 180% font scale, and restored font scale to 1.0. Default-scale captures
covered all three sizes. The final enlarged-font capture used 48 dp Filled;
this pass does not claim a new full runtime matrix or TalkBack verification.

## Content-based width allocation · 2026-12-12

Supersedes the enlarged-font weight calculation described above. Car inputs now
reserve measured minimum widths at every font scale: the widest full-length
Persian digit sample or empty marker, two Small paddings, and 2 dp native cursor
space. The region includes its 1 dp separator and the actual rotated country
text layout height (at least the 20 dp design slot). The renderer uses the same
country width policy. The 16/24 theme line height is retained; the slot can grow
beyond the static 20 px reference to accommodate the actual Android font.

A small private input layout keeps numeric groups equal when each minimum fits,
reserves any larger group first, and shares the remaining pixels without loss.
When minimums exceed the viewport, the input row scrolls horizontally beside the
stationary badge. This replaces proportional shrinking with an explicit narrow
screen policy. The ReadOnly rendering and motorcycle allocation are unchanged.

Verification: Debug and Release library assembly, Debug sample assembly, both
Debug lint tasks, all 80 library unit tests (including four width-allocation
tests), and `git diff --check` passed. Emulator checks covered the normal-scale
48 dp Filled gallery and 40 dp Filled specimens at 320 dp width / 180% font
scale. Horizontal swiping revealed the full region and country mark in the
narrow viewport. Live entry retained 12 / 345 / 67 as Persian display digits.
Temporary display and font settings were restored. ReadOnly code paths were
preserved; this pass did not re-audit the complete visual matrix or TalkBack.

## Figma letter arrow asset · 2026-12-12

Replaced the Canvas triangle with `ds_plate_letter_arrow.xml`, converted directly
from the SVG export of [Fill Arrow](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=4005-2110).
Preserved the 16 × 16 viewport and exported path coordinates. The decorative
Icon uses the existing theme Primary/Disabled tint and no content description.
Letter click behavior remains unchanged.
