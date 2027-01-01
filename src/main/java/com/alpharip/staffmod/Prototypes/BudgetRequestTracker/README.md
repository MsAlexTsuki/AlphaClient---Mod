# Budget Request Tracker

## Purpose

This prototype expands the original resource-request tracker into a standalone budget request, review, allocation and expenditure workflow. It separates request submission from reviewer authorization and budget administration.

## Source preservation

- `BudgetRequestTracker.java` is an exact byte-for-byte copy of the original idea.
- Its original package, constants, nested `Request` class and public methods are retained unchanged.
- All new implementation classes use `com.alpharip.staffmod.prototypes.budget`.
- The original idea file is removed from `staffops/ideas/` only after the preserved copy and documentation are committed.

## Java file inventory

- **BudgetRequestTracker.java** — Exact byte-for-byte copy of the original idea class, retaining its original package, constants, nested Request API and synchronized add/review/snapshot methods.
- **BudgetMoney.java** — Represents monetary values with BigDecimal and a normalized currency code; arithmetic and comparisons reject mixed currencies.
- **BudgetCategory.java** — Defines the request classification categories used by filters and reports.
- **BudgetRequestStatus.java** — Defines the explicit pending, review, changes, approved, rejected and cancelled workflow states.
- **BudgetRequest.java** — Immutable request aggregate containing requester, description, amount, category, timestamps and review metadata.
- **BudgetRequestDraft.java** — Carries untrusted submission fields before validation and persistence.
- **BudgetValidationIssue.java** — Represents one field-specific validation failure.
- **BudgetValidationResult.java** — Provides an immutable collection of validation issues.
- **BudgetRequestValidator.java** — Validates required request fields, non-negative amounts and category selection.
- **BudgetRequestRepository.java** — Defines insert, update, lookup and listing operations for request storage.
- **InMemoryBudgetRequestRepository.java** — Provides synchronized in-memory storage and rejects duplicate request IDs.
- **BudgetApprovalPolicy.java** — Defines the policy boundary for checking whether a request can be approved against available funds.
- **DefaultBudgetApprovalPolicy.java** — Requires a positive request amount, matching currency and sufficient available budget.
- **BudgetReviewerAuthorizer.java** — Delegates review and budget-management authorization to a host permission provider.
- **DenyAllBudgetReviewerAuthorizer.java** — Secure default that refuses every review or budget-management action until a real provider is supplied.
- **BudgetTransitionPolicy.java** — Restricts requests to explicit legal state transitions and prevents reopening terminal decisions.
- **BudgetAuditAction.java** — Enumerates request, review, allocation and expenditure audit event types.
- **BudgetAuditEntry.java** — Stores immutable actor, subject, action, detail and timestamp information for audit history.
- **BudgetAuditRepository.java** — Defines append-only audit storage.
- **InMemoryBudgetAuditRepository.java** — Stores audit records in process memory and returns defensive snapshots.
- **BudgetAllocation.java** — Tracks one budget's limit, reserved approvals, recorded spending and available balance.
- **BudgetAllocationRepository.java** — Defines budget allocation lookup and save operations.
- **InMemoryBudgetAllocationRepository.java** — Provides synchronized in-memory budget allocation storage.
- **BudgetRequestResult.java** — Returns operation success, message, request and optional validation report.
- **BudgetRequestService.java** — Validates submissions, rejects duplicate IDs, creates pending requests and records creation audit events.
- **BudgetReviewService.java** — Authorizes reviewers, enforces legal transitions, validates approvals against available budget, reserves funds and audits decisions.
- **BudgetAdministrationService.java** — Creates and adjusts budget limits after host authorization and records audit events.
- **BudgetExpenditureService.java** — Converts reserved budget into recorded spending after authorization and balance checks.
- **BudgetRequestQuery.java** — Carries optional status, category, requester and currency filters.
- **BudgetRequestQueryService.java** — Filters request snapshots without exposing mutable repository collections.
- **BudgetStatistics.java** — Holds request counts and monetary totals for a single currency.
- **BudgetStatisticsService.java** — Aggregates requested and approved totals by currency without implicit currency conversion.
- **BudgetAuditQueryService.java** — Filters append-only audit records by subject and actor.
- **BudgetCsvExporter.java** — Exports request details in CSV format with escaped text cells.
- **BudgetReportFormatter.java** — Formats a readable budget limit, reserved, spent and available summary.
- **BudgetRequestController.java** — Provides an application-facing submit, review, list and export facade.
- **BudgetDiagnostics.java** — Checks missing integrations, deny-all authorization and basic budget consistency.
- **BudgetRequestModule.java** — Wires repositories and services into a complete in-memory prototype composition root.
- **BudgetRequestDefaults.java** — Centralizes stable module metadata and conservative initial status/access defaults.

