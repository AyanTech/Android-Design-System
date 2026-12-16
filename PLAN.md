# Android Design System Roadmap

## Bottom Sheet task · 2026-12-15

Implementation and verification are tracked in [the Bottom Sheet plan](docs/BOTTOM_SHEET_PLAN.md).

## Modal task · 2026-12-14

The requested `feature/mj/modal` branch is created. Baseline tests and sample
assembly passed. Design discovery, source-access limitations and the ordered
implementation checklist are tracked in [the Modal plan](docs/MODAL_PLAN.md).
Modal implementation, previews, sample controls and device tests are available.
Build/lint and 16 device cases pass. Exact Figma parity remains pending source access;
see [Modal usage and verification](docs/MODAL.md).

## Button branch merge verification · 2026-12-14

Repaired integration defects in merge `eab44a8`: obsolete Ayan-prefixed source
copies, unmigrated field/theme references, missing sample imports, and the
omitted plate gallery manifest entry. Retained the button branch's renderers
and the master's field behavior. All 80 unit tests and both Debug lint tasks
pass; the sample Debug APK builds and runs on the emulator. Runtime evidence,
pre-merge comparisons, existing Figma differences, and verification limits are
recorded in [the merge verification report](docs/MERGE_VERIFICATION.md).

## Plate spacing completion · 2026-12-12

