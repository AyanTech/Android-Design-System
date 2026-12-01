# AGENTS.md — Ayan Mobile Engineering Instructions

Consolidated on 2026-11-07 from the five supplied team documents. Place this file at the repository root. It is a self-contained working policy; source examples do not need to be copied into implementation.

## 0. Scope, precedence, and source coverage

Follow the user's requested scope and applicable repository instructions. Receiving this file does not authorize a rewrite, build migration, Git operation, release, or publication. Work sequentially as one agent unless the user explicitly requests delegation. Discover project-specific identities and contracts; do not assume every project is Khalafi Plus.

**MUST/MUST NOT** are requirements. **SHOULD/SHOULD NOT** are defaults whose deliberate exceptions require a documented reason and trade-offs. Generic clean-code advice does not waive explicit architecture, security, compatibility, or migration requirements.

The Android migration rules in sections 1–17 retain the detailed requirements of `Agents-doc.md`. Sections 18–21 integrate the remaining build, Git, quality, documentation, and cross-platform requirements. These source documents contain incompatible instructions; apply the following explicit reconciliation instead of combining incompatible designs.

| Conflict | Effective rule |
|---|---|
| `architecture.md` puts DTOs/repository interfaces in Domain and forbids Domain → Data; `Agents-doc.md` explicitly supersedes this older design | For the Android Generator migration, use UI → Domain → Data. Data owns wire DTOs and generated remote repository contracts/implementations. Domain owns use cases, mappers, helpers, and framework-independent UI models. Do not add Domain facade repositories. |
| Generic architecture examples handwrite repositories and show Compose | Android migration remote repositories/data sources are generated, and UI remains XML/Fragments. Examples demonstrate responsibilities, not permission to replace the mandated stack. |
| `Agents-doc.md` preserves signing; `AyanAndroidProjectPolicies.md` requires a committed fake key | Ordinary refactors preserve signing. A selected build/signing migration adopts section 18 for local/non-production builds while retaining protected production identity and sources. Never edit protected legacy modules to implement it. If necessary scope is protected, report that concrete blocker. |
| Git conventions prohibit signing keys; build policy requires `fake-signing.jks` | The documented public fake key is the sole signing-key exception when that policy is adopted. Real keys and credentials remain prohibited. |
| Git conventions describe branches/commits/MRs; agent policy prohibits autonomous Git writes | Read-only Git inspection is allowed. Create/switch branches, commit, push, merge, or delete branches only when requested. Apply section 19 conventions to authorized operations. |
| Build examples use aggregate tasks; migration policy requires only the default flavor | Discover equivalent module-qualified default-flavor tasks. Preserve and statically audit every flavor; do not run all-flavor aggregate tasks unless requested. |
| Generic quality guide mentions UI testing; agent policy excludes unsolicited UI suites | Use unit and controlled integration tests plus required manual comparison. Add/run automated UI instrumentation or screenshot suites only when explicitly requested. |
| General mobile guide includes iOS and alternative observation frameworks | Apply shared principles to iOS where in scope; use section 21 for its separate architecture. Do not apply Android plugins, KSP, Koin, or Fragment rules to Swift. Examples do not authorize an observation-framework migration. |

Version numbers below are supplied project pins, not independently verified compatibility or latest-version claims. Prove dependency resolution and actual build/KSP behavior in the repository before relying on them. Do not silently substitute versions.

### Coverage map

| Supplied document | Integrated coverage |
|---|---|
| `Agents-doc.md` | Sections 1–17: scope protection, complete audit/plan, generated architecture, build foundation, transport, nullability, use cases, Kotlin style, screens, sizing, accessibility, numeral inputs, navigation/payments/storage, performance, parity, tests, completion. |
| `AyanAndroidProjectPolicies.md` | Sections 4 and 18: exact toolchain, Kotlin DSL, catalog, built-in Kotlin/KSP, fake/production signing, ignore rules, migration order, verification. |
| `AyanGitConvention.md` | Section 19: branch types/bases/names, Conventional Commits, branch lifecycle, MR approval and merge constraints. |
| `CodeQuality.md` | Sections 8, 14, 16, 20: smells, patterns, all SOLID principles, AAA/testing levels, README/API/ADR documentation, author/reviewer duties, security, review severity, definition of done. |
| `architecture.md` | Sections 3, 7, 9 and 21: layer responsibilities, state ownership, feature organization, DTO-to-UI mapping, focused helpers, Android precedence and iOS dependency inversion. |

For a new conflict not resolved here, use available repository evidence and explicit user decisions. Ask only if a material correctness decision remains blocked; continue independent authorized work.

## 1. Preserve the product and protect the legacy app

The goal is a maintainable implementation of the same application. Functionality, visual design, backend contracts, persistence, supported variants, and integrations must remain unchanged except for explicit user decisions. Architecture cleanup is not permission to redesign screens, simplify workflows, remove features, or invent business rules.

- Treat the legacy application and reference SDK source/artifacts as read-only. Do not edit their code, resources, build files, configuration, or tests. Do not modify a separate SDK repository without explicit authorization.
- Implement the replacement in the authorized target modules. It must not depend on the legacy app at runtime, import its `R`/`BuildConfig`, or borrow its source directories through Gradle source sets.
- Preserve unrelated work and the current branch. Do not commit, push, or merge. Do not publish artifacts or reset app data as part of a refactor.
- Work as one agent, sequentially. Delegate only when the user explicitly requests it.
- For formatting-only changes, skip device and emulator installs, app launches, manual UI comparisons, screenshots and automated UI checks unless the user explicitly requests them. This includes indentation, line wrapping, equivalent braces, local symbol renames and extracting identical key literals when behavior, rendering and contract values are preserved. Review the diff and run the relevant local formatting or compile checks. Mark device and UI checklist entries “N/A — formatting only.”
- For implementation/refactor work beyond formatting, install and run both the legacy and rewritten applications and manually compare UI, navigation and functionality throughout the work. Device/emulator installation and manual comparison are required parts of verification; do not ask for separate permission for these ordinary comparison steps. Automated UI tests are not required: do not add or run Espresso, UI Automator, screenshot-test or other UI instrumentation suites unless explicitly requested. Use only the default product flavor unless the user explicitly requests another. Use controlled fixtures/test accounts and do not make real payments or unauthorized production mutations. Leave device connectivity unchanged, restore temporary display settings, and do not clear user data.
- Preserve the signed-in comparison accounts; do not log out merely to reset a test journey. Test logout only when it is explicitly part of the selected verification scope, with a controlled account and a recovery path.
- Separate discovery/planning from implementation. Complete the audit and written migration plan first; do not implement the whole migration from its initial prompt. Start coding only when the user requests an implementation task from that plan.
- Complete the selected task through implementation, tests, runtime comparison, review and checklist updates. A scaffold or enabled button is not task completion. Stop at the selected task boundary and report the next ready task; do not automatically start the rest of the migration.
- Ask only for information that cannot be established from available evidence and materially blocks correctness. Continue independent work within the selected task while a specific item is blocked; do not use a blocker as permission to start an unselected task.

The required SDP/SSP migration, scalable layouts, nullable response handling, and Persian numeral support are explicit requirements of this policy. Preserve the ordinary design while applying them; document their exact differences from legacy. Do not claim identical rendering at every width after replacing width-dependent dimensions with a fixed baseline.

## 2. Audit first and create a migration plan before coding

Every migration must have a persistent Markdown plan with an ordered task list and checkboxes. For a single active project migration, create or continue root `PLAN.md`. For a distinct migration when that file already tracks other work, create `plans/<migration-name>.md` and link it from root `PLAN.md`; do not overwrite unrelated plans or completed evidence. References to `PLAN.md` below include this linked active migration plan.

The first phase is discovery and planning only. Before changing implementation code or build configuration, inspect **all code and functionality in the migration scope**, including the legacy app, existing replacement code, shared modules and relevant consumed SDK behavior. For a full application rewrite this means the whole application, not a sample feature. Inventory every feature, screen, entry point, API, business rule, persistence contract, integration and variant configuration, including indirect and unused capabilities with an explicit disposition. Trace complete workflows and dependencies, compare existing implementations, and identify architecture, correctness, visual, accessibility, performance and memory issues.

Do not treat filename searches, a partial source scan or a generic task list as a completed audit. Read relevant implementations and callers, record source evidence, run applicable baseline checks and inspect available default-flavor runtime behavior. Audit all variant configurations statically; runtime/build verification still uses the default flavor. Mark unavailable evidence and blockers explicitly rather than guessing. Planning may update documentation and collect baseline evidence; it must not slip implementation edits into the audit phase.

After the audit, write the complete migration plan, present its path, summarize findings and identify the first ready task. **End the planning phase without starting implementation.** The user's subsequent request to implement a task or continue is the instruction to proceed; do not ask for another confirmation of that same instruction. By default, a continuation executes the next ready task only. A request naming a specific set of tasks authorizes that set, executed one by one; it does not authorize every remaining task.

Record these values in root `PLAN.md`; discover them from the repository rather than copying Khalafi Plus identities:

| Project profile | Required evidence |
|-----------------|-------------------|
| Protected legacy modules and SDK references | Paths, consumed coordinates/versions, matching source revision when available |
| Authorized replacement scope | Target UI, Data, Domain and shared infrastructure modules |
| Identity and variants | Package roots, namespace, application IDs, dimensions/flavors, build types, SDK levels, version identity |
| Build and checks | Wrapper, catalog, JDK, CI tasks, actual default debug/test/lint task names |
| Runtime comparison | Legacy and target default-flavor APKs, installation identities, devices/emulators, matching fixtures/accounts and display settings |
| Configuration | Hosts, environment selectors, configuration precedence, manifest entries, source-set overlays |
| Persistence and payment | Keys/schemas, session ownership, callback contracts, source-defined recovery and continuation |
| Locale and navigation | Allowed/default/saved language, RTL, exported entry points, Back/Up and gesture behavior |
| Dimension baseline | Consumed SDP/SSP artifacts and exact `sw420dp` resource table |

Read applicable `AGENTS.md`, READMEs, `PLAN.md`, CI, manifests, build scripts, tests, and available team standards, including `architecture.md`, `AyanAndroidProjectPolicies.md`, `CodeQuality.md`, and `AyanGitConvention.md` wherever the repository keeps them; discover historical aliases if the repository uses different filenames. This policy's explicit Domain-to-Data direction, generated transport ownership, protected legacy app, and preserved signing identity supersede incompatible older examples. Do not copy the older Domain-owned DTO/repository-contract design into the Android migration. Preserve signing during ordinary refactors; section 18 defines the separate shared-fake-signing build migration.

Record `git status` and relevant baseline test/build results before behavior or build changes. Documentation-only work needs document/link/diff checks, not application builds. Use `rg` and `rg --files` for discovery. Check ignored documentation paths so reusable deliverables are not silently lost from the reviewable change set.

Read complete function bodies and trace callers. Include SDK-created sheets, abstract screen owners, callbacks, workers, services, receivers, providers, startup, authentication, permissions, ads, push, version checks, analytics, payment, storage, and business logic without network calls.

Maintain linked inventories sized to the requested scope:

| Inventory | Trace required |
|-----------|----------------|
| API | Legacy symbol/callers → purpose → host/method/path → request/response/envelope → auth/error/cache/retry → generated category/method → tests/disposition |
| Business action | Source rules → use-case interface/implementation → repositories/helpers/mappers → output model → tests/disposition |
| Screen and workflow | Entry points → XML/resources → Fragment/ViewModel → actions → route/results → restoration/side effects → legacy comparison |
| Configuration and variants | Source/default/override → target owner/consumer → affected variants → manifest/resources/dependencies/signing → verification |

Inventory unused SDK capabilities separately; their existence does not authorize adding new screens or Home tiles. Use `pending`, `in progress`, `implemented/unverified`, `verified`, `blocked`, and `excluded with evidence`. State what was verified: source parity, controlled behavior, or device rendering. Code existence is not runtime acceptance.

### Required plan and task checklist

The plan must include the project profile, complete audit/inventory links, protected scope, baseline results, findings and risks, explicit authorized behavior changes, task dependencies, and an ordered master checklist with stable task IDs. Each task must describe a coherent, independently reviewable feature/workflow or foundation change and its acceptance checks. Link every inventory item to a task or an evidence-backed exclusion; do not leave discovered functionality outside the plan.

Use this structure, replacing placeholders with actual repository findings before presenting the plan:

```markdown
# <Project> migration plan

Current phase: audit and planning
Active task: none
Next ready task: T01

## Audit and baseline

- [ ] Inspect all code and functionality in the migration scope.
- [ ] Complete linked API, business-action, screen and configuration inventories.
- [ ] Record legacy/default-flavor baseline, risks and verification gaps.
- [ ] Map every inventory item to an implementation task or justified exclusion.

## Ordered implementation tasks

- [ ] T01 — <Concrete foundation or workflow task>
- [ ] T02 — <Next concrete task>

## T01 — <Concrete task title>

Status: pending
Depends on: <task IDs or none>
Purpose and expected behavior: <specific result>
Source evidence: <legacy/target paths, symbols and inventory rows>
Affected scope: <modules/files; protected boundaries>

- [ ] Implement the listed behavior and architecture changes.
- [ ] Add/update meaningful AAA unit tests and applicable controlled integration tests.
- [ ] Run the affected tests and default-flavor build/lint checks.
- [ ] Install and manually compare affected legacy/replacement journeys where applicable; no automated UI tests required.
- [ ] Verify relevant performance, memory and accessibility behavior.
- [ ] Review the diff and update documentation/inventories.

Acceptance criteria: <observable behavior and task-specific checks>
Evidence: <actual commands, outcomes, comparisons and artifact paths>
Blockers/unverified checks: <specific gaps or none>
Next ready task: <ID>
```

