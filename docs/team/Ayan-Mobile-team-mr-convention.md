# Ayan Mobile Team Merge Request Conventions

## Purpose

This document defines the minimum requirements for creating, reviewing, and merging Merge Requests in Ayan Mobile projects.

## Merge Request Title

Use this format:

```text
<JIRA-KEY> <clear task title>
```

Examples:

```text
AYAN-123 Add payment history screen
AYAN-245 Fix login crash after token expiration
AYAN-420 Refactor network error handling
```

## Merge Request Description

Every Merge Request must include:

- A short description of the task
- Jira ticket link
- Testing notes
- Figma link when UI or design is involved
- Notes about known risks, limitations, or follow-up work when applicable

## Merge Request Template

```markdown
## Task

Briefly describe what was changed and why.

## Jira

- [JIRA-123](https://jira.example.com/browse/123)

## Design

- [Figma Design](https://figma.com/file/example)

<!-- Remove this section when the task has no design. -->

## Changes

- Added payment history screen.
- Added loading, success, empty, and error states.
- Added DTO-to-domain mapping.

## Testing

- Tested loading, success, empty, and error states.
- Tested on Android 13 and Android 15.
- Verified that existing payment flow still works.

## Risks / Notes

- Mention known risks, migration requirements, configuration changes, or follow-up tasks.
```

## Author Checklist

Before requesting review:

- [ ] The branch follows the team branch naming convention.
- [ ] The Merge Request title includes the Jira ticket key.
- [ ] The description explains what changed and why.
- [ ] The Jira link is included.
- [ ] The Figma link is included when required.
- [ ] The code builds successfully.
- [ ] Relevant flows have been tested.
- [ ] Debug code, commented code, and temporary logs have been removed.
- [ ] No secrets, credentials, signing files, or local configuration files are included.
- [ ] The Merge Request is reasonably small and focused on one task.
- [ ] The source branch is up to date with its base branch.

## Reviewer Checklist

Reviewers should check:

- [ ] The implementation matches the Jira task and design.
- [ ] The code follows Ayan architecture and team conventions.
- [ ] UI does not call APIs directly.
- [ ] ViewModels remain state holders and do not contain reusable business logic.
- [ ] Kotlin use cases return `kotlin.Result<T>` and are called with `.invoke(...)`; ViewModels handle results directly without `try/catch`, `runCatching`, or `getOrThrow()`. Cancellation propagates.
- [ ] Repository implementations hide API, database, cache, and SDK details.
- [ ] DTOs are mapped before reaching the UI layer.
- [ ] Error, loading, success, and empty states are handled where required.
- [ ] Kotlin block-opening braces are followed by a new line, including in lambdas; statements are on separate lines and declarations are separated by a blank line.
- [ ] Naming is clear and responsibilities are separated.
- [ ] No unrelated changes are included.
- [ ] Tests are added or updated where practical(for now, it's optional)
- [ ] Review comments are resolved before approval.

## Review Rules

- At least one assigned reviewer must approve the Merge Request(not for now)
- Developers must not approve or merge their own Merge Requests(not for now)
- The Mobile Team Lead or an assigned reviewer performs the final merge.
- Review discussions must be resolved before merging.
- Requested changes must be addressed or explicitly agreed upon.
- Large Merge Requests may be returned to the author for splitting.
- Use comments to explain the reason for a requested change, not merely to prescribe syntax.

## Merge Strategy

- Prefer squash merge when the branch contains temporary or noisy commits.
- Keep meaningful commit history when commits are intentionally separated and independently useful.
- Delete the source branch after merging.
- Do not merge with unresolved conflicts.
- Do not merge when required checks fail.
- Urgent hotfixes still require a Merge Request and review, unless an explicitly approved emergency process is used.