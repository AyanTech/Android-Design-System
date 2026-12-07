# Ayan Mobile Team Git Conventions

## Purpose

This document defines the Git workflow and commit conventions for Ayan Mobile projects.

## Branch Naming

Use the following format:

```text
<type>/<developer-name>/<jira-key>-<short-description>
```

Examples:

```text
feature/farshid/123-add-payment-history
fix/farshid/245-fix-login-crash
hotfix/farshid/310-payment-failure
refactor/farshid/420-cleanup-network-layer
```

### Allowed Branch Types

| Type | Usage | Base Branch |
|------|-------|-------------|
| `feature` | New features | `develop` |
| `fix` | Regular bug fixes | `develop` |
| `hotfix` | Urgent production fixes | `main` |
| `refactor` | Internal code improvements | `develop` |
| `release` | Release preparation | `develop` |

## Branch Rules

- Do not push changes directly to `main` or `develop`.
- Create branches from the agreed base branch.
- Keep each branch focused on one task or Jira ticket.
- Use lowercase names and hyphens.
- Delete the branch after it is merged.

## Commit Message Format

Use Conventional Commits:

```text
<type>(<scope>): <short description>
```

Example:

```text
feat(payment): add bill payment history
```

### Allowed Commit Types

| Type | Usage |
|------|-------|
| `feat` | Add a new feature |
| `fix` | Fix a bug |
| `refactor` | Improve code without changing behavior |
| `docs` | Update documentation |
| `test` | Add or update tests |
| `chore` | Build, configuration, dependency, or maintenance changes |

## Good Commit Examples

```text
feat(payment): add bill payment history
fix(login): prevent crash after token expiration
refactor(network): simplify API response mapping
docs(readme): update installation steps
test(payment): add mapper unit tests
chore(gradle): update dependencies
```

## Bad Commit Examples

```text
fix bug
update code
changes
final version
some fixes
```

## Commit Rules

- Write commit messages in English.
- Keep the first line short and clear.
- Use imperative wording such as `add`, `fix`, `remove`, or `update`.
- Do not combine unrelated changes in one commit.
- Avoid temporary or meaningless commit messages.
- Prefer small, reviewable commits.
- Do not commit generated files, secrets, signing keys, or local environment files.

## Merge Rules

- All changes must be merged through a Merge Request.
- Developers must not merge their own Merge Requests.
- Review comments must be resolved before merging.
- The Mobile Team Lead or an assigned reviewer approves and merges the Merge Request.
- Prefer squash merge when the branch contains temporary, duplicate, or very small commits.
- Do not merge when the branch has unresolved conflicts or failed required checks.