At each implementation prompt, read the current plan and repository state, select only the authorized task, check its prerequisites and mark it `in progress` before edits. Execute its checklist one item at a time. **Immediately update each checkbox after completing and verifying that item**, with concise evidence; do not postpone all updates until the migration ends. Keep failed, blocked or unverified acceptance items unchecked with a reason. Check the master task only when all required work and acceptance checks are satisfied; use `implemented/unverified` when code exists but required verification is missing.

If inspection reveals missing work or a changed dependency, update the plan before proceeding and keep changes within the selected task's scope. Preserve task IDs and completed evidence across prompts. On completion or interruption, save the current status, completed and remaining items, exact checks/results, blockers and next ready task so another prompt can resume without restarting the audit or guessing progress. Do not claim the full migration is complete when only one task is done.

## 3. Enforce the architecture and feature packages

```text
Fragment / BottomSheet -> its screen ViewModel
                      -> Domain use-case interface and implementation
                      -> Data generated repository
                      -> generated RemoteDataSource -> Ayan Networking v2

Source dependencies: UI -> Domain -> Data
Composition root only: UI may also depend on Data for Koin/configuration
```

Use real Gradle modules. Data must not depend on Domain. Do not add Domain repository interfaces or facade repositories merely to hide the chosen dependency direction. UI must not call repositories, HTTP clients, databases, preference stores, or business SDK APIs directly.

Use the two Ayan SDKs, **Generator** and **Networking**, for the network stack. Generator creates the remote access classes, RemoteDataSources and Repositories at compile time from annotated DTO descriptors; those generated classes use Networking's network client for HTTP execution. Inspect the consumed artifacts and KSP output for the exact generated surface. Do not handwrite a parallel network client, RemoteDataSource or Repository, and do not describe runtime HTTP execution itself as compile-time generation.

For the remote API layer, handwritten Data feature code consists of annotated API descriptors and wire DTOs. Data has no business rules, DTO-to-UI mappers, use cases, or presentation models. Necessary SDK client configuration, DI, and source-required local storage/SDK integration remain isolated infrastructure responsibilities in Data; they are not permission to handwrite remote repositories.

Use **Koin** for dependency injection throughout the replacement. Bind generated Data dependencies, Domain use-case interfaces to their named implementation classes, and screen ViewModels in their owning DI modules. Assemble them at the application composition root with deliberate lifetimes. Use constructor injection in business code, not Koin lookups or another DI framework.

Initialize Koin once in the target Application and inspect early-starting providers/workers/receivers for initialization ordering. Share the intended session/client graph, qualify different hosts/configurations/dispatchers, and give ViewModels lifecycle-aware owners and SavedStateHandle inputs. Never register screen ViewModels as application singletons. Close scoped dependencies with their owners and verify interface resolution, not just concrete-class construction.

Domain owns all business decisions, use-case interfaces and named implementation classes, pure mappers, immutable framework-independent UI models, and focused reusable business helpers. UI owns Android rendering, lifecycle, keyboard, permission/activity-result mechanics, and navigation execution.

```text
data/.../feature/<feature>/dto/
data/.../configuration/
data/.../local/                         # only source-required persistence
data/.../integration/                   # only required SDK/platform data mechanics
data/.../di/

domain/.../feature/<feature>/usecase/<Action>UseCase.kt
domain/.../feature/<feature>/usecase/impl/<Action>UseCaseImpl.kt
domain/.../feature/<feature>/mapper/
domain/.../feature/<feature>/uimodel/
domain/.../feature/<feature>/helper/
domain/.../di/

<target>/.../ui/<feature>/fragments/
<target>/.../ui/<feature>/bottomsheets/
<target>/.../ui/<feature>/dialogs/
<target>/.../ui/<feature>/adapters/
<target>/.../ui/<feature>/viewholders/
<target>/.../ui/<feature>/               # ViewModel, ViewState, effects
<target>/.../ui/navigation/
<target>/.../ui/di/
```

Every handwritten implementation of an interface belongs in the corresponding `impl` subpackage and its own file, including use cases. If a mapper/helper needs an interface, apply the same rule; do not invent an interface for every pure function or value class. Generated packages are processor-owned exceptions: never relocate generated files to satisfy a handwritten-code convention.

Do not introduce Domain `handler`/`handler/impl` packages, handlers, coordinators or arbitrary workflow managers. Pishkhan has exactly two explicitly required shared Domain action contracts, `InquiryServiceWorkflow` and `InquiryServiceResultWorkflow`, defined in [SERVICE_WORKFLOWS.md](SERVICE_WORKFLOWS.md). These are the only workflow-name exceptions; other business functionality and service-specific rules belong in meaningful use cases. Migrate existing business handlers in the rewritten scope into the responsible use cases and remove unused bindings/classes after tracing consumers. Pure mappers/helpers remain focused collaborators, not alternate workflow owners.

### Required rewrite review when relocating legacy code

Moving functionality from legacy modules into `data`, `domain` and `pishkhan` MUST include a responsibility, correctness and performance review. Do not copy legacy classes unchanged merely to make the new module compile. Apply this review to each selected migration task without expanding into unrelated features or modifying protected legacy modules.

| Responsibility found in legacy code | Required target owner |
|---|---|
| Wire DTOs, annotated endpoint descriptors and generated remote access | `data`; preserve Generator/Networking ownership and backend contracts |
| Required local persistence, SDK data mechanics and client configuration | Isolated `data` infrastructure; no business decisions or UI state |
| Validation, eligibility, calculations, business branching, DTO-to-UI mapping and multi-step business actions | Meaningful `domain` use cases and focused pure mappers/helpers |
| Screen state, loading/error presentation state, request-job ownership, duplicate-submit protection and calling use cases in response to user actions | The screen's `pishkhan` ViewModel; business decisions still belong in Domain |
| ViewBinding, rendering, listeners, keyboard, lifecycle/platform callbacks and executing navigation | `pishkhan` Fragment/Activity or focused UI component |

For every migrated workflow:

1. Trace the complete legacy action and its callers, inputs, side effects, failure paths and lifecycle. Identify which logic belongs in a use case, which belongs in a ViewModel and which must remain in the view. Record the destination owners in the task inventory.
2. Rewrite around those responsibilities using UI → Domain → Data, generated transport, constructor injection/Koin and lifecycle-owned screen state. Do not move an oversized Fragment into an oversized ViewModel, introduce forwarding-only use cases, or let UI call repositories directly.
3. Inspect and fix performance issues within the selected workflow: blocking I/O or expensive CPU work on Main, repeated requests or collectors, unnecessary polling/rendering/allocation, redundant mapping, unbounded work and retained views/listeners/receivers. Keep I/O and CPU work on appropriate dispatchers at the responsible layer; preserve cancellation, request ordering and mutation semantics. Do not add speculative caches or concurrency that changes freshness or behavior.
4. Apply the agreed rewrite conventions in section 8: short focused methods/scopes; block-bodied named functions with explicit returns and meaningful intermediate variables; explicit `.invoke()` for function-valued dependencies; duration units preserving actual timing; constructors/properties/lifecycle/helpers/cleanup ordering; imported short type names; supported APIs instead of copied deprecation suppressions; and reformatting after edits. Use type-prefixed `lower_snake_case` view IDs (`img_`, `txt_`, `btn_`, etc.), update all binding/reference consumers, consolidate values by resource type, and inline exact fixed `dp`/`sp` dimensions.
5. Preserve observable behavior, wire/persistence contracts and visual design except for authorized fixes. Document intentional differences such as system haptics or responsiveness changes; do not silently translate a performance cleanup into a business-rule change.
6. Verify moved business logic with meaningful use-case tests and screen behavior with ViewModel tests where applicable. Run affected default-flavor checks and manually compare the migrated journey. For performance fixes, record the original issue and relevant before/after evidence (for example, request count, frame timing, allocations or retained owners). If execution is blocked, record what remains unverified rather than claiming an improvement was measured.

Migration acceptance requires correct responsibility ownership, resolution of identified in-scope performance problems, adherence to rewrite conventions and recorded verification. File relocation or compilation alone is insufficient.

### Pishkhan inquiry and result architecture

All migrated Pishkhan services MUST reuse `InquiryServiceWorkflow` and `InquiryServiceResultWorkflow` for common service progression and result behavior. Service-specific business logic stays in use cases and pure mappers; service-specific screen state, jobs and effects stay in ViewModels. The two workflows are Domain actions with one suspending operator `invoke` returning Kotlin `Result`, named interface/implementation files and constructor/Koin injection; their exact names are the exception to the usual UseCase suffix. They do not replace generated transport or own Android UI/state. Follow [SERVICE_WORKFLOWS.md](SERVICE_WORKFLOWS.md) for the authoritative ownership, package, transition and adoption rules.

Reusable UI components and common presentation behavior MUST live in the target `:design-system` module. Create `BaseInquiryResultFragment` in the target UI for common result rendering and view-lifecycle logic; each concrete result retains its own ViewModel. The base must not call APIs, parse DTOs, decide service/payment rules or retain response objects for navigation. Design-system components must not depend on application resources, Domain/Data or generated networking. This is common UI reuse, not permission to copy the business-owning legacy BaseResultFragment.

For EACH result implementation, compare ALL reachable screens, data and UI against the installed production app on the USB device, including child/detail/receipt screens and dialogs, empty/error/content states, actions and Back/Up. Use matched permitted inputs/account and display settings; preserve production installation/data/sign-in and run the target separately. Record paired evidence per result and leave unmatched/unavailable checks unverified. Another legacy emulator or source review does not satisfy this specific reference requirement.

The explicit loading exception is mandatory: navigate immediately from the list/source using minimal identifiers; show loading in the destination result Fragment and request its data through that Fragment's own ViewModel → shared workflow/service use case → generated repository. Never fetch the destination result in the source/list and pass the object, and never interpret this rule as permission for direct networking in the Fragment. The result owns failure/retry/refresh. Compare the remaining data/UI behavior and document this timing difference separately, alongside already approved cross-cutting exceptions. See [the active history/result plan](plans/transaction-history-results.md).

## 4. Preserve and verify the build foundation

Use the committed wrapper, Kotlin DSL, centralized version catalog, explicit coroutine dependencies, Kotlin serialization, and Koin. The adopted Ayan migration baseline is:

| Component | Pin |
|-----------|-----|
| JDK and JVM target | `17` |
| Gradle | `9.6.0` |
| AGP | `9.3.0` |
| Kotlin | `2.4.0` |
| KSP | `2.3.9` |
| Generator annotation and processor | `com.github.AyanTech:Generator:2.0.5` |
| Networking | `com.github.AyanTech:Networking:2.0.7` |
| Koin BOM | `4.1.1` |

These are explicit migration pins, not claims about latest releases. A focused task does not authorize unrelated upgrades. For a full migration adopting this baseline, prove resolution and toolchain compatibility before scaling. If the repository has an explicitly approved different baseline, record it; do not silently change versions to make compilation pass. Verify the selected artifacts against reference source. Historical README snippets are not proof of current signatures or capabilities.

Use AGP built-in Kotlin in Android modules and `kotlin { compilerOptions { ... } }`; avoid duplicate Kotlin Android plugin application. Keep Kotlin/KSP classpath pinning consistent with the catalog. Prove actual processor loading: the recorded Generator KSP API `2.3.10` versus project KSP `2.3.9` difference needs a real KSP run, not an assumed compatibility claim.

Use an included **`build-logic` build and focused convention plugins** to keep Gradle Kotlin DSL files small, readable and reusable. Reuse existing build logic when suitable. Extract repeated Android application/library defaults, compiler settings, test/lint setup, flavor configuration and signing-source wiring into cohesive plugins where shared behavior warrants it. Keep each module script declarative: applied plugins, module-specific identity, necessary overrides and explicit dependencies. Do not create a plugin for every line or hide unrelated settings in one giant plugin.

Keep dependency/plugin versions in the centralized catalog and make them available consistently to build logic without maintaining a second version list. Use typed configuration and extension points for real module differences; avoid duplicated configuration, broad cross-project mutation, evaluation-order tricks and heavy work during configuration. Convention plugins must preserve variant behavior, signing sources and configuration precedence. Apply new conventions to authorized target modules without editing protected legacy build files. Verify plugin loading and the default-flavor build after each coherent build-logic change.

Preserve every enabled variant, dimension order, SDK level, source-set overlay, host selector, application/version identity, callback scheme/host, provider authority, `BuildConfig` field, resource value, placeholder, asset, font, seed database, desugaring, packaging, shrinking, and variant dependency. Pass configuration into libraries; Data must not import application `BuildConfig`.

During an ordinary refactor, preserve signing configuration and credential sources. Only a selected build/signing migration applies the shared fake-key policy in section 18; never replace production signing identity. Do not commit secrets or upload mappings/publish artifacts during local verification. Remove superseded dependencies/files only inside the authorized scope after proving no consumers remain. Shared catalog entries still used by legacy must remain.

When replacing legacy UI/network infrastructure, audit target dependencies for `whygoogle` and `shadowalker*`, including transitives, bundled binaries, manifest initializers and XML custom views. Replace required behavior with narrow local/AndroidX implementations; do not retain a renamed legacy framework or blindly exclude classes an SDK still uses. Verify the default-flavor resolved graph and inspect other flavor declarations statically. Record an upstream blocker where safe removal requires an SDK change.

## 5. Generate Data transport and preserve wire contracts

