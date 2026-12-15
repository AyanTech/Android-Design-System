# Modal design audit

Date: 2026-12-15. Review only; no implementation changes.

## Evidence and limits

Inspected the signed-in Chrome Figma canvas and ordinary Properties panel,
without Dev Mode or MCP design data. Compared the current Modal sources, sample
body/footer renderers, theme tokens and existing Persian Light device screenshot.
The screenshot predates the current source: its cyan Close differs from the
current `icon.black` tint. It is reference evidence, not a fresh runtime result.
No build or device tests were rerun. `git diff --check` passed.

Sources:

- [Modal title instance](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=3496-28290)
- [Title text](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=2760-13412)
- [Size specification](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=3523-24386)
- [Size table](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=3502-26038)
- [Interaction guidance](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=3502-26030)
- [Horizontal scrolling footer](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=2806-13885)

## Findings

### Blocker: size-specific height limits are absent

The size table specifies maximum heights of 100%, 72%, 84%, 90%, and 96% for
Extra Small through Extra Large. `ModalSurface` only sets width and a uniform
16 dp outer margin. Long content can use the available dialog height regardless
of size. Establish the intended viewport basis with design, then implement the
accepted height policy. The table also says no outer margin for sizes above
Extra Small, unlike the uniform code margin; retain safe window constraints.

### Suggestion: footer shadow is an approximation

The scrolling footer specifies a 1 px inner top border, Border Gray 3, and
`Top outer 1`: X=0, Y=-1, blur=8, spread=0, #121212 at 8%. The code draws an
8 dp linear gradient and a line inside the footer. Gradient falloff does not
reproduce a blurred drop shadow. Padding 16/16/24/16 and the border role agree
for Extra Small. Exact dark-mode appearance remains unverified.

### Suggestion: sample coverage does not establish body parity

The library's content slot supports composition; separate business-specific
body APIs are unnecessary. However, the sample does not reproduce all specimens:

| Body | Figma specimen | Current sample / contract |
| --- | --- | --- |
| Short Text | 360 wide; top 4, bottom 16, sides 16, gap 8 | Base padding/gap agree for Extra Small; label differs |
| Long Text | 376 wide; top 4, bottom 16, right 16, left 8, gap 8; left scrollbar in RTL | Internal scrolling exists; code reserves extra 8 at logical end; exact scroll track geometry/bindings not audited |
| Question | 336 wide; same base padding as Short Text | Custom text is supported; different specimen width needs clarification |
| Text with illustration | 384 wide; top 4, bottom 32, sides 16, gap 8 | Sample adds 16 bottom to base 16, matching total bottom; asset is a labeled placeholder |
| Image | 384 wide; top 4, bottom 16, sides 16, gap 8; two image placeholders | Sample uses one 300 dp labeled rectangle; does not reproduce two-image layout |
| Form | 384 wide; top 4, bottom 16, sides 16, gap 16; subtitle and three fields | Sample has subtitle and two fields; caller composes gap 16 inside the base slot |
| Card | 384 wide; top 4, bottom 16, sides 16, gap 16; subtitle and three raised navigation cards | Sample has one Filled/Outlined toggle button; card presentation differs |

Body nodes: Short Text `3492:28085`, Long Text `3492:28087`, Question
`3492:28083`, Text with illustration `3492:28086`, Image `3492:28081`,
Form `3492:28082`, Card `3492:28084`.

### Question: title omission also removes Close

`title = null` removes the whole header and Close. With no footer and both
dismissal policies disabled, the component has no user dismissal path unless
the caller adds one in its body. The design asks for clear dismissal. Decide
whether Close must be independently configurable or document a caller rule
for intentionally non-dismissible dialogs.

### Suggestion: retain accessibility while reviewing header geometry

The title specimen is 32 px including 8 bottom padding; its content row is 24.
The current Material IconButton uses a 48 dp touch target, making that header
56 dp. This also increases the title/Close spacing footprint. Preserve at least
48 dp interaction targets; review the visible alignment with design rather than
reducing the target to the specimen size. Close uses a locally authored rounded
stroke path; exact path parity with Figma has not been established.

## Questions for the designer

1. **Question — conflicting widths:** specification prose says Extra Small=328
   and Medium=640; the same document's table says 360 and 560. Current code
   follows the prose. The standalone composed Modal is 360. Which is canonical?
2. **Question — body widths:** Question=336, Short Text=360, Long Text=376,
   and Image/Illustration/Form/Card=384. Are these unconstrained authoring
   specimens intended to stretch, or distinct modal widths? The parent should
   define the final width consistently.
3. **Question — height basis and margins:** do table percentages refer to the
   usable window after system bars/IME? Is Extra Small's 100% subject to its
   16 px margin? The table needs an explicit rule before exact implementation.
4. **Question — radius contract:** the prose says radius varies by product,
   while the component uses Large and the code uses global `Radius.large=12`.
   Does the existing theme meet the intended brand override contract?
5. **Question — mobile Close target:** the visible 24 px icon has no demonstrated
   48 px hit region in the inspected header. Confirm the accessibility treatment.

These are ambiguities, not confirmed designer mistakes. The 360 mobile bottom
sheet width is explicitly separate in the prose and must not silently replace
the centered modal width.

## Confirmed agreements and remaining verification

- Title: IRANSansXVF Bold 700, 16/24, zero tracking, Text Gray 1. Code uses
  `text8Bold` with the same metrics/weight and semantic text role. Actual sample
  font equivalence remains a shared typography issue.
- Extra Small base padding and body gap agree. Larger-size 32 dp horizontal
  padding follows the written specification.
- Layer 2 surface, 12 dp Large radius, 24 dp top space and 36% dim agree with
  the recorded component evidence and current sources.
- Optional title/icon/footer, internal body scrolling, horizontal/vertical
  action composition, secondary actions and timer content are represented.
- The current horizontal sample composes Primary first, placing it on the right
  in RTL; the inspected Figma footer places Primary on the left. Confirm intended
  localized action order before changing it. Vertical Primary-first agrees.
- Dark bindings, precise scrollbar tokens/path metrics, timer typography,
  all footer inner-layer spacings, and exact Close vector need further targeted
  inspection. Fresh device comparison, large fonts and expanded-size verification
  remain open. This audit does not certify complete visual parity.