Checked all 48 motorcycle variants and all 16 car 56 px variants against live
Figma layer properties. Corrected motorcycle numeric padding, country-mark
line height and Readonly text boxes, and letter-arrow geometry. Retained
documented font-scaling adaptations. See the [completed spacing audit](docs/PLATE_FIELDS_AUDIT.md#completed-spacing-audit--2026-12-12)
for source nodes, measurements, decisions, and verification.

## Goal and scope

Build and verify a shared Compose theme against the Central Design System in Figma before completing individual components. The theme covers every shared foundation defined by the design, including colors, typography, shapes, spacing, layout, and effects. The theme audit determines which additional families belong in scope. A theme preview in the existing sample app will exercise the foundations directly. [Central Design System](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=67-1118) · [Repository guidance](AGENTS.md) · [Team architecture guide](docs/team/Mobile-Team-Architecture.md) · [Custom design systems in Compose](https://developer.android.com/develop/ui/compose/designsystems/custom)

After the theme is accepted, complete the text-labeled `Button` as the first component. Then complete one separately scoped component at a time. Review the order of later components with design and consumers before assigning work. Icon Button and FAB have separate component definitions. Production screen integration, Android Views/XML components, and artifact publishing require their own scope. Start implementation when explicitly requested. Commit or push only when explicitly authorized. [Team Git conventions](docs/team/Ayan-Mobile-team-git-conventions.md) · [Team merge request conventions](docs/team/Ayan-Mobile-team-mr-convention.md)

## Current baseline

- `:designsystem` exposes colors, typography, radius, and spacing through `AyanTheme`. The host supplies Ayan tokens and defaults for plain Material 3 `Text`. Ayan components use their tokens directly for styling. The theme supports Light and Dark, caller overrides, and an app-owned font.
- The typography scale includes inspected Figma measurements. The sample uses four static IRANSansXFaNum faces. Their equivalence to Figma's IRANSansXVF and the distribution terms for the final Android asset still require confirmation. See the [typography audit](#figma-typography-audit).
- The current defaults include provisional Dark semantic bindings and initial Android values in some shared roles. Keep those values identifiable as provisional while collecting evidence. Previous builds and emulator checks describe the implementation they tested. They do not close the theme audit.
- The existing `Button` and sample remain usable for regression checks. The button's variant inventory, inspected tokens, and open decisions are retained as [reference evidence](#button-proposal-baseline). Resume component-specific work after the theme acceptance gate.
- Hooki is the first consumer reference. Its Electricity module uses Compose, its catalog specifies API `21` and Compose BOM `2025.05.01`, and `HookDesignSystem` stores its primary color as a resource ID. Keep consumer compatibility visible during API design and verification. [Compose UI release notes](https://developer.android.com/jetpack/androidx/releases/compose-ui)

## Implementation order

| Order | Task | Deliverable | Dependency |
| --- | --- | --- | --- |
| 1 | T00 | Full inventory scope and a reviewable audit baseline | Figma file and library references, current Android theme, sample and consumer needs |
| 2 | T01 | Source-backed specification for all in-scope shared token families | T00 and inspectable Figma sources or equivalent exports |
| Existing prerequisite | T02 | Reproducible library and sample build | Preserve the verified build baseline |
| 3 | T03 | Implement and verify the complete theme foundation | T02, audited Light and test Dark for implementation, accepted T01 for final parity |
| 4 | T04 | Complete the existing button against the accepted theme | T03 acceptance and the Button variant audit |
| 5 | T05 | Accept the button and document the next component | T04 |

### Text fields through Conditions

This component task starts at the theme branch. It covers the Text and Number
fields described in Usage and the eight appearances in Conditions. The sample
uses the shared Compose renderer for both input types. [Text Fields](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=3240-32607)

| Condition | Border role | Field behavior |
| --- | --- | --- |
| Default | Gray 2 | The empty label is centered vertically. A populated label stays above its value. |
| Focused (Empty) | Primary | The label floats and editing can start. |
| Focused (Populated) | Primary | The label stays above the editable value. |
| Hovered | Gray 1 | Hover applies while an editable field is unfocused and has no validation status. |
| Disabled | Disabled | Editing, selection, and field actions are unavailable. |
| ReadOnly | Disabled | The field remains focusable and selectable. |
| Error | Error | The validation message is available to accessibility services. |
| Success | Success | The success message is available to accessibility services. |

- The Figma exports contain 48 Text specimens per layout direction
  (three sizes, two styles, eight conditions), plus six Number specimens
  per direction (three sizes, two styles). Number exposes editing and
  validation through the same Compose input. Its Figma component has only
  Size and Type variants. [Text Fields](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=3240-32607)
- Filled uses Layer 2 and Outlined has a transparent surface. The two styles
  have 40, 48, or 56 dp minimum heights, 8 dp corners, and a 1 dp border. Compose
  adds a 2 dp focus stroke when focus leaves the border color unchanged. That
  focus treatment is an Android accessibility affordance.
- The title and value use 12 sp Medium, and helper text uses 10 sp Medium.
  The exported floating title/value baselines are 13/31, 13/39, and 17/43 dp
  from the top of the three surfaces. The field positions text from measured
  Compose baselines and can grow with the configured font scale. The app
  continues to supply the bundled static IRANSansXFaNum faces. Figma names
  IRANSansXVF as its source family.
- LTR Disabled and ReadOnly use Gray 3 text. RTL uses Disabled text for
  Disabled and On Disabled text for ReadOnly. Both directions use the Disabled
  border and inline icon roles. The subdued helper icon is specific to the
  40 dp Filled Disabled and ReadOnly variants. The exported RTL helper text uses
  Disabled, but the Android decision on 2026-12-09 intentionally uses Helper Text
  for both Disabled and ReadOnly in both layout directions. Helper text color
  does not depend on layout direction; the helper icon rules remain unchanged.
- Number uses Gray 1 borders on the ready step controls and a 4 dp horizontal
  gap. Its helper starts 4 dp below the field in English and 8 dp below it in
  Persian. The caller owns text, validation, step callbacks, and limits.
  Number edits preserve digit script, including Persian digits.
- Search, Visibility, Add a photo, Helper, Add, and Minus were exported from
  Figma and converted to Android vector drawables with the same paths,
  viewports, and fills. Inline and action icons are 24 dp. The helper is 16 dp.
- Five matrix previews run via Compose PreviewActivity. The four Light
  matrices were compared to the SVG exports for positions and colors of
  324 surfaces, 420 rendered icon slots, and 360 text slots near their
  reference baselines. The Dark matrix uses the corresponding theme roles.
  Raster antialiasing and the bundled font differ from Figma, whose exported
  specimens use Light palette values.
- Debug assembly and lint passed for both modules with zero lint errors,
  and all 18 library tests passed. Pixel 6a interaction checks covered
  editing, clearing, both step controls, non-digit rejection, read-only and
  disabled behavior, and Persian RTL at 320 dp and 180% font scale.

### T00 Define the theme audit scope

- [ ] Identify the canonical Figma file, referenced libraries, approved version or review date, and the pages, collections, styles, and modes that define the theme. Record the available permissions and which data needs a Variables export or a design handoff.
- [x] Inventory the current Android public theme API, defaults, overrides, Material adapter, app fonts, and consumer expectations. Identify the values that are verified, provisional, Android-specific, or still missing.
- [x] Classify evidence by ownership. Put shared foundations in the theme mapping, document application-supplied brand and font values as inputs, and leave local variants, private geometry, and interaction behavior with their component.
- [ ] Close discovery when every visible foundation family and referenced collection has a source and an explicit disposition. Keep additional families discovered in Figma within the inventory and document any exclusion and its reason.

#### T00 discovery baseline · 2026-11-29

- Reviewed the signed-in Central Design System file on 2026-11-29. The visible foundation sources are Color and its brand boards, Typography, 4 Grid, Screens, Shadow, Icon, and Utility. The account has View and comment access. Dev Mode displays `Request access`. The approved library revision and the inventory of referenced variable collections and modes still need confirmation from the file owner. [Central Design System](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=18-1205)
- `AyanTheme` exposes `Colors`, `Typography`, `AyanShapes`, `Space`, and `AyanElevation`, with system or explicit mode and app overrides. The Material adapter maps the shared roles into Compose Material 3. Its repeated surface roles and its use of Success for Material tertiary are Android defaults pending semantic review. Current geometry covers 4/8/12/16 dp corners, 0/4/8/12/16 dp spacing and a 24 dp screen default. Android elevation defaults are 0/1/3/6 dp. [Theme sources](designsystem/src/main/kotlin/ir/ayantech/designsystem/compose/theme/) · [Consumer API and sample](README.md#use-the-library)
- The library owns shared tokens and their Material mappings. The sample and Hooki supply app branding and fonts. Screen layout rules apply at app or screen level unless a shared Android role is agreed. Icon asset geometry and local component details, such as the Button spinner and interaction bindings, stay with their consuming component.

### T01 Audit and specify shared theme tokens from Figma

Record each token's Figma node or style/variable ID, exact name, collection, mode or brand, raw value and units, alias chain, Android role and owner, evidence status, and any discrepancy. Preserve the distinction between a verified primitive swatch and a verified semantic binding. Mark historical estimates as provisional until the direct source is obtained.

| Foundation | Capture from Figma and map to Android |
| --- | --- |
| Color | Primitive palettes and semantic roles for surfaces, backgrounds, content, icons, borders, actions, feedback, and any other published groups. Record Light and Dark values, alias chains, alpha, and applicable brand overrides. |
| Typography | All published text styles and semantic assignments. Record family, axes or weights, sizes, line heights, tracking, paragraph and alignment properties where relevant, and conflicts between style names, annotations and layer properties. Confirm authorized Android assets, Persian and Latin glyph coverage, shaping, digits, and fallback. |
| Shapes, spacing, and sizing | Corner radii, shared spacing, strokes, icon sizes, and other common dimensions. Record role names and units. Leave component-specific geometry in its own spec. |
| Layout | Shared grids, columns, gutters, margins, and breakpoints. Document their adaptive Android use and which parts need a public theme token. |
| Elevation and effects | Shared elevation levels, shadows, overlays, and effects. Record each layer's color and alpha, offsets, blur, and spread. Document the Android rendering mechanism for each supported effect. |
| Additional shared families | Inventory shared opacity, motion, iconography conventions, or other foundations when defined in the canonical source. Record whether each is implemented as a theme token, an asset convention, or a component rule. |

- [ ] Obtain direct evidence for Light and Dark semantic bindings. Use the Variables table, mode-specific exports with alias targets, or inspectable instances with the intended mode applied. The existing Dark values mapped by palette step remain provisional.
- [ ] Reconcile conflicts between Figma definitions, Android behavior, and accessibility. Record the exact Figma value, the proposed Android mapping or deviation, the reason, and the design decision. Use `sp` for text size and line height and `dp` for geometry. Match supported effects with their documented properties and flag effects that need an approved Android treatment.
- [ ] Accept the specification when every in-scope token family has traceable evidence and resolved platform decisions. A missing definition or permission blocks acceptance of the affected work. See the [historical findings](#t01-findings--2026-11-25) and [typography audit](#figma-typography-audit) for entries already inspected.

#### T01 foundation audit · 2026-11-29

The View inspection confirms values shown in source tables and properties for selected layers. The Color boards expose Light and Dark primitive swatches and Light semantic tables. Verify the published collection IDs and complete per-mode alias chains before accepting Figma parity. The [Dark test values](#dark-test-values) record the historical implementation.

| Foundation | Figma evidence and Android disposition |
| --- | --- |
| Primitive color and brands | The central `Color Option Tokens` board shows paired Light and Dark swatches for Primary, Secondary, Error, Warning, Success, Info, and Gray. Primary 01 displays Light `#FCFEFD` and Dark `#15421F`. The Color page also contains product palettes, including Ghabzino, Gas, and Ayanco. Central values serve as the design reference. An app supplies its product palette after the exported brand bindings are verified. [Color page](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=18-1205) · [Color Option Tokens](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=1540-17723) |
| Semantic color | Visible sources cover Background and Layer, Text, Icon, Border, Disabled, and Action roles. `Background/background` and the sampled `Layer/layer 2` resolve to `#FFFFFF` in Light. These are separate bindings despite the same sample value. The five action palettes and disabled bindings have Light evidence in the historical tables. Full layer, inverse, support/Info, text and icon hierarchies, focus and selection, opacity or overlays, and both mode mappings need the published alias data. [Background and layer roles](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=1730-581) · [Inspected Layer sample](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=1896-1143) · [Action](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=1635-9728) · [Text](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=1635-9406) · [Icon](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=1775-388) · [Border](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=1651-12851) |
| Typography | The [typography audit](#figma-typography-audit) records 38 IRANSansXVF size and line-height pairs across weights 300/400/500/700 with zero tracking. Annotations differ from layer properties for Bold 48 and the smallest styles. Use the inspected properties in `sp`. The Properties panel also lists `TextFields` and `Yekan Bakh VF`. Confirm their consumers, style properties, and scope before promoting either group into the Android public theme. [Typography page](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=24-9) |
| Shape and spacing | Radius labels `None`, `Small`, `Medium`, `Large`, `X-large` and `2X-large` through `6X-large` map to 0/4/8/12/16/24/32/40/48/56 px. Space uses the same first five nonnegative labels and then `2X-large` through `12X-large` at 8 px increments from 24 to 104 px. The space table spells the −4 px token `$space-megative 4`. The Kotlin name is `negative4`. It is available to offset-capable consumers. The sample uses the 24 dp spacing token for screen insets. [Radius](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=1883-1384) · [Space](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=1883-1456) |
| Layout | The Screens grid documents 360/640/1024/1366/1366/1920 px references. The two 1366 px styles have distinct margins and column widths. The 360 px reference has a 16 px margin and the sample currently uses 24 dp screen spacing. Confirm whether that frame should govern native Android screen padding and agree on adaptive width and rounding rules before changing the current screen role. [Layout Grid Specification](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=1896-1143) |
| Iconography and stroke | The Essential `close-circle` reference is 24 × 24 px. The Button documentation independently establishes 16 and 24 px slot samples. The Icon page is an asset catalog and this inspection did not establish a complete shared size scale. The Shadow page documents separate inner and outer border effects and names them by intensity, position, and level. Confirm shared stroke widths, per-band effect values and aliases, icon viewport sizes and RTL mirroring in the handoff. [Icon catalog](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=77-17900) · [24 px asset](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=7374-564) · [Border effects](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=2003-4309) |
| Elevation and effects | The Shadows table has a `Value Light` column and documents 18 roles with layered values below. Map each effect by geometry and placement. Verify native Android rendering for layered, directional and inset effects on supported API levels. The current four Compose elevation values remain Android defaults. [Shadows](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=104-2005) |
| Opacity and motion | The effect tables document alpha as part of each effect. Utility includes a Progress bar animation, which is component evidence. A shared opacity scale and shared duration and easing tokens remain unverified. The all-pages search did not finish. Ask the design owner for the collection or confirmation of component ownership. [Utility](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=2912-34516) |

The grid rows below preserve the Figma source values in px. Screen widths are reference frames for the specification.

| Screen | Max width | Columns | Gutter | Margin | Column width | Alignment |
| --- | --- | --- | --- | --- | --- | --- |
| 360 | 100% | 4 | 16 | 16 | 70 | Fluid, edge to edge |
| 640 | 600 | 8 | 16 | 40 | 56 | Centered |
| 1024 | 960 | 12 | 24 | 32 | 58 | Centered |
| 1366 | 1200 | 12 | 32 | 123 | 64 | Centered |
| 1366 Plus | 1200 | 12 | 32 | 32 | 79 | Centered |
| 1920 | 1440 | 12 | 40 | 308 | 72 | Centered, fixed width |

Shadow geometry is listed as `(x, y, blur, spread)` in Figma px. The level groups apply independently to Bottom, Right, and Left.

| Shadow role | Light geometry | Light color and alpha |
| --- | --- | --- |
| Menu and Menu-Transparent | `(0, 2, 6, 0)` | `#121212` at 30% |
| Top-Bottom-outer 1 | `(0, −4, 4, 0)` and `(0, 4, 4, 0)` | Both `#121212` at 12% |
| Bottom/Right/Left outer 1 | `(0, 4, 8, 0)` / `(4, 0, 8, 0)` / `(−4, 0, 8, 0)` | `#868686` at 16% |
| Bottom/Right/Left outer 2, 3, 4 | `(0, 4, 4, 0)` / `(4, 0, 4, 0)` / `(−4, 0, 4, 0)` | `#121212` at 12% / 16% / 36% by level |
| Top-outer 1 | `(0, −1, 8, 0)` | `#121212` at 8% |
| Top-outer 2 | `(0, −2, 4, 1)` | `#0D0D0D` at 20% |
| Bottom-Inner | `(0, 1, 1, 0)` and `(0, −1, 1, 0)` | Both `#0D0D0D` at 25% |

#### Semantic color tables · 2026-12-01

The updated Design System tables show Light and Dark values for all 201 roles already
exposed by `Colors` across Text, Action, Border, Icon, Background, and Layer.
Some Dark table labels use a different number from the Android Dark palette. The
implementation matches the displayed HEX within the stated palette family. The 13
service icon and plate roles retain direct values. Button-specific state bindings
are tracked separately in the component audit. [Design System color tables](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=7803-45645)

#### Dark test values

This table records the superseded Android semantic palette. The Dark values remain provisional evidence for semantic bindings. The five action groups and disabled values preserve the previous Android baseline for comparison. The action hex values use same-step Figma swatches. Their semantic binding remains unverified. `Pressed` and `Loading` use the Enabled container for the shared filled palette. `Pressed subtle` is a separate field used by non-filled presentations. Per-tone and shared default action content is `#0D0D0D` for the test palette. [Inspected action bindings](#t01-findings--2026-11-25)

| Action | Enabled, pressed, loading | Hovered | Focused | Pressed subtle |
| --- | --- | --- | --- | --- |
| Primary | `#CAF3DA` | `#E1F8EA` | `#FCFEFD` | `#1D5729` |
| Secondary | `#BBEFFF` | `#D9F6FF` | `#FBFEFF` | `#003748` |
| Error | `#FBC4C1` | `#FDDEDC` | `#FFFBFB` | `#F24A41` |
| Warning | `#FFEDC1` | `#FFF5DC` | `#FFFEFB` | `#FFC940` |
| Success | `#D0EEE8` | `#E5F5F2` | `#FCFEFE` | `#70CBB9` |

| Shared Android role | Light Android baseline | Dark test |
| --- | --- | --- |
| `background`, `surface` | `#FFFFFF` | `#0D0D0D` |
| `onBackground`, `onSurface`, `onSurfaceVariant` | `#0D0D0D` | `#F2F2F2` |
| `surfaceVariant`, `disabledContainer` | `#E7E7E7` | `#5E5E5E` |
| `outline`, `disabledContainerBorder` | `#B6B6B6` | `#9E9E9E` |
| `onAction` | `#FFFFFF` | `#0D0D0D` |
| `onDisabledContainer` | `#9E9E9E` | `#B6B6B6` |
| `disabledContent` | `#C3C3C3` | `#797979` |

For future review fixtures, use Dark surface layers `#1C1C1C`, `#292929`, and `#363636` from lowest to highest, secondary text/icon `#B6B6B6`, inverse surface/content `#F2F2F2` / `#0D0D0D`, focus `#E1F8EA`, Info background/content `#133051` / `#BBDEFF`, and a `#000000` scrim at 60%. These are test assignments for groups beyond the current public API. Carry over the inspected type, spacing, radii, grid and icon dimensions for Dark fixtures. For test shadows, keep the recorded geometry and use `#000000` at twice the Light alpha, capped at 60%. Use the current 0/1/3/6 dp levels for any fixture using the existing Compose elevation API. Motion remains at the platform or component default pending a shared definition. Test pairs require contrast and visibility checks on their rendered surfaces.

#### Evidence needed to complete T00 and T01

- **Color collections and bindings.** The Figma owner can provide access that exposes the Variables tables in the central file and referenced libraries, or a designer-provided JSON/CSV export. Include the approved file revision, collection and variable names and IDs, every applicable mode and brand, raw typed values with alpha, and alias target IDs through to primitives. Include both Light and Dark semantic collections and the applicable brand inputs. A pair of inspectable Light/Dark reference frames can confirm specific bindings where the inspector shows the applied mode, token and resolved value.
- **Typography and font assets.** Obtain the published shared and alternate text-style definitions, their IDs and assignments, the approved Android font asset and distribution terms, and guidance for Persian or Latin digits and fallback. Confirm the scope of Yekan Bakh VF and TextFields and verify Persian shaping, Latin fallback, mixed text and system font scaling before acceptance.
- **Effects, geometry and layout.** Obtain the effect style manifest or inspectable examples for each Light and Dark shadow, border and overlay. Include offsets, blur, spread, alpha, placement and layers. Confirm shared strokes, icon sizes, layout guide definitions and native breakpoint usage. Request the published opacity and motion definitions with durations and easing, or the owner's confirmation of their component scope.
- **Android decisions.** Resolve the Light Primary label contrast discrepancy and agree on semantic foreground and focus pairs across approved modes and brands. Confirm which library roles belong in the public API. Record approved Android differences with their source and reason before accepting T01.

### T02 Set up the library build

- [x] Set up the Compose-enabled `:designsystem` library with namespace `ir.ayantech.designsystem`, compile SDK `37`, and minimum API `21`. Expose Compose runtime and UI as API dependencies. Keep rendering dependencies internal.
- [x] Use Gradle Wrapper `9.6.0`, AGP `9.3.0`, Kotlin `2.4.0`, and JDK/JVM target `17` per team policy. Use Kotlin DSL, aliases from `gradle/libs.versions.toml`, AGP's built-in Kotlin support, and the Compose Compiler plugin version that matches Kotlin. The team pin for modules that need symbol processing is KSP `2.3.9`. The theme and button can be built without a symbol processor. [Team build policy](docs/team/Ayan-Android-Project-Policies.md) · [Compose Compiler setup](https://developer.android.com/develop/ui/compose/setup-compose-dependencies-and-compiler)
- [x] Use Hooki's Compose BOM `2025.05.01`. The highest manifest minimum among the 45 resolved debug AARs and 41 resolved release AARs is API `21`. Their highest AAR metadata compile SDK requirement is API `35`.
- [x] Run the library's debug assembly and lint through the Wrapper using JDK 17. Acceptance requires a standalone library build and verified compatibility of the resolved dependencies with the agreed minimum API level.

### T03 Implement and accept the shared theme

- [ ] Complete the accepted T01 mapping in `AyanTheme`. The 2026-11-29 implementation uses the inspected Light mappings and recorded Dark test values. Replace provisional values and complete the open definitions after the T01 handoff. Keep brand and font configuration at the app boundary and preserve supported consumer APIs.
- [ ] Verify override and nesting behavior for default, system-selected, explicit-mode, and app-branded themes, including the default `Text` style and foreground. The host provides `text3Regular` and `neutral10`. Individual components choose any additional tokens they need.
- [x] Add the foundation gallery to `:app` with Light and Dark swatches, the full text scale, geometry, grid and effect samples, and app-brand overrides. Representative runtime checks are recorded below. Full Figma parity is covered by the theme acceptance gate.
- [ ] Verify defaults and overrides in Light and Dark, Persian and English, RTL and LTR, large font and display settings, and relevant viewport widths. Check contrast on actual adjacent surfaces and confirm font assets and packaging. Run the scoped theme tests, build, lint, and `git diff --check`. Record verified examples and approved differences. [Team Android guidance](docs/team/Android-Aagents.md)
- [ ] **Theme acceptance gate.** Start T04 only after the full T01 specification is accepted, the Android foundation matches the accepted definitions or recorded design-approved differences, and the foundation checks pass. The existing button can exercise the theme during T03. Button parity and new component work follow the gate.

#### T03 implementation · 2026-11-29

- `Colors` exposes only the eight numbered Color Option Token families, with ten property names per family and both mode values verified from the board export. The gallery reads the library tokens. Button and Material map numbered tokens at the point of use. The historical semantic tables below record earlier design evidence, and full semantic binding verification remains open. [Color Option Tokens](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=1526-7437)
- The 4 Grid radius and spacing tables are exposed as direct `Dp` properties in `Radius` and `Space`. The signed `negative4` token maps to −4 dp for offset-capable layouts. The sample uses the 24 dp spacing token for screen insets. Compose shapes are created at their point of use. [4 Grid](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=10-20)
- The library now exposes the audited nonnegative Figma radius and spacing scales, the six reference grids, and all 18 shadow styles. The existing typography scale supplies all 38 audited styles and the app still supplies its font and Primary palette. The 24 dp Android screen padding and the 0/1/3/6 dp platform elevation presets remain separate from the Figma grid and shadow definitions.
- The Light palette uses the audited action and Layer 2 values. The Dark palette contains the documented test layers, secondary content, inverse pair, focus, Info pair and scrim, in addition to the existing action, surface and disabled values. Unknown Light details are left unspecified, with existing Android fallbacks where Material requires a value. Material maps Layer 2 to `surfaceContainer`, the provisional low/high layers to the corresponding container roles, the inverse pair and scrim to their paired roles, and keeps Success as the tertiary fallback. Material action text retains the contrast fallback while the Ayan palette retains the inspected preferred foreground.
- The shared theme and sample gallery now omit elevation and shadow APIs and examples. The Figma audit above records earlier inspection of the Shadow page.
- The sample launches into the foundation gallery with System, Light and Dark controls and a per-mode sample brand toggle. It previews swatches, the typography scale, geometry, a layout reference selected by available width, shadow styles and platform elevation. The existing button demo is accessible separately.
- Debug assembly and lint passed for the sample and library with existing launcher icon and toolchain notices. All 89 library tests passed, including four regression checks for Material colors, brand override propagation, and the audited and test shadow recipes. The Debug APK contains the four app-provided IRANSansXFaNum faces.
- The API 36 emulator rendered the default and sample-brand Primary swatches in both previews. Pixel checks matched `#2ECC6D` and `#3250B0` in Light and `#CAF3DA` and `#AFBFFF` in Dark. System mode followed the emulator night setting. The Dark gallery showed the test layers, focus and Info colors. Runtime checks reached typography, geometry, the mobile grid, icon and stroke samples, and the directional and inset effects in both modes. At 768 dp logical device width, the gallery selected the 640 dp tablet grid. Persian RTL and the Dark preview worked at 180% font scale and increased display density. Verification restored the emulator settings.

### T04 Complete the button against the accepted theme

- [ ] Reconcile the existing `Button` with the accepted theme roles. Confirm every supported Type, Style, Size, and State in Figma using the [historical button inventory](#t01-findings--2026-11-25). Record the exact per-variant references and component-local metrics, including content and stroke colors, icon slots, and progress geometry.
- [ ] Compare representative Android variants in Light and Dark, then close gaps across the full matrix. Verify activation and disabled/loading fallback, focus and press precedence, icons and spinner placement, wrapping, RTL/LTR, scaling, and touch targets of at least `48 × 48 dp`. Use the existing implementation and previous checks as the starting point. [Compose interactions](https://developer.android.com/develop/ui/compose/touch-input/user-interactions/handling-interactions) · [Compose accessibility defaults](https://developer.android.com/develop/ui/compose/accessibility/api-defaults)

### T05 Accept the button and continue component by component

- [ ] Verify the button on the sample app and in previews. Check touch, keyboard, hover, TalkBack speech, adjacent touch targets, and text, icon, and focus visibility on the supported surfaces. Run the relevant tests, build, lint, and `git diff --check`. Record results, approved differences, and unresolved checks.
- [ ] Update KDoc and the usage examples. Complete the button before selecting the next component. [README](README.md) · [Team code quality guide](docs/team/Mobile-team-code-quality.md)
- [ ] For each subsequent component, scope it independently, audit the Figma variants and interaction states, map them to the accepted theme, implement the Android component, and verify design parity, accessibility, and runtime behavior. When a missing shared role is identified, update and verify the theme mapping before the component uses it.

## Reference evidence

### Button proposal baseline


- The Figma sample for `Primary / Fill / 2X-Large / Loading` shows a hug width of `148 px` for its current content, a height of `56 px`, the `Large` radius token, the `Action/action-Primary` color `#2ECC6D`, and a `2 px` white inner border. The Button page has separate Button, Icon Button, and FAB Button sections. The Color page includes Primary, Secondary, Error, Warning, Success, Info, and Gray groups. [Loading sample](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=67-1118) · [Button page](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=59-18827) · [Color page](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=18-1205)
- `DESIGN_SYSTEM_BUTTON_PROPOSAL.md` in the Hooki checkout records a `148 × 32 px` sample for `Primary / Fill / Medium / Enabled` with its example content. The following table reflects the proposal. T04 will reconcile the variant matrix and component bindings against the accepted theme.

| Figma property | Proposed Compose contract | Options |
| --- | --- | --- |
| `Type` | `ButtonStyle` | `Fill` → `Filled`, `Outline` → `Outlined`, `Text` → `Text` |
| `Style` | `ButtonTone` | `Primary`, `Secondary`, `Error`, `Warning`, `Success` |
| `Size` | `ButtonSize` | `Small`, `Medium`, `Large`, `X-Large`, `2X-Large` |
| `State` | `ButtonStatus` and internal interaction state | Caller inputs `Ready`, `Disabled`, and `Loading`. Internal states include `Pressed`, `Focused`, and `Hovered`. |
| Content | `label`, `leadingIcon`, `trailingIcon` | Localized text and independently optional icons at logical start and end |

### T01 findings · 2026-11-25

**Historical status** · Variant coverage, Light samples, and the Light and Dark palette swatches are verified. The Dark values for Button roles below are mapped by palette step. The first implementation uses those values provisionally in the default theme. The theme mode bindings remain open under T01. Component-level verification resumes under T04 after the theme acceptance gate. [Button component set](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=61-17569) · [Color Option Tokens](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=1540-17723) · [Typography page](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=24-9)

On 2026-11-27, the Figma file displayed a sign-in screen. This pass uses the inspected values recorded here. Direct Dark bindings, uninspected masters, and redistribution rights for the IRANSansXVF font remain open. Continue Android verification with the provisional Dark palette and system font. The inspected spinner glyphs provide evidence for their visual diameters independently of the icon slot.

A later check on 2026-11-27 opened the signed-in file in Chrome. The account can view and comment, and Dev Mode shows `Request access`. The Button page returned no matches for a layer named `Dark`. The Color page exposed palette labels named `Dark` and role-table headers named `Value Light`. A search for `Value Dark` on that page returned no matches. These findings establish the distinction between the available Dark palette swatches and the unresolved Button role bindings. Direct confirmation still requires the Button variable collection with both modes, a mode-specific export, or a Dark Button instance with inspectable colors. The Android defaults continue to use the provisional palette-step mapping documented below. [Button page](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=59-18827) · [Action role table](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=1635-9768)

The follow-up sample search checked the `Button Document` groups and the `Screens` page, which contains grid and breakpoint references. It found no Button sample with an observable Dark mode and inspectable color properties. The all-pages search did not finish loading, so this does not establish file-wide coverage. No new Figma-to-Android color comparison was possible. [Button page](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=59-18827)

#### Variant coverage and Android behavior

The component set contains 390 unique tuples. The table applies to each of `Fill`, `Outline`, and `Text` at each of `Small`, `Medium`, `Large`, `X-Large`, and `2X-Large`. Locate a master in the component set using its `State, Type, Size, Style` layer name. Each check represents 15 Figma masters. The four loading fallback cells represent 60 Android combinations.

| Figma state | Primary | Secondary | Error | Warning | Success | Expected Android behavior |
| --- | --- | --- | --- | --- | --- | --- |
| Enabled | ✓ | ✓ | ✓ | ✓ | ✓ | `Ready` at rest. Activate once per completed action. |
| Hovered | ✓ | ✓ | ✓ | ✓ | ✓ | `Ready` with pointer hover. Activation remains available. |
| Focused | ✓ | ✓ | ✓ | ✓ | ✓ | `Ready` with input focus. Preserve a visible indicator and keyboard activation. |
| Pressed | ✓ | ✓ | ✓ | ✓ | ✓ | `Ready` during a press. Render pressed colors and preserve the visible indicator if focused. |
| Disabled | ✓ | ✓ | ✓ | ✓ | ✓ | Block activation. Expose the localized label, button role, and disabled semantics. |
| Loading | ✓ | Disabled fallback | Disabled fallback | Disabled fallback | Disabled fallback | Block activation. Render Primary loading or the matching disabled presentation. |

The 15 Primary loading masters have direct references below. In the inspected `2X-Large` RTL examples, the spinner occupies logical start and the trailing arrow remains visible. On Android, place the spinner at logical start regardless of whether the caller supplied a leading icon. Keep the caller's optional trailing icon and label. TalkBack should announce the label, button role, and a localized loading state such as “Loading” in English. Keep the spinner and both icon slots silent as separate accessibility nodes. The disabled fallback keeps the original label and optional icons, uses the matching disabled colors and semantics, and has no spinner or separate loading announcement, as in the proposal. Verify actual TalkBack phrasing and announcement behavior in T05.

| Figma Type | Small | Medium | Large | X-Large | 2X-Large |
| --- | --- | --- | --- | --- | --- |
| Fill | [66-287](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=66-287) | [67-794](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=67-794) | [67-461](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=67-461) | [61-17585](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=61-17585) | [67-1118](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=67-1118) |
| Outline | [66-309](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=66-309) | [67-804](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=67-804) | [67-471](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=67-471) | [61-17601](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=61-17601) | [67-1128](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=67-1128) |
| Text | [66-327](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=66-327) | [67-799](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=67-799) | [67-466](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=67-466) | [61-17593](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=61-17593) | [67-1123](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=67-1123) |

#### Color and focus

The Color page contains multiple palettes. The `Color Option Tokens` board with Primary `08` Light `#2ECC6D` matches the Button masters. The corresponding Action, Text, Icon, and Border tables document `Value Light`. One other Action table uses `#128C7F` for Primary. Match the board to the component before using any values. [Matching Action table](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=1635-9728) · [Other Action table](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=5572-26870)

The references below verify the Light Action aliases in `Fill / 2X-Large`. Each value pair is **Light → Dark**, using steps `08` for Enabled, `09` for Hovered, and `10` for Focused in the corresponding palette. The swatches are verified in both columns. Applying the same step to the Button alias in Dark is an inference pending a mode-specific Variables read or a Button instance with Dark applied. The library resolves container, foreground and border roles separately. The app supplies Primary brand values.

| Tone | Enabled container · 08 | Hovered container · 09 | Focused container · 10 | Figma masters |
| --- | --- | --- | --- | --- |
| Primary | `Action/action-Primary` `#2ECC6D` → `#CAF3DA` | `Action/action-primary-hover` `#358C4A` → `#E1F8EA` | `Action/action-primary-focused` `#15421F` → `#FCFEFD` | See the Primary table below. |
| Secondary | `Action/action-secondary` `#00B8F0` → `#BBEFFF` | `Action/action-secondary-hover` `#006787` → `#D9F6FF` | `Action/action-secondary-focused` `#002733` → `#FBFEFF` | [Enabled](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=3809-18993) · [Hovered](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=3809-18988) · [Focused](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=3809-18978) |
| Error | `Action/action-error` `#E51B10` → `#FBC4C1` | `Action/action-error-hover` `#800F09` → `#FDDEDC` | `Action/action-error-focused` `#300603` → `#FFFBFB` | [Enabled](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=68-1405) · [Hovered](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=86-1112) · [Focused](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=86-1652) |
| Warning | `Action/action-warning` `#FFB805` → `#FFEDC1` | `Action/action-warning-hover` `#906700` → `#FFF5DC` | `Action/action-warning-focused` `#332500` → `#FFFEFB` | [Enabled](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=3692-7868) · [Hovered](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=3692-7873) · [Focused](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=3692-7903) |
| Success | `Action/action-success` `#44BBA3` → `#D0EEE8` | `Action/action-success-hover` `#26685B` → `#E5F5F2` | `Action/action-success-focused` `#0E2521` → `#FCFEFE` | [Enabled](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=3700-8749) · [Hovered](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=3700-8754) · [Focused](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=3700-8764) |

The following visual tokens are for the inspected Primary `2X-Large` masters in the displayed Light palette. Each link targets the exact master for its cell. `Clear` means there was no container fill in the inspected Properties panel. Inner strokes use the displayed pixel value as the nominal Android width in `dp`.

| State | Fill container and stroke | Outline container and stroke | Text container and stroke |
| --- | --- | --- | --- |
| Enabled | `Action/action-Primary`, no stroke. [Fill](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=67-1103) | Clear, `1 dp` `Border/border-primary` `#2ECC6D`. [Outline](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=67-1113) | Clear, no stroke. [Text](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=67-1108) |
| Hovered | `Action/action-primary-hover`, no stroke. [Fill](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=67-1163) | Clear, `1 dp` `Border/border-primary-hover` `#358C4A`. [Outline](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=67-1173) | Clear, no stroke. [Text](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=67-1168) |
| Focused | `Action/action-primary-focused`, no stroke. [Fill](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=67-1133) | Clear, `2 dp` `Border/border-primary-focused` `#15421F`. [Outline](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=67-1143) | Clear, no stroke. [Text](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=67-1138) |
| Pressed | `Action/action-Primary`, `2 dp` `Border/border-white` `#FFFFFF`. [Fill](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=67-1148) | `Action/action-primary-pressed` `#F2FCF6`, `2 dp` `Border/border-primary`. [Outline](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=67-1158) | `Action/action-primary-pressed` `#F2FCF6`, no stroke. [Text](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=67-1153) |
| Disabled | `Action/action-disable` `#E7E7E7`, `1 dp` `Border/border-gray 2` `#B6B6B6`. [Fill](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=67-1178) | Clear, `1 dp` `Border/border-disabled` `#C3C3C3`. [Outline](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=67-1188) | Clear, no stroke. [Text](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=67-1183) |
| Loading | `Action/action-Primary`, `2 dp` `Border/border-white`. [Fill](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=67-1118) | Clear, `2 dp` `Border/border-primary`. [Outline](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=67-1128) | Clear, no stroke. [Text](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=67-1123) |

The Pressed Outline samples use a tone-specific container and the tone's Enabled border color. Small uses a `1 dp` inner stroke for the four sampled tones. The Dark column maps the matching palette step for each Light value. The Disabled Outline samples for [Secondary](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=3809-19233), [Error](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=86-1432), [Warning](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=3692-7713), and [Success](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=3700-9019) all use the same `1 dp` `Border/border-disabled` stroke in Medium.

| Pressed Outline container alias | Palette step | Light | Dark by step | Figma master |
| --- | --- | --- | --- | --- |
| `Action/action-primary-pressed` | Primary 02 | `#F2FCF6` | `#1D5729` | [Primary](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=67-1158) |
| `Action/action-secondary-pressed` | Secondary 02 | `#EEFBFF` | `#003748` | [Secondary](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=3809-19278) |
| `Action/action-error-pressed` | Error 05 | `#F8A39E` | `#F24A41` | [Error](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=86-1987) |
| `Action/action-warning-pressed` | Warning 05 | `#FFE39D` | `#FFC940` | [Warning](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=3692-7608) |
| `Action/action-success-pressed` | Success 05 | `#B6E5DB` | `#70CBB9` | [Success](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=3700-9054) |

The following rows match the inspected Button aliases to the documented Light palette steps. For example, Button uses `Action/action-disable` while the Color table calls the role `$action-disabled`. Preserve the observed Button spelling when recording a binding. Use the Dark column for review until the Button alias resolves in Dark. [Disabled action](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=1635-9768) · [Text roles](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=1635-9406) · [Icon roles](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=1775-388) · [White border](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=1651-12857) · [Disabled borders](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=1651-12867)

| Button role and inspected use | Palette step | Light | Dark by step |
| --- | --- | --- | --- |
| `Text/text-on-primary` · Primary Fill Enabled and Loading label | Neutral 01 | `#FFFFFF` | `#0D0D0D` |
| `Icon/icon-white` · Primary Fill Medium Enabled arrow and Small Loading spinner | Neutral 01 | `#FFFFFF` | `#0D0D0D` |
| `Border/border-white` · Primary Fill Pressed and Loading border | Neutral 01 | `#FFFFFF` | `#0D0D0D` |
| `Text/text-primary`, `Icon/icon-primary` · Primary Outline and Text Loading label and spinner | Primary 08 | `#2ECC6D` | `#CAF3DA` |
| `Border/border-primary`, `Border/border-primary-hover`, `Border/border-primary-focused` · Primary Outline | Primary 08, 09, 10 | `#2ECC6D`, `#358C4A`, `#15421F` | `#CAF3DA`, `#E1F8EA`, `#FCFEFD` |
| `Action/action-disable` · Disabled Fill surface | Neutral 03 | `#E7E7E7` | `#5E5E5E` |
| `Border/border-gray 2` · Disabled Fill border | Neutral 05 | `#B6B6B6` | `#9E9E9E` |
| `Border/border-disabled`, `Text/text-disabled` · Disabled Outline border and label | Neutral 04 | `#C3C3C3` | `#797979` |
| `Text/text-on-disabled` · Disabled Fill label | Neutral 06 | `#9E9E9E` | `#B6B6B6` |

Small Fill and Outline Loading use `1 dp` inner strokes. Medium Fill and Outline Loading use `2 dp` inner strokes. Small and 2X-Large Text Loading have no container stroke. The Primary Loading labels confirm the distinct bindings for [Fill](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=67-1121), [Outline](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=67-1131), and [Text](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=67-1126). The Disabled label bindings were inspected independently for [Fill](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=67-1181) and [Outline](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=67-1191).

The proposal calls for a visible focus outline during a press. The inspected Figma Focused Fill changes the container color, Focused Outline has a distinct stroke, and Focused Text has no container stroke. Preserve the proposed precedence `Pressed` → `Focused` → `Hovered` → `Enabled` while the caller status is `Ready`. Render the pressed palette when pressed and keep an independent visible focus indicator. The focus indicator's geometry and mode-specific colors still need design confirmation.

#### Geometry and typography

The table records the Primary Fill Enabled references. The target minimum visual heights in `dp` use the nominal Figma measurements. The `4 Grid` tables resolve `$radius-medium` to `8 px`, `$radius-large` to `12 px`, and spacing aliases `$space-none`, `$space-small`, `$space-medium`, `$space-large`, and `$space-x-large` to `0`, `4`, `8`, `12`, and `16 px`. Use the corresponding `dp` values for Android geometry. The component-level gap is `0 dp` in all five references. Separately, the nested label wrapper uses `4 dp` inline padding in Small and `8 dp` in Medium. The Medium wrapper is `68 px` wide for a `52 px` label with the inline padding on both sides. [Radius table](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=1883-1384) · [Spacing table](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=1883-1456) · [Small wrapper](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=61-17671) · [Medium wrapper](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=67-781)

| Size | Minimum visual height | Radius | Block padding | Inline padding | Enabled master |
| --- | --- | --- | --- | --- | --- |
| Small | `24 dp` | `Medium` · `8 dp` | `None` · `0 dp` | `Medium` · `8 dp` | [61-17669](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=61-17669) |
| Medium | `32 dp` | `Large` · `12 dp` | `Small` · `4 dp` | `X-large` · `16 dp` | [67-779](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=67-779) |
| Large | `40 dp` | `Large` · `12 dp` | `Medium` · `8 dp` | `X-large` · `16 dp` | [67-446](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=67-446) |
| X-Large | `48 dp` | `Large` · `12 dp` | `Large` · `12 dp` | `X-large` · `16 dp` | [61-17570](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=61-17570) |
| 2X-Large | `56 dp` | `Large` · `12 dp` | `X-large` · `16 dp` | `X-large` · `16 dp` | [67-1103](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=67-1103) |

| Inspected layer | Figma evidence | Android mapping |
| --- | --- | --- |
| Small Enabled label | `IransansXVF/Bold/Text 11-Bold(12px-Bold)`, IRANSansXVF Bold 700, `12 px` size, `24 px` line height, `0%` tracking. [Label](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=61-17672) | `12 sp` size, `24 sp` line height, zero tracking. |
| Medium through 2X-Large Enabled and inspected 2X-Large Loading labels | `IransansXVF/Bold/Text 10-Bold(13px-Bold)`, IRANSansXVF Bold 700, `13 px` size, `24 px` line height, `0%` tracking. [Medium](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=67-782) · [Large](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=67-449) · [X-Large](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=61-17573) · [2X-Large](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=67-1106) · [Loading](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=67-1121) | `13 sp` size, `24 sp` line height, zero tracking. |
| Small Enabled arrow slot | `16 × 16 px`. [Icon](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=77-19172) | Nominal `16 × 16 dp`. |
| Medium Enabled arrow slot | `24 × 24 px` slot, `7.4 × 12 px` chevron path. [Icon](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=77-18966) | Nominal `24 × 24 dp` slot. |
| Loading spinner slot and glyph | Small Fill uses a `16 × 16 px` slot and `13.33 × 13.33 px` vector. Medium Fill and 2X-Large Fill use `24 × 24 px` slots. The Medium Outline and Text glyphs are `20 × 20 px`. [Small spinner](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=66-296) · [Medium spinner](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=77-19001) · [2X-Large spinner](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=77-18588) | Nominal `16 dp` or `24 dp` slot in the inspected sizes. The inspected `progress_activity` layer has a fill. Stroke width, arc and motion for an Android indicator still need a decision. |

Width wraps content by default. The `77 px` and `148 px` samples reflect their labels and icons. Use logical start and end for content. As requested on 2026-12-08, labels stay on one line and use ellipsis under a width constraint. Keep icon slots clear of the text; limited width must not increase the line count or height. Retain minimum visual heights to accommodate system font scaling without clipping text. This supersedes the earlier wrapping behavior recorded in the historical verification below. Keep the full label available to accessibility and honor system font and display scale. Maintain a separate touch target of at least `48 × 48 dp`. [Android font scaling](https://developer.android.com/about/versions/14/features#non-linear-font-scaling) · [Compose accessibility defaults](https://developer.android.com/develop/ui/compose/accessibility/api-defaults)

#### Open decisions and verification

- **Theme and contrast · T03.** The current Figma account can view and comment. Entering Dev Mode displayed a `Request access` prompt, and the Color role tables expose `Value Light`. Verify the inferred Dark bindings from the Button variable collections, a mode-specific export, or a Dark Button instance. The inspected white `Text/text-on-primary` against Light `#2ECC6D` measures `2.10:1`, below the `4.5:1` target for the enabled label at these sizes. Resolve the accessible label/container pair and verify visible focus against its adjacent colors in both modes and with app branding. A single generic foreground/background pair per state may need separate roles for Fill, Outline and Text. [WCAG text contrast](https://www.w3.org/WAI/WCAG22/Understanding/contrast-minimum.html) · [WCAG non-text contrast](https://www.w3.org/WAI/WCAG22/Understanding/non-text-contrast.html)
- **Component token values · T04.** Confirm the larger label wrappers, remaining icon slots and state-specific foreground aliases. Verify the Pressed and Disabled samples across the remaining styles and sizes before applying their observed values to the entire matrix. Confirm the spinner's Android geometry and motion.
- **Font assets · T03.** The inspected Figma samples exercise Persian text in IRANSansXVF. `fc-query` on Hooki's static `iransansx_fa_num_bold.ttf` found basic Latin letters, Persian letters such as `پ`, `چ`, `ژ`, and `گ`, and both ASCII and Persian digit ranges. Confirm the licensed Android asset for the Figma face and verify metrics, Persian shaping, Latin and mixed-script output, and fallback on Android. [Typography page](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=24-9)
- **Interaction details · T04/T05.** Confirm the independent focus indicator for each style, including a focused press, and verify loading announcements, wrapping, RTL/LTR, scaling and touch targets on Android. The runtime observations and remaining checks are recorded below.

## Existing implementation and verification

- The active label and icon tint use a contrast fallback where the preferred color falls below 4.5:1 against the rendered container or configured surface. Dark aliases, the fallback font, larger icon dimensions, focus geometry, and spinner motion are provisional.
- With JDK 17, `./gradlew :designsystem:assembleDebug :designsystem:testDebugUnitTest :designsystem:lintDebug :designsystem:assembleRelease` succeeded. All nine JVM tests passed. Lint reported four dependency and toolchain version notices with zero errors. `git diff --check` and a whitespace scan of the untracked implementation files passed.
- A temporary consumer on the Android API 24 emulator confirmed the default and custom Primary container colors in both modes. Visual inspection covered an English LTR layout and a Persian RTL layout at 180% font scale with a wrapping label, including spinner placement and the remaining trailing icon. The Light Primary Fill measurements matched the nominal 24 and 32 dp heights within pixel rounding. Both touch regions were 48 dp high and at least 48 dp wide.
- A tap inside the Small touch region above its visible container fired once. Taps on the disabled button, Primary Loading, and the non-Primary loading fallback left the counter unchanged. Tab showed a focus indicator and Enter fired once. Android's accessibility hierarchy showed button roles and inactive nodes. TalkBack announcements, mouse hover, focused press on hardware, display scaling, and exhaustive Figma parity remain open.

### Runnable sample app

- The `:app` module consumes `:designsystem` through its public Compose API. It shows a counter with ready, disabled, and loading buttons and follows system light/dark mode. See the [sample run instructions](docs/SAMPLE_APP.md#run-the-sample-app).
- Debug and local release APK assembly, Debug lint for both modules, and all nine library unit tests passed. The existing Gradle Daemon configuration ran on JetBrains Runtime 25 with a JVM 17 compilation target.
- The Debug APK installed and started on the Pixel 6a emulator (API 37). Touch checks confirmed the counter increments, the loading example leaves it unchanged, and the reset button clears it. The broader visual and accessibility checks in T05 remain open.

### Phase one verification · 2026-11-27

- T02 and the final build passed with Gradle 9.6.0, the existing JetBrains Runtime 25 daemon configuration, and JVM 17 compilation targets. Library and app debug assembly, sample release assembly, both Debug lint tasks, and all nine library unit tests passed. The lint reports still include the sample launcher icon and library dependency/toolchain notices.
- T03 used the same Primary / Filled / Medium button in four configurations on the API 37 emulator. Captured container values were `#2ECC6D` (default Light), `#CAF3DA` (default Dark), `#3250B0` (branded Light), and `#AFBFFF` (branded Dark). Their resolved label and icon contrast ratios against the fill were approximately `9.97:1`, `16.05:1`, `7.22:1`, and `8.85:1`. A default Light focused press kept the focus ring against the pressed fill at `5.45:1`. The default Dark mapping is provisional until the Figma Button bindings are available.
- T04 uses a `13.33 dp` loading indicator inside the Small `16 dp` slot and a `20 dp` indicator inside the `24 dp` slot for the other sizes. This matches the inspected Small Fill and Medium Outline/Text glyph diameters. Stroke, motion, and the remaining glyph diameters still need design confirmation.
- On Pixel 6a at `420 dpi`, the Medium and Small filled surfaces measured about `32 dp` and `24 dp`. The adjacent touch regions each measured `48 dp` high and at least `48 dp` wide. A tap above each painted surface activated its button once. Disabled, Primary Loading, and Secondary Loading stayed inactive. The Android hierarchy exposed a button role and showed no separate progress control or decorative description.
- T05 checked English LTR and Persian RTL with the system font. At `180%` font scale and `500 dpi`, the Persian long label wrapped, the loading spinner remained on the logical start, and the trailing icon mirrored at the logical end. Tab and Enter activated the ready button once, and a held Enter preserved the focus ring on the pressed fill. A virtual mouse changed the Light Primary fill to `#358C4A` on hover and restored `#2ECC6D` on exit. The locale, font scale, and display density were restored after verification.
- TalkBack was temporarily enabled and its settings restored. The check did not capture the spoken announcement. Remaining verification covers TalkBack speech, Dark Figma bindings, the licensed font and its metrics, the uninspected Figma states and token details listed in T01, and focus contrast for the remaining style/palette combinations.

### Provisional Dark palette continuation

- T01 retains the open Figma Dark bindings and the other design evidence gaps. The current iteration uses the existing Dark colors for implementation and runtime verification.
- T03 and T04 passed 72 focused and focused-pressed resolver cases. Coverage includes Filled, Outlined, and Text across all five default tones and the sample brand's Primary in Light and Dark. Assertions require at least `4.5:1` for the shared label/icon tint and `3:1` for the focus indicator against its adjacent surface.
- The API 37 sample app showed the expected Outlined focus stroke and pressed background in all four default/brand and Light/Dark combinations. Keyboard activation preserved an independent focus stroke while Enter was held. System night mode was restored after the run.
- T05 passed Debug assembly and lint for both modules and all 81 library unit tests. A capture restricted to the emulator's audio stream did not yield a verifiable TalkBack announcement. TalkBack settings were restored. The speech check and outstanding Figma comparisons remain open.
- A later T05 run confirmed TalkBack was bound and showed its accessibility highlight on the English Primary Loading button after a virtual hardware touch. The emulator-only audio capture contains sound around the focus event. The exact spoken words and order remain unverified. The app exposes the label `Loading example`, button role, disabled state, and the localized state description `Loading`. The original accessibility settings were restored.

### Shared custom theme implementation

- The shared API now exposes immutable colors, typography, shapes, spacing, and elevation through `AyanTheme`. All five semantic action palettes and background/surface, text, outline, and disabled roles are customizable for each mode.
- `Button` consumes the shared button text styles and corner shapes. The sample screen consumes the theme background, content colors, headings, body styles, and spacing. Its app-owned font family includes the four supplied IRANSansXFaNum weights.
- The host provides a matching Material theme. Nested providers restore parent values. Explicit legacy Primary/surface arguments override the corresponding values in an explicit color set, and an explicit typography overrides the fontFamily argument.
- General typography, extra corner sizes, elevation, screen spacing, and surface roles have initial Android values. Exact Figma definitions remain open in T01. The audited button sizes and the temporarily accepted font continue to serve as the first component validation.

- Verification for the shared theme passed Debug and Release sample builds, the Release library build, both Debug lint tasks, and all 83 library tests. Two new tests cover semantic overrides reaching every button tone and propagation of the app font into shared text roles.
- The sample APK installed and ran on Pixel 6a (API 37). Both modes and both palettes matched the expected container colors. Adjacent 48 dp touch targets, disabled/loading behavior, Persian RTL, wrapping at 180% font scale, and increased display density passed. Captures were visually reviewed for heading/body typography, background colors, and the button labels. Temporary emulator display and locale settings were restored.
- Lint retains the existing sample icon warning and dependency/toolchain notices. Exact Figma role values and the final font remain pending. TalkBack speech verification retains the previously recorded result.

### Compose package organization

- The theme and button originally shared the library's root package. Move the public theme API to `compose.theme` and the button API and implementation to `compose.component.button`. Match the package layout in previews and tests, and update sample imports and consumer documentation.
- The button resolves its visual tokens from the shared theme values. The theme hosts shared roles and Material integration. The Material adapter maps foreground roles directly to palette tokens and uses the app-supplied Primary foreground as provided.
- Acceptance covers a compiling sample, passing theme and button tests, and lint for both modules. The Android resource namespace continues to be `ir.ayantech.designsystem`. See the [package layout](docs/SAMPLE_APP.md#sample-app-source-guide) for where future components belong.
- Debug assembly and lint passed for both modules, and all 83 library unit tests passed. The Debug AAR contains the public Compose APIs at their new package paths.

### Figma typography audit

On 2026-11-29, the [Typography page](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=24-9)
was inspected layer by layer for the shared IRANSansXVF text scale. Android uses the
inspected font sizes and line heights in sp, with zero tracking and an app-supplied font family.
The sample supplies the four static IRANSansXFaNum weights.

| Weight | Font size / line height in sp | Figma sample |
| --- | --- | --- |
| Bold 700 | 48/72, 40/64, 32/48, 28/44, 24/36, 20/32, 18/28, 16/24, 14/24, 13/24, 12/24, 10/16, 8/14 | [48 sp sample](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=27-51) |
| Medium 500 | 32/48, 24/36, 20/32, 16/24, 14/24, 13/24, 12/24, 10/16, 8/14 | [32 sp sample](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=27-97) |
| Regular 400 | 32/48, 24/36, 16/24, 14/24, 13/24, 12/24, 11/18, 10/16, 8/14 | [32 sp sample](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=27-131) |
| Light 300 | 16/24, 14/24, 13/24, 12/18, 11/18, 10/18, 8/14 | [12 sp sample](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=27-177) |

The 48 px Bold row annotation lists a 64 px line height and its text layer uses 72 px.
The final style names in all four weight groups include 10 px and their layers use 8 px.
Android follows the inspected layer properties in both cases.

The immutable `AyanTheme` model holds mode-specific colors, typography, shapes, spacing,
and elevation. The Compose host takes the model directly and provides it to descendants.
The app and previews select the mode, brand colors, and font when building the model.
`Typography` exposes
the numbered Figma styles directly using Kotlin property names. For example, Figma's
`Text 9_Medium` becomes `text9Medium`. The Material adapter assigns those properties to
its semantic roles. Material `labelLarge` uses `text10Bold` and `labelSmall` uses
`text8Medium`. Button uses `text11Bold` for Small and `text10Bold` for the other
sizes by default. A caller can supply a resolved Figma text style via `labelTextStyle`.

Debug assembly and lint passed in both modules, with existing lint warnings. All 85 library
unit tests passed. The sample uses the 48/72 sp style for its title. On the emulator, the
English title wrapped across two lines and the Persian title rendered right-to-left on
one line, with both titles fully visible.

## Icon Button implementation · 2026-12-08

This separately authorized component follows the existing Compose structure and does not
include FAB. The baseline was the existing text button, shared semantic colors,
caller-provided action palettes, Debug specimen mechanism, and sample gallery.

### Figma evidence and mapping

Inspected the signed-in Chrome file's [Icon Button board](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=77-19360).
The [component set](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=77-19435) contains the masters. Locate them by `State, Style, Size, Kind`. The board uses Filled/Outline/Text,
five sizes, and Primary/Secondary/Error/Warning/Success. Primary has Loading
masters; other tones retain the existing disabled-loading fallback.

| Size | Visual surface | Icon slot | Radius | Inspected padding |
| --- | --- | --- | --- | --- |
| Small | 24 by 24 dp | 16 dp | Medium / 8 dp | Horizontal Small / 4 dp, vertical None |
| Medium | 32 by 32 dp | 24 dp | Large / 12 dp | Small / 4 dp |
| Large | 40 by 40 dp | 24 dp | Large / 12 dp | Medium / 8 dp |
| X-Large | 48 by 48 dp | 24 dp | Large / 12 dp | Large / 12 dp |
| 2X-Large | 56 by 56 dp | 24 dp | Large / 12 dp | X-large / 16 dp |

The inspected Primary 2X-Large Fill uses Action Primary `#2ECC6D`.
Focused Fill uses `#15421F` without a border. Pressed and Loading Fill use
Action Primary with a 2 dp white border. Loading Outline uses a 2 dp Primary
border. Disabled Fill uses `#E7E7E7`, a 1 dp `#B6B6B6` border, and
`#9E9E9E` icon ink. These match the existing appearance resolver, which is
reused unchanged. The inspected loading glyph is 20 by 20 px in a 24 px slot;
Small's slot is 16 px. Direct reads of [Small Loading Fill](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=77-20086) and [Small Loading Outline](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=77-20091) confirm a 13.33 px glyph and 1 px strokes. [Small Pressed Text](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=77-20101) confirms the `#F2FCF6` subtle background. Android keeps the current button spinner sizing and motion.
The sample arrow uses a 7.4 by 12 viewport path in a 24 by 24 slot.

### Implementation and acceptance

- Keep `AyanIconButton` and its metrics in `component/iconbutton`; reuse the
  existing public button enums and internal appearance/state resolution without
  changing text button rendering or introducing new dependencies.
- `contentDescription` defaults to null, which hides Icon Button from accessibility
  services while retaining pointer and keyboard interaction. A non-null localized
  description exposes the action, role, availability, and loading state; keep child artwork silent.
- Reserve a 48 dp target using Material's standard modifier. Keep logical painter
  mirroring at the caller boundary and show an outer focus outline for a focused
  press as an Android accessibility treatment.
- Cover all five sizes, three styles, five tones, and six visual states in the
  Debug gallery. Verify real activation and disabled/loading suppression, Light
  and Dark, English/Persian RTL, geometry, and semantic descriptions.
- Run size regression tests, existing button/theme tests, Debug assemblies, lint,
  and `git diff --check`. Dark colors inherit the existing theme assignments;
  this inspection does not independently approve all Dark Figma bindings or
  every individual master. Exact Android spinner motion is a platform treatment.

### Verification results · 2026-12-08

- Debug assembly and lint passed for both modules. All 29 library unit tests passed,
  including five new geometry scenarios. `git diff --check` passed. Changed Kotlin
  ranges were manually reviewed; no automated formatter was available.
- Installed the Debug APK on the Pixel 10 Pro XL API 36 emulator at 480 dpi.
  Opaque pixel bounds matched the five nominal square surface sizes within one
  pixel of antialiasing. The Small accessibility target was 144 by 144 pixels,
  corresponding to 48 by 48 dp.
- Captured and inspected the five tones across all six states in Light and Dark.
  Checked Primary Outlined and Text through the same six states. Forced states
  were selected through the gallery's checked controls before capture.
- Real clicks changed the counter from 0 to 1 in Enabled. Disabled and Primary
  Loading retained 1. Non-primary Loading exposed a disabled action container.
  Checked the merged action's role, localized description, availability, and
  touch bounds; decorative spinner semantics do not become a separate action.
  The component explicitly merges its accessibility content following the
  [Compose semantics guidance](https://developer.android.com/develop/ui/compose/accessibility/merging-clearing).
- Persian RTL mirrored the arrow and exposed the localized action description.
  Persian Light/Dark Ready and Loading screens were inspected. Tab reached the
  icon action, Enter activated it once, and a held Enter showed the pressed
  surface while retaining the outer focus outline.
- Existing text button rendering, action/state resolution, theme tokens, dependency
  versions, and production sample navigation were unchanged. Sample changes are
  confined to Debug gallery controls, specimens, previews, and a sample arrow.

## Floating action button implementation · 2026-12-08

The [FAB board](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=84-17977)
defines 48 combinations across two forms, two tones, three sizes, and four
interaction states. The Compose components live in `compose.component.fab`.
The Debug Button gallery remains the sample host.

| Size | Icon-only surface | Icon slot | Extended horizontal padding |
| --- | --- | --- | --- |
| Small | 40 × 40 dp | 24 dp | 16 dp |
| Medium | 80 × 80 dp | 28 dp | 24 dp |
| Large | 96 × 96 dp | 36 dp | 32 dp |

Both forms use the Large radius token. Extended uses Bold 13/24 sp, a label
wrapper with 8 dp padding on each side, and an 8 dp gap before the icon.
The inspected Large Secondary Focused master measures 100 dp. As requested on
2026-12-08, Android intentionally keeps the nominal 40/80/96 dp height fixed
across all interaction states instead. The Extended label stays on one line
with ellipsis under limited width; width follows content within parent constraints.
The sample chevron uses the same normalized path as the Figma arrow.

Enabled and Pressed use the left shadow. Hovered and Focused use the bottom
shadow. Pressed uses the hover fill with a clipped, blurred gray ellipse.
The Extended effect uses the exported ellipse and the icon-only effects
use the inspected ellipse dimensions and blur values. Compose uses cached
shadow drawing with a software fallback on API 21–27.

Small reserves a 48 dp interaction region. Keyboard focus remains visible
during a focused press, and the trailing icon follows the logical end in RTL.
The caller supplies a localized action description for the icon-only form.
The gallery uses the library's existing Dark roles. The Figma board supplied
Light references, so Dark source parity remains open.

### Verification results

- Debug assembly and lint passed for both modules. The app's AAR metadata check
  and all 32 library unit tests passed, including three new FAB size cases.
  Lint reported zero errors and retained the existing project warnings.
- Installed and ran the Debug APK on the API 36 emulator at 480 dpi. Reviewed the
  48 gallery specimens in Light and Dark. Light fill colors matched the exposed
  design values. Dark fill colors matched the existing theme. The icon-only
  surfaces measured 40, 80, and 96 dp within one pixel of antialiasing. The
  Small action node measured 48 × 48 dp.
- Tapped each form and activated a focused FAB with Enter. Each action increased
  the counter once. The Small FAB responded outside its painted surface.
  A held Enter kept its focus outline. A virtual stylus entered and exited
  hover, changing the fill to the hover role and back. The accessibility
  hierarchy exposed a single labeled button node for each action in English
  and Persian.
- Reviewed Persian RTL at 180% font scale. Both forms remained visible, the
  trailing icon moved to the logical end, and the localized action nodes
  retained their labels. Restored the emulator font scale and reopened the
  existing text and icon matrices. The API 21–27 shadow fallback was compiled
  but runtime verification used the API 36 emulator.

### Shared button colors · 2026-12-08

`internal/button/ButtonColors.kt` resolves semantic colors and brand fallbacks
without size, Dp, or BorderStroke dependencies. Text and icon buttons retain
their stroke geometry in `resolveButtonAppearance`. FAB resolves shared Filled
colors directly and keeps its Pressed-to-Hovered color mapping; it no longer
passes a placeholder button size or receives unused stroke geometry.

A temporary comparison against the pre-extraction implementation passed for
1,800 button appearances (all styles, sizes, tones, and states in both modes,
with default and customized action palettes) and 32 supported FAB appearances.
All color channels and existing button strokes matched. The temporary baseline
copy and comparison harness were removed after verification.

### Direct button color tests · 2026-12-08

Renamed the private color factories to `filledColors`, `unfilledColors`, and
`disabledColors` without changing their implementations. Added 15 direct
`resolveButtonColors` scenarios with independent color expectations, covering
default Light/Dark colors, all tones, custom palettes, missing-mode and missing-tone
fallbacks, Disabled styles, and Pressed/Focused/Loading foreground and spinner rules.
These tests do not depend on stroke geometry or `resolveButtonAppearance`.
Both Debug assemblies and lint passed, all 50 library tests passed, and
`git diff --check` passed. Changed ranges were manually checked for formatting.

### FAB visual re-audit · 2026-12-08

Reopened the live Figma FAB board and inspected frame properties, shared color
roles, shadow offsets, and the Extended pressed ellipse. The Medium Extended
ellipse is 169 × 117 px with the `#C3C3C3` layer role and 100 px layer blur;
the current surface continues to use the exported raster effect. No gradient
replacement or component behavior change was made during this audit.

Installed and launched the Debug gallery on Pixel 10 Pro XL, API 36.1. Captured
all 48 combinations in Persian RTL in each mode (96 specimens total). Reviewed
the captures for missing content, state changes, fixed heights, and pressed
overlays. Light Primary opaque surface measurements were 40, 80, and 96 dp;
Extended widths for the same Persian label were approximately 131.3, 151, and
175 dp, compared with Figma hug widths of 132, 152, and 176 px. This small text
measurement difference remains; no exact pixel identity is claimed. The
previously agreed 96 dp height for Large Secondary Focused Extended remains
intentional despite the 100 px Figma frame. RTL mirrors the trailing chevron
and content placement through the existing logical-end contract.

Live source inspection confirmed the hover/focus bottom shadow (0, 4, blur 4,
36%) and enabled/pressed left shadow (-4, 0, blur 4, 16%). Dark captures were
checked against the current theme, not an independently verified Dark Figma
master. Pixel-level blur equivalence and legacy API shadow rendering were
not established by this pass.

Debug assembly and lint passed for both modules; all 50 library unit tests
passed. `git diff --check` passed. The first install attempt had no connected
device; installation succeeded after starting the existing emulator.

### FAB file separation · 2026-12-08

Kept public FAB composables and Primary/Secondary previews in `AyanFab.kt`.
Moved internal content, interaction resolution, semantics, and label/icon helpers
to `FabContent.kt`. Moved `fabContainer` to `FabSurface.kt` alongside the existing
shadow and pressed rendering, widening only that helper from private to internal.
Compared the moved declarations against a pre-edit snapshot: public API, previews,
function bodies, modifier order, dimensions, and rendering remain unchanged.
Debug assembly and lint passed for both modules; all 50 library unit tests passed.
`git diff --check` passed. No emulator or visual re-audit was run for this file-only
refactor.


## Text field controlled-value API · 2026-12-09

- `TextField` and `NumberField` now require `value: String` and
  `onValueChange: (String) -> Unit`. The public `TextFieldState` APIs are removed.
  Consumers must feed accepted edits back through `value` by the next frame.
- The shared renderer uses the value-based `BasicTextField` API supported by the
  committed Compose BOM, directly passing the caller's String and callback.
  Compose owns editing metadata and callback dispatch; no custom editing controller
  or coroutine mirrors values. NumberField only wraps the callback to reject non-digits.
- `keyboardActions: KeyboardActions` replaces `onKeyboardAction`; the public
  `inputTransformation` parameter is removed. Callers can accept or reject proposed
  text synchronously in `onValueChange`. NumberField rejects non-digit user edits
  in full, accepts empty text and Persian/Latin digits, and retains caller-owned
  increment/decrement callbacks and bounds. Programmatic values are not filtered.
- Both production samples, local previews and debug specimens use the new API.
  Existing appearance, theme, helper text, RTL layout and action semantics are retained.
- Unit coverage checks Persian/Latin digits, invalid mixed paste, clearing, negative
  numbers and decimals against the numeric callback filter. Tests for the removed
  custom controller have been removed; framework synchronization is delegated to
  the String overload of BasicTextField.
- Direct String implementation verification: Debug builds and lint passed for both
  modules; all 68 library tests passed, including five numeric-filter scenarios.
  `git diff --check` passed. On the connected Android 15 device, typed text appeared,
  the sample clear action reset the caller value, increment/decrement changed
  2 → 3 → 2, and non-digit typing left the numeric value unchanged. Invalid paste
  and Persian digits are tested as proposed edit strings, not real clipboard/IME input.
  No new UI test suite was introduced; framework editing metadata is not reimplemented.

## Vehicle plate fields · 2026-12-11

The plate fields start from `feature/mj/textField` at `c620cf1` in a
separate worktree. They reuse the text field's size, style, mode, status, color
resolver and helper row. The car and motorcycle Compose APIs use controlled
values and keep the physical plate order in both layout directions.

1. Inspect the [car plate](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=3986-1915)
   and [motorcycle plate](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=3986-3460)
   variants. Match the three sizes, both styles, eight states, helper visibility
   and read-only plate shapes. Use the exported 28 × 40, 34 × 48, and 39 × 56
   badge artwork as Android vectors.
2. Implement bounded numeric groups, fixed Persian display digits, and a
   caller-provided car letter menu. Preserve zeroes and normalize edited digits
   to Latin digits. The design includes a three-digit example in the focused
   car prefix and four-digit samples in the motorcycle serial. The two- and
   five-dash placeholders set the car prefix and motorcycle serial limits.
   The consuming screen owns validation and the allowed letters.
3. Provide a debug gallery with eight states, live editable fields, size and
   style selectors, helper visibility, and the same plate layout
   in Light and Dark under either host language. Add a narrow preview at 180% font scale.

All 75 library unit tests passed, including seven plate tests for
input normalization, edit bounds, deletion and display digits. Debug assemble
and lint passed for both modules. On Pixel 6a, the gallery accepted the car letter
selection, rejected invalid and excess input, preserved a zero-prefixed
motorcycle group and kept the entered values when switching to Persian.
The three field heights and the helper visibility toggle passed the emulator
check. The Persian small field kept its vertical region mark inside the
border at 320 dp wide and 180% font scale.
Compared the Filled and Outlined shapes, badge geometry, localized helper
alignment, and status colors with the Figma variants. Actual TalkBack phrasing
and physical pointer hover were outside this emulator check.


## Vehicle plate runtime audit · 2026-12-12

Compared both Figma component sets and their 96 source variants with the debug
gallery on Pixel 6a / Android 17 (API 37). Reviewed the 192 Light/Dark runtime
combinations and exercised numeric entry, limits, deletion, letter selection,
leading zeroes, helper visibility, disabled input, and read-only selection.
Applied the requested single plate presentation across host locales and corrected
hover scope, helper colors, separators, placeholders, read-only typography and
spacing. Populated plate crops stayed pixel-identical when the host language
changed. Enlarged text uses measured group widths and intrinsic letter width.
See [the plate audit](docs/PLATE_FIELDS_AUDIT.md) for exact verification,
Figma inconsistencies and remaining manual verification gaps.


## Plate fields synchronized into the current checkout · 2026-12-12

Copied the uncommitted plate files and merged their resources, debug launcher,
README and audit notes into the main project checkout on `feature/mj/textField`
at `b4d19ac`. Preserved the three newer text-field commits. Plate rendering now
uses `TextFieldColors`, `resolveTextFieldColors`, and `TextFieldHelperTextContent`.
Debug fixtures reuse `rememberSpecimenInteractions`; forced state enums and the
sample cursor stay in the Debug source set. No commit, branch change or push was
performed. The original plate worktree remains available as the source copy.

Transfer verification passed: Debug and Release library assembly, Debug app
assembly, Debug lint for both modules, and all 76 library unit tests. The APK
built from the main checkout ran on the connected emulator; numeric entry and
the plate state gallery passed a focused smoke check. `git diff --check` passed.


## Text field package organization · 2026-12-12

Separated public plate APIs into `compose.component.platefield`. Each plate file
contains its composable, value model, and local previews. Public text and number
fields remain in `compose.component.textfield`. Shared implementation now lives
in `compose.internal.textfield`; plate composition, layout, segments, and input
normalization live in `compose.internal.platefield`. Combined floating-label
animation and measurement into `TextFieldLabel.kt`, separated inline icon rendering
from its public model, and moved tests and debug plate fixtures to matching packages.
Updated sample imports and README links. Component parameters and rendering are unchanged;
plate callers use the new package. No compatibility aliases were added because
there are no external consumers.

Verification: Debug and Release library assembly, Debug app assembly, both Debug
lint tasks, library unit tests, and `git diff --check` passed. Compared all 36
original non-preview function declarations with the pre-refactor snapshot; they
are unchanged. No runtime or Android Studio preview rendering check was performed
for this structural refactor.

## Text field and plate gallery interactions · 2026-12-12

Removed forced focus/hover injection from Text Field and plate specimens and
text-field icon actions. Production nodes own their interaction sources; enabled
specimens retain local edits. Removed the optional public TextFieldIconButton
interaction-source argument; migration is documented in README. Button,
Icon Button, and FAB galleries retain their existing behavior.

Verification: Debug/Release library assembly, Debug sample assembly, both Debug
lint tasks, all 76 library tests, and `git diff --check` passed. On the existing
emulator, Text Field matrix specimens accepted and retained `sample`; the Small
Filled car plate specimen accepted `09` and displayed `۰۹`. Both used actual
touch focus. Pointer hover and TalkBack speech were not exercised in this pass.

## Single plate badge asset · 2026-12-12

Consolidated the three badge vectors into `ds_plate_badge.xml`, using the Medium
artwork for every size as requested. Rendering fills the existing 28 × 40,
34 × 48, and 39 × 56 dp slots. Small/Large internal geometry scales from Medium;
individual Figma artwork parity is no longer claimed for those sizes.

## Content-based car plate widths · 2026-12-12

Replaced font-scale-dependent numeric weights with measured minimum widths.
Measure complete Persian digit groups and empty markers using the rendered
typography, add actual padding/cursor space, and measure the country label's
rotated width. Allocate equal numeric widths when possible and reserve larger
minimums before distributing remaining space. Keep the existing letter field,
dash, physical ordering, and ReadOnly layout. Below the required width, use a
horizontally scrollable non-read-only input row beside the stationary badge.
There is no font-scale threshold. The country mark renderer uses the same
measured width policy as the region minimum.

Acceptance: complete numeric groups and country mark fit their assigned widths;
normal-scale numeric groups remain equal when space permits; narrow large-font
inputs can scroll to the region; focus/editing and ReadOnly remain usable.
Four deterministic allocation tests cover equal shares, an oversized region,
insufficient width, and pixel remainder distribution.

Verification: Debug and Release library assembly, Debug sample assembly, both
Debug lint tasks, all 80 library unit tests (including four width-allocation
tests), and `git diff --check` passed. Emulator checks covered the normal-scale
48 dp Filled gallery and 40 dp Filled specimens at 320 dp width / 180% font
scale. Horizontal swiping revealed the full region and country mark in the
narrow viewport. Live entry retained 12 / 345 / 67 as Persian display digits.
Temporary display and font settings were restored. ReadOnly code paths were
preserved; this pass did not re-audit the complete visual matrix or TalkBack.

## Deferred plate letter selector · 2026-12-12

Removed the letter dropdown and its expanded state. Letter clicks currently do
not open UI, clear numeric focus explicitly, or emit value changes. Retained
letterOptions in the public API pending the modal/spinner design decision.
Debug/Release library assembly, Debug sample assembly, both Debug lint tasks,
all 80 library unit tests, and `git diff --check` passed.

## Text Area · 2026-12-13

### Scope and source evidence

- Base: `master` at `0e6aad8`; implementation branch `feature/mj/text-area`
  in the isolated `text-area/Android-Design-System` worktree. The user's main
  checkout and other branches are outside this task.
- Inspected repository instructions, shared Android/team quality and architecture
  rules, current theme/button consumers, README, active plan, and build scripts.
  No nested AGENTS.md or CI configuration was present. The historical
  `DESIGN_SYSTEM_BUTTON_PROPOSAL.md` is absent from this base; theme and button
  behavior use the committed source and plan as the reference.
- Source: [Text Area board, 5933:91](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=5933-91).
  Figma MCP is unavailable in this session. After the user completed the browser
  CAPTCHA and requested continuation, inspection used live browser Properties,
  the layer hierarchy, and the export Preview image. A direct export download
  failed; no design screenshot is used as an implementation asset.
- The component set has 11 variants: Default, Focused, Error, and Read Only with
  empty/populated values; empty Hovered and Disabled; populated Success.
  `Filled text` means value presence, not a surface style. Android also supports
  other value/state combinations without introducing extra visual variants.
- All inspected Input layers: width fills the 383 px specimen, height 180 px,
  Medium radius, 1 px border, Large top padding, X-large other padding,
  and Large internal gap. Theme mapping is 8 dp radius, 12 dp top/gap,
  and 16 dp other padding. Header is 24 px; body is 351 by 116 px.
- Default Input `5918:5658`: Layer/layer 2, Border/border-gray 2 (`#B6B6B6`).
  Hover uses border-gray 1 (`#797979`). Read Only `5930:21961` / `5920:6521`
  and Disabled `5918:6413` use border-disabled (`#C3C3C3`). Error
  `5918:5950` / `5918:6046` uses border-error (`#E51B10`); Focused
  `5918:5877` / `5918:5694` uses border-primary (`#2ECC6D`); Success
  `5922:6565` uses border-success (`#44BBA3`). All use Layer/layer 2.
- Default placeholder and populated text use the component-local Medium 12/20
  style; placeholder is text-helpertext (`#9E9E9E`), populated text is
  text-gray 3 (`#797979`). Title is Medium 12/20 text-gray 3, with Error using
  text-error. Counter is Light 12/18 text-gray 3. Helper is Medium 10/16;
  Error helper uses text-error. Its container adds 4 px top padding.
- Header supports optional 24 px info/search instances; helper supports a 16 px
  icon. Android exposes decorative painter slots and does not substitute a
  different icon. No new icon asset or default icon is bundled.

### Implementation decisions

- Added `AyanTextArea` in `compose.component.textarea`, following the public
  naming used by the selected master baseline. Kept color resolution separate
  from Compose rendering in one focused internal file.
- Value, validation, localized helper/counter strings, length policy, and icon
  selection belong to the consumer. Focus/hover are resolved inside the input.
  Disabled and Read Only override validation styling; Error/Success override
  focus/hover. Read Only retains Compose selection/copy semantics.
- Kept the 180 dp default minimum, with a five-line scrolling Compose editor.
  Large fonts and wrapping header/helper content can increase height. Width is
  constrained by the caller rather than fixed to Figma's 383 px specimen.
- Applied the verified local 20 sp line height without changing shared typography.
  Dark resolves existing theme roles; no independent Dark master was verified.
- Added a gallery destination with editable, Error, Success, Read Only, and
  Disabled samples, localized English/Persian resources, and Light/Dark RTL /
  narrow large-font Compose previews. No business/domain layer, dependency,
  build-version change, or automated screenshot/UI test suite was introduced.

### Verification

- [x] Both Debug assemblies and both Debug lint tasks passed; app assembly also
  ran `checkDebugAarMetadata`. Library lint: zero errors and six existing
  dependency-version warnings. Team pins were preserved.
- [x] All 58 library unit tests passed, including eight new independent scenarios for
  default/hover/focus, semantic feedback priority, disabled/read-only precedence,
  and Dark theme role resolution.
- [x] Installed and ran Debug on a separate Pixel 10 Pro XL emulator, Android 16,
  API 36, 480 dpi. The connected physical device was not modified.
- [x] Entered eight lines through keyboard input. The complete value was retained,
  the editor scrolled, and its surface remained 540 px / 180 dp high. A shorter
  two-line input updated the sample counter to `22/100`.
- [x] A Read Only edit attempt retained its value. Selected all Read Only text
  with the keyboard, copied it, and pasted into the editable field; the resulting
  Persian multiline value matched the source exactly. The Disabled input exposed
  `enabled=false` and no focus in the accessibility hierarchy.
- [x] Inspected Light English and Dark Persian RTL screenshots. Label/body
  alignment and the counter followed logical start/end. Checked the localized
  labels and editable/disabled nodes in the accessibility hierarchy. TalkBack's
  spoken output and physical pointer hover were not tested.
- [x] Set the emulator to 320 dp width and 180% font scale. The editable surface
  grew from 180 dp to approximately 249 dp; Persian text, helpers, and the long
  Read Only label wrapped without overlap. Restored font scale, display size,
  app locale, and Light appearance, then stopped the emulator started for this task.
- [x] Reread all scoped changes, checked XML resource names/duplicates and new
  Kotlin whitespace/final newlines, and ran `git diff --check`. No formatter is
  configured in this baseline. No commits, pushes, or Merge Requests were created.

Source comparison is based on live Light Properties and the Error export Preview,
not a pixel-identical audit of all variants. Default/error geometry and theme
roles have direct evidence; Read Only/Disabled content and uninspected interaction
combinations use documented Android behavior. Independent Dark source parity,
exact glyph/raster identity, and every optional icon configuration remain outside
that evidence.


### Dark color audit completion · 2026-12-13

Closed the Text Area Dark color verification gap through the semantic-token chain,
without requiring an independent Dark component master. Inspected the active
[Design System Colors section](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=7803-45645)
and its Design system / Dark A swatches. All 18 consumed roles match the project:
Layer level2; Text gray3, helperText, disabled, onDisabled, primary, error, success;
Border gray1, gray2, disabled, primary, error, success; Icon gray1, disabled, error,
success. Performed 36 targeted Text Area binding checks and 86 rendered color-region
checks across 11 Dark specimens. All passed. Font identity remains a separate item.

### Structure and recomposition review · 2026-12-13

Reviewed Text Area against the existing Button/FAB entry point, appearance,
content, debug specimen, and Preview conventions. Kept the public signature and
caller-owned value, status, localized labels, and counter policy unchanged.

- Extracted header/editor decoration, supporting text, typography, and the public
  validation enum into focused files. The entry point now coordinates interaction
  observation, the controlled Compose editor, and accessibility semantics.
- Centralized state precedence before resolving colors. Disabled precedes Read Only,
  validation precedes focus/hover, and focus precedes hover. No business rules or
  additional observable state were introduced.
- Remembered appearance by theme/availability/validation/interaction inputs, without
  keying it to the typed value. Remembered styles by their actual typography and
  color inputs; absent placeholders/counters do not allocate their styles.
- Passed only the colors required by the header, label, body, and helper. Kept each
  sample's editable value inside its own composable to limit invalidation scope.
  No derivedStateOf, state holder, generic factory, new dependency, or build pin was
  needed. The existing public parameter order is retained for caller compatibility.
- Separated Activity hosting from the debug specimen. Synthetic focus/hover events
  now have matching exit events when the effect is cancelled or its state changes.
- Added eight static empty/populated specimen Preview cases in Light LTR, Light RTL,
  and Dark RTL, plus library-only previews without icons, with a long localized
  label and narrow/large-font RTL. Usage previews explicitly select the dark UI
  configuration. Focus/hover are verified in the runtime specimen.
- Added eight independent AAA regression tests for inactive-state precedence and
  verified Dark roles. TextAreaAppearanceTest now has 16 cases; all 66 library unit
  tests pass. Expectations use inspected color values, not the resolver itself.

Verification: both Debug assemblies and both Debug lint tasks passed; lint reported
zero errors (six library warnings and four sample warnings). A temporary Gradle
init script generated Compose compiler reports without changing build files.
TextAreaAppearance is stable, and the public renderer, header, label, body, helper,
and sample entry points are restartable/skippable. Painter parameters retain their
compiler-reported instability; no false stability annotation or wrapper was added.
This establishes skipping eligibility, not measured frame-time or recomposition counts.

Installed the final Debug APK and compared all 11 Light and 11 Dark specimens with
the pre-refactor captures. Nineteen field/helper crops were pixel-identical; three
Dark differences were restricted to the native cursor rectangle from the baseline's
real-focus state. No layout, text, icon, or role-color regression was observed.
Real focus and multiline editing passed with one exposed editor. Temporary emulator
font/display settings were restored. Preview sources compiled; the IDE Preview
renderer and runtime profiling were not exercised. No UI/screenshot test suite or
benchmark infrastructure was added. Reread the scoped changes and passed
`git diff --check`. No commits, pushes, or branch changes were made.


### Text Area documentation · 2026-12-13

Added [the standalone Text Area guide](docs/TEXT_AREA.md) using the component
usage/visual-guide pattern: controlled input and validation examples, the public
parameter contract, state and accessibility rules, geometry, semantic Dark color
provenance, Preview entry points, debug intent extras, source responsibilities,
and verification commands. Shortened the README section to guide links and added
the Text Area files to its sample source guide. Restored the package-layout
section targeted by the existing architecture reference.

Added native-size component/helper crops for English LTR and Persian RTL in Light
and Dark. Each screenshot stacks empty Default above populated Error. English
captures came from the installed final Debug APK; Persian captures reuse the
verified final-refactor runtime images from the same date and configuration.
Display settings were restored after capture. Checked screenshot content,
Markdown file/anchor/image references, API and intent names against source, and
`git diff --check`. This follow-up changed documentation/images only; build/test
results remain those recorded in the structure review above.

## Text Area worktree integration · 2026-12-14

Transferred the uncommitted Text Area work from `feature/mj/text-area` at
`0e6aad8` into the existing `feature/mj/button` checkout at `6f18499`.
The source worktree remains unchanged. Resolved shared-file conflicts while
retaining Text/Number/Plate fields, their resources and gallery entry points.
Adapted the transferred theme/button references to the current renamed APIs;
the Text Area component API and behavior remain those from its source worktree.
Preserved its guide, screenshots, previews, tests and dated verification history.
The condensed README retains its current structure and links to the Text Area
guide, with the source package inventory integrated alongside existing components.

Verification: Debug assembly and lint for both modules passed, all 96 library
unit tests passed, and `git diff --check` passed. Checked that pre-existing string
resource entries were retained and the source worktree's diff was unchanged.
No emulator was running during this transfer, so no new runtime/Figma parity
claim is made. Existing runtime evidence above belongs to the source iteration.
No branch change, commit, push or source-worktree cleanup was performed.

## Text Area API naming · 2026-12-14

Renamed `AyanTextArea`, `AyanTextAreaValidation` and the library preview to
`TextArea`, `TextAreaValidation` and `TextAreaPreview`. Updated matching filenames,
imports, sample calls, existing tests and the usage guide. The change only removes
the component prefix; theme hosting, rendering and interaction logic are retained.

Verification: both Debug assemblies and lint tasks passed; all 96 library unit
tests passed. Prefix-normalized source comparison confirmed unchanged component
logic. `git diff --check` passed. No commit or push was performed.

## Text Area gallery controls · 2026-12-14

Added interactive Light/Dark and English LTR/Persian RTL controls to the Debug
Text Area Activity. Added host widths of 320 dp, 383 dp and full available width;
these are constrained sample widths, not new component size variants. Text Area
retains its existing minimum 180 dp surface and font-scaling behavior. Intent
extras remain initial values. Selections and specimen edits use saveable state;
changing appearance, language or width retains edited text. Static previews
retain their prior layout without controls.

Verification: sample Debug assembly/lint and all 96 library unit tests passed.
On the API 37 emulator, changing all appearance/direction/width options retained
`RetainedText`. Measured editor widths were 954 px for the constrained design
sample, 840 px for 320 dp, and 954 px for available full width. Inspected Light
LTR and Dark RTL captures. `git diff --check` passed. No commit or push was made.

## Text Area preview coverage · 2026-12-14

Expanded the app usage and state previews to all four Light/Dark and LTR/RTL
combinations. The static state provider now includes empty and populated Default,
Error, Success, Read Only and Disabled cases. Added constrained host previews
showing actual 320 dp and 383 dp content widths, full width, and Dark RTL at
180% font scale. Library previews also cover both appearances in both directions.
Hover/focus remain runtime interaction checks rather than static state claims.

Verification: Debug assembly and lint for both modules passed, and
`git diff --check` passed. Preview declarations compile; the Android Studio
Preview renderer was not exercised. Production component behavior was unchanged;
no unit tests were added or rerun for these preview-only changes.

## Component-local Text Area previews · 2026-12-14

Moved the five library previews into the main `TextArea.kt` file beside the
component. Moved their localized strings from Debug-only resources into the
main strings resources so Release also resolves the preview declarations.
Removed the separate library preview file and updated the guide link. Sample
usage/state/width previews remain supplemental. Recorded the user's convention
in AGENTS.md: every component keeps its previews in its own main Kotlin file.

Verification: library Debug/Release assembly, sample Debug assembly, both Debug
lint tasks, and `git diff --check` passed. The IDE Preview renderer was not used.

## Text Area preview layout direction · 2026-12-14

The Persian preview translated resources but retained an LTR Compose layout in
the user's IDE capture. The component-local preview now explicitly provides
`LocalLayoutDirection` from its localized Android configuration. This scopes
RTL/LTR to the preview host and preserves the component's caller-owned direction.
Library Debug/Release and sample Debug assembly, library Debug lint, and
`git diff --check` passed. The IDE Preview renderer was not exercised here.

## Input minimum-height contract · 2026-12-14

Recorded the user's rule that input heights such as 40/48/56 dp are minimums,
not fixed heights. Applies to text, number, plate and multiline inputs, including
labels, values and supporting text at larger system font scales. Hosts must allow
the measured component to grow. Decorative icons may retain their geometry.

Source inspection confirms Text/Number fields use `heightIn(min = size.height)`
and a floating-label layout that includes measured text height. Plate rows use a
content-based minimum plus intrinsic measurement. Text Area uses a 180 dp surface
minimum and a font-aware scrollable editor viewport. No production code change
was needed for this contract clarification. Documentation and `git diff --check`
were checked; no new runtime verification was performed.

## Single-line Text Area title · 2026-12-14

The Text Area title now stays on one line and ellipsizes when its available width
is exceeded, as requested. The accessible name retains the full label. Body and
helper text remain multiline. Updated the API/layout documentation and marked
the earlier wrapping-title scaling capture as historical.

Verification: Debug sample assembly, both Debug lint tasks, all 100 library unit
tests, and `git diff --check` passed. On the API 37 emulator, inspected long titles
at 320 dp content width and 200% system font in English LTR and Persian RTL:
titles stayed single-line without colliding with the counter or body. Restored
the font scale and removed the temporary runtime host afterward.

### Text Area length limit — 2026-12-14

- Replace the caller-formatted `counter` argument with nullable `maxLength`.
- Generate the counter internally and reject oversized typing/paste edits; retain caller-owned validation.
- Cover unlimited input, exact limits, paste, replacement, deletion, zero, invalid limits, Unicode and recovery from externally supplied over-limit values with unit tests.
- Verification: 114 unit tests passed; emulator typing stopped at 100, additional input was rejected, deletion/retyping worked, and the counter showed 100/100. Oversized paste is covered by a unit test.

### Text Area status naming — 2026-12-14

- Rename `TextAreaValidation` to `TextAreaStatus`, including its file, consumers, tests and API documentation.
- Preserve the `validation` parameter, enum entries and behavior.

### Text Area status parameter — 2026-12-14

- Rename the Text Area `validation` parameter to `status` across the component, internal helpers, sample calls, tests and API documentation.
- Preserve status defaults, appearance precedence and accessibility behavior.

### Internal Text Area interactions — 2026-12-14

- Remove the public `interactionSource` parameter and remember the shared focus/hover source inside TextArea.
- Use real focus requests in the Focused gallery specimen; Hovered now requires a pointer over the editor instead of injecting synthetic interactions.

### Text Area color naming — 2026-12-14

- Rename TextAreaAppearance and its file to TextAreaColors, resolveTextAreaAppearance to resolveTextAreaColors, and component/decoration/test variables to colors.
- Rename the regression suite to TextAreaColorsTest and update the documentation links and test command.
- Preserve all color tokens, state precedence and rendering behavior.

### Measured Text Area body growth — 2026-12-14

- Replace the fontScale-multiplied fixed editor height with heightIn(min = 116.dp).
- Let actual value/placeholder layout determine body growth; preserve the 180 dp minimum surface.
- Verified seven emulator cases at width 320 dp: English short/eight-line text at font scales 1.0 and 2.0, Persian RTL short/eight-line text and multiline placeholder at 2.0.
- At 2.0, English short/eight-line surfaces measured 526/1061 px and Persian 528/1065 px. All helper and following-content bounds remained below the editor. Inspected both long-text screenshots; all eight lines were visible.
- Library Debug/Release, app Debug, 114 unit tests, library/app lint and diff checks passed. Removed the temporary audit activity and restored emulator font settings.
- Live multiline typing at font scale 2.0 also grew the surface from 526 to 1061 px. Reinstalled the final sample without the temporary audit host.
