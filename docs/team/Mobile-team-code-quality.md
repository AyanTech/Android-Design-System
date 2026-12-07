# Mobile Team Code Quality and Review Guidelines

###### Last update: 2026-08-10

## Purpose

This guide defines a shared baseline for Android and iOS development. It should be used while implementing features, writing tests, preparing merge requests, and reviewing code.

The goal is not perfect code or the use of every pattern. The goal is code that is correct, readable, testable, maintainable, and consistent with the project architecture.

> Treat these guidelines as engineering defaults. A deliberate exception is acceptable when its reason and trade-offs are clear.

Use cases must expose an `invoke` method on both platforms. Always write `myUseCase.invoke(...)`, including in tests. Kotlin may declare it with `operator`, but callers must name `.invoke(...)` explicitly. Swift uses `invoke`, not `execute` or `callAsFunction`.

Kotlin use cases must return `kotlin.Result<T>` (`Result<Unit>` for actions without a value), including validation failures. ViewModels handle results directly with `fold`, `onSuccess`/`onFailure`, or `getOrElse`; do not use `getOrThrow()`, `try/catch`, or `runCatching` around use-case calls. Propagate coroutine cancellation rather than wrapping it in `Result.failure`.

### Kotlin formatting

Start a new indented line after every Kotlin block-opening `{`, including single-expression lambdas. Put lambda parameters on that next line when present. Never put a body on the same line as its opening brace. Use one statement per line, with a blank line between separate declarations; never separate statements with semicolons. Semicolons required by Kotlin syntax, such as between enum entries and members, remain allowed.

Bad:

```kotlin
_state.value = result.fold(
    onSuccess = { InquiryUiState.Content(it) },
    onFailure = { InquiryUiState.Error("Could not load inquiry.") }
)
```

Good:

```kotlin
_state.value = result.fold(onSuccess = {
    InquiryUiState.Content(it)
}, onFailure = {
    InquiryUiState.Error("Could not load inquiry.")
})
```

Bad:

```kotlin
val age: Int = 12; val name: String = "My Name"
```

Good:

```kotlin
val age: Int = 12

val name: String = "My Name"
```

---

## 1. Code Smells

A code smell is a warning that code may be difficult to understand, change, test, or reuse. It is not automatically a bug. Confirm the context before refactoring.

### Common smells to watch for

| Smell | Warning signs | Preferred response |
|-------|---------------|--------------------|
| Long function | A function performs validation, mapping, networking, persistence, and UI updates | Extract operations with meaningful names |
| Large class / God object | A ViewModel or ViewController owns unrelated responsibilities | Split responsibilities into collaborators |
| Duplicated code | The same business rule or transformation appears in several places | Extract a shared function, use case, mapper, or component |
| Primitive obsession | Raw `String`, `Int`, or dictionaries represent domain concepts | Introduce a meaningful type or value object |
| Boolean parameter | Calls such as `load(true, false)` hide intent and create branches | Use named strategies, enums, or separate functions |
| Deep nesting | Several levels of `if`, `when`/`switch`, or callbacks | Use guard clauses, early returns, or smaller functions |
| Unsafe null handling | Frequent Kotlin `!!` or Swift force unwraps (`!`) | Model optionality and handle the missing state explicitly |
| Hidden side effect | A getter or mapper changes storage, global state, or UI | Keep transformations pure and make effects explicit |
| Feature envy | A class mostly reads another object's data to perform its work | Move behavior closer to the data it owns |
| Dead or speculative code | Unused abstractions or features added “for later” | Remove them; add complexity only when a real requirement exists |
| Commented-out code | Old code is retained in comments | Delete it and rely on version control |

### 1.1 Long function and mixed responsibilities

#### Kotlin — smell

```kotlin
suspend fun submitOrder(order: Order) {
    if (order.items.isEmpty()) throw IllegalArgumentException("Empty order")
    val total = order.items.sumOf {
        it.price * it.quantity
    }
    api.submit(OrderDto(order.id, total))
    database.markSubmitted(order.id)
    analytics.track("order_submitted")
}
```

The function validates data, calculates a value, maps a model, calls the network, updates storage, and tracks analytics.

#### Kotlin — refactored

```kotlin
class SubmitOrderUseCase(
    private val repository: OrderRepository,
    private val analytics: OrderAnalytics,
) {
    suspend operator fun invoke(order: Order): Result<Unit> {
        if (order.items.isEmpty()) {
            return Result.failure(IllegalArgumentException("Empty order"))
        }

        return repository.submit(order).onSuccess {
            analytics.orderSubmitted(order.id)
        }
    }
}

interface OrderRepository {
    suspend fun submit(order: Order): Result<Unit>
}
```

