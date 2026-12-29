# Alpha Cheat Investigation Suite Prototype

## Purpose

The original `AlphaCheatInvestigationSuite.java` is a small reference registry: it accepts non-empty strings, returns a defensive copy of those strings and can clear the list. It does not define cheat detection or investigation procedures.

This prototype preserves that API and adds an engine-neutral case-management scaffold for organizing staff-entered case metadata.

## Preserved API

- `addCase(String reference)` — accepts non-null, non-empty references after trimming.
- `getCases()` — returns an unmodifiable snapshot of registered case references.
- `clear()` — clears case records and associated in-memory notes, evidence references and activity entries.

## Java file inventory

- **AlphaCheatInvestigationSuite.java** — Compatibility facade preserving the original addCase(String), getCases() and clear() methods while delegating to the case workflow service.
- **InvestigationCase.java** — Immutable case record containing identifier, reference, title, description, creator, assignee, status and timestamps; includes copy-style status and assignee updates.
- **InvestigationCaseStatus.java** — Defines OPEN, IN_REVIEW, ON_HOLD and CLOSED workflow states.
- **InvestigationCaseStore.java** — Storage contract for adding, finding, listing, updating and clearing case records.
- **InMemoryInvestigationCaseStore.java** — Synchronized process-local case store keyed by case ID, returning defensive list snapshots.
- **InvestigationCaseValidator.java** — Validates non-empty case references, bounded text fields and non-null statuses.
- **InvestigationCaseResultCode.java** — Typed outcomes for creation, updates, missing cases and invalid input.
- **InvestigationCaseResult.java** — Carries a typed operation result, optional case record and explanatory message.
- **InvestigationNote.java** — Immutable staff-entered note associated with a case, including author and creation timestamp.
- **InvestigationEvidenceReference.java** — Stores a supplied evidence pointer and descriptive metadata without fetching or validating the referenced resource.
- **InvestigationActivity.java** — Represents a timestamped case activity with actor, action and details.
- **InvestigationCaseQuery.java** — Carries optional status, assignee and text criteria for case searches.
- **InvestigationCaseFilter.java** — Filters case snapshots by status, assignee and text across reference, title and description.
- **InvestigationIdGenerator.java** — Creates opaque UUID identifiers for locally created case, note and evidence-reference records.
- **InvestigationAuditLog.java** — Maintains a bounded process-local activity history; explicitly not a tamper-proof security audit system.
- **InvestigationNoteStore.java** — Storage contract for adding notes and retrieving notes belonging to a case.
- **InMemoryInvestigationNoteStore.java** — Synchronized process-local note storage with per-case retrieval.
- **InvestigationEvidenceStore.java** — Storage contract for adding and retrieving evidence-reference records.
- **InMemoryInvestigationEvidenceStore.java** — Synchronized process-local evidence-reference storage with per-case retrieval.
- **InvestigationService.java** — Coordinates case creation, status changes, assignment, staff notes, evidence references, searching and activity recording.
- **InvestigationReportFormatter.java** — Formats one case's metadata into a plain-text summary; does not generate findings or conclusions.

## Workflow

1. A staff-side caller submits a non-empty case reference.
2. The service creates a case with an opaque ID, an initial OPEN status and timestamps.
3. A caller may change status or assign a case to a named person.
4. Staff-entered notes and evidence-reference strings can be attached to an existing case.
5. Search filters can narrow cases by status, assignee and text.
6. A bounded local activity log records the scaffold's case-management operations.
7. A formatter can produce a plain-text summary of case metadata.

## Critical boundaries

- No cheat-detection algorithms or anti-cheat verdicts are implemented.
- No Minecraft state, movement, combat, packet or client data is collected or inspected.
- Evidence references are stored as supplied strings; their targets are not downloaded, opened or verified.
- No guilt determination, punishment, ban, kick or automated staff action is performed.
- All included stores are process-local and in-memory; data is lost when the process ends.
- The activity log is bounded and mutable, not a tamper-proof or security-grade audit trail.
- No GUI, Forge hooks, persistent database, Supabase, network activity or telemetry.
- No AlphaClient Core or `development` changes.
- No Alpha Launcher changes.
- No rank or permission changes.

## Verification status

The source idea and current repository structure were inspected. The prototype files and documentation were committed to the `mod-ideas` branch. Compilation, automated tests, Forge compatibility and in-game behavior have not been verified.
