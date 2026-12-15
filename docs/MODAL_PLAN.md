# Modal implementation

## Baseline

- Task date: 2026-12-14.
- Branch: `feature/mj/modal`, created from `feature/mj/text-area` at `65d5f7a`.
  The checkout was clean. No `develop` branch or Jira key was available; the
  branch follows the existing component branch names without inventing task metadata.
- Scope: Compose Modal, component-local previews, useful behavior tests,
  interactive sample coverage, device verification, README and usage documentation.
  Commits, pushes, publishing, and consumer feature integration are excluded.
- Read root instructions, relevant team Android/build/quality/architecture and Git
  guidance, README, active roadmap, module build files, theme tokens, Button,
  IconButton, TextArea, and sample navigation/gallery hosts. No nested instructions,
  repository formatter, CI configuration, or button proposal file was found.
- Preserve existing build pins and signing. The committed daemon configuration
  requests JetBrains Runtime 25 while source/JVM compatibility is 17.
- Baseline `:designsystem:testDebugUnitTest :app:assembleDebug` succeeded using
  the committed wrapper; all tasks were up to date.
- A physical Android device is connected through ADB. No modal build has been
  installed or run yet.

## Design evidence

[Requested Modal board](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=3502-25459).

The Figma MCP session was created, but `get_design_context` returned a selection
error and subsequent metadata/inspection calls reported a tool quota limit.
The design is readable in the signed-in browser. The following observations
come from live canvas renders and the Properties panel, rather than generated code.

| Source | Observed requirement |
| --- | --- |
| Document `3502:26013`, interaction text `3502:26033` | Center modal over dimmed background; close action; optional overlay dismissal; internal scrolling for long content; primary/secondary actions where decisions need them; guidance can omit actions |
| Document size text `3525:24390` | Extra Small 328, Small 480, Medium 640, Large 720, Extra Large 960 px; separate mobile bottom sheet width 360 px |
| Document spacing and effects | Internal padding 16 px for Extra Small and 32 px for other sizes; overlay opacity 36%; product-specific radius |
| Modal component set `3496:28413`, variant `3496:28217` | Single `Size=Modal` variant, 360 px wide, 284 px tall for its current content; optional title/footer; Large radius (12 px); Layer 2 surface; no container padding/gap |
| Title instance `3496:28290` | Full-width 32 px header for current content; optional leading icon; title and close action; horizontal padding 16 px, bottom padding 8 px, gap 16 px |
| Body instance `3496:28161` | Current type Short Text; horizontal padding 16 px, top 4 px, bottom 16 px, gap 8 px |
| Body Description layer | Regular 14 sp / 24 sp, zero tracking, Text Gray 2; current text width 328 px within 360 px modal |
| Footer instance `3496:28164` | Horizontal/Vertical arrangement; optional secondary button and timer text; optional scroll shadow; horizontal/top padding 16 px, bottom 24 px; internal gap 12 px |
| Footer main component `2762:14212` | Four variants: horizontal/vertical with/without scroll shadow; horizontal action gap 16 px; 48 px button specimens |
| Top component `3487:24791` | Simple and indicator variants; Simple is 24 px high with Large top corners and Layer 2 background; indicator belongs to the separately shown bottom sheet |

### Decisions still requiring inspection

- Reconcile the standalone 360 px variant with documented 328 px Extra Small
  centered samples. Do not silently use the bottom sheet width for all modals.
- Inventory every body variant and its intended slot/asset; inspect exact title
  typography, close icon, sample size layouts, and scroll shadow properties.
- Confirm whether the supplied task includes the separately presented Bottom
  Sheet. Default scope remains the centered Modal.
- Dark specimens were not yet audited. Use the existing semantic theme roles
  and record any source limitations during comparison.

## Ordered work

- [x] Inspect repository baseline and create the requested branch.
- [x] Verify baseline unit-test and sample-build tasks.
- [x] Resume implementation following the user's explicit request on 2026-12-15.
  No Figma connector is available in this session and the browser page is blank.
  Use the previous recorded Properties evidence and keep parity gaps explicit.
- [ ] Complete the design inventory and record resolved discrepancies above.
- [x] Implement a focused public Modal API with required arguments first,
  then optional `modifier`, and a trailing composable body slot. Keep focus,
  hover, press, dialog lifecycle, and body scrolling internal. Compose existing
  Button/IconButton and theme roles; avoid business-specific timers or state.
- [x] Keep header, scrollable content, and footer rendering in short cohesive
  functions. Add component previews in each component's own main source file.
- [x] Add deterministic device tests for meaningful scrolling/dismissal behavior;
  avoid tests that simply restate token constants.
- [x] Add a sample entry with size/content/footer variations and Light/Dark,
  English LTR/Persian RTL controls. Ensure real interactions can be exercised.