The repository implementation owns the API and storage calls and returns their outcome as `Result<Unit>`. Analytics is a non-throwing notification sent after a successful submission.

#### Swift — smell

```swift
func submitOrder(_ order: Order) async throws {
    guard !order.items.isEmpty else { throw OrderError.empty }
    let total = order.items.reduce(0) { $0 + $1.price * Double($1.quantity) }
    try await api.submit(OrderDTO(id: order.id, total: total))
    try database.markSubmitted(order.id)
    analytics.track("order_submitted")
}
```

#### Swift — refactored

```swift
final class SubmitOrderUseCase {
    private let repository: OrderRepository
    private let analytics: OrderAnalytics

    init(repository: OrderRepository, analytics: OrderAnalytics) {
        self.repository = repository
        self.analytics = analytics
    }

    func invoke(_ order: Order) async throws {
        guard !order.items.isEmpty else { throw OrderError.empty }

        try await repository.submit(order)
        analytics.orderSubmitted(id: order.id)
    }
}
```

### 1.2 Boolean parameters

#### Kotlin — smell

```kotlin
loadProfile(true, false)

fun loadProfile(forceRefresh: Boolean, showCached: Boolean) = Unit
```

#### Kotlin — clearer intent

```kotlin
enum class ProfileLoadPolicy {
    CACHE_FIRST, NETWORK_ONLY
}

loadProfile(policy = ProfileLoadPolicy.NETWORK_ONLY)
```

#### Swift — smell

```swift
loadProfile(true, showCached: false)
```

#### Swift — clearer intent

```swift
enum ProfileLoadPolicy {
    case cacheFirst
    case networkOnly
}

loadProfile(policy: .networkOnly)
```

### 1.3 Primitive obsession

#### Kotlin — smell and refactoring

```kotlin
// Smell




fun sendPayment(amount: Long, currency: String)

// Refactored




@JvmInline
value class CurrencyCode(val value: String)

data class Money(
    val minorUnits: Long,
    val currency: CurrencyCode,
)

fun sendPayment(amount: Money)
```

#### Swift — smell and refactoring

```swift
// Smell




func sendPayment(amount: Int64, currency: String)

// Refactored




struct Money: Equatable {
    let minorUnits: Int64
    let currency: CurrencyCode
}

struct CurrencyCode: RawRepresentable, Equatable {
    let rawValue: String
}

func sendPayment(amount: Money)
```

### 1.4 Unsafe null handling

#### Kotlin

```kotlin
// Smell: crashes when the value is absent




val userName = response.user!!.name!!

// Safer: absence is a valid result




val userName = response.user?.name ?: return UserResult.MissingName
```

#### Swift

```swift
// Smell: crashes when the value is absent




let userName = response.user!.name!

// Safer: absence is handled explicitly




guard let userName = response.user?.name else {
    return .missingName
}
```

### Refactoring rule

Refactor when the change improves clarity, safety, testability, or future modification. Avoid unrelated large refactors inside a feature merge request; isolate them when possible so the behavioral change remains reviewable.

---

## 2. Design Patterns Commonly Used in Mobile Applications

Patterns are reusable design ideas, not mandatory templates. Use a pattern when it solves a current problem more clearly than straightforward code.

| Pattern | Typical mobile use | Risk when overused |
|---------|--------------------|--------------------|
| Repository | Hides network, database, cache, and SDK data sources behind a stable interface | Becomes a God object containing unrelated business logic |
| Strategy | Swaps validation, sorting, payment, formatting, or loading behavior | Adds unnecessary types when only one behavior exists |
| Observer | Delivers state or events through Flow, StateFlow, Combine, observation, or callbacks | Duplicate subscriptions, lifecycle leaks, or unclear event ownership |
| Factory | Creates objects whose concrete type depends on runtime input | Hides simple construction and dependencies |
| Adapter | Converts one API or model into another expected interface | Becomes a dumping ground for business rules |
| Builder | Constructs objects with many optional values or ordered steps | Duplicates language features such as Kotlin default arguments or Swift initializers |

### 2.1 Repository pattern

The UI or domain layer depends on an interface. The implementation coordinates one or more data sources and decides where data comes from.

#### Kotlin

