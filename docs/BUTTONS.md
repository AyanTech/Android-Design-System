# Button visual guide

Use all button families inside `AyanTheme`. The app supplies localized labels,
actions, painters, and placement. The component resolves interaction appearance
from the active theme, including custom action palettes.

## Choose a component

| Component | Content and purpose | Appearance options | Availability |
| --- | --- | --- | --- |
| `Button` | A labeled action, optionally with leading/trailing icons | Filled, Outlined, Text; five tones; five sizes | Ready, Disabled, Loading |
| `IconButton` | An action represented by an icon | Filled, Outlined, Text; five tones; five sizes | Ready, Disabled, Loading |
| `Fab` | An icon-only floating action | Primary or Secondary; three sizes | Always interactive |
| `ExtendedFab` | A floating action with a label and trailing icon | Primary or Secondary; three sizes | Always interactive |

[Button usage](USAGE.md#buttons) · [Icon Button usage](USAGE.md#icon-buttons) ·
[FAB usage](USAGE.md#floating-action-buttons)

## Sizes and layout

| Size | Text Button nominal height | Icon Button surface | FAB surface / Extended height | FAB icon slot | Extended horizontal padding |
| --- | --- | --- | --- | --- | --- |
| Small | 24 dp | 24 × 24 dp | 40 dp | 24 dp | 16 dp |
| Medium | 32 dp | 32 × 32 dp | 80 dp | 28 dp | 24 dp |
| Large | 40 dp | 40 × 40 dp | 96 dp | 36 dp | 32 dp |
| ExtraLarge | 48 dp | 48 × 48 dp | Not supported | — | — |
| DoubleExtraLarge | 56 dp | 56 × 56 dp | Not supported | — | — |

Text button and Extended FAB heights are minimums and can grow with measured text,
including system font scaling. Allow at least 48 × 48 dp for touch.
Use auto-mirrored painters for directional icons.

## States and accessibility

Disabled and Loading block clicks. Primary Loading shows a spinner; other tones
use disabled visuals. FABs do not support Disabled or Loading.
Supply localized descriptions for Icon Buttons and icon-only FABs; null hides
them from accessibility services. Labeled buttons use their label.

## Runtime screenshots

[Button usage and screenshots](USAGE.md#buttons) ·
[Icon Button usage and screenshots](USAGE.md#icon-buttons) ·
[FAB usage and screenshots](USAGE.md#floating-action-buttons)

## Design comparison limits

Known design differences and verification gaps are recorded in [PLAN](../PLAN.md).
