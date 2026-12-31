# Anonymous Staff Feedback

## Purpose
A standalone StaffOps prototype for accepting anonymous player feedback and giving authorized staff a structured, status-based review workflow.

The source idea contained an enabled flag and a string-record list. The facade preserves those methods and expands the concept into categorized submissions, validation, repository storage, staff review, search, moderation status changes, and privacy boundaries.

## Java components
- `AnonymousStaffFeedback.java` — Compatibility facade preserving `isEnabled`, `setEnabled`, `addRecord`, `getRecords`, and `clearRecords`.
- `AnonymousFeedbackEntry.java` / `FeedbackSubmission.java` — Immutable stored feedback and submission input. No submitter identity field exists.
- `FeedbackCategory.java` / `FeedbackStatus.java` — Submission categories and moderation lifecycle states.
- `AnonymousFeedbackValidator.java` — Required-field and 2,000-character validation.
- `FeedbackSubmissionResult.java` — Typed accepted, disabled, invalid, and storage-error outcomes.
- `AnonymousFeedbackRepository.java` / `InMemoryAnonymousFeedbackRepository.java` — Replaceable repository contract and synchronized process-local implementation.
- `AnonymousFeedbackAccessPolicy.java` — Authorization adapter contract for viewing and moderating feedback. No permissive production policy is supplied.
- `AnonymousFeedbackClock.java` / `AnonymousFeedbackSettings.java` — Injectable timestamp source and local enablement setting.
- `AnonymousFeedbackService.java` — Validates and accepts submissions without collecting account names, player IDs, or network addresses in its feedback model.
- `AnonymousFeedbackQuery.java` / `AnonymousFeedbackSearchService.java` — Local staff-side filters for status, category, and message text.
- `AnonymousFeedbackModerationService.java` — Permission-gated status changes and deletion, with bounded staff notes.
- `AnonymousFeedbackSnapshot.java` — Aggregate counts for a future staff overview.
- `AnonymousFeedbackPrivacyPolicy.java` — Documents identity/network-address omission and the limits of anonymity claims.

## Workflow
1. A player submits a category and message.
2. The service validates the message and creates a random feedback ID.
3. The repository stores the entry in memory with status `NEW`.
4. A future staff UI must use the real authorization adapter before listing or moderating entries.
5. Authorized staff can filter entries, change their status, add a staff note, or delete an entry.

## Privacy limitations
- The feedback record contains no username, account ID, UUID, IP address, or submitter identity field.
- A random record ID is generated for management; it does not identify the submitter.
- The prototype does not promise absolute anonymity. Minecraft/client logs, server logs, network infrastructure, external telemetry, or a future host integration could still reveal contextual information.
- Do not add identity, IP, device fingerprint, or identifying metadata to submissions or logs without a separately approved privacy design.
- Staff notes may themselves contain identifying information; staff must avoid placing personal data in them.

## Integration required
- Connect `AnonymousFeedbackAccessPolicy` to the authoritative Alpha staff permission system; it must fail closed when no policy is supplied.
- Build player submission and staff review screens with clear empty, disabled, validation, and error states.
- Choose an approved persistence approach and retention/deletion policy before data survives a client restart.
- Decide whether moderation actions need an audit trail and how that audit can avoid identifying the anonymous submitter.
- Add tests for validation limits, disabled submissions, repository failures, access denial, status transitions, deletion, and privacy-field boundaries.
- Verify Java 8 / ForgeGradle compatibility and the actual Minecraft 1.8.9 integration.

## Boundaries and verification
The repository implementation is process-local memory only. No UI, Forge event registration, network transport, server endpoint, disk persistence, Supabase, telemetry, account integration, or production authorization is included. This prototype does not modify existing staff permissions or rank rules, AlphaClient Core, `development`, Alpha Launcher, or other feedback/reporting prototypes. Compilation, automated tests, and in-game behavior have not been verified.