```kotlin
interface UserRepository {
    suspend fun getUser(id: String): Result<User>
}

class DefaultUserRepository(
    private val remote: UserRemoteDataSource,
    private val local: UserLocalDataSource,
) : UserRepository {
    override suspend fun getUser(id: String): Result<User> {
        return try {
            val user = local.find(id) ?: remote.fetch(id).also {
                local.save(it)
            }
            Result.success(user)
        } catch (cancelled: kotlinx.coroutines.CancellationException) {
            throw cancelled
        } catch (error: Exception) {
            Result.failure(error)
        }
    }
}
```

#### Swift

```swift
protocol UserRepository {
    func user(id: String) async throws -> User
}

final class DefaultUserRepository: UserRepository {
    private let remote: UserRemoteDataSource
    private let local: UserLocalDataSource

    init(remote: UserRemoteDataSource, local: UserLocalDataSource) {
        self.remote = remote
        self.local = local
    }

    func user(id: String) async throws -> User {
        if let cached = try local.find(id: id) {
            return cached
        }

        let user = try await remote.fetch(id: id)
        try local.save(user)
        return user
    }
}
```

### 2.2 Strategy pattern

Strategy is useful when the same operation has multiple real behaviors. The caller depends on the behavior contract rather than branching on a type or flag.

#### Kotlin

```kotlin
fun interface PriceFormatter {
    fun format(minorUnits: Long): String
}

class CheckoutPresenter(
    private val formatter: PriceFormatter,
) {
    fun totalText(total: Long): String = formatter.format(total)
}

val irrFormatter = PriceFormatter {
    amount ->
    "${amount / 10} تومان"
}
```

#### Swift

```swift
protocol PriceFormatting {
    func format(minorUnits: Int64) -> String
}

struct CheckoutPresenter {
    let formatter: any PriceFormatting

    func totalText(total: Int64) -> String {
        formatter.format(minorUnits: total)
    }
}
```

### 2.3 Observer pattern

Use observable streams for a state that can change over time:

- Android: expose immutable `StateFlow`/`Flow`; collect with lifecycle awareness.
- iOS: use the Observation framework, Combine, `AsyncSequence`, or a narrowly scoped callback according to deployment target and architecture.
- Keep ownership clear. A state stream should have one source of truth.
- Do not use a global notification mechanism when a direct dependency or typed stream is clearer.

### Pattern selection questions

Before adding a pattern, ask:

1. What concrete problem does it solve now?
2. Does it reduce coupling or merely move complexity?
3. Can a new team member understand the flow without navigating many files?
4. Is the abstraction supported by at least two real cases, or is it speculative?
5. Can it be tested without platform UI or network dependencies?

---

## 3. SOLID Principles

SOLID helps control responsibilities and dependencies. Apply it pragmatically; small cohesive types are useful, but splitting every function into an interface is not.

### S — Single Responsibility Principle (SRP)

A type should have one primary reason to change.

**Mobile example:** A ViewModel coordinates screen state and user actions. JSON mapping, database operations, and analytics implementations belong in dedicated collaborators.

**Review question:** Does this class combine responsibilities that change for different reasons?

### O — Open/Closed Principle (OCP)

Software entities should be open for extension but closed for unnecessary modification.

**Mobile example:** Add a new payment provider by implementing `PaymentProcessor`, instead of adding another branch to every checkout function.

**Review question:** Will adding the next supported case require editing many stable classes?

### L — Liskov Substitution Principle (LSP)

An implementation must honor the expectations of its abstraction. Replacing one implementation with another should not break valid callers.

**Mobile example:** A `UserRepository` implementation must not return stale cache data when its contract promises a forced refresh, and a fake repository used in tests must follow the same observable behavior.

**Review question:** Does an implementation change the contract, throw unexpected errors, or require special-case checks?

### I — Interface Segregation Principle (ISP)

Clients should not depend on operations they do not use.

**Mobile example:** Prefer `UserReader` and `UserWriter` for clients with different needs instead of a large `UserService` interface that forces mocks and implementations to support unrelated methods.

**Review question:** Does this consumer depend on a broad interface only to call one method?

### D — Dependency Inversion Principle (DIP)

High-level policy should not depend directly on low-level details. Both should depend on suitable abstractions.

#### Kotlin

```kotlin
class LoginUseCase(
    private val authRepository: AuthRepository,
) {
    suspend operator fun invoke(credentials: Credentials): Result<User> =
        authRepository.login(credentials)
}

interface AuthRepository {
    suspend fun login(credentials: Credentials): Result<User>
}
```

#### Swift

```swift
final class LoginUseCase {
    private let authRepository: any AuthRepository

    init(authRepository: any AuthRepository) {
        self.authRepository = authRepository
    }

    func invoke(_ credentials: Credentials) async throws -> User {
        try await authRepository.login(credentials)
    }
}
```