- [x] Run affected unit tests, library build, sample Debug build, both module
  Debug lint tasks, and `git diff --check`; review the scoped diff.
- [ ] Install on the connected device and compare all supported modal variants
  against Figma. Exercise close, Back, outside dismissal policy, action callbacks,
  focus/keyboard, long content, large fonts, constrained width, and IME behavior.
  Restore any temporary device settings.
- [x] Update README, component usage guide, sample instructions and actual
  verification evidence. Keep unverified claims explicit. Do not commit or push.

## Acceptance

- Every inspected variant has an implementation or documented scope disposition.
- Public API exposes caller content, actions and availability without interaction
  state injection. Opening/dismissal remains controlled by the caller.
- Long/localized labels, RTL logical order, dark theme and larger text remain
  readable; content scrolls within bounded space and actions remain reachable.
- Dialog accessibility, localized close description, decorative icons and
  minimum 48 dp action targets are verified where applicable.
- Tests, previews, sample controls, runtime evidence and documentation describe
  the final implementation, with no unrelated edits, commits or pushes.

## Implementation and verification · 2026-12-15

- Implemented `Modal`, five width caps, optional title/decorative icon and footer,
  internally scrollable body, standard Dialog focus/Back/outside policy, localized
  close action and 36% dim. No injected focus, hover or press state.
- Small render functions reuse theme roles and IconButton. Footer content reuses
  Button; the sample uses ExtraLarge (48 dp) actions and logical ordering.
- Component-local previews cover Light, Dark, Persian locale and 180% font scale.
- The sample exposes every width, short/long editable content, horizontal/vertical
  and absent footers, action availability, outside policy, language and theme.
- Preserved caller locale across the Dialog window after manual RTL inspection
  found English strings inside a Persian sample. Added a device regression test.
- All 119 existing library unit tests pass. Library/sample Debug assembly and both
  module Debug lint tasks pass (zero errors; existing library/sample warnings remain).
- All 16 instrumentation cases pass on the connected physical Android device:
  close/caller removal, bounded long-body scrolling with reachable footer, blocked
  Back dismissal, and caller-locale preservation, each in Light/Dark × LTR/RTL.
- `connectedDebugAndroidTest` could not resolve the AGP 9.3 UTP result-listener
  artifact because Google's Maven TLS handshake failed. Built the test APK offline,
  installed both APKs with ADB, and ran AndroidJUnitRunner directly. It reported
  `OK (16 tests)`; this is actual device execution, not a skipped Gradle task.
- Manual checks also exercised text focus, typing and IME resizing with reachable
  footer, ordinary Back dismissal, enabled/disabled outside dismissal, inert
  Disabled/Loading actions, ready confirmation, vertical/absent footer, all five
  width choices on the compact device, and theme/language switching.
- Four final runtime screenshots are linked from the Modal guide and cover
  English/Persian in Light/Dark after locale preservation and 48 dp action sizing.
- Exact Figma parity remains blocked by unavailable connector/blank browser.
  Title typography, close vector, body inventory, scroll shadow and Dark bindings
  remain explicit comparison gaps. No Bottom Sheet was added.
- Runtime checks of 180% font scale, tablet-sized expanded widths, external
  keyboard focus traversal and screen-reader announcements remain open. Preview
  coverage alone is not device verification for those cases.
- No commits, pushes or branch changes were made.


## Font scaling follow-up · 2026-12-15

- Generalized the repository rule to all text-bearing components.
- Preserved caller density/font scaling across the Dialog window, including
  custom density providers used by previews and regression tests.
- Added measured layout fallback: normal body scrolling with pinned chrome;
  one complete-content scroller when title/footer leave less than 48 dp.
- Added optional Button `maxLines` with the existing single-line default;
  modal sample actions request complete wrapping. Moved Button rendering into
  its own helper file to follow the main-file structure rule.
- Added 200% font regressions for wrapping action labels and oversized chrome
  in a 260 dp-high modal. Existing 180% font, scrolling, dismissal and locale
  cases remain part of the four-mode device suite.
- Corrected the keyboard regression setup to send Tab to the Dialog before
  focusing Close. RequestFocus alone in touch mode did not activate it via Enter.
- Library unit tests, library/sample Debug builds, test APK assembly and both
  Debug lint tasks pass. All 119 unit tests have zero failures/errors. The final
  direct AndroidJUnitRunner run on the connected physical device reports
  `OK (36 tests)` across Light/Dark × LTR/RTL, including 180%/200% scaling,
  horizontal wrapping actions, oversized title/vertical footer and keyboard Close.
- System font/display preferences were not modified. Device tests use explicit
  density providers. A fresh visual screenshot comparison, TalkBack and tablet
  verification are separate remaining checks; no claim of full Figma parity.


