# Ayan Mobile Application Architecture Guide

# 1. Purpose

This document defines a simple layered architecture for Ayan Android and iOS applications.

The goal is to keep responsibilities clear between:

- **UI Layer**: Screen, View, ViewController, Fragment, Compose, SwiftUI, ViewModel
- **Domain Layer**: Use cases, business rules, repository interfaces, workflows, DTOs, mappers, UI models, pure helpers
- **Data Layer**: Repository implementations, API, local database, SDK, cache

This structure follows Android’s recommended app architecture: apps should have at least a **UI layer** and a **data layer**, and can add a **domain layer** to simplify and reuse logic between UI and data.

Use this guide to decide where code belongs, keep screen state separate from business logic, and reuse shared processes across related features.

---

# 2. Main Architecture Shape

```mermaid
flowchart TD
    UI[UI Layer<br/>Screen / ViewController / Fragment / Compose / SwiftUI]
    VM[ViewModel<br/>State Holder + UI Logic]
    UC[Domain Layer<br/>Use Cases + Workflows + Repository Interfaces + DTOs + Mappers + UI Models]
    Repo[Data Layer<br/>Repository Implementations]
    DS[Data Sources<br/>API / Database / SDK / Cache]

    UI --> VM
    VM --> UC
    UC --> Repo
    Repo --> DS
```

### Dependency Rule

Runtime calls flow from UI through Domain to Data. Source-code dependencies follow dependency inversion: both UI and Data depend on contracts and models owned by Domain.

```mermaid
flowchart LR
    UI[UI Layer] --> Domain[Domain Layer]
    Data[Data Layer] --> Domain
```

The Domain layer must not import the Data layer. The Data layer depends on repository interfaces and DTOs defined in Domain. The Data layer must not know about UI state or UI framework classes. The Domain layer owns framework-independent UI models, but it must not know about Android `Context`, Fragment, Activity, ViewController, SwiftUI View, UIKit View, navigation, or platform-specific UI state.

---

# 3. Layer-by-Layer Responsibilities

---

## 3.1 UI Layer

The UI layer displays application data and reacts to user actions.

### Android

- `Activity`
- `Fragment`
- `Composable`
- `ViewModel`
- UI state classes
- UI event classes

### iOS

- `ViewController`
- `UIView`
- `SwiftUI View`
- `ViewModel`
- UI state classes
- UI actions/events

> UI models do not live in this layer. They are framework-independent output models owned by the domain layer. The UI layer consumes them through UI state.

---

## 3.2 ViewModel Responsibility

The ViewModel is a **state holder**.

### ViewModel should do

- Expose UI state
- Receive UI events
- Call use cases directly or through a workflow
- Map returned values or output callbacks to UI state
- Handle loading, success, and error state
- Own or participate in lifecycle-managed work and handle cancellation
- Preserve state for the lifetime of the screen’s state holder

### ViewModel should not do

- Call API directly
- Build request body with complex business rules
- Parse raw API response
- Access database directly
- Contain reusable business logic
- Contain large mapping logic
- Know about SDK internals
- Know about `Activity`, `Fragment`, `ViewController`, or navigation details

---

## 3.3 Domain Layer

The domain layer sits between UI and data.

### Includes

- Use cases
- Workflows for reusable process logic across related features (see Section 7)
- DTOs
- Mappers
- UI models
- **Repository interfaces**
- Business helpers
- Validators
- Formatters related to business logic
- Pure, framework-independent transformations

### Domain layer should do

- Hold one business action per use case
- Define repository contracts (interfaces)
- Validate business rules
- Coordinate repository calls inside use cases
- Keep reusable process decisions in workflows
- Define workflow input and output contracts without depending on concrete ViewModels
- Convert DTOs directly to UI models
- Provide framework-independent UI models to ViewModels
- Reuse logic between multiple ViewModels
- Be easy to unit test

### Domain layer should not do

- Know about UI frameworks, views, navigation, or UI state
- Know about Android or iOS framework classes
- Know about Retrofit, Ktor, Alamofire, URLSession details
- Know about database implementation details
- Depend on Android- or iOS-specific formatting APIs

### Domain Layer Model Types

- **DTO**: Represents the network, database, SDK, or other external data contract. DTOs live in Domain so repository contracts and mappers use a shared, platform-independent type.
- **UI model**: Framework-independent, presentation-ready data produced by Domain and consumed through UI state. A use case can return it; a workflow can return it or deliver it through an output callback.
- **Mapper**: Converts DTOs directly to UI models. Mappers must be pure and must not depend on Android or iOS UI frameworks.

---

## 3.4 Use Case Responsibility

Every use case must expose its action through `invoke`. Always call it explicitly as `myUseCase.invoke(...)` in ViewModels, workflows, other use cases, and tests. Kotlin declares `suspend operator fun invoke(...)`; Swift declares `func invoke(...) async throws`. Do not use implicit operator calls, `execute`, or `callAsFunction` for use-case actions.

A use case should represent **one business action**, even when it requires several API calls. Workflows reuse the process logic that connects actions across related features (Section 7).

