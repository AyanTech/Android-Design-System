# Bottom Sheet runtime and design audit

Date: 2026-12-16. Review completed with the source limitations below; no production code changes.

## Current verification

Built the current sample (`:app:assembleDebug`, successful), installed it on the
connected physical phone and launched Bottom Sheet demo. Inspected fresh
Light/Dark × LTR/RTL captures, short content-height and long full-height content,
the hidden indicator, leading icon and single-action footer. Scrolling the long
body preserved the exact on-screen footer action bounds. System bars and the
indicator remained separated; visible content and actions did not overlap.
No device settings or app data were reset. Instrumentation tests were not rerun
for this review; earlier test results remain in the implementation plan.

## Live Figma evidence

[Sample board](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=3515-24363)
was inspected using the canvas and Properties panel. The board contains standalone
full/content-height examples and two examples inside 360 × 825 screen frames.
The top indicator variant is 24 px high with Large top corners. The short
example's `Simple` top variant also retains 24 px and Large top corners
(`I3515:24383;3496:28160`). This confirms that hiding the indicator should retain
the top space. The screen example exposes a #000000/36% overlay.

The Figma connector is installed but its design-reading tools are unavailable in
this session. A temporary human-security interstitial cleared and live inspection
continued. The parent instance explicitly has Radius=None, width 360 and height
764. Its title is 16/24 Bold 700, Text Gray 1; its description is 14/24 Regular
400, Text Gray 2, with a 320 px text width. RTL body geometry is right padding 16,
left padding 8, an 8 px scrollbar and 8 px gap, matching the current body text
insets. The footer is 88 px high: 16 top/side padding, 24 bottom and 48 px actions;
its top border is 1 px Gray 3. Its shadow is X=0, Y=-1, blur=8, spread=0,
#121212/8%. These values agree with the recorded Modal source evidence, except
for the known shadow approximation in the code. Exact vector/font equivalence
and source Dark bindings are not certified.

## Findings and questions

- **Suggestion — sample action order differs.** The RTL design board places the
  filled primary action on the left; the current gallery places Continue on the
  right. This is observable in the fresh runtime capture and the design board.
  The library footer is caller-owned; the gallery order needs an explicit design
  decision before changing the shared Modal/Bottom Sheet sample.
- **Suggestion — sample icon differs.** Figma shows a search icon; the gallery's
  optional icon is Info. The component accepts caller-supplied painters, so this
  is a specimen mismatch, not a missing icon slot. Exact source asset matching
  remains pending.
- **Question — inconsistent visible corners.** Standalone long and framed
  examples appear square at the surface top, while the top-area component has
  Large top corners and the short framed specimen appears rounded. The live parent instance explicitly has Radius=None while its top child has
  Large top corners; the shared footer also has Large bottom corners. A parent
  fill or missing clip can hide these corners. This is a concrete inconsistency
  in how the source frames are composed, but the intended final shape still
  needs confirmation. Runtime uses 12 dp top corners.
- **Question — meaning of 100% height.** The full-height example inside a screen
  retains a gray top area. Clarify whether 100% means the complete screen or its
  usable area after system UI. Runtime deliberately protects system insets.
- **Question — desktop-style scrollbar arrows in a mobile specimen.** The source
  scrollbar includes Up/Down `Fill Arrow` instances in 8 × 8 px frames. The Down
  vector is visibly rendered, 3.33 × 1.67 px, Icon Gray 1 (#797979), at top 3.33 /
  left 2.33 inside its frame. This is not a mobile-sized touch target. The current
  visual-only scrollbar has no arrows; confirm whether the designer intended
  this desktop-style detail for the mobile sheet before adding controls.
- **Suggestion — exact shared asset/effect parity is not established.** The local
  Close uses a rounded stroke path; the source uses a filled vector. The footer
  shadow is a linear gradient in code rather than the specified blurred shadow.
  Both are shared Modal rendering differences and were not changed during this
  Bottom Sheet review.
- **Known Android adaptation — header geometry.** The shared header preserves
  a 48 dp Close target, so it is taller than the 32 px Figma title specimen.
  Do not reduce the touch target to match a visual-only specimen.
- **Known comparison limits.** Dark theme source bindings, exact variable-font
  equivalence, Close/search vector parity and the footer's blurred shadow still
  need source verification. The existing footer uses a gradient approximation;
  the scrollbar's idle fade was explicitly requested by the user.

## Runtime evidence

| LTR Light, short | LTR Dark, long | RTL Light, long | RTL Dark, long |
| --- | --- | --- | --- |
| [Image](screenshots/bottom-sheet-audit-ltr-light.png) | [Image](screenshots/bottom-sheet-audit-ltr-dark.png) | [Image](screenshots/bottom-sheet-audit-rtl-light.png) | [Image](screenshots/bottom-sheet-audit-rtl-dark.png) |

## Result

Runtime layout/scrolling checks passed for the inspected current build. The review
found source/sample differences and concrete design questions, so full pixel
parity is not claimed. No production changes, commits or index changes were made.
The designer should clarify final corners, the height percentage basis and
whether the tiny scrollbar arrows belong to the mobile design. The sample action
order/icon and shared Close/shadow differences remain visible follow-ups.
No explicit Dark specimen was present on the inspected Bottom Sheet sample board;
Dark was checked for runtime readability rather than exact source color parity.