## Footer separator composition · 2026-12-15

- Replaced footer `drawBehind` with a separate `ModalFooterSeparator` composable:
  a gradient-backed Box above the footer edge and Material HorizontalDivider.
- Kept the separator overlaid so the footer content padding is unchanged.
- Retained the gradient approximation. Pinned Compose UI 1.8.2 has no dropShadow
  API; no dependency upgrade or exact Figma blur-parity claim is included.
- Library/sample Debug builds, all 119 library unit tests, both Debug lint tasks
  and `git diff --check` pass. No fresh device visual comparison was performed
  for this separator change; the preceding 36-case run predates it.


## Close focus appearance · 2026-12-15

- Removed the modal-specific 2 dp rounded focus border: it was an implementation
  choice without a verified Figma source.
- Kept Material IconButton's own interaction indication and keyboard handling,
  the existing remembered interaction source, localized Close description,
  24 dp glyph and black semantic tint.
- The keyboard test explicitly requests Keyboard input mode through the
  Dialog's LocalInputModeManager. Switching the parent Activity or sending Tab
  did not reliably establish that mode for the Dialog.
- The library IconButton currently has no neutral/black tone. Replacing the
  Material button with its colored variants would change the normal appearance;
  no new tone or unverified focus geometry was introduced.
- Library/sample Debug builds, all 119 library unit tests, both Debug lint tasks
  and `git diff --check` pass. The final direct device run reports `OK (36 tests)`,
  including keyboard Close in all four Light/Dark × LTR/RTL combinations.


## Shared IconButton Close · 2026-12-15

- At the user's explicit request, replaced the Material Close action with the
  design-system IconButton. Use Text style, default Primary tone and ExtraLarge
  size (48 dp surface, 24 dp glyph). No modal-specific interaction source,
  focus border, tint override or interaction state resolver remains.
- This supersedes the previous Material-only focus decision. Hover/focus/press,
  focus retention during press, semantics and keyboard handling are owned by
  the shared IconButton.
- Primary palette replaces the previous black glyph. This is reuse of an
  existing supported variant, not a newly invented neutral/black variant;
  normal-state black Figma parity is not claimed.
- Library/sample Debug builds, all 119 library unit tests, test APK assembly,
  both Debug lint tasks and `git diff --check` pass.
- The final physical-device AndroidJUnitRunner run reports `OK (36 tests)`,
  including Close click/keyboard, font scaling and scroll reachability in all
  four Light/Dark × LTR/RTL combinations.


## Resting Close icon tint · 2026-12-15

- At the user's request, restored the resting Close glyph to semantic `icon.black`
  while retaining the design-system IconButton.
- Added optional IconButton `iconTint` (Unspecified by default), applied only in
  Enabled state. Hover, focus, press, disabled and loading colors still resolve
  through the existing shared tone/state rules. Existing callers are unchanged.
- Extracted the IconButton renderer to its own file to keep the primary file
  limited to the public composable and its previews.
- Library/sample Debug builds, all 119 library unit tests, both Debug lint tasks
  and `git diff --check` pass. No fresh device visual comparison was performed
  for this color change; the preceding 36-case device result predates it.


## Neutral Close palette correction · 2026-12-15

- Removed the temporary IconButton `iconTint` API and resting-state rendering
  exception. Every icon color now comes from the shared appearance resolver.
- Added shared ButtonTone.Neutral and selected it for the Modal Close action.
  Enabled uses semantic black; hover/focus use neutral gray; press uses black
  with a neutral subtle background; unavailable/loading uses the existing
  non-primary disabled policy. No state falls back to Primary colors.
- Neutral has no brand action palette override. Existing tones, defaults,
  interaction priority, focus-during-press outline and activation policy remain
  unchanged. The sample matrix exposes the additional Neutral tone.
- These neutral state bindings are an implementation proposal based on existing
  tokens, not verified Figma interaction variants. Resting black is source-backed.
- Added Light/Dark regressions for resting, hovered, focused, pressed and Loading
  Neutral text actions. This supersedes the per-icon tint approach above.
- Verification: all 129 library unit tests, library/sample Debug builds, both
  Debug lint tasks and `git diff --check` pass. The final physical-device run
  reports `OK (36 tests)` across Light/Dark × LTR/RTL, including keyboard Close.


## Close implementation rollback · 2026-12-15

- At the user's request, reverted the design-system IconButton integration,
  temporary tint API and Neutral palette work. Restored Material IconButton
  with its remembered interaction source and semantic black 24 dp Close glyph.
- Removed Neutral from shared button types, palette resolution, sample matrix
  and usage documentation; removed the added Neutral tests. Restored the shared
  IconButton source organization to its previous state. No custom modal focus
  border was restored.
