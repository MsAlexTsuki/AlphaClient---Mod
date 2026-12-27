# Appeal Heads-Up Alert

## Purpose

A standalone StaffOps prototype that turns the original unseen-appeal list into a structured, locally managed alert workflow.

## Included Java files

- `AppealHeadsUpAlert.java` — Compatibility facade preserving the original `add`, `unseen`, and `markSeen` operations, with snapshot, size, and clear helpers.
- `AppealAlert.java` — Immutable alert data: alert ID, case ID, summary, optional source ID, timestamp, and priority.
- `AppealAlertPriority.java` / `AppealAlertStatus.java` — Priority levels and unseen/seen/dismissed states.
- `AppealAlertEventType.java` / `AppealAlertEvent.java` — Lifecycle event categories and event records.
- `AppealAlertResult.java` — Typed accepted, rejected, and not-found operation results.
- `AppealAlertClock.java` / `SystemAppealAlertClock.java` — Injectable clock contract and system-clock implementation.
- `AppealAlertSettings.java` — Enablement, retention, and summary-length limits.
- `AppealAlertValidator.java` — Required-value and configured-length validation.
- `AppealAlertRepository.java` / `InMemoryAppealAlertRepository.java` — Repository contract and synchronized process-local storage with oldest-entry trimming.
- `AppealAlertHistory.java` — Bounded in-memory lifecycle history.
- `AppealAlertQuery.java` / `AppealAlertFilter.java` — Filtering by case, text, status, and priority.
- `AppealAlertAccessPolicy.java` — Authorization boundary for viewing and managing alerts; production integration must supply the approved staff permission source.
- `AppealAlertSummary.java` — Total and per-status counts.
- `AppealAlertFormatter.java` — Compact text representation for a future notification/list adapter.
- `AppealAlertService.java` — Coordinates creation, listing, read/dismiss state, summary, and event history.

## Behavior

- New alerts start as `UNSEEN`.
- An alert can be marked `SEEN` or dismissed.
- The service supports filtered listing and aggregate counts.
- Reusing an alert ID replaces its stored alert data; it does not create a second entry.
- Retention is bounded by the configured maximum and removes the oldest stored entries first.
- The service checks a caller-supplied access policy before viewing or managing data.
- The compatibility facade remains a separate data path and preserves the original simple API.

## Boundaries and integration still required

- Alert data must be supplied explicitly. No appeal source, case event, notification hook, or automatic detection is connected.
- The prototype does not open or modify cases in `AppealReviewWorkspace`; it only stores alert references and summaries.
- No GUI, Minecraft/Forge hooks, StaffMods registration, real permission adapter, persistent storage, Supabase, network calls, telemetry, or production integration is included.
- The default repository and history are process-local and are lost when the process ends.
- Actor IDs are caller-provided identifiers, not authentication.
- The source marks required staff access as `Unconfirmed`; this prototype does not decide rank access or change existing rank rules.

## Verification status

Source files and README presence can be checked in the repository. Compilation, automated tests, and in-game behavior have not been verified.
