# Button visual guide

Use all button families inside `AyanTheme`. The app supplies localized labels,
actions, painters, and placement. The component resolves interaction appearance
from the active theme, including custom action palettes.

## Choose a component

| Component | Content and purpose | Appearance options | Availability |
| --- | --- | --- | --- |
| `AyanButton` | A labeled action, optionally with leading/trailing icons | Filled, Outlined, Text; five tones; five sizes | Ready, Disabled, Loading |
| `AyanIconButton` | An action represented by an icon | Filled, Outlined, Text; five tones; five sizes | Ready, Disabled, Loading |
| `AyanFab` | An icon-only floating action | Primary or Secondary; three sizes | Always interactive |
| `AyanExtendedFab` | A floating action with a label and trailing icon | Primary or Secondary; three sizes | Always interactive |

Text and Icon Button tones are Primary, Secondary, Error, Warning, and Success.
`PrimaryButton`, `SecondaryButton`, and `ErrorButton` provide text button presets.
See the [text button API](../README.md#use-the-library),
[Icon Button API](../README.md#icon-buttons), and
[FAB API](../README.md#floating-action-buttons) for usage examples.

All functions accepting `modifier` declare `modifier: Modifier = Modifier` first.
Pass content parameters by name. Text and Extended labels stay on one line and
ellipsize under width constraints; their width follows content unless constrained.

## Sizes and layout

| Size | Text Button nominal height | Icon Button surface | FAB surface / Extended height | FAB icon slot | Extended horizontal padding |
| --- | --- | --- | --- | --- | --- |
| Small | 24 dp | 24 × 24 dp | 40 dp | 24 dp | 16 dp |
| Medium | 32 dp | 32 × 32 dp | 80 dp | 28 dp | 24 dp |
| Large | 40 dp | 40 × 40 dp | 96 dp | 36 dp | 32 dp |
| ExtraLarge | 48 dp | 48 × 48 dp | Not supported | — | — |
| DoubleExtraLarge | 56 dp | 56 × 56 dp | Not supported | — | — |

An icon-only FAB is square. Extended FAB uses the listed fixed height in every
interaction state, within parent constraints. Text Button heights are minimums
that can accommodate system font scaling. All families reserve a minimum
48 × 48 dp interaction region when parent constraints allow; a small painted
surface can therefore have a larger touch region.

Extended FAB uses the theme's Bold 13/24 sp typography, 8 dp padding at each
side of the label wrapper, and an additional 8 dp gap before the icon. Geometry
and label padding are distinct: horizontal padding is outside the content group.

Use auto-mirrored painters for directional icons. Logical start/end placement
moves content appropriately in RTL. The Pressed FAB highlight remains anchored
to the physical right edge, matching the inspected design.

## States and accessibility

Text and Icon Buttons resolve Pressed before Focused before Hovered. Disabled
and Loading block activation. Primary Loading shows a spinner; other tones use
disabled visuals. The text button spinner replaces the leading icon while the
label and trailing icon remain visible.

FABs use Enabled, Hovered, Focused, and Pressed appearances without a public
availability status. Pressed reuses Hovered base colors and adds a clipped gray
highlight from the exported PNG. Enabled/Pressed use a left shadow;
Hovered/Focused use a bottom shadow. Keyboard focus remains visible during a
focused press.

For Icon Button and icon-only FAB, `contentDescription = null` hides the action
from accessibility services while retaining pointer and keyboard interaction.
Supply a localized description to expose it. Text Button and Extended FAB use
their labels as accessible names; decorative artwork is not announced separately.

## Runtime screenshots

Captured on 2026-12-08 from the current Debug app on Pixel 10 Pro XL,
API 36.1, at 480 dpi and font scale 1.0. Each image contains two gallery crops,
placed side by side without changing the component pixels. Captures demonstrate
selected combinations rather than every supported variant.

### Icon Button

Primary Filled, all five sizes: Enabled on the left, Loading on the right.
Outlined, Text, other tones, and other states remain available in the gallery.

| Light | Dark |
| --- | --- |
| ![Primary Filled Icon Buttons, Light](screenshots/icon-buttons-light.png) | ![Primary Filled Icon Buttons, Dark](screenshots/icon-buttons-dark.png) |

### FAB and Extended FAB

Primary Enabled on the left, Secondary Pressed on the right. Each panel shows
Large, Medium, and Small, with icon-only and Extended forms on each row. The
Pressed panels show the highlight and its effect on the underlying content.

| Language | Light | Dark |
| --- | --- | --- |
| English LTR | ![FABs, English Light](screenshots/fabs-light.png) | ![FABs, English Dark](screenshots/fabs-dark.png) |
| Persian RTL | ![FABs, Persian Light](screenshots/fabs-persian-light.png) | ![FABs, Persian Dark](screenshots/fabs-persian-dark.png) |

Existing [text button screenshots](../README.md#sample-app-screenshots) were
captured separately on an Android 15 phone; they are not from this emulator run.

## Reproduce the captures

1. Install the Debug app with `./gradlew :app:installDebug`.
2. Launch `adb shell am start -W -n ir.ayantech.designsystem.sample/.ButtonGalleryActivity`.
3. Choose English or Persian, Light or Dark, and the component family.
4. For Icon Button, choose Primary and capture Enabled and Loading. The images
   above crop the Filled group; scroll to inspect Outlined and Text separately.
5. For FAB, capture Primary Enabled and Secondary Pressed. Repeat in Persian RTL.
6. Use `adb exec-out screencap -p > capture.png` for each selected combination.
   Verify the selected controls before capturing; remove system bars and unrelated
   content when preparing documentation crops.

Enabled specimens use real interactions. Other gallery states hold the requested
appearance for inspection; they do not represent a public forced-state API.
Debug specimen helpers are not included in Release.

## Design comparison limits

[Figma FAB board](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=84-17977)

- Large Secondary Focused Extended FAB is intentionally 96 dp high rather than
  the 100 px Figma frame, keeping the height stable between states.
- The same Persian label measured approximately 1 dp narrower on Android than
  the inspected Figma samples.
- Exact blur pixel equivalence, independent Dark Figma parity, and runtime
  verification of the API 21–27 shadow fallback remain open.

See [PLAN](../PLAN.md) for the recorded design inspection and verification history.