- Kept the earlier font-scaling/layout fixes, file separation for Modal, footer
  composables and existing dismissal/keyboard regression coverage.
- Verification: library/sample Debug builds, library unit tests, both Debug lint
  tasks and `git diff --check` pass. No fresh device run was performed for this
  rollback; the restored Close implementation was previously device-verified.


## Simplified fixed-header/footer layout · 2026-12-15

- The user explicitly selected the standard fixed-header/footer alternative.
  Replaced BoxWithConstraints/SubcomposeLayout and the 48 dp threshold with a
  Column containing header, `weight(1f, fill = false)` body and footer.
- Removed the Boolean body-scrolling switch and whole-dialog scrolling fallback.
  Body scrolling and scrollbar handling remain internal and always available.
- Updated KDoc, usage guidance and repository rules for this selected behavior.
  Header/footer must fit the usable window; arbitrary oversized chrome is no
  longer guaranteed reachable. This limitation is an explicit tradeoff.
- Replaced the oversized-chrome fallback regression with a 200% font test in a
  480 dp-high window using a compact title, two vertical actions and timer.
  The test checks that the footer remains displayed while the body scrolls.
- Updated the large-font preview to represent the supported fixed layout.
- Verification: all 119 library unit tests, library/sample Debug builds, test APK
  assembly, both Debug lint tasks and `git diff --check` pass. The final physical
  device run reports `OK (36 tests)` across Light/Dark × LTR/RTL, including the
  revised 200% font fixed-footer case.


## Inline simple layout · 2026-12-15

- At the user's request, inlined the simple Column and weighted body directly
  into ModalSurface and deleted ModalLayout.kt. Layout behavior is unchanged.
- Library/sample Debug builds, library Debug lint and `git diff --check` pass.
  No new device run was performed for this structural-only change.


## Scrollbar endpoint alignment · 2026-12-15

- Kept the current Compose versions and custom visual scrollbar as requested.
- Removed the 12 dp internal thumb inset from both ends. The thumb now travels
  through `trackHeight - thumbHeight`, reaching each track endpoint exactly.
  Track placement, thumb dimensions, colors and body scrolling are unchanged.
- Verified the installed Debug APK with long content on the physical device.
  Screenshot measurements: track rows 268–1351; initial thumb rows 268–331;
  final thumb rows 1288–1351. Both endpoint gaps are zero pixels.
- All 119 library unit tests, library/sample Debug builds, both Debug lint tasks
  and `git diff --check` pass. No new test suite or dependency upgrade was added.


## Scrollbar activity opacity · 2026-12-15

- The thumb now animates between 100% opacity while ScrollState reports active
  scrolling and 40% at rest, using a 180 ms transition. The track stays visible.
- Activity and animation stay internal; no public Modal parameters, dependencies
  or build versions changed. Animation state is read during drawing.
- Verified on the physical device before drag, during a five-second drag and
  after stopping. Measured thumb RGB values were (139, 213, 235), (0, 184, 240)
  and (139, 213, 235), respectively, confirming the idle/active/idle transition.
- All 119 library unit tests, library/sample Debug builds, both Debug lint tasks
  and `git diff --check` pass.


## Shared thumb/track activity opacity · 2026-12-15

- Applied the existing 180 ms activity animation to the track as well as the
  thumb. Both draw at full opacity while scrolling and 40% at rest.
- Kept a single internal animation state and preserved endpoint geometry.
- Device captures confirm track RGB (245, 245, 245) at rest, (231, 231, 231)
  during drag and (245, 245, 245) after stopping. The thumb follows the same
  idle/active/idle transition.
- All 119 library unit tests, library/sample Debug builds, both Debug lint tasks
  and `git diff --check` pass.


## Restore single-line Button contract · 2026-12-15

- At the user's request, restored Button.kt byte-for-byte from the parent of
  modal commit `c88b2bb` and removed the added ButtonContent.kt. This explicitly
  rolls back both the optional maxLines API and the accompanying file extraction.
- Removed every use of that API from Modal KDoc/previews, sample footer, device
  tests and current usage examples. Modal actions use the unchanged single-line
  Button contract with ellipsis when constrained.
- Replaced the wrapping regression with a 200% font case that verifies one line,
  ellipsis and a working confirmation callback in Light/Dark and LTR/RTL.
  Existing compact-window, scrolling and keyboard coverage remains in place.
- All 119 library unit tests, both module Debug builds and lint tasks, test APK
  assembly and `git diff --check` pass. The physical device reports `OK (36 tests)`.
- The original modal commit/history and the user's pending AGENTS.md edits are
  preserved. This follow-up supersedes the earlier multiline Button adaptation
  recorded above.