## Workflow

1. A requester creates a `BudgetRequestDraft`.
2. `BudgetRequestValidator` validates required fields and amount.
3. `BudgetRequestService` rejects duplicate IDs, stores the request as `PENDING` and appends an audit record.
4. A reviewer uses `BudgetReviewService`; the injected `BudgetReviewerAuthorizer` must authorize the action.
5. The transition policy only permits defined state transitions. Approval additionally requires a named budget allocation, matching currency and enough available funds.
6. Approval reserves the requested amount. It does not mark the amount as spent.
7. `BudgetExpenditureService` converts an authorized reserved amount into recorded spending.
8. Query, statistics, audit and export services provide read-only views.

## Money and currency

All new implementation calculations use `BigDecimal` through `BudgetMoney`, not floating-point arithmetic. Currency codes are normalized to uppercase three-letter codes. Addition, subtraction and comparisons reject currency mismatches. No foreign-exchange conversion is attempted.

## State transitions

- `PENDING` → `UNDER_REVIEW` or `CANCELLED`
- `UNDER_REVIEW` → `NEEDS_CHANGES`, `APPROVED` or `REJECTED`
- `NEEDS_CHANGES` → `PENDING` or `CANCELLED`
- `APPROVED`, `REJECTED` and `CANCELLED` are terminal in this prototype.

A resubmitted `NEEDS_CHANGES` request returns to `PENDING`; it must go through review again.

## Example wiring

```java
BudgetReviewerAuthorizer authorizer = new DenyAllBudgetReviewerAuthorizer();
BudgetRequestModule module = new BudgetRequestModule(authorizer, java.time.Clock.systemUTC());

BudgetMoney amount = BudgetMoney.of("125.00", "EUR");
BudgetRequestDraft draft = new BudgetRequestDraft(
        "request-001", "player-123", "Community event supplies",
        "Supplies for the next community event.", amount, BudgetCategory.EVENTS);

BudgetRequestResult result = module.getRequestService().create(draft);
// A real host permission provider must replace the deny-all authorizer
// before review or budget administration can succeed.
```

## Boundaries and limitations

- Repositories are in-memory only. Process restart loses requests, allocations and audit history.
- No database schema, durable storage adapter, Supabase integration or network API is included.
- The default authorizer denies all privileged actions. The host must provide a trusted permission implementation.
- No Alpha rank, StaffMods role or existing permission mapping is assumed or modified.
- Approval reserves funds; expenditure is a separate explicit operation. The prototype does not connect to a payment provider or bank.
- Currency conversion, tax handling, recurring budgets, multi-stage approval quorum, attachments, notifications and UI are not implemented.
- The original idea's `double` amount API remains unchanged for source preservation. New code uses `BudgetMoney` and `BigDecimal`.
- The original idea's `review(String, String)` accepts arbitrary status strings. The expanded workflow deliberately uses the typed `BudgetRequestStatus` and transition policy.
- No compilation or automated tests were run. Java 8 / Forge 1.8.9 compatibility and runtime integration remain unverified.

## Verification

Repository checks confirm the prototype inventory, documentation coverage, exact original source copy and removal of the idea file. These checks do not prove compilation or runtime behavior.
