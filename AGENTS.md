# Android Design System

## Scope and start of work

- Use Persian for this Codex conversation. Write all project work in English, including plans, documentation, code identifiers, comments, KDoc, commit messages, and Merge Requests.
- This repository provides shared theming and reusable UI components for Ayan Android projects. The first planned work is the theme and Compose button. Other components and consumer integrations follow the scope of their own tasks.
- At the start of each task, read this file and any applicable nested instructions. Inspect the relevant code, consumers, README, active plan, build configuration, and CI where present. Read the applicable team documents in `docs/team/` using the links below. If a source is unavailable, use the guidance recorded here and flag any decision that still depends on missing information.
- Apply shared Android engineering rules to the library. Apply legacy migration, XML/Fragment, generated networking, Koin, and app signing rules when the corresponding app work is explicitly in scope. Treat other applications, SDK references, and generated output as read-only references unless the task explicitly includes them.
- Separate discovery and planning from implementation when planning is requested. For a migration, record the baseline, affected scope, ordered tasks, acceptance criteria, and verification gaps in the active Markdown plan. Implement the selected work and preserve unrelated changes.

## Architecture and design

- Keep dependencies directed from the app and feature UI into the design system. The library owns shared theme roles, component tokens, presentation, and UI interactions. The app supplies brand values and hosts the theme. Feature code owns labels, actions, availability and screen state. Keep business rules, navigation, networking, storage, and app-specific resources out of the library.
- Use the relevant Figma component and token definitions for visual requirements. Use `DESIGN_SYSTEM_BUTTON_PROPOSAL.md` as the starting point for theme and button planning. Verify proposed API names, variant coverage, token values and state behavior against the design and consumer needs before treating them as public contracts. Record material discrepancies and decisions.
- Keep visual style, semantic tone, size, caller status and interaction state independently understandable. Reuse theme tokens across supported variants. Resolve interactions inside the component and let the caller drive loading and availability. In the button proposal, disabled and loading block activation, press outranks focus and hover while retaining a visible focus outline, and unsupported loading combinations use disabled visual tokens. Treat Icon Button and FAB as separately scoped components.
- Keep component APIs focused and stable for existing consumers. Prefer composition, immutable state, explicit dependencies, and reuse backed by real cases. Keep theme resolution and state resolution separate from rendering where this makes behavior easier to verify.
- Honor system font and display scaling. Use `sp` for text and line height, `dp` for geometry, and a touch target of at least `48 × 48 dp` for the button. Verify long or localized labels, RTL/LTR and logical start/end, dark mode, focus, and accessibility semantics where relevant. Keep accessibility descriptions localized and decorative icons out of duplicate announcements.
- Treat input size heights (for example 40, 48, and 56 dp) as minimum heights, not fixed heights. Text, number, plate and multiline input containers must be able to grow with system font scaling and their measured text content. Preserve readable labels, values and supporting text without clipping or overlap. Decorative icon geometry may stay fixed; a multiline editor may retain a scrollable viewport, but must accommodate enlarged text.
- If authorized work touches a consuming feature, keep the ViewModel responsible for screen state and UI events, Domain responsible for business rules and use cases, and Data responsible for I/O. Kotlin use cases expose and are called via `.invoke(...)`, return `kotlin.Result<T>`, and propagate cancellation. ViewModels handle Results directly without wrapping use-case calls in `try/catch` or `runCatching` or calling `getOrThrow()`. In a Generator-based Android migration, follow the Android-specific `UI → Domain → Data` dependency direction and keep wire DTOs and generated transport in Data.

## Kotlin and Android quality

- Keep component Compose previews in the component's own main Kotlin file. Separate sample/gallery previews may supplement them, but must not replace the previews beside the component.

- For Compose component APIs, default to required parameters first, then `modifier: Modifier = Modifier` as the first optional parameter, followed by other optional parameters and a trailing composable content lambda when applicable. Do not require `modifier` to be the first parameter overall. Allow deliberate exceptions for existing API compatibility or a documented component-specific need; do not reorder existing public APIs solely for formatting.
- Use four spaces, one statement per line, one blank line between declarations, explicit imports and a final newline. Use `UpperCamelCase` for types and their files, `lowerCamelCase` for functions and properties, `UPPER_SNAKE_CASE` for constants, and `lower_snake_case` for Android resources. Use descriptive names and make units clear.
- Use multiline block bodies and explicit returns for named functions that return values. Give `if`/`else`, loops and `when` branches braces. Start non-empty block bodies on the next indented line, including callbacks and lambdas. Keep explicit lambda parameters and `->` on the opening-brace line, following the Android-specific guidance. Keep syntactically required semicolons only.
- Use the repository formatter when available and inspect changed bodies for compliance. Keep public declarations together and focused private helpers nearby. In classes, keep initialization order safe, group setup and public actions before helpers, and place lifecycle cleanup last. Keep each Android View class in its own matching file when applicable.
- If Android XML resources are involved, use `strings.xml`, `colors.xml`, `styles.xml`, and `themes.xml` by resource type and preserve qualifiers. Use `res/color` for selectors. Put fixed XML dimensions at their usage sites. Use `dp` and `sp` for newly authored UI and keep qualifier-dependent behavior explicit.
- Prefer simple cohesive code with safe null handling, no hidden side effects, and no speculative abstractions. Keep blocking work off the main thread and expensive work out of rendering. Use lifecycle-owned work, propagate cancellation and release listeners and callbacks with their owner. Review unnecessary recompositions and allocations in affected paths.
- Keep Markdown documentation current for setup, build and test commands, architecture, and consumer-facing changes. Document public library API contracts in KDoc per the shared quality guide. The separate Android app-rewrite guidance puts explanatory material in Markdown when that work is in scope.