- Use Generator through catalog aliases for both `implementation` and `ksp`, with matching versions, plus Networking v2. Use the project's configured Google, Maven Central, and JitPack repositories. Do not substitute the old shadowalker transport.
- Use `com.alirezabdn.generator.AyanAPI` with explicit `endpoint`, `methodImplName`, and cohesive PascalCase `separationCategory`. Avoid a catch-all category or mechanical category per endpoint. Check generated-name collisions across modules.
- Keep one canonical Data endpoint/address catalog, referenced by compile-time constants in annotations. Backend URLs and endpoint matching must not appear in UI. Map typed service kinds to local icons in UI.
- Each descriptor has at most one nested `*RequestBody` and one nested `*ResponseModel`. Use `kotlinx.serialization.Serializable`, camelCase properties and exact `@SerialName` wire names throughout nested DTOs. Do not use Gson annotations for these DTOs.
- Run affected KSP and inspect actual generated output before writing consumers. Generator owns remote interface/implementation/mock and repository interface/implementation/mock. Never handwrite, copy into `src`, edit, or commit these generated types.
- Verify actual method signatures and result types. The user-approved Generator 2.0.5 / Networking 2.0.7 baseline generates suspending methods returning Kotlin `Result<T>`. Do not reintroduce removed `AyanAPIResult`/`ApiCallStatus` types or rely on older Flow examples.
- Prove at least one full generated HTTP path against a controlled local server before extending endpoint coverage. Preserve method, URL joining, Identity/Parameters envelope, authentication, locale, timeout, cache/retry rules, precision and formats. Do not double-wrap an envelope.
- Configure application-owned clients, with token callbacks that read the current token. Preserve the actual authorization format; never assume a `Bearer` prefix. Disable sensitive request/body logging.

Treat SDK limitations as evidence to verify. The recorded Networking baseline has POST generation and limitations around applying custom headers/path/no-proxy options. Do not promise unsupported methods, uploads, headers, redirects, or cancellation behavior based on configuration setters alone. Record the required SDK fix if an endpoint cannot be represented. A narrowly justified transport compatibility adapter must not become a handwritten repository/data-source stack or contain business rules.

For application-owned typed JSON serialization, provide one explicitly configured `Json` through Koin and constructor injection, including `ignoreUnknownKeys = true` for forward-compatible object decoding. Avoid scattered default `Json.decodeFromString` calls or inconsistent local configurations. Preserve encoding defaults, null behavior, encryption payloads and source-required escaping, including nested JSON stored as a String. Unknown extra fields may be ignored; malformed JSON, wrong types and missing action-critical data remain failures. Networking owns its internal serializer; do not claim app configuration changes SDK behavior unless its API actually accepts that configuration. Test additional nested fields and exact contract-sensitive output.

## 6. Make response fields nullable and validate contextually

Every response DTO property, including properties of nested response objects, must be nullable with a null default: `T? = null`. Omitted and explicit-null values must reach Domain. Preserve the outgoing request contract: do not make required request fields optional merely because responses are nullable. Preserve list element nullability according to the wire contract. An internal wrapper for a root-array serializer is not a field in a backend object.

```kotlin
@Serializable
data class PaymentResponseModel(
    @SerialName("PaymentKey") val paymentKey: String? = null,
    @SerialName("Amount") val amountRials: Long? = null,
    @SerialName("Details") val details: PaymentDetailsDto? = null,
)

@Serializable
data class PaymentDetailsDto(
    @SerialName("Description") val description: String? = null,
)
```
# Kotlin conventions for feature rewrites

Apply these conventions to handwritten Kotlin in `:data`, `:domain`, `:design-system` and `:target`, including tests.

- Give each `if` and `else` branch braces and an indented body, including single-statement guards.
- Expand listener, coroutine and lifecycle callback bodies onto separate lines. Keep the existing lifecycle owner and collection state.
- Keep explicit lambda parameters and the arrow beside the opening brace. Start the body on the next line.
- Name the primary screen ViewModel property `viewModel`, including abstract declarations and overrides. When a screen observes additional ViewModels, give those properties names that identify their roles.
- Define field keys once in the module that owns the contract. Use the same constant when constructing and reading a field map. Preserve exact spelling and case. Contract tests can assert literal wire keys independently.

## Verifying a formatting-only change

For formatting-only changes, skip device and emulator installs, app launches, manual UI comparisons, screenshots and automated UI checks unless the user explicitly requests them. This includes indentation, line wrapping, equivalent braces, local symbol renames and extracting identical key literals when behavior, rendering and contract values are preserved. Review the diff and run the relevant local formatting or compile checks. Mark device and UI checklist entries “N/A — formatting only.”

## Fragment rendering and collection

```kotlin
private val viewModel: PaperBillFormViewModel by viewModel()

// In onViewCreated
binding.header.imgBack.setOnClickListener {
    findNavController().popBackStack()
}

viewLifecycleOwner.lifecycleScope.launch {
    viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
        viewModel.state.collect(::render)
    }
}

// In render
if (binding.edtBill.text.toString() != state.bill) {
    binding.edtBill.setText(state.bill)
}
```

## Mapping rows and reading fields

```kotlin
val rows = state.content?.items.orEmpty().map { item ->
    AutoPayAdapter.Row(item, state.loading || item.id in state.busyIds)
}

val national = fields[Constant.Keys.NATIONAL_CODE]
```


This illustrates nullability and naming only; derive real fields and numeric types from each endpoint. Preserve decimal precision, units, identifiers, and date formats.

- Validate required data in the use case/mapping boundary for the operation being performed. Missing payment keys, routing names, mutation IDs, or necessary financial inputs must produce an explicit failure before a side effect.
- Keep optional presentation data absent. Hide missing rows/sections; never turn unknown money into zero, unknown status into failure/success, or unknown yes/no into a negative assertion.
- Do not overvalidate. A browser redirect is required for browser payment, not wallet payment. A paid record may be displayed without a certificate ID, with the certificate action unavailable.
- Do not fabricate tokens, amounts, IDs, completed payments, or empty collections without an endpoint-defined empty contract. Do not use `!!`, blanket `orEmpty()`, or default objects to conceal missing required information.
- Wrong JSON types and malformed JSON remain errors. Do not introduce global coercion or catch programming errors/cancellation to produce an apparently valid model.

For the Ayan envelope, service success is `Status.Code == "G00000"`; classify status independently of payload usability. A failure status remains failure with or without Parameters. Successful null/absent Parameters must not automatically cause an API failure sheet: acknowledge known commands, map documented empty collections, and return an explicit missing-data outcome when continuation needs a payload.

Verify what the selected Networking artifact actually exposes. The recorded 2.0.6 fix preserves failed-status descriptions and cancellation, but successful null Parameters still needs endpoint-aware handling. Normalize only a proven outcome using information the SDK supplies. If status information is lost, document the SDK gap; never infer success from a generic error or invent a payload to bypass it.

Call each generated suspending request once and consume its Kotlin `Result<T>`. ViewModels own loading state; do not expect transport LOADING/IDLE emissions. For protected older Flow-based references, collect only one terminal success/error and handle completion without an outcome explicitly. Preserve `failureMessage`, server codes/descriptions and authentication classification. Keep displayed content when loading ends. Rethrow `CancellationException` and check activity where an SDK may swallow cancellation. Do not automatically retry mutations or uncertain payments.

## 7. Give each use case one meaningful action

Pishkhan's two explicitly named workflow actions follow [SERVICE_WORKFLOWS.md](SERVICE_WORKFLOWS.md); only their suffix/package differs from the use-case convention below. Their implementations still have one public suspend operator action and meaningful behavior tests.

For every business action, create separate `<Action>UseCase.kt`, `<Action>UseCaseImpl.kt`, and `<Action>UseCaseImplTest.kt`. The interface and its named implementation MUST expose exactly one public `suspend operator fun invoke(...): Result<T>`, using Kotlin's standard `Result`. Write `override suspend operator fun invoke` explicitly in the implementation. Additional implementation methods MUST be private. This applies to every use case, including local/session/lock/theme/analytics actions, not only network-backed actions. Do not create custom success/failure wrappers such as `AuthResult` or `Outcome`; carry necessary domain error metadata in exceptions supplied to `Result.failure`. Return `Result.success(Unit)` for successful commands. Propagate `CancellationException` instead of wrapping it as an ordinary failure; never use blanket `runCatching` to swallow cancellation or fatal errors. Pure helpers can remain synchronous; pure use cases still follow the suspend/operator convention.

```kotlin
interface PreparePaymentUseCase {
    suspend operator fun invoke(input: PaymentInput): Result<PaymentPreparation>
}
```

This is an interface shape, not an instruction to invent payment types or rules. Implementations belong in `usecase/impl`, tests in the matching test feature package, and Koin binds the interface to the named class. Do not hide production implementations in DI lambdas.

Each action must have a concrete purpose: validate input, normalize identifiers, derive a request, enforce eligibility, calculate, sort/filter, map a response to a usable model, orchestrate a source-defined operation, or decide a business transition. It must not be a middleman that merely calls another class with unchanged arguments and returns its result.

- Describe its business responsibility in one sentence and test that responsibility. Do not invent validation or redundant calls to make a forwarding wrapper look meaningful.
- Keep variants of the same operation cohesive. Do not add separate interfaces/classes solely to forward different fixed arguments to another use case. Consolidate genuinely related small operations through explicit typed inputs to the single `invoke`; do not add multiple public methods, generic string commands, unrelated action bundles or a large workflow manager. Keep theme/appearance outside authentication, including its model, use case and storage ownership.
- Move all business decisions out of Fragments, ViewModels, adapters, and Data into use cases. Focused pure Domain helpers and mappers may implement reusable parts under use-case ownership.
- A use case may constructor-inject one or several other use cases to perform a meaningful business action: validate prerequisites, sequence dependent operations, combine their outcomes or decide the next business step. Keep that orchestration in its implementation, with private methods where useful. A wrapper that only forwards to another use case is forbidden. Do not add Domain handlers, coordinators, additional workflow managers, cyclic actions, or ViewModel-to-ViewModel dependencies. The two Pishkhan workflows follow [the explicit shared-workflow contract](SERVICE_WORKFLOWS.md); their service use cases must not call back into their caller workflow.
- Constructor-inject generated Data repositories only when needed, plus focused helpers/mappers and explicit time/locale/dispatcher inputs. Do not use service-locator lookups inside business classes or call HTTP/data sources directly.
- Keep the public workflow readable. Extract private steps at changes of responsibility, such as validation, request preparation, execution, and mapping. Do not expose internal steps as additional public actions or inline everything into a giant `invoke`.

Mappers convert DTOs into immutable framework-independent UI models. They perform pure transformations without Context, resources, navigation, I/O, or hidden time/locale reads. Use cases own endpoint-specific required-data decisions and invoke the mappers. Public outputs expose business outcomes/models, never raw envelopes or SDK loading states.

## 8. Use readable Kotlin and focused reuse

Apply the [Kotlin feature rewrite conventions](docs/kotlin-feature-rewrites.md) for screen ViewModel names, field keys and multiline callbacks.