**Review question:** Can the business behavior be tested without constructing the real network, database, SDK, or UI framework?

### SOLID warning signs

- An interface with only one implementation is not automatically wrong, but it needs a reason such as a stable boundary, test seam, or replaceable integration.
- More abstractions do not always mean better design.
- Follow the project's architecture and naming conventions before introducing a new layer.
- Prefer composition and clear dependency injection over deep inheritance hierarchies.

---

## 4. Unit Tests and the AAA Pattern

Use **Arrange–Act–Assert (AAA)** to make a test's behavior obvious:

1. **Arrange:** Build the subject and inputs, configure fakes, and define expected values.
2. **Act:** Execute one behavior.
3. **Assert:** Verify the returned value, state change, or interaction visible at the tested boundary.

### Kotlin example (JUnit)

```kotlin
class CalculateOrderTotalTest {

    @Test
    fun `returns sum of item prices and quantities`() {
        // Arrange
        val calculator = CalculateOrderTotal()
        val items = listOf(
            OrderItem(price = 1_000, quantity = 2),
            OrderItem(price = 500, quantity = 1),
        )

        // Act
        val result = calculator(items)

        // Assert
        assertEquals(2_500, result)
    }
}
```

### Swift example (XCTest)

```swift
final class CalculateOrderTotalTests: XCTestCase {

    func testReturnsSumOfItemPricesAndQuantities() {
        // Arrange
        let calculator = CalculateOrderTotal()
        let items = [
            OrderItem(price: 1_000, quantity: 2),
            OrderItem(price: 500, quantity: 1)
        ]

        // Act
        let result = calculator(items)

        // Assert
        XCTAssertEqual(result, 2_500)
    }
}
```

### Test quality checklist

- Test observable behavior, not private implementation details.
- Keep one behavioral reason for failure per test.
- Use deterministic fakes; avoid real network calls, wall-clock time, randomness, and shared mutable state in unit tests.
- Use descriptive names that state the situation and expected outcome.
- Cover success, failure, empty, boundary, and cancellation cases where relevant.
- For coroutines or async code, use the platform's supported async test facilities and wait for completion explicitly.
- Do not duplicate production logic when calculating expected values.
- A test should fail for a useful reason and make the regression easy to locate.
- Prefer a small number of meaningful assertions about one result over unrelated assertions in the same test.
- Add or update tests when fixing a bug so the original failure is reproduced before the fix.

### What to test at each level

| Level | Focus |
|-------|-------|
| Unit test | Business rules, use cases, ViewModel/state-holder behavior, mappers, validators, reducers |
| Integration test | Repository with data sources, serialization, database queries, navigation boundaries, SDK adapters |
| UI test | Critical user journeys and platform integration that cannot be proven more cheaply |

---

## 5. Documentation

Documentation is part of the change, not a follow-up task. Update existing documentation or add new documentation whenever behavior, setup, architecture, public APIs, or operational knowledge changes.

### README.md baseline

Each application or reusable module should document the relevant items below:

```markdown
# Project or Module Name

## Purpose
What problem this project or module solves.

## Requirements
Required IDE, toolchain, SDK, and supported OS versions.

## Setup
Steps to clone, configure local values, and run the project.

## Build and Test
Commands or IDE schemes/configurations used to build and test.

## Architecture
Main layers/modules, dependency direction, and important decisions.

## Configuration
Required environment values. Use fake examples; never commit secrets.

## Release
Versioning, signing ownership, and release steps or a link to them.

## Troubleshooting
Common failures and their verified solutions.

## Ownership
Responsible team and communication channel.
```

### Update documentation when

- build steps, supported versions, dependencies, or configuration change;
- a new module, public API, feature flag, deep link, permission, or integration is introduced;
- architecture or dependency direction changes;
- a migration or release procedure changes;
- behavior differs from an existing example or diagram;
- a recurring setup or production problem has been solved;
- a design decision has a non-obvious trade-off that future maintainers need to know.

### Code-level documentation

- Use KDoc for Kotlin public APIs and DocC-compatible documentation comments for Swift public APIs.
- Explain the contract, constraints, threading or actor expectations, errors, side effects, and non-obvious decisions.
- Prefer explaining **why** over repeating **what** the code already states.
- Include a short usage example when an API is easy to misuse.
- Keep comments next to the behavior they explain and update them in the same merge request.
- Record important architectural decisions in a short Architecture Decision Record (ADR) when a README section would become too detailed.

### Documentation review questions