## Build, configuration and signing

- Use the team build baseline when setting up the project: JDK and JVM target `17`, Gradle wrapper `9.6.0`, AGP `9.3.0`, Kotlin `2.4.0`, and KSP `2.3.9` where processing is used. Treat these as team pins. Verify resolution and compatibility when configuring the build and report any blocker before changing a pin.
- Use the committed wrapper and Kotlin DSL. Centralize plugin and dependency versions in `gradle/libs.versions.toml` and use catalog aliases. Use AGP built-in Kotlin with `kotlin { compilerOptions { ... } }`. Keep the Kotlin/KSP build classpath consistent with the catalog where applicable. Keep module scripts declarative and use focused convention plugins when shared configuration warrants them.
- Keep local IDE state, build and generated outputs, environment files, and secrets out of version control. If a task introduces an application module that needs signing, follow the build policy for the shared `fake-signing.jks` and documented public defaults for local/non-production builds. Keep production signing inputs protected and require the production verification gate before publication. Preserve existing signing in ordinary refactors.

## Verification and review

- Run `git diff --check` and reread the scoped diff. For behavior or build changes, run the affected tests, build and lint for the appropriate module and default development variant. For documentation-only tasks, check the text, references and diff. Report the checks actually run and any unavailable verification.
- Use deterministic Arrange–Act–Assert tests for behavior that needs coverage, with one scenario per test and independent expectations. Cover relevant states, boundaries and regressions. Verify changed visual behavior against the relevant Figma states using available previews or a suitable runtime host. Use sanitized visual evidence for visible MR changes where available. Apply the Android migration guide's manual comparison rules when migrating legacy UI. Add automated UI or screenshot suites only when requested or already required by the applicable project checks.
- Review correctness, compatibility, architecture, lifecycle, performance, accessibility, localization, privacy and documentation where affected. Remove debug code, dead code and unrelated edits. For review findings use `Blocker`, `Suggestion`, `Question`, or `Nit` according to impact, and give the reason.

## Git and Merge Requests

- Preserve the current branch unless the user requests a Git change. When creating a branch is authorized, use `<type>/<developer-name>/<jira-key>-<short-description>` with lowercase names, hyphens and real task metadata. Base `feature`, `fix`, `refactor` and `release` on `develop`, and `hotfix` on `main`, unless an explicit repository convention establishes a different base. Keep one task per branch.
- When committing is authorized, use short, imperative English Conventional Commits in the form `<type>(<scope>): <short description>`. Use `feat`, `fix`, `refactor`, `docs`, `test`, or `chore`. Keep commits focused, including relevant tests and documentation.
- Use a Merge Request for integration, including hotfixes unless the team approves an emergency process. Never push directly to `main` or `develop`. Use the title `<JIRA-KEY> <clear task title>`. Include the task and purpose, Jira link, changes, Figma link for design work, actual verification, and applicable risks, limitations and follow-ups. Verify the source branch is up to date before requesting review.
- Resolve discussions and requested changes, and verify that required checks pass and there are no conflicts. The Mobile Team Lead or an assigned reviewer performs the final merge. Confirm the current approval setting when merge work is requested, since the MR guide marks parts of approval enforcement as temporarily deferred. Prefer squash for noisy history and retain meaningful commits where appropriate. Delete a merged branch only when authorized.
- Commit or push only when the user explicitly requests that specific action. Preparing work or an MR description does not authorize MR creation, merging or publishing. Apply these conventions to the Git actions the user authorizes.

## References

- [Android-Aagents.md](docs/team/Android-Aagents.md)
- [Ayan-Android-Project-Policies.md](docs/team/Ayan-Android-Project-Policies.md)
- [Ayan-Mobile-team-git-conventions.md](docs/team/Ayan-Mobile-team-git-conventions.md)
- [Mobile-team-code-quality.md](docs/team/Mobile-team-code-quality.md)
- [Mobile-Team-Architecture.md](docs/team/Mobile-Team-Architecture.md)
- [Ayan-Mobile-team-mr-convention.md](docs/team/Ayan-Mobile-team-mr-convention.md)
- [Central Design System](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=67-1118&t=35ZKPFhgUBeUpQOb-0) and [Button component](https://www.figma.com/design/dpnhAM5aPuylRBfMqQ1p2c/Central--Design-System?node-id=59-18827&p=f&t=Ct5uwv4qLUeejHyz-0)
