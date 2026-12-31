# BanDurationReview — Ban Duration Review Prototype

## Purpose

This standalone prototype turns the original text-record foundation into a caller-driven workflow for proposing, reviewing, and recording ban durations. It separates a requested duration from the human review decision and keeps a history of review-state changes in process memory.

The prototype is deliberately neutral about punishment policy. It does not decide which offences deserve which ban, invent default durations, or apply a punishment. Optional guideline ranges are supplied by the caller and are used only for a descriptive comparison.

## Java file inventory

- **BanDurationReview.java** — Compatibility facade. Preserves the original public class and the `addRecord(String)`, `getRecords()`, `isEnabled()`, `setEnabled(boolean)`, and `clear()` API. It retains the original behavior: null/blank records are ignored, accepted strings are stored as supplied, retrieval is an unmodifiable defensive copy, and the enabled flag defaults to `true`. It exposes the expanded workflow service separately through `getReviewService()`.
- **BanDuration.java** — Immutable representation of either a permanent duration or a positive temporary duration measured in seconds. It keeps permanent status distinct from a numeric duration.
- **BanDurationUnit.java** — Converts positive seconds, minutes, hours, days, and weeks into seconds with overflow-safe multiplication.
- **BanDurationProposal.java** — Immutable proposal containing proposal ID, target identity/display name, reason code/details, requested duration, proposer identity, and creation timestamp.
- **BanDurationGuideline.java** — Optional caller-defined minimum, recommended and maximum duration plus whether a permanent duration is allowed. No default policy values are supplied.
- **BanDurationGuidelineSet.java** — Immutable reason-code lookup for caller-supplied guidelines.
- **BanDurationGuidelineAssessment.java** — Reports `NO_GUIDELINE`, `WITHIN_GUIDELINE`, or `OUTSIDE_GUIDELINE` for a proposal without approving or rejecting it.
- **BanDurationReviewStatus.java** — Defines the workflow states `PENDING`, `APPROVED`, `REJECTED`, and `CHANGES_REQUESTED`.
- **BanDurationReviewDecision.java** — Immutable reviewer identity, decision status, note, and decision timestamp.
- **BanDurationReviewRecord.java** — Immutable current proposal state with its complete ordered decision history.
- **BanDurationReviewSettings.java** — Configures the maximum number of open reviews, maximum history entries, and whether reviewer notes are mandatory.
- **BanDurationReviewIssue.java** — Carries a stable validation/error code and readable explanation.
- **BanDurationReviewValidation.java** — Immutable collection of validation issues with an overall validity result.
- **BanDurationReviewValidator.java** — Validates required proposal identity/reason fields, duration presence, timestamps, reviewer identity, final decision status, and optional mandatory notes.
- **BanDurationReviewSnapshot.java** — Immutable point-in-time copy of the complete in-memory review queue.
- **BanDurationReviewEntry.java** — Pairs a review record with the timestamp at which that state was captured.
- **BanDurationReviewHistory.java** — Defines a replaceable boundary for adding, reading, and clearing review-history entries.
- **InMemoryBanDurationReviewHistory.java** — Implements bounded, synchronized, newest-first process-local history. Data is lost when the process ends.
- **BanDurationReviewQuery.java** — Holds optional exact-match filters for status, target ID, reason code, and proposer ID.
- **BanDurationReviewFilter.java** — Applies the query to a snapshot without mutating the queue.
- **BanDurationReviewSummary.java** — Provides total, pending, approved, rejected, changes-requested, and permanent-request counts.
- **BanDurationReviewResult.java** — Returns the outcome message, optional review record, and validation details from workflow operations.
- **BanDurationReviewService.java** — Coordinates proposal submission, duplicate-ID checks, open-queue limits, reviewer decisions, self-review prevention, immutable snapshots, summaries, optional history capture, and optional guideline assessment. Only pending or changes-requested proposals can receive another decision; approved and rejected proposals are final.
- **BanDurationReviewReportFormatter.java** — Formats queue summaries and individual proposals with their decision history as readable plain text.

## Workflow

1. A caller creates a `BanDurationProposal` with an explicit duration and submits it to `BanDurationReviewService`.
2. The validator checks required fields and basic data integrity. The service rejects duplicate IDs and enforces the configured open-review limit.
3. The proposal enters `PENDING`. If a matching caller-supplied guideline exists, `assessGuideline` can describe whether the requested duration falls within that reference range. A guideline comparison is not a decision.
4. A reviewer submits `APPROVED`, `REJECTED`, or `CHANGES_REQUESTED`, with a reviewer identity and (by default) a required note.
5. The service records the decision, updates the current state, and optionally captures the new state in bounded in-memory history.
6. Callers can obtain immutable snapshots, filter them, request queue summaries, and format reports.

## Boundaries and verification

- The original string-record API remains available and retains its behavior. Structured proposals and decisions are a separate additional workflow.
- All structured workflow state is in memory. `InMemoryBanDurationReviewHistory` is not durable storage; the current queue is also process-local.
- No default offence catalogue, duration matrix, escalation formula, automatic recommendation, or server-specific policy is invented. Guideline data must be explicitly supplied by a caller.
- This prototype does not connect to Minecraft/Forge moderation events, commands, a Staff Dashboard, AlphaClient Core, the `development` branch, Alpha Launcher, a server API, or Supabase.
- It does not issue, schedule, revoke, or execute bans. An approved review is only a recorded review outcome.
- The prototype does not authenticate reviewers or enforce staff ranks/permissions. A production integration must use the existing authoritative permission layer; local prototype state must never grant staff access.
- No production GUI, persistence adapter, notification, appeal flow, or audit export is included.
- Compilation, tests, and runtime behavior have not been verified.