- Can a new team member build and run the affected project from the written instructions?
- Are examples still correct after this change?
- Are secrets, private endpoints, personal data, or production credentials excluded?
- Is there one clear source of truth instead of duplicated documents that will drift?

---

## 6. Code Review Concerns

The purpose of code review is to protect and improve the health of the codebase while sharing knowledge. Review the change, not the person.

### Author responsibilities before requesting review

- Keep the merge request focused and reasonably small.
- Re-read the diff and remove debug code, dead code, generated noise, accidental formatting, and unrelated changes.
- Provide a concise description: problem, solution, important decisions, Jira/task link, and Figma/design link when applicable.
- Describe how the change was tested and attach screenshots or recordings for visible UI changes.
- Call out migrations, compatibility risks, security implications, known limitations, and follow-up work.
- Make sure the project builds, relevant tests pass, and documentation is updated.
- Never commit secrets, real signing credentials, tokens, private keys, or sensitive user data.

### Reviewer checklist

#### Correctness and product behavior

- Does the implementation satisfy the stated requirement and acceptance criteria?
- Are empty, error, retry, cancellation, offline, and boundary states handled?
- Is backward compatibility preserved where required?

#### Architecture and design

- Does the change follow module and layer boundaries?
- Are responsibilities cohesive and dependencies directed correctly?
- Is the solution simpler than the problem requires, without speculative abstractions?
- Are design patterns and SOLID principles used to clarify the design rather than decorate it?

#### Readability and maintainability

- Are names, control flow, and types clear without excessive comments?
- Are there code smells, duplication, hidden side effects, or unsafe null assumptions?
- Is behavior placed where future maintainers will expect to find it?

#### Concurrency, lifecycle, and memory

- Android: Are coroutine scopes, Flow collection, cancellation, configuration changes, and process recreation handled correctly?
- iOS: Are tasks cancelled appropriately, UI updates isolated to the main actor, and actor/thread boundaries safe?
- Are listeners, delegates, closures, subscriptions, and callbacks released? Check for strong reference cycles and lifecycle leaks.

#### Security and privacy

- Are inputs and external URLs validated at the correct trust boundary?
- Are authentication, authorization, transport security, and sensitive storage handled by approved components?
- Are logs, analytics, crashes, screenshots, and errors free from secrets and personal data?
- Are WebViews, deep links, exported components, URL schemes, and pasteboard/clipboard behavior reviewed when affected?

#### Performance and user experience

- Is expensive work kept off the UI/main thread?
- Are unnecessary recompositions, renders, allocations, database queries, or network calls avoided?
- Are loading, empty, error, retry, accessibility, localization, dynamic text, dark mode, and supported screen sizes considered?

#### Tests and documentation

- Do tests cover the important behavior and regression risk?
- Are tests readable, deterministic, and organized using AAA?
- Are README files, public API docs, diagrams, setup instructions, and migration notes updated?

### Writing review comments

Use a clear severity so the author knows what action is expected:

- **Blocker:** Must be resolved before merge; correctness, security, data loss, crash, or significant architectural issue.
- **Suggestion:** A recommended improvement that materially improves clarity or maintainability.
- **Question:** The reviewer needs context or wants to confirm intent.
- **Nit:** Optional minor style improvement; never block approval on nits alone.

Good comment:

> **Blocker:** This coroutine outlives the screen and can update a destroyed view. Could we launch it from the ViewModel and expose state, or collect it with the screen lifecycle?

Avoid:

> This is bad code. Rewrite it.

Comments should explain the concern and, when useful, suggest a direction without taking ownership away from the author.

### Approval standard

Approve when the change is correct, understandable, adequately tested, documented where needed, and improves or at least preserves overall code health. Do not require personal stylistic preferences when the code already follows team conventions.

---

## 7. Compact Definition of Done

A mobile change is ready to merge when:

- The requested behavior and relevant failure states work;
- The code follows the project's architecture and conventions;
- No important smell, unsafe shortcut, secret, or unrelated change remains;
- relevant unit/integration/UI tests are added or updated and pass;
- lifecycle, concurrency, memory, privacy, accessibility, and performance risks are addressed;
- README or other documentation is updated when the change affects it;
- The merge-request description explains the change and verification performed;
- Review discussions are resolved and required approvals are complete.

---

## References

- https://refactoring.guru/design-patterns
- https://semaphore.io/blog/aaa-pattern-test-automation
- https://refactoring.guru/refactoring/smells
- https://www.digitalocean.com/community/conceptual-articles/s-o-l-i-d-the-first-five-principles-of-object-oriented-design