Kotlin use cases must return `kotlin.Result<T>` (`Result<Unit>` for actions without a value), including validation failures. ViewModels handle results directly with `fold`, `onSuccess`/`onFailure`, or `getOrElse`; do not use `getOrThrow()`, `try/catch`, or `runCatching` around use-case calls. Propagate coroutine cancellation rather than wrapping it in `Result.failure`.

Kotlin examples follow the [Kotlin formatting rules](Mobile-team-code-quality.md#kotlin-formatting): start a new line after each block-opening `{` and keep statements on separate lines.

### Good use case names

```
GetBillInfoUseCase
PayBillUseCase
ValidateBillPaymentUseCase
GetPaymentHistoryUseCase
RefreshUserProfileUseCase
```

### Bad use case names

```
BillManager
PaymentHelper
MainUseCase
CommonUseCase
DoEverythingUseCase
```

---

## 3.5 Domain Helpers

Helpers are allowed, but they must have a clear purpose.

### Good helpers

```
BillValidator
PaymentAmountFormatter
NationalCodeValidator
PhoneNumberNormalizer
DateRangeCalculator
```

### Bad helpers

```
Utils
CommonUtils
AppHelper
GeneralHelper
Manager
```

Example:

```kotlin
class BillValidator {
    fun isValidBillId(billId: String): Boolean {
        return billId.length in 6..13 && billId.all {
            it in '0'..'9'
        }
    }
}
```

---

## 3.6 Data Layer

The data layer contains **repository implementations** and data sources.

### Includes

- Repository implementations
- API services
- Local database data sources
- Cache data sources
- SDK wrappers

### Data layer should do

- Implement repository interfaces defined in domain layer
- Fetch data from network
- Fetch data from local storage
- Save data to cache or database
- Hide API/database/SDK details from domain and UI
- Deserialize external responses into DTOs defined in the domain layer
- Decide which data source should be used

### Data layer should not do

- Define repository interfaces
- Know about UI state
- Return ViewModel state
- Return Android/iOS view models
- Define DTOs, UI models, or mappers
- Show errors directly to user
- Navigate
- Access UI components

---

# 4. Recommended Feature Flow

Example feature: **Bill Info**, using a direct use-case call and a returned result. There is no shared process to extract here. Section 7 adds workflows for related features and shows both return-value and callback communication.

```mermaid
sequenceDiagram
    participant UI as UI Screen
    participant VM as BillInfoViewModel
    participant UC as GetBillInfoUseCase
    participant Repo as BillRepositoryImpl (via BillRepository)
    participant API as BillRemoteDataSource

    UI->>VM: onSubmitBill(billId, paymentId)
    VM->>UC: invoke(billId, paymentId)
    UC->>UC: validate input
    UC->>Repo: getBillInfo(billId, paymentId)
    Repo->>API: fetchBillInfo()
    API-->>Repo: BillInfoDto
    Repo-->>UC: Result<BillInfoDto>
    UC->>UC: map DTO to UI model
    UC-->>VM: Result<BillInfoUiModel>
    VM-->>UI: BillInfoUiState.Success
```

---

# 5. Android Sample

This sample uses Kotlin `Result` for ordinary use-case failures and propagates cancellation. Standard Android imports and app-specific UI/API implementations are omitted. Error strings illustrate UI-owned messages; use localization resources in production.

## 5.1 Package Shape

```
billinfo/
├── ui/
│   ├── BillInfoFragment.kt
│   ├── BillInfoScreen.kt
│   ├── BillInfoViewModel.kt
│   ├── BillInfoUiState.kt
│   └── BillInfoUiEvent.kt
│
├── domain/
│   ├── dto/
│   │   └── BillInfoDto.kt
│   ├── uimodel/
│   │   └── BillInfoUiModel.kt
│   ├── mapper/
│   │   └── BillInfoMapper.kt
│   ├── repository/
│   │   └── BillRepository.kt
│   ├── usecase/
│   │   ├── GetBillInfoUseCase.kt
│   │   └── GetBillInfoUseCaseImpl.kt
│   └── helper/
│       └── BillValidator.kt
│
└── data/
    ├── repository/
    │   └── BillRepositoryImpl.kt
    ├── remote/
    │   ├── BillRemoteDataSource.kt
    │   ├── BillRemoteDataSourceImpl.kt
    │   └── BillApiService.kt
    └── local/
        ├── BillLocalDataSource.kt
        ├── BillLocalDataSourceImpl.kt
        └── DB.kt
```

---

## 5.2 DTO, UI Model, and Mapper (Domain Layer)

```kotlin
data class BillInfoDto(
    val billId: String,
    val paymentId: String,
    val amount: Long,
    val title: String,
    val paid: Boolean
)

data class BillInfoUiModel(
    val billId: String,
    val paymentId: String,
    val amount: Long,
    val title: String,
    val isPaid: Boolean
)

class BillInfoMapper {
    fun toUiModel(dto: BillInfoDto): BillInfoUiModel {
        return BillInfoUiModel(
            billId = dto.billId,
            paymentId = dto.paymentId,
            amount = dto.amount,
            title = dto.title,
            isPaid = dto.paid
        )
    }
}
```

---

## 5.3 Repository Interface (Domain Layer)

```kotlin
interface BillRepository {
    suspend fun getBillInfo(
        billId: String,
        paymentId: String
    ): Result<BillInfoDto>
}
```

---

## 5.4 Repository Implementation (Data Layer)

```kotlin
class BillRepositoryImpl(
    private val remoteDataSource: BillRemoteDataSource
) : BillRepository {

    override suspend fun getBillInfo(
        billId: String,
        paymentId: String
    ): Result<BillInfoDto> {
        return try {
            Result.success(remoteDataSource.getBillInfo(billId, paymentId))
        } catch (cancelled: kotlinx.coroutines.CancellationException) {
            throw cancelled
        } catch (error: Exception) {
            Result.failure(error)
        }
    }
}
```

---

## 5.5 Remote Data Source

```kotlin
interface BillRemoteDataSource {
    suspend fun getBillInfo(
        billId: String,
        paymentId: String
    ): BillInfoDto
}

class BillRemoteDataSourceImpl(
    private val apiService: BillApiService
) : BillRemoteDataSource {
    override suspend fun getBillInfo(
        billId: String,
        paymentId: String
    ): BillInfoDto {
        return apiService.getBillInfo(
            billId = billId,
            paymentId = paymentId
        )
    }
}
```

---

## 5.6 Use Case

```kotlin
interface GetBillInfoUseCase {
    suspend operator fun invoke(
        billId: String,
        paymentId: String
    ): Result<BillInfoUiModel>
}

class GetBillInfoUseCaseImpl(
    private val billRepository: BillRepository,
    private val billValidator: BillValidator,
    private val billInfoMapper: BillInfoMapper
) : GetBillInfoUseCase {
    override suspend operator fun invoke(
        billId: String,
        paymentId: String
    ): Result<BillInfoUiModel> {
        if (!billValidator.isValidBillId(billId)) {
            return Result.failure(IllegalArgumentException("Invalid bill id"))
        }

        if (paymentId.isBlank()) {
            return Result.failure(IllegalArgumentException("Invalid payment id"))
        }

        return billRepository.getBillInfo(
            billId = billId,
            paymentId = paymentId
        ).map {
            dto ->
            billInfoMapper.toUiModel(dto)
        }
    }
}
```

---

## 5.7 UI State

```kotlin
sealed interface BillInfoUiState {
    data object Idle : BillInfoUiState
    data object Loading : BillInfoUiState
    data class Success(val billInfo: BillInfoUiModel) : BillInfoUiState
    data class Error(val message: String) : BillInfoUiState
}
```

---

## 5.8 ViewModel

```kotlin
class BillInfoViewModel(
    private val getBillInfoUseCase: GetBillInfoUseCase
) : ViewModel() {
    private val _uiState = MutableStateFlow<BillInfoUiState>(BillInfoUiState.Idle)
    val uiState = _uiState.asStateFlow()
    private var loadJob: Job? = null

    fun getBillInfo(billId: String, paymentId: String) {
        if (loadJob?.isActive == true) return
        loadJob = viewModelScope.launch {
            _uiState.value = BillInfoUiState.Loading
            val result = getBillInfoUseCase.invoke(billId, paymentId)
            ensureActive()
            _uiState.value = result.fold(onSuccess = {
                BillInfoUiState.Success(it)
            }, onFailure = {
                BillInfoUiState.Error("Could not load bill details.")
            })
        }
    }
}
```

---

## 5.9 UI Screen

```kotlin
@Composable
fun BillInfoScreen(
    uiState: BillInfoUiState,
    onSubmitClick: (billId: String, paymentId: String) -> Unit
) {
    when (uiState) {
        BillInfoUiState.Idle -> {
            BillInfoForm(onSubmitClick = onSubmitClick)
        }

        BillInfoUiState.Loading -> {
            LoadingView()
        }

        is BillInfoUiState.Success -> {
            BillInfoContent(billInfo = uiState.billInfo)
        }

        is BillInfoUiState.Error -> {
            ErrorView(message = uiState.message)
        }
    }
}
```

---

# 6. iOS Sample

This sample expresses the same direct use-case flow with Swift `async throws`. The ViewModel is isolated to the main actor, and the caller owns the task lifetime.

## 6.1 Folder Shape

```
BillInfo/
├── UI/
│   ├── BillInfoViewController.swift
│   ├── BillInfoView.swift
│   ├── BillInfoViewModel.swift
│   └── BillInfoUIState.swift
│
├── Domain/
│   ├── DTO/
│   │   └── BillInfoDTO.swift
│   ├── UIModel/
│   │   └── BillInfoUIModel.swift
│   ├── Mapper/
│   │   └── BillInfoMapper.swift
│   ├── Repository/
│   │   └── BillRepository.swift
│   ├── UseCase/
│   │   ├── GetBillInfoUseCase.swift
│   │   └── GetBillInfoUseCaseImpl.swift
│   └── Helper/
│       └── BillValidator.swift
│
└── Data/
    ├── Repository/
    │   └── BillRepositoryImpl.swift
    ├── Remote/
    │   ├── BillRemoteDataSource.swift
    │   ├── BillRemoteDataSourceImpl.swift
    │   └── BillAPIService.swift
    └── Local/
        ├── BillLocalDataSource.swift
        ├── BillLocalDataSourceImpl.swift
        └── DB.swift
```

---

## 6.2 Swift DTO, UI Model, and Mapper (Domain Layer)

```swift
struct BillInfoDTO: Decodable, Sendable {
    let billId: String
    let paymentId: String
    let amount: Int64
    let title: String
    let paid: Bool
}

struct BillInfoUIModel: Sendable {
    let billId: String
    let paymentId: String
    let amount: Int64
    let title: String
    let isPaid: Bool
}

struct BillInfoMapper: Sendable {
    func toUIModel(_ dto: BillInfoDTO) -> BillInfoUIModel {
        BillInfoUIModel(
            billId: dto.billId,
            paymentId: dto.paymentId,
            amount: dto.amount,
            title: dto.title,
            isPaid: dto.paid
        )
    }
}
```

---

## 6.3 Swift Repository Interface (Domain Layer)

```swift
protocol BillRepository: Sendable {
    func getBillInfo(
        billId: String,
        paymentId: String
    ) async throws -> BillInfoDTO
}
```

---

## 6.4 Swift Repository Implementation (Data Layer)

```swift
// Data-source contract; the API implementation is app-specific and omitted.
protocol BillRemoteDataSource: Sendable {
    func getBillInfo(billId: String, paymentId: String) async throws -> BillInfoDTO
}

final class BillRepositoryImpl: BillRepository {

    private let remoteDataSource: BillRemoteDataSource

    init(remoteDataSource: BillRemoteDataSource) {
        self.remoteDataSource = remoteDataSource
    }

    func getBillInfo(
        billId: String,
        paymentId: String
    ) async throws -> BillInfoDTO {
        try await remoteDataSource.getBillInfo(
            billId: billId,
            paymentId: paymentId
        )
    }
}
```

---

## 6.5 Swift Use Case

```swift
import Foundation

enum BillInfoError: Error {
    case invalidBillId
    case invalidPaymentId
}

// Illustrative rule, matching the Kotlin helper; adapt to the service contract.
struct BillValidator: Sendable {
    func isValidBillId(_ billId: String) -> Bool {
        (6...13).contains(billId.count) && billId.allSatisfy { $0 >= "0" && $0 <= "9" }
    }
}

protocol GetBillInfoUseCase: Sendable {
    func invoke(
        billId: String,
        paymentId: String
    ) async throws -> BillInfoUIModel
}

final class GetBillInfoUseCaseImpl: GetBillInfoUseCase {

    private let repository: BillRepository
    private let validator: BillValidator
    private let mapper: BillInfoMapper

    init(
        repository: BillRepository,
        validator: BillValidator,
        mapper: BillInfoMapper
    ) {
        self.repository = repository
        self.validator = validator
        self.mapper = mapper
    }

    func invoke(
        billId: String,
        paymentId: String
    ) async throws -> BillInfoUIModel {
        guard validator.isValidBillId(billId) else {
            throw BillInfoError.invalidBillId
        }

        guard !paymentId.trimmingCharacters(in: .whitespacesAndNewlines).isEmpty else {
            throw BillInfoError.invalidPaymentId
        }

        let dto = try await repository.getBillInfo(
            billId: billId,
            paymentId: paymentId
        )

        return mapper.toUIModel(dto)
    }
}
```

---

## 6.6 Swift ViewModel

Await `getBillInfo` from a lifecycle-managed task, such as SwiftUI `.task`, or a task stored and cancelled by the ViewController when its work is no longer needed.

```swift
import Combine

enum BillInfoUIState {
    case idle
    case loading
    case success(BillInfoUIModel)
    case error(String)
}

@MainActor
final class BillInfoViewModel: ObservableObject {
    @Published private(set) var state: BillInfoUIState = .idle
    private let getBillInfoUseCase: any GetBillInfoUseCase
    private var isLoading = false

    init(getBillInfoUseCase: any GetBillInfoUseCase) {
        self.getBillInfoUseCase = getBillInfoUseCase
    }

    func getBillInfo(billId: String, paymentId: String) async {
        guard !isLoading else { return }
        isLoading = true
        let previousState = state
        state = .loading
        defer { isLoading = false }

        do {
            let billInfo = try await getBillInfoUseCase.invoke(
                billId: billId, paymentId: paymentId
            )
            try Task.checkCancellation()
            state = .success(billInfo)
        } catch is CancellationError {
            state = previousState
        } catch {
            state = Task.isCancelled
                ? previousState
                : .error("Could not load bill details.")
        }
    }
}
```

---

# 7. Workflow: Reuse Logic Across Related Features

A **workflow** contains reusable process logic for a group of related features. It follows **DRY (Don’t Repeat Yourself)**: write shared decisions and steps once instead of duplicating them in each feature’s ViewModel. It calls use cases, decides which steps apply, handles agreed failure rules, and combines results. The ViewModel receives its results through return values or output callbacks and turns them into screen state.

For example, inquiry features can share rules for loading required settings, tolerating unavailable recent inquiries, and loading basket count only for supported services. Individual workflow methods may forward a call, but the workflow as a whole should remove real duplication.

A ViewModel **has a workflow** through an injected interface or protocol. It does not need to inherit from a large `BaseServiceViewModel` to reuse those operations.

## 7.1 When to Use a Workflow

| Situation | Use | Example |
|-----------|-----|---------|
| A screen needs one independent action | A use case directly | Load bill details. |
| One business action needs several API calls | One use case with internal steps | Get a payment token, submit payment details, and return the gateway URL. |
| A group of related features repeats decisions and steps | A workflow | Load inquiry data, update recent inquiries, and register an invoice when requested. |

Reusing the same use case in two ViewModels is not, by itself, a reason to add a workflow. Extract a workflow when the related features repeat process decisions and steps.

## 7.2 Where It Lives and What It Owns

In this guide, workflow contracts and implementations live in `domain/workflow/` on Android and `Domain/Workflow/` on iOS. They use domain use-case contracts and deliver domain models by returning them or calling an output interface or protocol (see Section 7.4). A workflow is an optional part of Domain, not a fourth architecture layer.

```mermaid
flowchart TD
    UI[Screen / ViewController] --> VM[ViewModel: owns screen state]
    VM --> WF[Domain Workflow: coordinates use cases]
    VM --> UC[Domain Use Cases: perform business actions]
    WF --> UC
    UC --> Repo[Repository Interface]
    Repo --> Impl[Data: Repository Implementation]
```

The ViewModel may still call a service-specific use case directly. Keep each workflow focused on one related feature group, such as inquiries. Reuse the implementation across those features; this does not require a global singleton or shared mutable screen data. Configure each workflow with the service’s use cases and capabilities in the dependency setup.

Rules for a single action stay in its use case or validator. Rules that connect actions for the feature group belong in the workflow. For example, `RegisterInvoiceUseCase` validates an invoice; `InquiryResultWorkflow` decides which shared steps apply to the inquiry process. Neither rule belongs in each screen’s ViewModel.

Form feedback such as showing a missing-field hint belongs in the ViewModel. Business rules such as whether an identifier or payment amount is valid belong in a domain validator or use case. Building a simple input object in the ViewModel is fine; calculating business values there is not.

The following examples use Kotlin coroutines and Swift async/await. Section 7.3 uses constructor-injected callbacks; Section 7.4 summarizes communication and ownership rules.

## 7.3 Example: Workflow with a Constructor Callback

The ViewModel implements the callback contract. The app's dependency setup passes that callback and the use cases into the workflow's constructor.

1. The ViewModel calls `loadInitialData(id)`.
2. The workflow loads configuration.
3. If configuration requires an eligibility check, the workflow runs that check.
4. The workflow loads the inquiry result and delivers success or the first required-step failure through its callback. Kotlin passes a `Result`; Swift uses separate success and failure methods.

This shared branch belongs in the workflow so related ViewModels do not repeat it. The eligibility use case owns the actual business validation. Cancellation stops the operation without an error callback.

The callback is nullable so it can be detached. **Nullable alone does not prevent memory leaks.** Android must clear a stored callback when its owner is cleared. Swift uses a `weak` callback so the workflow does not retain its ViewModel.

### Android: Contracts and Workflow

These types live in Domain. Following the team convention, Kotlin repositories and use cases pass `kotlin.Result` for success and ordinary failures. Workflows and ViewModels handle that result directly without `getOrThrow()` or `try/catch`. Coroutine cancellation must propagate, never be wrapped in `Result.failure`.

```kotlin
import kotlinx.coroutines.currentCoroutineContext
import kotlinx.coroutines.ensureActive

data class InquiryConfig(val requiresEligibilityCheck: Boolean)
data class InquiryInitialDataUiModel(val id: String, val title: String)

interface ConfigUseCase {
    suspend operator fun invoke(): Result<InquiryConfig>
}

interface InquiryResultUseCase {
    suspend operator fun invoke(id: String): Result<InquiryInitialDataUiModel>
}

interface CheckInquiryEligibilityUseCase {
    suspend operator fun invoke(id: String): Result<Unit>
}

interface InquiryResultWorkflowCallback {
    fun onInitialDataResult(result: Result<InquiryInitialDataUiModel>)
}

interface InquiryResultWorkflow {
    suspend fun loadInitialData(id: String)
    fun clearCallback()
}

class CallbackInquiryWorkflowImpl(
    private var workflowCallback: InquiryResultWorkflowCallback?,
    private val inquiryResultUseCase: InquiryResultUseCase,
    private val configUseCase: ConfigUseCase,
    private val checkEligibilityUseCase: CheckInquiryEligibilityUseCase
) : InquiryResultWorkflow {
    override suspend fun loadInitialData(id: String) {
        val config = configUseCase.invoke().getOrElse {
            error ->
            deliver(Result.failure(error))
            return
        }
        if (config.requiresEligibilityCheck) {
            checkEligibilityUseCase.invoke(id).getOrElse {
                error ->
                deliver(Result.failure(error))
                return
            }
        }
        deliver(inquiryResultUseCase.invoke(id))
    }

    private suspend fun deliver(result: Result<InquiryInitialDataUiModel>) {
        currentCoroutineContext().ensureActive()
        workflowCallback?.onInitialDataResult(result)
    }

    override fun clearCallback() {
        workflowCallback = null
    }
}
```

Callbacks and `clearCallback()` run on the caller's main-thread context. Use cases must move blocking work off that thread and cooperate with cancellation. The workflow stops at the first failed step and passes its failure to the ViewModel.

### Android: ViewModel and Cleanup

Inject a factory so the ViewModel can pass `this` into the workflow constructor without depending on the concrete implementation. The factory must only construct the workflow; it must not start work or invoke callbacks during ViewModel initialization.

```kotlin
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.Job
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.launch

sealed interface InquiryUiState {
    data object Idle : InquiryUiState
    data object Loading : InquiryUiState
    data class Content(val data: InquiryInitialDataUiModel) : InquiryUiState
    data class Error(val message: String) : InquiryUiState
}

class InquiryViewModel(
    createWorkflow: (InquiryResultWorkflowCallback) -> InquiryResultWorkflow
) : ViewModel(), InquiryResultWorkflowCallback {
    private val _state = MutableStateFlow<InquiryUiState>(InquiryUiState.Idle)
    val state = _state.asStateFlow()
    private val workflow = createWorkflow(this)
    private var loadJob: Job? = null

    fun load(id: String) {
        if (loadJob?.isActive == true) return
        loadJob = viewModelScope.launch {
            _state.value = InquiryUiState.Loading
            workflow.loadInitialData(id)
        }
    }

    override fun onInitialDataResult(result: Result<InquiryInitialDataUiModel>) {
        _state.value = result.fold(onSuccess = {
            InquiryUiState.Content(it)
        }, onFailure = {
            InquiryUiState.Error("Could not load inquiry.")
        })
    }

    override fun onCleared() {
        loadJob?.cancel()
        workflow.clearCallback()
        super.onCleared()
    }
}
```

In the app's ViewModel factory or dependency setup, supply the workflow factory using the configured use cases:

```kotlin
val viewModel = InquiryViewModel {
    callback ->
    CallbackInquiryWorkflowImpl(
        workflowCallback = callback,
        inquiryResultUseCase = inquiryResultUseCase,
        configUseCase = configUseCase,
        checkEligibilityUseCase = checkEligibilityUseCase
    )
}
```

Create the ViewModel through the app's lifecycle-aware ViewModel provider. When it is cleared, `viewModelScope` is cancelled and `onCleared()` detaches the callback. Kotlin has no Swift-style `deinit`; do not use a finalizer for this cleanup. A nullable callback is still a strong reference until it is cleared. Avoid keeping this screen-owned workflow in a singleton.

### iOS: Contracts and Workflow

The same process uses a class-bound callback protocol and a nullable `weak` property. The workflow's coordination and callbacks are isolated to `@MainActor`; the use cases remain responsible for keeping blocking work off the main thread. Domain does not import UI frameworks.

```swift
struct InquiryConfig: Sendable {
    let requiresEligibilityCheck: Bool
}

struct InquiryInitialDataUIModel: Sendable {
    let id: String
    let title: String
}

protocol ConfigUseCase: Sendable {
    func invoke() async throws -> InquiryConfig
}

protocol InquiryResultUseCase: Sendable {
    func invoke(id: String) async throws -> InquiryInitialDataUIModel
}

protocol CheckInquiryEligibilityUseCase: Sendable {
    func invoke(id: String) async throws
}

@MainActor
protocol InquiryResultWorkflowCallback: AnyObject {
    func onInitialDataLoaded(_ data: InquiryInitialDataUIModel)
    func onInitialDataFailed(_ error: any Error)
}

@MainActor
protocol InquiryResultWorkflow: AnyObject {
    func loadInitialData(id: String) async
    func clearCallback()
}

@MainActor
final class CallbackInquiryWorkflowImpl: InquiryResultWorkflow {
    private weak var workflowCallback: (any InquiryResultWorkflowCallback)?
    private let inquiryResultUseCase: any InquiryResultUseCase
    private let configUseCase: any ConfigUseCase
    private let checkEligibilityUseCase: any CheckInquiryEligibilityUseCase

    init(
        workflowCallback: (any InquiryResultWorkflowCallback)?,
        inquiryResultUseCase: any InquiryResultUseCase,
        configUseCase: any ConfigUseCase,
        checkEligibilityUseCase: any CheckInquiryEligibilityUseCase
    ) {
        self.workflowCallback = workflowCallback
        self.inquiryResultUseCase = inquiryResultUseCase
        self.configUseCase = configUseCase
        self.checkEligibilityUseCase = checkEligibilityUseCase
    }

    func loadInitialData(id: String) async {
        let data: InquiryInitialDataUIModel
        do {
            try Task.checkCancellation()
            let config = try await configUseCase.invoke()
            try Task.checkCancellation()
            if config.requiresEligibilityCheck {
                try await checkEligibilityUseCase.invoke(id: id)
            }
            try Task.checkCancellation()
            data = try await inquiryResultUseCase.invoke(id: id)
        } catch is CancellationError {
            return
        } catch {
            guard !Task.isCancelled else { return }
            workflowCallback?.onInitialDataFailed(error)
            return
        }
        guard !Task.isCancelled else { return }
        workflowCallback?.onInitialDataLoaded(data)
    }

    func clearCallback() {
        workflowCallback = nil
    }
}
```

### iOS: ViewModel and Deinitialization

As on Android, the injected factory only constructs the workflow. It receives the ViewModel after its stored properties have initial values. The optional workflow property allows this initialization order without a force unwrap.

```swift
import Combine

enum InquiryUIState {
    case idle
    case loading
    case content(InquiryInitialDataUIModel)
    case error(String)
}

@MainActor
final class InquiryViewModel: ObservableObject, InquiryResultWorkflowCallback {
    @Published private(set) var state: InquiryUIState = .idle
    private var workflow: (any InquiryResultWorkflow)? = nil
    private var isLoading = false

    init(
        createWorkflow: (any InquiryResultWorkflowCallback) -> any InquiryResultWorkflow
    ) {
        workflow = createWorkflow(self)
    }

    // Await from a lifecycle-managed task, as in Section 6.6.
    func load(id: String) async {
        guard !isLoading, let workflow else { return }
        isLoading = true
        let previousState = state
        state = .loading
        defer {
            isLoading = false
            if case .loading = state { state = previousState }
        }
        await workflow.loadInitialData(id: id)
    }

    func onInitialDataLoaded(_ data: InquiryInitialDataUIModel) {
        state = .content(data)
    }

    func onInitialDataFailed(_ error: any Error) {
        state = .error("Could not load inquiry.")
    }
}
```

The ViewModel owns the workflow, but the workflow's `weak` callback does not own the ViewModel. When the ViewModel is deinitialized, that callback automatically becomes `nil`. An optional strong callback would still create a retain cycle; setting it to `nil` only inside `deinit` cannot fix a cycle that prevents `deinit` from running.

In the app's main-actor dependency setup, supply the configured use cases through the factory:

```swift
let viewModel = InquiryViewModel { callback in
    CallbackInquiryWorkflowImpl(
        workflowCallback: callback,
        inquiryResultUseCase: inquiryResultUseCase,
        configUseCase: configUseCase,
        checkEligibilityUseCase: checkEligibilityUseCase
    )
}
```

A weak callback does not cancel work. The screen must cancel its task when the load is no longer needed. An active call to a ViewModel's async method can keep the ViewModel alive until the call finishes, so do not rely on `deinit` to cancel that same call. Use cases must cooperate with cancellation.

## 7.4 Communication and Callback Rules

Return values and callbacks are both valid communication styles. Prefer a returned model for a new operation with one final result. Use a callback contract when the feature group uses delegates/listeners or needs named notifications. The examples in Section 7.3 show the constructor-callback style; their process logic lives directly in the workflow.

- **Inject the callback through the constructor.** `loadInitialData(id)` receives operation input, not a callback. A factory connects the ViewModel to the workflow during dependency setup.
- **Make a stored callback nullable and define cleanup.** Android clears it in `onCleared()`. Swift stores it as `weak` with an `AnyObject` protocol, so deinitialization clears it automatically. `clearCallback()` allows explicit detachment on both platforms.
- **Deliver one final outcome.** Report success or an ordinary error once while the callback is attached. Cancellation or a detached callback produces no result notification. Do not return the same final model and also send a completion callback.
- **Keep UI state in the ViewModel.** Callbacks carry domain data or errors. The ViewModel decides loading, content, and localized error messages.
- **Keep work tied to its caller.** These workflows do not start separate tasks. The ViewModel or screen owns cancellation; clearing a callback alone does not stop the work.
- **Use one workflow instance per callback owner.** Do not share a mutable callback between screens. These ViewModels ignore overlapping loads; concurrent requests need request IDs or another explicit stale-result policy.
- **Keep callback delivery on the main thread.** Android uses the caller's main-thread coroutine context; Swift uses `@MainActor`. Do not hold a separate strong callback reference across suspended work.

## 7.5 Other Inquiry Actions

Use separate, clearly named methods for separate user actions. Opening a screen must not automatically register an invoice. Each result below can be returned or delivered through the operation’s output callback.

| Workflow method | Use case it calls | Result delivered to the ViewModel |
|-----------------|-------------------|---------------------------------|
| `loadInitialData(id)` | Configuration, conditional eligibility check, and inquiry result | Initial inquiry data |
| `setBookmark(input)` | Update query bookmark | Updated recent inquiries |
| `deleteQuery(input)` | Delete query | Updated recent inquiries |
| `updateNote(input)` | Update query note | Updated recent inquiries |
| `registerInvoice(input)` | Register invoice | Invoice result or a required next step, such as OTP |
| `updateAutoPay(input)` | Add or update automatic payment | Automatic-payment result |

For invoice registration, the ViewModel creates the input from the form and calls the workflow. The use case validates business rules and performs the operation. If the result requires OTP or payment, the ViewModel exposes that result as state or an event; the UI presents the next screen. The workflow must not open a popup or navigate.

## 7.6 Do and Do Not Rules

| Do | Do not | Example |
|----|--------|---------|
| Inject a workflow interface or protocol. | Construct concrete workflows inside each ViewModel. | Inject a workflow factory; pass the ViewModel callback into the workflow constructor and use a fake workflow in tests. |
| Move shared process decisions into the workflow. | Copy the same branches and failure handling into related ViewModels, or create a wrapper that only renames a use-case call. | Keep the configuration-based eligibility branch in `InquiryResultWorkflow`. |
| Share behavior through composition. | Add shared use cases and screen state to a large base ViewModel. | `InquiryViewModel(createWorkflow)` reuses shared operations without inheriting from `BaseServiceViewModel`. |
| Keep one screen-state owner in the ViewModel. | Publish competing screen states from both workflow and ViewModel. | Workflow delivers initial data; ViewModel sets `Content` / `.content`. |
| Keep business validation in use cases or domain validators. | Make a ViewModel the only place that checks business rules. | Invoice registration validates the identifier even if the form already checked it. |
| Call use cases from the workflow. | Call API clients, databases, or SDKs directly from it. | Call `configUseCase.invoke()`, not `api.fetchConfig()`. |
| Give each workflow a focused feature-group purpose. | Build an app-wide `CommonWorkflow` for unrelated operations. | Keep inquiry operations separate from profile editing. |
| Declare which failures are optional. | Hide every failure behind empty data. | Recent inquiries may be unavailable; failed settings must produce an error. |
| Tie asynchronous work to its caller's lifecycle. | Start detached jobs or turn cancellation into a normal error. | Use `viewModelScope`; await Swift work from a managed task. |
| Combine independent initial results before publishing content. | Trigger a separate full-screen loading cycle for every initial request. | Deliver settings, recent inquiries, and supported basket count together. |
| Wait for dependent steps and explicit user actions. | Run dependent steps in parallel or retry mutations blindly. | Register an invoice only after valid input and submission; retry only under the operation's duplicate-prevention policy. |

**Do not — give UI objects to the workflow:**

```kotlin
// Wrong: the workflow must not control a Fragment.
workflow.loadInitialData(fragment)
```

```swift
// Wrong: the workflow must not present screens.
workflow.registerInvoice(input: input, presenting: viewController)
```

Cancellation checks follow [Kotlin’s](https://kotlinlang.org/api/kotlinx.coroutines/kotlinx-coroutines-core/kotlinx.coroutines/ensure-active.html) `ensureActive` and [Swift’s cooperative cancellation model](https://docs.swift.org/latest/documentation/swift/task/cancel%28%29/).

---

# 8. What Belongs Where?

| Logic | UI Layer | Domain Layer | Data Layer |
|-------|----------|--------------|------------|
| Show loading | Yes | No | No |
| Show error message | Yes | No | No |
| Validate bill ID | No | Yes | No |
| Define DTO | No | Yes | No |
| Define UI model | No | Yes | No |
| Convert DTO to UI model | No | Yes | No |
| Call API | No | No | Yes |
| Deserialize API response into a domain DTO | No | No | Yes |
| Save response to cache | No | No | Yes |
| Apply business rules | No | Yes | No |
| Reuse process decisions across related features | No | Yes, in a workflow | No |
| Define workflow and output contracts | No | Yes | No |
| Implement output callbacks that update screen state | Yes, in the ViewModel | No | No |
| Navigate | Yes | No | No |
| Coordinate retry as a business decision | No | Yes | No |
| Execute the retry against a data source | No | No | Yes |
| Format framework-independent display values | No | Yes | No |

---

# 9. Architecture Review Checklist

- Domain owns repository interfaces, DTOs, mappers, framework-independent UI models, and workflow/output contracts.
- Data implements repository contracts and hides network, storage, and SDK details.
- Each use case performs one business action and enforces that action's validation rules.
- Workflows remove duplicated process logic across related features and call injected use-case contracts.
- ViewModels handle presentation logic and own screen state; they do not duplicate shared business or process rules.
- Each workflow operation uses one final-result channel: a return value or an output callback. Both deliver domain data or errors.
- Output callbacks depend on domain contracts, not concrete ViewModels or UI objects; callbacks update screen state safely on the main thread.
- Asynchronous work has a lifecycle owner, propagates cancellation, and prevents stale results from replacing newer state.
- Verify combined results, required failures, optional fallbacks, capability branches, and cancellation with fake use cases. Verify ViewModel state changes with a fake workflow or output receiver.
- Callback ownership and retry behavior are explicit.
- Helpers and workflows have focused responsibilities; unrelated features do not share a catch-all manager.