Follow [Kotlin coding conventions](https://kotlinlang.org/docs/coding-conventions.html) with the stricter project rules below. These are mandatory for every future handwritten Kotlin/Kotlin DSL code change, including new features, fixes, refactors and tests—not only migration work. Apply them consistently to Fragments, Activities, ViewModels, use-case interfaces/implementations, mappers, helpers, adapters, ViewHolders, DI bindings, Data infrastructure, test fixtures and test methods within the authorized scope. Protected legacy and generated sources remain excluded; this formatting policy does not authorize edits to them.

- Every `if` and `else` body MUST use braces, including early returns and expression-style conditionals; retain readable `else if` chains. Every loop body and `when` branch body MUST also use braces. Expand these bodies, `try`/`catch`/`finally`, callbacks and initializers into readable multiline blocks.
- MUST use four spaces per indentation level, never tabs. Use normal spaces around operators and before opening block braces. Do not insert empty lines immediately after an opening brace or before a closing brace merely to expand a block. Remove trailing whitespace and end each file with a newline.
- One executable statement per line. No semicolon-separated statements or unnecessary trailing semicolons. Keep semicolons required by syntax, such as the separator after enum entries with members.
- Keep non-empty block bodies multiline, including lambdas, callbacks, DI bindings, accessors and functions. Put lambda parameters and `->` on the opening-brace line, for example `collect { state ->`, with the body on subsequent indented lines. Wrap long parameter lists only when needed by the formatter. Put the closing brace on its own line (a required trailing comma, parenthesis or chaining operator may follow). Braces inside string literals, interpolation text and comments are not formatting targets. Apply this to rewritten Kotlin production/tests and Kotlin DSL within the authorized scope; never reformat protected legacy or generated sources. Avoid deep nesting, chained scope functions that conceal ownership, and unrelated boolean mode parameters.
- MUST use multiline block bodies for named Kotlin functions in rewritten production and test code, with explicit `return` for returned values; do not use expression-bodied methods (`fun ... = ...`). Extract compound lookups, fallback values and calculations into meaningful local variables before returning the result. For function-valued dependencies such as `nowMillis`, use explicit `.invoke()` calls. Preserve evaluation order, fallback behavior, units and call count during this refactor.

```kotlin
fun canResend(): Boolean {
    val resendDeadline = savedState.get<Long>(AuthStateKeys.RESEND_DEADLINE) ?: Long.MAX_VALUE
    return resendDeadline <= nowMillis.invoke()
}
```

- Prefer immutable values, explicit boundary types, meaningful names, and units such as `amountRials`, `timeoutMillis`, `parent`, `viewHolder`, and `position`. Avoid vague `data`, `p`, `h`, `Manager`, and `CommonUtils` names.
- Split long methods, constructors and initializers into cohesive private functions. Do not impose an arbitrary line limit or create trivial wrappers that obscure an obvious expression.
- During rewrites from `app` into new modules, keep lifecycle methods, coroutine collectors and scope-function lambdas short and focused. Extract input setup, click listeners, state rendering, navigation and timer updates into named private methods when responsibilities accumulate. Keep coroutine launch/collection lifecycle ownership and cancellation unchanged; extraction must not create detached scopes or retain view bindings. Review all touched screens for the same issue, not only the reported line.
- Use explicit Kotlin `Duration` units for coroutine delays/timeouts instead of bare numeric arguments. For example, replace `delay(250)` with `delay(250.milliseconds)` and import `kotlin.time.Duration.Companion.milliseconds`. Preserve the original duration: the numeric delay overload uses milliseconds; `250.microseconds` is a different, 1,000-times-shorter duration and is only appropriate when microseconds are explicitly intended.
- Remove unused code only after tracing consumers. Address warnings and deprecated APIs with supported alternatives compatible with the preserved minSdk. Do not blanket-suppress findings.
- During rewrites, inspect every `@Suppress("DEPRECATION")` and deprecated call. Replace it with a supported platform or AndroidX API available in the resolved dependencies; do not copy the suppression, hide the call in another helper, or raise minSdk merely to silence a warning. Check older-API behavior and document any intentional UX difference. For interaction feedback such as an incorrect PIN, prefer `ViewCompat.performHapticFeedback(view, HapticFeedbackConstantsCompat.REJECT)` over deprecated raw vibrator calls; system-defined haptics differ from a fixed-duration vibration and respect user settings. If exact required behavior has no supported replacement, document the concrete compatibility constraint instead of silently dropping it or adding a broad suppression.

Required style:

```kotlin
if (paymentKey.isNullOrBlank()) {
    return Result.failure(MissingPaymentKeyException())
}

val request = prepareRequest(paymentKey)
val result = executeRequest(request)
return mapResult(result)
```

The names above illustrate formatting; use Kotlin `Result<T>` with the project's actual models and exception types. Never compress an action and return onto one line, or write `myObject.doThis(); myOtherObject.test()`.

Required callback formatting, even for a single statement:

```kotlin
binding.header.btnBack.setOnClickListener {
    findNavController().popBackStack()
}
binding.inputName.doAfterTextChanged { text ->
    if (!rendering) {
        viewModel.updateName(text.toString())
    }
}
```

### Formatting acceptance for every code change

- Write compliant code from the first edit. Do not copy compact legacy formatting into new code or retain it in a modified function, callback, initializer or test. Bring the entire modified body into compliance without expanding into unrelated files.
- Reformat changed Kotlin/Kotlin DSL files, then explicitly inspect the diff for single-line non-empty bodies, missing braces, semicolon-separated statements, expression-bodied named functions and incorrect indentation. IDE formatting and successful compilation alone do not establish compliance.
- Preserve behavior while formatting: evaluation order, return values and labels, inferred return types, cancellation, timing, string contents and comments. When converting an expression-bodied function, retain its actual return type and use an explicit `return` where needed; do not accidentally convert a value-returning function into `Unit`.
- Run `git diff --check` and the checks appropriate to the selected task. Fix formatting violations before reporting completion. Documentation-only edits require document/diff checks, not application builds. Record any concrete verification blocker instead of claiming checks passed.

Apply KISS, DRY, YAGNI, Open/Closed, and SOLID together:

- Keep one clear responsibility per class and one owner for each business rule.
- Extract demonstrated duplication into a focused helper, mapper, use case, or binding component in the correct layer. Keep feature-specific code with its feature; move only truly shared behavior to shared packages.
- Prefer composition and small interfaces. Keep implementations substitutable, contracts narrow, and dependencies explicit. Follow the mandated UI → Domain → Data module direction while injecting the generated repository contracts.
- Extend real variation points without repeating business rules; do not build speculative frameworks, registries, strategies, or inheritance hierarchies for hypothetical features.
- Do not merge unrelated behaviors just because their code looks similar. A universal Utils/Manager object is not a reuse strategy.

### Class and file member order

MUST use the following order in rewritten modules, including future migrations from `app`:

1. Constructors: primary constructor in the class declaration; secondary constructors first in the body when present.
2. Constants/companion declarations, followed by instance properties and initialization blocks. Keep related properties together and preserve initialization dependencies and side-effect ordering; do not blindly reorder executable initializers for appearance.
3. Lifecycle setup callbacks in execution order: `onAttach`, `onCreate`, `onCreateView`, `onViewCreated`, `onViewStateRestored`, `onStart`, `onResume` (only those applicable to the class).
4. Other public/override actions, followed by focused private helpers. Group helpers by responsibility and caller flow rather than alphabetically.
5. Cleanup callbacks last, in lifecycle order: `onPause`, `onStop`, `onDestroyView`, `onDestroy`, `onDetach`, or ViewModel `onCleared`. Put explicit resource cleanup methods such as `cancel`/`close` at the end for non-lifecycle classes.

Do not add unused lifecycle overrides just to fill the sequence. Keep annotations and documentation attached to their declarations. In test classes, place properties and setup first, tests/helpers next, and teardown last. In files containing top-level functions, place constants first, public entry points next and related private helpers last. Reordering must preserve method bodies, visibility, lifecycle ownership and behavior; verify initializer dependencies separately.

### Naming conventions

- Use `UpperCamelCase` for classes/interfaces and matching Kotlin filenames, `lowerCamelCase` for functions/properties/parameters, lowercase package segments, and `UPPER_SNAKE_CASE` for constants. Use `lower_snake_case` for Android resource names while preserving established resource contracts.
- Name functions with a specific action and object: `normalizePhoneNumber`, `calculateTotalRials`, `loadInvoice`. Name models for what they represent and use cases for the single business action. Avoid `process`, `handle`, `execute` or `doWork` when the name can express the actual job; required `invoke` keeps its operator name.
- Name booleans as readable predicates such as `isLoading`, `hasSelection` and `canSubmit`. Avoid double negatives and flags that switch between unrelated behaviors. Prefer a meaningful enum/sealed type when there are distinct states or operations.
- Include units or domain meaning where ambiguity matters: `timeoutMillis`, `amountRials`, `invoiceId`, `selectedBillIds`. Avoid generic `value`, `result2`, `temp`, unexplained abbreviations, redundant type prefixes and misleading singular/plural names.
- Extract reusable contract strings into purpose-specific named constant files in their owning layer, such as analytics events/parameters, preference keys, navigation arguments and DI qualifiers. Reuse those constants at production call sites; do not create a catch-all Constants object or constants for every empty/default value. Keep independent literal expectations in contract tests so accidental constant changes fail tests.
- Keep vocabulary consistent across DTO mappings, use cases, UI models and tests. Preserve exact wire names with `@SerialName`; do not rename a backend contract to match Kotlin style.
- Keep public names stable unless the task includes the rename. Update all authorized consumers, DI, tests and documentation together; never edit protected legacy consumers as incidental cleanup.

### Android XML resource organization

- Declare fragment enter/exit/popEnter/popExit animations on navigation XML actions for every route, including authentication, startup routing and bottom tabs. Call action IDs from Kotlin; do not repeat animation `navOptions` at call sites or add a `fragmentAnimations()` helper. Keep stack clearing, single-top and state restoration options on the corresponding XML actions, preserving route arguments and Back behavior. The initial NavHost destination is not an action transition.

- MUST keep string values in `strings.xml`, color values in `colors.xml`, reusable view styles in `styles.xml`, and application themes in `themes.xml` within the appropriate source set and qualifier directory.
- MUST NOT create feature-specific values files such as `auth_strings.xml`, `auth_resources.xml`, `lock_resources.xml`, or `navigation_resources.xml`. Consolidate their entries by resource type, preserving names, content, attributes, locale/night overrides and source-set precedence. Color selectors remain in `res/color`.
- MUST write fixed dimensions directly at their XML usage sites: for example, `android:layout_marginTop="24dp"` instead of `@dimen/margin_24`. Do not create `<dimen name="margin_24">24dp</dimen>` or equivalent fixed-value aliases. Apply this to layouts, styles and drawables; resolve existing alias chains before removing declarations and update every consumer.
- Preserve exact numeric values and units when inlining dimensions: geometry uses `dp`, text uses `sp`, and fractional sw420 conversion values must not be rounded. Preserve legitimate qualifier-specific behavior. Apply cleanup only within the authorized replacement scope; protected legacy resources remain unchanged.

### Whitespace and source formatting

- MUST write new and edited code in the user-approved style demonstrated by the existing formatted code in `data`, `domain` and `pishkhan`. Preserve that style when changing behavior; do not restore the superseded rule that placed lambda parameters on a separate line after `{`.
- MUST reformat the changed code after every code edit, before continuing to the next change, and check formatting again before reporting completion. Use the existing Android Studio/IntelliJ formatter and project code-style settings when available. If the formatter cannot be run, manually format the changed ranges to match surrounding user-formatted code and report that limitation; do not claim an automated formatting pass. Do not introduce a competing formatter or reformat unrelated files.
- Match the existing XML attribute layout and ordering, with wrapped attributes on separate indented lines, and preserve readable indentation in JSON resources. Formatting must not change resource values, text, wire payloads or behavior.
- Use four spaces for Kotlin indentation, no tabs or trailing whitespace, and one final newline. Follow the repository's existing formatter and `.editorconfig` for compatible rules; do not introduce a competing formatting toolchain.
- Put spaces around binary operators, after commas and after control-flow keywords. Do not insert spaces inside ordinary parentheses or use padded columns to align unrelated assignments.
- Use a single blank line between declarations and between meaningful logical steps. Avoid multiple empty lines, wall-of-code methods and blank lines between every simple statement. Separate annotations and declarations according to the existing Kotlin formatter.
- Wrap long declarations/calls at logical boundaries with one argument per line when needed, consistent indentation and supported trailing commas. Follow the repository's line-length convention rather than forcing unreadable expressions onto one line.
- Remove unused imports and use explicit imports consistent with repository conventions. MUST import types and use their short names in declarations and method bodies: use `import android.os.Build` with `Build.VERSION.SDK_INT`, not `android.os.Build.VERSION.SDK_INT`; similarly use `LayoutInflater` and `AlertDialog` through imports. Do not use wildcard imports. Import types/functions at the top rather than scattering fully qualified names through Kotlin bodies; use explicit import aliases for genuine name collisions. XML custom-view class names are a separate contract. Do not combine executable statements with semicolons or compress control flow, even in tests.
- Keep formatting changes inside the rewritten scope and review them separately from behavior changes where practical. Do not reformat legacy files or generated output.

### Code smells to audit and fix

Audit these during discovery, while implementing each selected task, and during its final review. Fix the cause and preserve behavior; do not merely rename or relocate the same problem. Record findings outside the selected task in the migration plan instead of expanding the task silently.

| Code smell | Required response |
|------------|-------------------|
| Long method or mixed abstraction levels | Extract cohesive private steps named for their responsibility; keep the public action easy to follow. |
| God class, oversized ViewModel or utility monolith | Separate responsibilities; move business actions into focused use cases and pure transformations into mappers/helpers. |
| Duplicate rules or repeated condition chains | Give the rule one owner and reuse it; avoid merging superficially similar code with different contracts. |
| Forwarding-only use case or speculative abstraction | Remove the empty indirection or integrate it into a meaningful action; add abstractions only for demonstrated needs. |
| Deep nesting, repeated guards or boolean complexity | Use clear guard clauses, named predicates and explicit states while keeping all control-flow braces. |
| Long parameter list, data clumps or unrelated flags | Introduce a cohesive typed input when it models a real concept; do not pass a giant context object or map of arbitrary values. |
| Primitive obsession and magic values | Use meaningful domain types/constants for units, states and identifiers inside business logic; keep Fragment transport arguments primitive/String as required. |
| Feature envy, inappropriate intimacy or long call chains | Move logic to its correct owner, reduce knowledge of another object's internals and inject focused collaborators. |
| Hidden side effects and temporal coupling | Keep renderers/getters/mappers pure, make state changes explicit and represent required operation order in the use case. |
| Global mutable state or duplicated state ownership | Keep one lifecycle-aware owner, expose immutable snapshots and derive values instead of maintaining conflicting copies. |
| Null assertions, unsafe casts or fabricated defaults | Validate at boundaries and represent missing/invalid data explicitly; preserve the nullable response contract. |
| Broad catches, swallowed cancellation or ignored errors | Catch expected failures narrowly, preserve diagnostics and propagate cancellation; never disguise a failure as empty success. |
| Main-thread blocking, duplicate requests or wasteful allocations | Measure the path, remove redundant work, choose the correct dispatcher and preserve one execution per user action. |
| Retained views/callbacks, unbounded caches or missing cleanup | Give resources a bounded owner/lifetime and release them at that boundary; verify repeated navigation and memory behavior. |
| Dead code, commented-out implementations or stale comments | Trace consumers and remove obsolete code/comments. Document observable behavior with descriptive names and meaningful unit tests. Preserve legally required notices. |
| Brittle tests coupled to implementation details | Assert observable behavior with independent expectations; avoid private-method reflection, excessive mocking and assertion-free tests. |

Apply single responsibility, high cohesion, low coupling, encapsulation and least necessary visibility. Prefer `val` and immutable models; avoid exposing mutable collections/state. Keep dependencies explicit and behavior documented by meaningful tests. Clean code should make the correct behavior easier to understand and change, not maximize class count or patterns.

## 9. Preserve screens and give every view class its own file

Use AndroidX Fragments, a small local BaseFragment, View Binding, XML Navigation, and Koin. Preserve required Data Binding in copied layouts. Do not migrate these applications to Compose or redesign their UI as part of the rewrite.

One concrete Fragment, BottomSheet, Dialog, RecyclerView Adapter, or ViewHolder per file. Do not put two Fragments in one file, place a sheet next to its Fragment, or nest adapters/holders inside a screen. Organize them by feature and view type, with filenames matching the class.

Each Fragment or independently owned sheet has exactly one screen ViewModel. The ViewModel receives actions, calls use cases, and owns screen state/effects; it must not perform business decisions or retain Android views, Context, Activity, Fragment, bindings, or another ViewModel.

Prefer one immutable read-only ViewState. Document genuinely independent sections if separate streams are necessary. Use `viewModelScope`, lifecycle-aware collection with `viewLifecycleOwner` and `repeatOnLifecycle`, explicit loading/content/empty/error/retry states, guarded effects, and saved small inputs. Rendering must not trigger requests.

Every data-backed Fragment owns loading through its own screen ViewModel and state. It receives minimal primitive/String arguments, tells its ViewModel to load those inputs, and renders that ViewModel's loading/content/error state. The ViewModel invokes a Domain use case, which uses the generated Data repository. Results and preview screens follow exactly this path; they must not depend on the previous Fragment's loaded DTO/model or ViewModel. Distinguish a new screen entry from rebinding/recollection: guard duplicate work within one active load, but honor entry-specific refresh requirements below instead of a permanent `loadOnce` guard. Static screens do not need artificial API calls.

For every screen that supports swipe-to-refresh, each accepted refresh MUST immediately clear all previously loaded screen data, including displayed items, details and derived selections, show one loading indicator, and request fresh data. Replace the cleared content only with the new response; do not append to or restore stale items, or satisfy the refresh from stale cached results. On failure, stop loading and show the error/retry state with old content still cleared. Preserve only inputs needed to repeat the request, such as route arguments and filters. Clearing screen data does not delete backend records, authentication/session credentials or unrelated persisted user data. Keep duplicate-request protection and reject stale responses. This explicit swipe-refresh rule takes precedence over ordinary content-retention behavior below.

### Shared loading and request-error presentation

For every new or rewritten network-backed Fragment, result screen, dialog and sheet, loading, request error and content MUST be mutually exclusive. Hide all form/list/detail content and its action buttons while loading or showing a request error; do not display an error over retained content or use a loading overlay over visible controls. Keep the screen header and Back/navigation available. Render one shared loading indicator while loading, only the shared error view when the request fails, and content (including successful empty states) after success. Loading takes precedence over a stale error. Aggregate relevant overlapping requests so one completion cannot reveal content while another required request remains active.

Reuse `component_error.xml` and `ui/common/ErrorView.kt` (`renderRequestState` for Domain `RequestFailure`, or `renderScreenState` for an already resolved presentation message). Keep content in a separate `layout_content_state` container, with `progress_loading` and `layout_error` outside it. Do not add per-feature error components, global error dialogs or connectivity polling. Follow [the shared UI guide](pishkhan/src/main/java/ir/ayantech/pishkhan24/ui/common/README.md) for wiring and acceptance checks.

ViewModels own requests, loading and failure state; Domain owns transport-error mapping. Preserve server `Status.Description`, including invalid OTP messages, and distinguish connection failures from validation, timeout, parsing and other failures. Use the localized `internet_error` for connection failures. Do not rely on SDK `Throwable.message` being populated, expose raw diagnostic exceptions, swallow cancellation, or turn request failure into empty success. Field validation remains beside editable inputs rather than hiding the form.

Every error state MUST have a deliberate recovery path. Read retry repeats the relevant read with its original identifiers/filters and duplicate-request guard. For payment, deletion, password/OTP and other mutation failures, restore preserved inputs for an explicit user action; never blindly replay a mutation from the generic retry control. Preserve established auth retry/session-expiry contracts. Hiding content is not permission to discard drafts or credentials; the preceding swipe-refresh rule still requires clearing loaded data for an accepted refresh. Document genuinely independent request sections and their failure ownership.

Verify offline failure, server-description failure, loading/error/content transitions, successful empty data, recovery, duplicate submission and cancellation. Manually check that hidden content cannot be tapped, retry remains accessible, and Back works; follow existing runtime-comparison requirements without adding unsolicited UI suites. Record unavailable runtime evidence explicitly.

Record each form's input lifetime: retain partial edits/focus within its active entry and across appropriate recreation, but clear them on a genuinely new entry where the feature requires that. Do not preserve every form in an application/navigation-global store by default. Khalafi Plus annual-tax inputs explicitly reset after leaving and reopening; other features have their own draft/history rules. Keep error clearing, checkbox/expansion state and history-prefilled fields source-correct.

Clear bindings, view listeners, adapters, callbacks and image targets with their owner lifecycle. Keep row rendering/click dispatch in adapters and screen decisions in ViewModels; reusable decisions belong in use cases. Preserve cursors, focus, validation borders, partial input, selection, keyboard actions, and restoration.

Use `ListAdapter`/`DiffUtil` for changing lists where appropriate. Preserve immutable snapshots, safe `NO_POSITION` handling, and targeted updates. Do not force asynchronous diffing onto editable forms when it resets input. Avoid accumulating TextWatchers, stale captured positions, unnecessary nested adapter recreation, repeated image loads, and unexplained `notifyDataSetChanged()`.

Custom input/view replacements must preserve constructors, default style attributes, theme resolution, padding, height, focus and accessibility behavior. A keyboard helper subclass selecting the wrong style can change the UI even when XML is unchanged. Keep Activity, ViewModel and view-component classes in separate matching files. Rename SDK-prefixed resources/IDs only within the authorized target scope and update includes, styles, bindings, constraints and all consumers together; retain custom widget classes needed for behavior.

## 10. Replace SDP and SSP using the agreed sw420 baseline

This policy adopts the final Khalafi Plus sizing decision: read exact values from the consumed libraries' **`values-sw420dp-v13`** resources. Earlier sw300/sw360 and integer-rounding instructions are superseded for this policy.

For Pishkhan service views, the user approved a width-specific exception on 2026-11-21. Match the installed USB production app at its 360dp width. Use the source sw420dp dimensions at smallest widths of 420dp and above. Keep fixed legacy dimensions and use sp for text. Record paired measurements in the [visual comparison ledger](plans/transaction-history-visual-checks.md).

1. Inventory every SDP/SSP use in layouts, styles, dimension aliases, drawables, Kotlin/Java and variant/qualifier overlays. Resolve aliases to the actual consumed AAR values, including negative/fractional values.
2. Replace spacing, padding, margins, icon sizes and other geometric dimensions with `dp`. Replace text sizes with `sp`, regardless of whether their original alias was named SDP or SSP. Split aliases used for both text and spacing into separate units.
3. Preserve the exact sw420 numeric value; do not strip the suffix, use `_5sdp` as `5dp`, approximate from screen density, or round fractional values to integers. In the consumed Intuit 1.1.1 baseline, `_5sdp` becomes `7dp` and `_12ssp` becomes `16.8sp`. Read the artifact table rather than assuming a universal multiplier.
4. Inline resolved fixed dimensions at their XML usage sites according to section 8; do not retain semantic or numeric dimension aliases for fixed values. Leave the numeric values of unrelated existing fixed sizes unchanged. Preserve legitimate layout qualifiers; do not recreate hundreds of scalable aliases or blindly scale the entire interface.
5. Remove direct SDP/SSP dependencies from target modules after references are gone. Keep legacy dependencies/catalog entries needed by protected consumers. Inspect resolved runtime dependencies and SDK binary/resource references before excluding a transitive dependency.
6. If an SDK still links directly to SDP/SSP resources/classes, document the owner and required SDK change. Do not force-exclude it, add fake resource classes, modify SDK artifacts, or claim total removal. Khalafi Plus encountered a transitive SDP dependency through HamrahAds; verify each project's actual artifact.
7. Check replacement values against the source table, parse changed XML, inspect all source-set overlays, and run affected resource/build/lint checks. Record normal-size visual comparison separately.

Keep a compact conversion record: old reference → source artifact/resource → numeric value → target unit/resource → affected views. This is an intentional sizing migration, not proof of visual identity with every legacy width configuration.

## 11. Respect system font size and display size

**All text sizes must be specified in `sp`, never `ssp`, `sdp`, `dp`, or fixed `px`.** This applies to every target screen, bottom sheet, dialog, row, button, hint, error, badge, toolbar, custom view, XML style/text appearance, dimension alias, qualifier and programmatic text assignment. Audit inherited styles and alias resolution as well as explicit `textSize` attributes.

For programmatic TextViews, use `setTextSize(TypedValue.COMPLEX_UNIT_SP, sizeSp)`. A resource dimension read through `getDimension()` is already converted to pixels; do not pass that result as an sp number and scale it twice. If a low-level drawing API requires pixels, convert an sp-defined value through Android's dimension APIs at the rendering boundary. Do not hardcode pixel text sizes.

Use `sp` for explicit text line height and `dp` for layout geometry. Do not force `fontScale = 1`, override density to simulate a fixed device, cap the user's preferred scale, or convert text to dp. Nonlinear scaling makes manual `fontScale`/`scaledDensity` arithmetic unsuitable. See [Android font scaling guidance](https://developer.android.com/about/versions/14/features#non-linear-font-scaling) and [density guidance](https://developer.android.com/training/multiscreen/screendensities).

Preserve the baseline composition while allowing it to grow:

- Replace text-bearing fixed heights with content sizing and original minimum heights where needed. Constrain text to its own column so wrapping cannot go under an icon, badge, amount, or currency label.
- Allow labels, descriptions, error messages, cards, toolbars, rows and action controls to accommodate larger text. Do not hide essential content with arbitrary maxLines, ellipsizing, or automatic shrinking as a clipping fix.
- Keep fixed image/icon/divider dimensions where their purpose requires them; do not mechanically replace every fixed dimension.
- Provide bounded scrolling for long content and bottom sheets. Keep action buttons reachable at large font/display sizes and with the keyboard open. Preserve each screen's intended fixed toolbar/footer and scroll direction; avoid nested vertical scrollers that fight each other.
- Assign one inset owner for each edge/region. Preserve original content padding, avoid accumulating/double-applied insets, and handle IME and system bars without obscuring final rows or fixed actions. Where content scrolls behind a system bar, keep end padding for reachability.
- Check system-bar colors/icon contrast and cutouts on supported old and modern Android versions. One emulator configuration does not prove cross-version edge-to-edge behavior.
- Preserve accessible focus order, meaningful localized labels and usable touch regions. Do not make a smaller icon imply an unusably small click target.

The required comparison matrix covers normal text and enlarged text (including 180% and 200% where supported), increased system display size separately and combined, narrow and wide available widths, Persian/English and RTL/LTR where supported, long content, keyboard, dialogs/sheets, and system navigation modes. Preserve default appearance; use constrained, source-backed responsive changes instead of redesigning large screens to solve a narrow-screen problem.

Perform source/layout checks, unit-testable measurements and actual device/emulator comparisons using the default flavor. Include the required font/display-size matrix in legacy-versus-replacement checks. If a device, installable legacy artifact or another required capability is unavailable, record the concrete blocker and leave that acceptance unverified while continuing independent work; a passing build or JVM test does not prove that no text clips.

## 12. Accept Persian numbers and normalize every input path

All applicable inputs must accept English, Persian `۰۱۲۳۴۵۶۷۸۹`, Arabic-Indic `٠١٢٣٤٥٦٧٨٩`, and mixed digits. Normalize numeral characters to ASCII `0`–`9` before validation, numeric parsing, identifier comparison, or request construction. Preserve non-digit characters unless the field's existing contract explicitly requires another normalization.

- Inventory ordinary EditTexts, custom inputs, dynamically generated forms, plate components, phone/OTP fields, card fields, wallet amounts, identifiers, search, dialogs and sheets. Include typing, paste, autofill, SMS/OCR, navigation/history restoration, and programmatic values.
- Use one pure, idempotent Domain numeral normalizer. Domain use cases normalize inputs independently of keyboard/UI filtering. UI may reuse the pure helper through a focused input filter to normalize as text arrives; business validation stays in the use case.
- Ensure restrictive key listeners, `android:digits`, and length filters do not discard Persian digits before normalization. Replacing max-length filters must retain the numeral filter. Numeric keyboard selection alone is insufficient.
- Preserve leading zeros in phone numbers, OTPs, card numbers, national IDs and bill IDs. Keep identifiers as strings. Parse money only after normalization with the endpoint's precise units/type; never route financial values through floating-point conversion without a matching contract.
- Preserve cursor, selection, composing spans, deletion, partial edits and existing formatters. Avoid recursive TextWatchers and duplicate submissions.
- Trim whitespace, normalize Arabic/Persian letter variants, or accept separators only where the field/search contract calls for it. Do not globally rewrite free text, passwords, opaque tokens, URLs or signed values. Sensitive numeric fields follow their explicit digit-input contract.
- Keep localized display formatting separate from canonical input/storage/network values. Digit normalization does not authorize changing fonts or display language.

Test all three digit sets, mixed input, empty/partial text, leading zeros, invalid characters, pasted values, repeated normalization, and restored inputs. Example: `۰9١۲` normalizes to `0912`; a phone/OTP validator must see the same canonical value regardless of input source. Verify rejection happens before any repository mutation and completion triggers at most one submit.

Preserve the established input interactions: IME Done dismisses the keyboard without silently submitting an unrelated action; OTP entry focuses the actual editable field and requests a numeric keyboard once the view is ready. Cancel pending focus/keyboard work on view destruction. Where login OTP auto-submit is required, normalize first and submit only when the expected length and validation pass, including paste and SMS delivery. Coalesce automatic completion and Confirm taps into one request; rendering/restoration must not replay submission. Preserve server-defined code length, resend/countdown rules, inline errors and explicit retry after failure.

## 13. Preserve navigation, side effects, payments and storage

Use XML graphs and centralized typed internal route builders with `NavController`. Every Fragment argument must be a minimal primitive or String value, such as a stable ID, query string, number or boolean. Never pass DTOs, UI models, Parcelable/Serializable object graphs, image bytes, tokens or payment-card data. Do not bypass this rule by serializing a large object into a String, or by placing it in a shared ViewModel/global store solely to transfer it between screens. Validate and encode arguments. Keep internal deep links private and preserve only intended exported launcher/payment/push contracts.

Preserve cold/warm intent routing, auth gates and continuation, Back/Up, screen restoration, drawer selection, single-top/popUpTo behavior and one-time results. **A click that opens another Fragment must navigate promptly without waiting for that destination's API response.** The destination renders its loading state immediately and requests its own data through Fragment → ViewModel → use case → generated repository. For example, a preview passes a result ID and opens the result Fragment; the result ViewModel fetches the result and owns its retry/error state.

Keep click callbacks and navigation free of blocking work. Do not fetch the destination's response in an onClick handler or the source ViewModel and navigate only after it returns. Validate already-available inputs locally before navigation. If server prerequisites or a mutation must produce an ID, open an appropriate destination/loading step with the available primitive inputs and let its use case perform that workflow in the correct order. Do not invent IDs, skip auth/business gates or repeat a side effect merely to navigate earlier. Duplicate taps must not create duplicate destinations or requests.

For history detail screens, request fresh data on each genuine entry; refresh history lists when re-entered or returned to from details. Do not cache these responses in result stores or retain a `loadOnce` guard that prevents refresh. Clear the previous entry's result, selected payable rows and stale list content before that refresh, and do not show an old successful result as if the failed refresh succeeded. Preserve only necessary primitive arguments and selection/filter inputs. Guard concurrent duplicate loads and reject late results from a departed entry. This read-refresh rule must never replay a payment, registration or other mutation on recreation. Inquiry-history rows that merely prefill a form must retain that behavior rather than being converted into detail navigation.

Route by stable service identity and typed service kind, not localized labels, display-name similarities or UI URL matching. Compare every Home action's actual behavior: some source actions show a toast, open an external page, or prefill a form instead of opening a new service screen. Keep toolbar titles centered in the intended toolbar bounds and service-only where the source policy requires it. Preserve ripple/touch affordances. Derive drawer selection from the actual destination and clear stale selection on Home, including restored navigation; action-only menu items must not leave a false selected destination.

Map every workflow from user action to completion, cancellation, retry and return. Compare button behavior, toolbar text, terms, selection, error messages, empty states, payment results, history replay, receipt/certificate actions, analytics parameters, ads and permissions with legacy. A clickable charge/payment button is not complete until the correct external action and callback continuation work.

Keep payment amounts/units, invoice/bill correlation, channels, settlement, wallet rules and authentication source-correct. Guard concurrent submissions and consume callbacks/effects once. Never automatically retry uncertain mutations or infer payment success from returning from a browser.

Payment-channel availability comes from backend/domain eligibility, independently of loading state. Render inactive channels disabled and visually distinct from the first bind, reject their clicks, and keep that appearance through recycling/animations. Temporary busy guards prevent duplicate actions but must not overwrite backend availability. Validate routing names/IDs only for the selected action and do not silently select an inactive fallback.

Compare standalone wallet charge and service-payment wallet continuation separately. Preserve their amount initialization/minimum/maximum/step/grouping rules, wallet deficit calculation, selected gateway/wallet identifiers, terms, online redirect versus card-payment handoff, and post-return server balance refresh. Keep errors separate from the selected-channel label. Known zero and unknown balance/amount must remain distinct.

Preserve callback query fields, placeholders, encoding and nested continuation JSON exactly. Do not add private UUIDs or other parameters to a backend callback contract without source support; Khalafi Plus's added `chargeAttempt` broke gateway initiation. A browser-return status is a routing/refresh signal, not independent settlement evidence. Validate scheme/host/arguments, handle missing/unknown status safely, consume repeated navigation effects, and refresh backend-owned state without fabricating credit or automatically resubmitting a charge. Document protocol limits rather than compensating with invented phase locks.

### Back stack after a successful service purchase

After a confirmed successful purchase and navigation to the service result/details Fragment, **Back must return directly to the main Fragment of that same feature**. The user must not revisit wallet, wallet-charge, payment-channel, card-payment, checkout or completed intermediate purchase screens. This is an explicit migration requirement derived from the Khalafi Plus payment correction, even if a legacy flow retained those screens.

```text
During purchase:
... -> Feature main -> Preview / Checkout -> Payment / Wallet -> Service result

Stack when the purchased result is displayed:
... -> Feature main -> Service result

Back from the result:
... -> Feature main
```

- Perform stack cleanup as part of navigating to the purchased result, using the centralized typed route policy and XML navigation graph. Retain the correct feature-main entry, remove completed purchase/intermediate entries above it, and add the result once. Do not merely intercept the result's Back button while leaving payment entries underneath.
- Apply the same resulting stack to system Back, toolbar Back/Up and supported back gestures. Preserve earlier unrelated navigation entries and the feature's required primitive inputs. Do not send the user to application Home when the expected destination is the feature's main Fragment.
- Cover every successful service-purchase channel: direct wallet payment, a wallet charge followed by the service purchase, card payment and external browser callbacks. Wallet top-up alone is not proof that the service purchase succeeded; preserve its continuation until the actual purchase outcome is known.
- Handle warm callbacks, cold entry and restored navigation consistently. If the feature-main entry is missing, reconstruct the minimal appropriate feature/result stack from validated service identity and primitive inputs, using the existing callback/server recovery contract. Do not invent a durable payment-phase store to support navigation.
- Keep cleanup/result routing idempotent so repeated callbacks, recreation or repeated success emissions cannot create duplicate result/feature entries or repeat payment. Do not save and later restore the removed completed payment stack.
- The result Fragment still loads its own data through its ViewModel and use case. Stack cleanup must not wait for the result-data request. If that request fails after the purchase succeeded, show retry/error in the result; do not return to checkout or initiate payment again.
- Keep failed, canceled, pending or unknown payment outcomes on their defined recovery paths; do not apply success-only cleanup prematurely. Preserve ordinary unpaid previews, result drill-down and history-entry navigation unless the task explicitly changes those contracts.

Add AAA unit tests for the navigation decision/stack policy and callback effects: correct feature target, removal of payment intermediates, cold/restored entry, duplicate success handling, result-load failure after success, and unchanged cancellation/failure behavior. Manually compare default-flavor journeys with controlled successful-purchase fixtures and record Back/Up/gesture observations. Automated UI tests and real payments are not required.

Preserve existing session/preferences/database schemas, key names, defaults, migration semantics and SDK storage contracts. Do not invent durable payment attempts, phase stores, locks or coordinators as a refactoring convenience. For projects using the same PishkhanSDK 1.2.14 flow as Khalafi Plus, preserve invoice-key/server-invoice recovery, selected bill IDs as navigation inputs, and AddUserData/GetUserData wallet continuation; do not add local invoice/bill/direct-wallet phase preferences. For another source contract, trace and retain that contract instead of blindly copying Khalafi-specific storage behavior.

Likewise, discover each project's language, flavor and gesture policy. Khalafi Plus language locks, Home exit timing, swipe direction and branding are not universal defaults. Preserve the owning project's verified decisions and selected app locale rather than deriving behavior from the phone locale accidentally.

Apply the chosen app locale before first-screen resources are inflated so cold launch cannot briefly display the wrong language. Preserve locked-flavor behavior and allowed saved choices; do not let phone locale override the app policy. Keep the original language-selection bottom sheet and its Login/drawer entry points instead of substituting an alert dialog. Keep Persian/English resources complete, including plurals, placeholders, bidi text and accessibility labels; merge equal strings only when meaning and formatting contracts match. Centralize persistence keys in Data without renaming stored keys/files or changing logout semantics.

If the project supports drag-to-go-back, compare reveal animation, cancellation, completion and direction from the selected app locale, including nested navigation, drawers, modals and horizontal children. Handle overlays before root-exit behavior and preserve source-defined double-Back timing only at Home/root. Record the actual project-specific direction rather than guessing from RTL or copying an earlier superseded chat.

## 14. Prioritize performance, memory and lifecycle ownership

Performance optimization is a critical acceptance requirement throughout the rewrite. Preserve functionality and appearance while improving startup, click-to-navigation response, screen loading, scrolling, allocation pressure and resource release. Measure representative default-flavor workflows against legacy before and after significant changes; record device/build/settings, input data, traces and observed results. Do not claim an improvement from code shape alone or add speculative optimization complexity without evidence.

- Keep Main free of blocking disk/network calls, large JSON/image processing, repeated sorting/mapping and expensive initialization. UI rendering and navigation must remain responsive while data loads. Avoid redundant requests, state emissions, full-list refreshes and repeated work during binding or layout.
- Review allocations in repeated paths: row binding, scroll listeners, text changes, draw/layout callbacks and state rendering. Reuse suitable formatters, adapters and immutable computed values within a clear owner lifetime; do not retain screens or mutable data globally to save allocations.
- Bound image decode dimensions, caches, retained result data and background concurrency. Load data/images on demand and release resources when their owner ends. Keep caching consistent with freshness, privacy and source behavior; do not invent unbounded caches or object pools.
- Exercise repeated navigation, Back, rotation/recreation, retry, scrolling and image-heavy journeys. Use available allocation/heap and frame/main-thread profiling to check retained destroyed screens, increasing memory usage, GC pressure and UI stalls. Record actual observations and fix root causes. A single successful render or unit test does not prove leak freedom.
- Define and compare observable performance criteria in `PLAN.md` using the available baseline. At minimum, destination navigation must not wait for its response, repeated journeys must not accumulate destroyed view owners, and resources must have demonstrable cleanup paths. Keep performance work integrated with feature slices, not deferred until the end.

Use structured concurrency with an explicit owner. No `GlobalScope`, unmanaged threads, or production `runBlocking`. Use injected IO dispatchers for genuinely blocking storage/legacy work and Default for substantial parsing/search/image computation. A suspend declaration alone does not make blocking work safe on Main; do not wrap already asynchronous SDK operations in redundant threads.

Prevent competing submissions, check-then-act races and stale responses overwriting newer state. Keep StateFlow update lambdas free of side effects. Use immutable snapshots, confinement, or narrow synchronization where necessary, without holding locks across unrelated long operations. Do not collect cold flows twice.

Singletons must not retain screens, views, bindings, or callbacks capturing destroyed screens. Unregister receivers/listeners, cancel owned jobs, close resources, clear image targets and release bitmaps with the owner's lifecycle. Weak references are not a replacement for cleanup. Any application scope needs a documented reason and cancellation policy.

Test cancellation, stale-result rejection, duplicate-submit guards, cleanup and competing requests with coroutine test dispatchers/virtual time where possible. Complement them with default-flavor runtime navigation and memory/performance checks; do not claim device lifecycle or leak verification from unit tests alone.

Include APK size in the performance baseline when packaging is in scope: compare like-for-like default-flavor universal artifacts and identify contributions from code, resources, assets, native libraries and dependencies. Verify shrinking/keep rules, reflection/serialization/SDK entry points and duplicate assets before removal. Do not reduce size by dropping supported ABIs, languages, service configuration, required resources or runtime SDK dependencies without authorization. Report measured size and trade-offs; do not claim size savings from an unbuilt proposal.

For image/OCR flows, preserve app-selected locale, source-defined text-resource configuration, single/double-image modes, capture/back/cancel/results and URI permissions. Show progress before expensive decoding/resizing/compression/Base64 work, bound image allocations, preserve orientation/quality/upload limits, and release resources. For ads, coordinate asynchronous initialization and subscription/eligibility state; attach placements only to live owners and cancel pending work on destruction. Preserve SDK-required view containers and placement mappings. Distinguish provider/auth/configuration failures from service errors; do not let an unrelated ad failure produce a false service-failure sheet. Changes to separate SDK repositories remain outside scope unless explicitly requested.

## 15. Compare every feature and screen with legacy

For each feature, maintain a parity record with legacy source/layout, target source/layout, normal and edge cases, authorized differences, tests, and unresolved runtime checks. Compare the complete journey, not just screenshots of the initial state.

Install and keep both default-flavor applications available during the comparison session, then run matching journeys in both. Use distinct existing install identities on the same device where available. If identities/signatures collide, use separate comparable devices/emulators so installation does not replace legacy or destroy its data; do not edit legacy sources, re-sign its artifact, or change production identity to make coexistence work. Match locale, font scale, display size, navigation mode, accounts and fixtures. Capture paired screenshots and navigation/behavior observations for each in-scope flow, correct discrepancies, and repeat affected journeys after fixes. Source inspection supplements this runtime comparison; it does not replace it.

| Area | Required comparison |
|------|---------------------|
| Behavior | Inputs, normalization, defaults, validation, eligibility, ordering/filtering, requests, side effects, empty/error/retry/cancel and completion |
| Views | Layout hierarchy, colors, fonts, assets, spacing, labels, icons, borders, shadows, visibility, loading overlays, keyboard/focus and interactions |
| Navigation | Entry points, auth continuation, results, callback routing, Back/Up, restored state and final stack |
| Configuration | Every affected flavor, qualifier precedence, environment, branding and manifest contract |
| Accessibility | Baseline appearance plus larger fonts/display size, long text, reachable controls and inset behavior |
| Performance and memory | Click-to-navigation/loading, main-thread/frame behavior, repeated navigation/scrolling, allocations and release of destroyed view owners/resources |

Copy resources with their original qualifier and overlay precedence. An unqualified flavor alias may not override a shared qualified drawable; inspect the linked resource table when branding resolution is ambiguous. Extract all app-owned display strings into localized resources without changing wording or wire identifiers.

Compare cold-start splash and in-app loading artwork separately: correct flavor branding, shape/masking, image sampling, scale and background must survive Android-version/theme differences without a black-screen flash. Inspect overlay selection for Home sliders as well as launcher/splash icons. At normal and enlarged font/display sizes, inspect final-row shadow clearance, adjacent amount/currency bounds, expanded cards, scroll direction, shared click/ripple regions, and pinned toolbar/footer versus scrolling content. Exact spacing/thresholds remain project-specific; matching XML or screenshots from mismatched devices does not establish matching behavior.

Use sanitized controlled fixtures to exercise legacy and replacement contracts without issuing both old and new side effects. Preserve default screens while handling nullable optional data and large text as required above. Fix unjustified discrepancies; record evidence-backed exclusions and authorized differences explicitly.

## 16. Verify meaningful behavior and complete the work

Write deterministic Arrange/Act/Assert tests for each use-case implementation and behaviorally significant mapper/helper. Cover actual rules, expected values, normalization, boundary/null/malformed cases, validation preventing calls, failures, ordering, cancellation, and duplicate side effects. Use real mappers when asserting use-case output and independently authored expectations; a single happy-path test or assertion using the production mapper as its oracle is insufficient.

### Required AAA unit-test structure

Every unit-test body must clearly separate **Arrange**, **Act** and **Assert** through blank lines and readable variable names, without comment markers. Keep one behavior/scenario per test; multiple assertions are appropriate when they describe that same outcome.

- **Arrange:** prepare explicit inputs, fixtures, dependencies, repository flows and deterministic dispatchers/time. Share small fixture builders where useful, but do not hide the scenario in large setup methods.
- **Act:** invoke the public action under test. A stateful/cancellation test may need a meaningful sequence of events; keep that sequence explicit within this phase rather than testing unrelated behaviors together.
- **Assert:** check independently specified outputs, relevant state transitions and required side effects or their absence. Verify call counts when duplicate execution matters, not as a substitute for checking behavior. Never compute expected values through the production mapper/algorithm under test.
- Name tests for the behavior, condition and expected outcome, for example `normalizesMixedDigitsAndPreservesLeadingZero` or a readable Kotlin backtick equivalent. Match test filenames to the class/action being tested, such as `PreparePaymentUseCaseImplTest.kt`.
- Use coroutine test dispatchers and virtual time for asynchronous behavior. Avoid real sleeps, production endpoints, order-dependent tests, uncontrolled clocks/randomness and shared mutable fixtures. Release test resources and restore any replaced dispatchers in teardown.

Example test body for the project's actual numeral-normalizer API:

```kotlin
@Test
fun normalizesMixedDigitsAndPreservesLeadingZero() {
    val input = "۰9١۲"
    val expected = "0912"

    val actual = normalizeDigits(input)

    assertEquals(expected, actual)
}
```

The function name above is illustrative; call the existing production API. Test suspend use cases with `runTest` and the same AAA separation.

### Verification scope

Automated UI tests are not required. Do not create or run UI instrumentation/screenshot test suites or add their dependencies as a migration gate unless the user explicitly requests them. Keep unit tests and controlled local integration tests as automated verification. Continue the required manual default-flavor installation, screen/navigation/functionality comparison, accessibility checks and performance/memory observations; report these as manual evidence rather than automated UI-test results.

Review the complete relevant lint report, addressing errors and high-impact correctness/security/lifecycle/API/performance warnings first, then the remaining findings. A request to prioritize the first 100/200 findings is not evidence that the rest are clean. Do not add broad suppressions, a new baseline, translation disabling or unsafe dependency exclusions to hide defects. Record narrowly unavoidable warnings with the reason and removal condition. Default-flavor execution remains sufficient under this guide.

Configure generated mock Kotlin Results explicitly; an unconfigured generated mock returns failure, never success. Older protected Flow mocks must likewise not treat an empty Flow as success. Use local-server integration tests for actual route/envelope/auth serialization, service/HTTP failures, null Parameters, malformed payloads, cancellation and request counts. A generated mock count does not prove one HTTP request. Include recursive response-nullability checks and request-contract regression fixtures.

Add focused ViewModel tests for loading/content/empty/error/retry, effects, saved inputs and concurrency; pure tests for routing/callback decisions, locale policy and input normalization; and an isolated Koin graph check for every action binding. Test private implementation steps through public behavior. Do not add tests that merely mirror formatting or file moves.

Add a ViewModel/unit regression with a controlled delayed response for destination loading: the source emits navigation without awaiting destination data, the destination ViewModel exposes loading before completion and owns failure/retry, and the source does not duplicate the request. Manually verify the actual navigation interaction in both installed applications, recording the explicitly required responsiveness change if legacy waited before navigation. Include manual runtime resource-release and allocation checks for affected screens.

Plan coherent tasks in dependency order: complete audit and baseline → build/configuration → generated HTTP proof → complete feature through Domain/UI → remaining workflows/integrations → cross-cutting parity/accessibility cleanup → final review. Finish and present the audit/plan before coding. Execute only the user-selected task or explicitly requested set, one task at a time across implementation prompts. Integrate one vertical slice before scaling; include core rules in each relevant task rather than deferring them to an unspecified cleanup prompt.

For each implementation slice beyond formatting, run affected unit tests and the default target debug assembly, install the updated default-flavor build and compare the affected journeys with legacy. Do not build, install, lint or test every product flavor: **the default product flavor is sufficient for incremental and final verification** unless the user explicitly requests more. Preserve the other flavors and inspect their configuration changes without expanding the run matrix. Avoid builds after every file or repeating passing checks without new changes or unresolved concerns.

For a complete rewrite, the final gate includes default-flavor debug assembly/lint, affected Data/Domain tests/KSP, default-flavor release/shrinking/signing checks under the existing configuration, a scoped clean generation/build gate when build migration occurred, and default-flavor runtime UI/navigation/functionality/accessibility/performance comparison. Do not use an aggregate Gradle task that silently builds all flavors. Keep publication/upload tasks excluded. Record exact failures, device/artifact blockers and unrun checks; do not replace required runtime comparisons with compile-only completion claims.

Update the active Markdown plan as each checklist item is verified, then update the task summary with its purpose, source evidence, affected paths, status, tests/results, comparisons and remaining gaps. Keep module READMEs, API/action/screen/configuration inventories and verification logs consistent. Do not carry historical success claims forward when later decisions supersede them. End the implementation response with the selected task's outcome and next ready task; wait for a subsequent implementation request before expanding beyond the authorized task set.

## 17. Final review checklist

- [ ] Each relocated workflow was reviewed under section 3: logic assigned to Data/use cases/ViewModels/views, identified in-scope performance issues fixed, rewrite conventions applied, and behavior/performance evidence or explicit verification blockers recorded.

- [ ] A complete scope audit and persistent Markdown migration plan were produced before implementation began.
- [ ] The plan has ordered task IDs, dependencies, acceptance checklists and evidence; checkboxes were updated as work was verified.
- [ ] Only the user-selected task/set was executed, with remaining migration work and the next ready task recorded for later prompts.
- [ ] Legacy app and SDK references are unchanged; target has no legacy runtime/source-set dependency.
- [ ] For work beyond formatting, legacy and replacement default-flavor apps were installed and compared for UI, navigation and functionality; paired evidence or concrete blockers are recorded.
- [ ] Every in-scope function, workflow, screen and integration has a source-backed disposition and comparison.
- [ ] UI → Domain → Data is enforced; Generator and Networking provide the remote stack; Koin owns DI.
- [ ] Focused build-logic convention plugins remove useful Gradle duplication while module scripts remain readable and protected legacy configuration stays unchanged.
- [ ] Response fields are nullable with null defaults, requests retain their contracts, and required data fails explicitly in Domain.
- [ ] Every use case has an interface, named class in `impl`, one public suspend operator action, meaningful responsibility and behavior tests.
- [ ] Pure mappers/helpers are in Domain; business actions/orchestration live in meaningful use cases, with no Domain handlers, coordinators or forwarding-only wrappers.
- [ ] No brace-free `if`/`else`, semicolon-separated statements, compressed control flow or unjustified long methods remain in rewritten code.
- [ ] Changed code was reformatted after each edit and checked against the user-approved style; naming, indentation, whitespace, imports, visibility and comments follow the clean-code conventions; the code-smell checklist was reviewed and findings resolved or planned.
- [ ] Unit tests use explicit Arrange/Act/Assert sections, deterministic inputs and independent expected values, with meaningful behavior assertions.
- [ ] Automated UI tests were not required or added without a user request; manual legacy/replacement comparisons remain documented separately.
- [ ] Fragments, sheets, dialogs, adapters and holders each occupy their own file; each screen has one ViewModel.
- [ ] Fragment arguments contain only minimal primitive/String inputs; each destination owns its loading/state and no navigation click waits for its API response.
- [ ] History refresh on entry/return, per-form input lifetime, OTP completion/keyboard behavior and one shared loading indicator are explicitly verified.
- [ ] SDP/SSP references and direct target dependencies are removed using exact sw420 values; any transitive SDK blocker is documented.
- [ ] Text uses sp; layout geometry uses dp; larger font/display settings are respected without forced density or text shrinking.
- [ ] All input paths accept Persian/Arabic-Indic digits and normalize before validation; IDs keep leading zeros.
- [ ] Navigation, payment, persistence, callback, locale and variant contracts match their owning source.
- [ ] Payment availability is backend-owned; standalone charge and service continuation, exact callback fields, nullable channel payloads and fresh server balance are covered independently.
- [ ] After a successful service purchase, the stack contains feature main → result with completed wallet/payment/intermediate screens removed; Back returns directly to that feature, including callback/restoration paths.
- [ ] Performance, allocation and memory release were measured/reviewed; Main remains responsive and repeated journeys do not retain destroyed screens/resources.
- [ ] Lifecycle/resource ownership, dispatcher use, cancellation, stale results, duplicate mutations and RecyclerView behavior were reviewed.
- [ ] Localized strings, accessibility, resource qualifiers, visual parity and release/shrinking risks were checked at the available evidence level.
- [ ] Required default-flavor tests/build/lint/runtime checks pass or have concrete blockers; no all-flavor run was required and no backend/device acceptance was fabricated.
- [ ] Documentation is current, diff review is complete, and no commits, pushes, merges, publication, app-data reset or unauthorized production mutations occurred.

For the planning response, report the audit findings, plan path, coverage/gaps and first ready task without starting implementation. For each implementation response, report the selected task's completed scope, authorized behavior/design differences, exact verification results, updated plan/checklist path, remaining blockers and next ready task. Distinguish task completion from migration completion, and source comparison from controlled tests and platform/backend acceptance. A successful compile is never sufficient to call the replacement release-ready.

## 18. Build migration, version catalog, and signing policy

This section applies when build/signing migration is within the selected task. It does not authorize editing protected legacy files or upgrading unrelated modules.

### Toolchain and Gradle configuration

- Use JDK/JVM target `17`, Gradle wrapper `9.6.0`, AGP `9.3.0`, Kotlin `2.4.0`, and KSP `2.3.9`, subject to the recorded approved project baseline in section 4.
- The supplied build policy records Gradle `9.5.0` as AGP's minimum; validate actual compatibility rather than treating this statement as a successful build check.
- Commit the wrapper configuration `distributionUrl=https\://services.gradle.org/distributions/gradle-9.6.0-bin.zip`; do not require system-installed Gradle.
- Android modules use AGP built-in Kotlin. Do not apply `org.jetbrains.kotlin.android` or `kotlin-android`; use `kotlin { compilerOptions { ... } }`, never `android { kotlinOptions { ... } }`. Set Java source/target compatibility consistently to 17.
- Migrate `settings.gradle`, root/module `build.gradle`, and applied Groovy scripts to `.gradle.kts` or focused convention plugins. Migrate one build file at a time and validate each completed module migration. Do not retain both versions of the same script.
- Use typed assignments such as `isMinifyEnabled = true`, function calls such as `implementation(...)`, and supported APIs. Replace `ext` with catalog entries or typed convention configuration. Avoid dynamic Groovy and deprecated variant APIs.
- Centralize plugin/dependency versions in `gradle/libs.versions.toml`; module scripts use `libs` aliases rather than hardcoded external coordinates/versions. Use clear artifact/feature names, shared version keys for release trains, and bundles only for dependencies normally added/upgraded together.
- The standard catalog loads automatically; do not manually import it again in settings. Make the catalog available to included build logic without duplicating version lists.
- Keep root Kotlin/KSP build-classpath pins consistent with the catalog and actual AGP integration. Declare every referenced plugin alias, including the KSP plugin alias (`com.google.devtools.ksp`, using the KSP version key). The source example references `libs.plugins.ksp` without declaring it; do not copy that incomplete configuration.
- Add Generator through both matching `implementation` and `ksp` catalog aliases, as section 5 requires. Prove processor loading with actual generation.

### Shared non-production signing

When adopting this policy, a fresh clone must build debug and non-production release artifacts without a real production keystore, individual developer keys, or local configuration edits.

Commit one project-root `fake-signing.jks` with no real or previously published signing identity, and these intentionally public root `gradle.properties` defaults:

```properties
FAKE_SIGNING_STORE_FILE=fake-signing.jks
FAKE_SIGNING_STORE_PASSWORD=fake-signing-password
FAKE_SIGNING_KEY_ALIAS=fake-signing-key
FAKE_SIGNING_KEY_PASSWORD=fake-signing-password
```

Do not add real signing values to project-level properties. Unrelated legitimate Gradle settings may remain; the restriction concerns signing values.

The repository owner creates the key once as part of the authorized setup; individual developers must not have to generate it:

```bash
keytool -genkeypair \
  -keystore fake-signing.jks \
  -storetype JKS \
  -storepass fake-signing-password \
  -alias fake-signing-key \
  -keypass fake-signing-password \
  -keyalg RSA \
  -keysize 2048 \
  -validity 10000 \
  -dname "CN=Fake Development Key, OU=Mobile, O=Example, L=Tehran, ST=Tehran, C=IR"
```

Never publish an application signed with this key. If it is ever used for publication, replace the development key immediately and escalate the production-signing incident; never treat that key as an acceptable production credential.

### Production signing and release gate

Real credentials come only from protected CI variables, a secret manager, or user-level `~/.gradle/gradle.properties`. Preserve the project's documented source precedence. Supply all four production values together:

```text
PRODUCTION_SIGNING_STORE_FILE
PRODUCTION_SIGNING_STORE_PASSWORD
PRODUCTION_SIGNING_KEY_ALIAS
PRODUCTION_SIGNING_KEY_PASSWORD
```

- With no production configuration, use the documented fake configuration for local/non-production builds. A partial production configuration fails immediately; never mix fake and real values.
- Production keystore paths point to protected externally provided files. Never copy real keystores or credentials into the repository or logs.
- Provide a `verifyProductionSigning` verification task that fails when the selected production artifact still uses fake signing or has incomplete/invalid production configuration. Check the selected signing configuration, not merely whether an environment variable exists.
- The production pipeline must explicitly run verification in the same Gradle invocation before the selected release bundle: the unflavored source example is `./gradlew verifyProductionSigning bundleRelease`. Use actual module-qualified default-flavor equivalents where applicable.
- `mustRunAfter` controls ordering only; it does not schedule verification. Do not claim it protects publication by itself. Ensure the CI/release dependency graph executes the guard and blocks publication on failure.
- Local debug, release APK, and release bundle verification may use the fake key. Local verification never authorizes upload/publication. Preserve production identity and signing sources.

### Ignore rules and README

Keep the following local/generated artifacts ignored, adapting existing equivalent patterns without removing unrelated rules:

```gitignore
*.iml
.gradle
/local.properties
.DS_Store
/build
/captures
.externalNativeBuild
.cxx
local.properties
/.idea/
/.kotlin/
```

Keep generated outputs and all real signing material untracked. If a broad keystore ignore rule exists, permit only the authorized public root `fake-signing.jks`, never all keystores.

The README must state that `fake-signing.jks` and the public `FAKE_SIGNING_*` values are for local/non-production builds, require no per-developer signing setup, and must never be used to publish. Document the production credential source and verification gate without exposing secrets.

### Ordered build migration and acceptance

Execute reviewable steps in this order: JDK 17 baseline → Gradle 9.6.0 wrapper → AGP 9.3.0 → built-in Kotlin → root Kotlin 2.4.0 pin with consistent KSP 2.3.9 → Kotlin DSL → centralized catalog/aliases → shared fake key → fake defaults/signing wiring → README → verification. Where a step cannot independently build, record the dependency and validate the smallest coherent group.

- [ ] No Groovy scripts remain in the authorized migration scope; explicitly record protected legacy exceptions.
- [ ] Pins, wrapper, compiler options, plugin aliases, convention plugins, and KSP loading are verified.
- [ ] No duplicated module dependency versions or duplicate default-catalog import remain.
- [ ] The public fake key and defaults are present in the reviewable change set; no real credentials were added. Commit only if separately requested.
- [ ] A fresh checkout of the completed change builds without signing setup.
- [ ] Default-flavor debug APK, fake-signed release APK, and applicable bundle build succeed.
- [ ] Partial production configuration fails; the production gate rejects fake signing. Record production validation unavailable without protected credentials rather than inventing success.
- [ ] A clean generation/build check succeeds when build migration occurred. The source's `./gradlew clean build` is illustrative: avoid silently running all flavors and select equivalent scoped tasks.
- [ ] README, ignore rules, migration evidence, and known blockers are current.

## 19. Git, commits, and Merge Requests

These conventions govern authorized Git operations. Do not create/switch/delete branches, commit, push, merge, or publish merely because this file describes the workflow. Preserve the existing branch and unrelated changes by default.

### Branch conventions

Use `<type>/<developer-name>/<jira-key>-<short-description>`, lowercase names and hyphens. Example: `feature/farshid/123-add-payment-history`. Do not invent a developer identity or Jira key; resolve them from task/repository context.

| Type | Purpose | Base branch |
|---|---|---|
| `feature` | New features | `develop` |
| `fix` | Regular bug fixes | `develop` |
| `hotfix` | Urgent production fixes | `main` |
| `refactor` | Internal code improvements | `develop` |
| `release` | Release preparation | `develop` |

Keep one task/ticket per branch. Do not push directly to `main` or `develop`. The supplied convention uses `main`; if the actual repository has a documented `master` policy or a release-version naming exception, record and follow that explicit repository convention rather than renaming branches or inventing one. Delete merged task branches only as an authorized cleanup operation.

### Commit conventions

Use English Conventional Commits: `<type>(<scope>): <short description>`.

| Type | Purpose |
|---|---|
| `feat` | New feature |
| `fix` | Bug fix |
| `refactor` | Internal improvement without behavior changes |
| `docs` | Documentation |
| `test` | Tests |
| `chore` | Build, configuration, dependencies, maintenance |

Use a short, clear imperative subject, for example `feat(payment): add bill payment history` or `fix(login): prevent crash after token expiration`. Avoid `fix bug`, `update code`, `changes`, `final version`, and other meaningless messages. Keep commits small and reviewable; do not mix unrelated changes. Never commit generated output, local environment files, secrets, sensitive data, or real signing keys. The section 18 public fake key is the only signing-key exception.

For the features selected from PLAN.md, SERVICE_WORKFLOWS.md and their linked plans, create one local Conventional Commit per completed feature. Group its implementation, tests, comparison evidence and documentation in that commit. The implementing engineer and reviewing teammate agree on the complete feature and document any remaining verification gaps before committing. Keep intermediate task and checklist updates in the working tree until the feature is ready.

### Review and merge rules

- All changes go through a Merge Request; developers must not merge their own MRs.
- The Mobile Team Lead or assigned reviewer approves and merges after review comments are resolved and required checks pass.
- Do not merge unresolved conflicts or failed required checks. Prefer squash merge when the branch contains temporary, duplicate, or very small commits.
- A request to prepare a change or MR description does not authorize merging. Report readiness separately from actual review approval.

## 20. Shared code-quality, documentation, and review requirements

Use the detailed smells/style/test requirements in sections 8 and 16. A smell is evidence to investigate, not automatically a bug or permission for an unrelated refactor. Refactor when it improves clarity, safety, testability, or changeability; isolate unrelated cleanup.

### Patterns and SOLID

Use patterns only for a concrete present problem. Ask whether they reduce coupling, remain understandable to a new teammate, represent real variation, and can be tested without UI/network infrastructure. A stable boundary or test seam can justify a single implementation; do not demand or invent a second one.

| Pattern | Appropriate use | Guardrail |
|---|---|---|
| Repository | Hide data-source access behind a stable contract | Keep business rules out; use generated remote repositories for this Android migration. |
| Strategy | Real alternative validation, sorting, formatting, payment, or loading behavior | Avoid speculative types for a single behavior. |
| Observer | Typed state/events with a clear owner | Use immutable lifecycle-aware streams; prevent duplicate subscriptions and global notification coupling. |
| Factory | Concrete construction genuinely depends on runtime inputs | Do not hide straightforward constructor injection. |
| Adapter | Translate an integration to a required interface | Do not accumulate business rules or bypass generated transport ownership. |
| Builder | Complex optional construction or required construction order | Prefer language defaults/initializers when sufficient. |

- **SRP:** one primary reason to change; separate state ownership, mapping, persistence and analytics implementation.
- **OCP:** extend genuine variation points without changing many stable consumers; avoid speculative extension frameworks.
- **LSP:** honor contracts, errors, refresh semantics and observable behavior in real and fake implementations. A forced-refresh contract cannot silently return stale cache.
- **ISP:** narrow interfaces to consumer needs; do not force irrelevant operations into every mock or implementation.
- **DIP:** constructor-inject suitable contracts to test policy independently of network/database/SDK/UI details. Follow section 3's Android dependency direction; do not use this general principle to recreate superseded Domain repository facades.
- Prefer composition, encapsulation, high cohesion, low coupling, immutable values and least necessary visibility. More interfaces/classes do not inherently improve design.

### Test coverage across levels

Unit tests cover business rules, use cases, state holders, mappers, validators, and reducers. Controlled integration tests cover repository/data-source behavior, serialization, database queries, routing boundaries and SDK adapters. UI tests are appropriate for platform journeys only when explicitly requested under this migration policy; required manual comparisons remain separate.

When fixing a bug, add/update a regression test that demonstrates the original failure when feasible. Keep one behavioral reason for failure per test, explicit AAA markers, independently authored expectations, deterministic fixtures, and explicit async completion. Do not calculate expected values with production logic or use private-method reflection as a substitute for behavioral testing.

### Documentation as part of the change

Keep documentation concise and current in the same change. Each application/reusable module README must cover relevant purpose, IDE/toolchain/SDK/OS requirements, setup, build/test commands or schemes, architecture/dependency direction, configuration using fake values, release/signing ownership, verified troubleshooting, and owning team/channel. Record actual known ownership; do not invent contacts.

Update affected feature documentation and API/action/screen/configuration inventories with feature scope, endpoint contracts and dependencies. Update docs whenever versions/setup/dependencies/configuration, public APIs, feature flags, deep links, permissions, integrations, architecture, migration/release procedures, or documented behavior change, and when a recurring issue gets a verified solution.

For this Android replacement, do not add explanatory Kotlin/Kotlin DSL comments or KDoc, including AAA markers. Use descriptive class/method/test names and meaningful unit tests to document contracts, constraints, failure behavior and side effects. Keep architectural decisions, build caveats and migration evidence in Markdown documentation. Do not add brittle tests merely to restate implementation details. Preserve legally required notices and do not edit protected legacy or generated files. Swift DocC guidance remains applicable only to separately scoped Swift work.

Verify that a new teammate can build/run from the instructions, examples still match implementation, secrets/private operational details/personal data are excluded, and one authoritative document owns each rule rather than maintaining conflicting copies.

### Author and reviewer duties

Before review, reread the complete scoped diff. Remove debug/dead code, generated noise, accidental formatting and unrelated changes. Supply a concise MR description covering problem, result, decisions, Jira/task link, applicable Figma/design link, exact verification, screenshots/recordings for visible changes, migration/compatibility/security risks, known limitations and follow-up work. Use sanitized comparison evidence. Required builds/tests and documentation must be complete or explicitly blocked.

Review correctness against requirements and failure/empty/retry/cancel/offline/boundary behavior; backward compatibility; module boundaries and cohesive responsibilities; readable names/types/control flow; and avoidance of unsafe shortcuts and speculative design.

Review lifecycle/concurrency/memory, including Android configuration/process recreation and Swift task cancellation/main-actor isolation. Release listeners, delegates, closures, callbacks and subscriptions; prevent strong reference cycles. Verify expensive work and redundant renders, allocations, queries and network requests. Consider dark mode, localization, dynamic text, accessibility and supported screen sizes.

Review security/privacy at trust boundaries: validate inputs and external URLs, use approved authentication/authorization/transport/storage components, sanitize logs/analytics/crash reports/errors/screenshots, and inspect affected WebViews, deep links, exported components, URL schemes and clipboard/pasteboard behavior. Never commit tokens, private keys, real signing credentials or sensitive user data.

Review the change, not the person. Label feedback:

- **Blocker:** correctness, security, data loss, crash, or significant architecture issue that must be resolved before merge.
- **Suggestion:** meaningful maintainability/clarity improvement.
- **Question:** missing context or intent to confirm.
- **Nit:** optional minor style preference; never block approval on nits alone.

Explain the concern and suggest a direction where useful without taking ownership away from the author. Approve when the change is correct, understandable, adequately tested/documented and improves or preserves code health; do not demand personal style preferences beyond team conventions.

### Definition of done

Combine section 17's task-specific checks with requested behavior and failure states working; required architecture/conventions followed; no important unresolved smell, unsafe shortcut, secret or unrelated change; meaningful passing automated checks within the allowed scope; manual comparison evidence; lifecycle/concurrency/memory/privacy/accessibility/performance addressed; current documentation; and a clear verification summary. Merge readiness additionally requires resolved review discussions and the required independent approval. Do not claim approval or release readiness from compilation alone.

## 21. Cross-platform architecture reference and iOS applicability

The supplied architecture guide describes shared responsibilities and a separate dependency-inverted architecture. **It does not override section 3 for Android Generator migrations.** Apply this section to an iOS project only when that project is in scope and no more specific approved architecture supersedes it.

| Responsibility | Android Generator migration | iOS architecture from `architecture.md` |
|---|---|---|
| Source dependencies | UI → Domain → Data; UI → Data only at composition root | UI → Domain and Data → Domain |
| Wire DTOs and repository contracts | Data; remote contracts generated | Domain; framework-independent DTOs and repository protocols |
| Repository implementation/data sources | Data; remote stack generated | Data implementations and API/database/cache/SDK adapters |
| Use cases, business validators/helpers | Domain | Domain |
| DTO → immutable UI-model mapping | Pure Domain mappers invoked by use cases | Pure Domain mappers invoked by use cases |
| UI state, actions and rendering | UI and its screen ViewModel | UI and its screen ViewModel |
| Platform lifecycle/navigation | UI | UI |

On iOS, Domain must not import Data, UI frameworks, view/navigation types, platform state, networking implementation types or database internals. Data implements Domain contracts, deserializes into Domain DTOs, coordinates API/local/cache/SDK access, and must not define UI state, show errors, navigate, or own UI models/mappers. Source selection and retry execution belong in Data; business retry decisions belong in Domain. UI must not call Data/API/storage directly.

Organize features into UI screens/views/ViewControllers/ViewModels/state/actions, Domain DTO/UIModel/Mapper/Repository/UseCase/Helper, and Data Repository/Remote/Local components. Name interfaces/protocols, named implementations, and files consistently. Use one business action per use case (`GetBillInfoUseCase`, `PayBillUseCase`), cohesive helpers (`BillValidator`, `PhoneNumberNormalizer`) and constructor injection. Avoid `MainUseCase`, `CommonUseCase`, generic managers or utility dumping grounds.

The cross-platform flow is: screen action → ViewModel → use case validation/orchestration → repository → data source → DTO → pure Domain mapper → immutable UI model → ViewModel state → screen rendering. ViewModels expose state, receive events, call use cases, manage loading/content/error and lifecycle state; they do not parse raw responses, build complex business requests, own SDK internals or retain views/controllers. Domain models remain separate from platform UI state.

Use Swift async/await and supported deterministic async test facilities with explicit AAA. Isolate UI updates to the main actor and own/cancel tasks appropriately. Select observation mechanisms according to the actual project's deployment target and approved architecture; the generic examples are not an instruction to add Combine, SwiftUI, or any new framework. Keep shared documentation, review, memory, security and quality rules applicable to both platforms.

### Feature README maintenance

Keep each feature README short and concrete, linked from its module README. Data documents the base URL and repository method → HTTP method/API path. Domain documents each use case → exact repository methods and other injected dependencies; state explicitly when no repository is used. UI documents Fragment/ViewModel → injected use cases, relevant dependencies, and navigation graph/action/destination IDs. Use compact tables for mappings and link source files/graphs. Mark placeholders as having no use cases/API calls. Avoid generic architecture guidance, exhaustive explanations and duplicated policy.
