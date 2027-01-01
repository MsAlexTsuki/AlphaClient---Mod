# Calibration Session Mode

**Location:** `src/main/java/com/alpharip/staffmod/Prototypes/CalibrationSessionMode/`  
**Branch:** `mod-ideas`

## Purpose

A local prototype for structured reviewer calibration using shared sample cases. Participants score each sample against a common rubric. The system compares each submission with a hidden reference answer and produces agreement statistics.

## Workflow

1. Create a draft session with a title and immutable rubric.
2. Add anonymized samples containing a prompt, evidence, and reference answer.
3. Publish the session. Sample setup is then locked.
4. Register participants while the session is open.
5. Accept one complete submission per participant and sample.
6. Close the session and generate a report.
7. Review criterion-level deviations and aggregate agreement.

## Java file inventory

- **CalibrationSessionMode.java** — Preserves the original constants and put/get/remove/snapshot API; exposes the expanded service as an additional entry point.
- **CalibrationSessionService.java** — Coordinates draft creation, sample setup, publishing, participant joining, validated submissions, closing, and report generation.
- **CalibrationSession.java** — Owns the session lifecycle, rubric, samples, participants, and submissions.
- **CalibrationSample.java** — Stores an anonymized prompt, evidence list, and hidden reference answer.
- **CalibrationParticipant.java** — Stores participant identity, display label, and join timestamp.
- **CalibrationSubmission.java** — Stores immutable per-criterion scores, rationale, and submission timestamp.
- **CalibrationReferenceAnswer.java** — Stores hidden reference scores and explanatory rationale.
- **CalibrationCriterion.java** — Defines a weighted criterion and accepted integer score range.
- **CalibrationRubric.java** — Provides an immutable collection of uniquely identified scoring criteria.
- **CalibrationScoreCalculator.java** — Compares submitted scores with reference scores and calculates weighted agreement.
- **CalibrationAssessment.java** — Represents a valid or invalid assessment with percentage agreement and criterion deviations.
- **CalibrationAgreementAnalyzer.java** — Calculates mean, median, minimum, and valid/invalid counts without ranking participants.
- **CalibrationAgreementSummary.java** — Stores immutable aggregate agreement statistics.
- **CalibrationSessionStatus.java** — Defines DRAFT, OPEN, and CLOSED lifecycle states.
- **CalibrationSessionSettings.java** — Validates maximum participant and sample limits.
- **CalibrationSessionValidation.java** — Carries immutable validation diagnostics.
- **CalibrationSessionValidator.java** — Checks session setup, participant membership, sample IDs, and criterion score ranges.
- **CalibrationSessionResult.java** — Carries operation status, message, session, and optional validation details.
- **CalibrationSessionRepository.java** — Defines the session persistence boundary.
- **InMemoryCalibrationSessionRepository.java** — Provides synchronized process-local storage.
- **CalibrationSessionReport.java** — Combines session metadata, individual assessments, and aggregate agreement.
- **CalibrationSessionReportFormatter.java** — Formats a readable report and clarifies that agreement is not a staff ranking.

## Scoring model

For each rubric criterion, the calculator measures the absolute difference between the submitted score and the reference score. It weights that difference by the criterion weight and normalizes it against the criterion's permitted score range. Agreement is bounded between 0 and 100.

The aggregate report includes mean, median, and minimum agreement, plus valid and invalid assessment counts. These metrics describe agreement with the supplied reference rubric only. They are not a measure of staff quality, a disciplinary recommendation, or a rank assessment.

## Compatibility and source cleanup

The `CalibrationSessionMode` facade preserves the original public constants and methods:
- `put(String, Map<String, String>)`
- `get(String)`
- `remove(String)`
- `snapshot()`

The invalid plain-text Supabase TODO line in the original Java source was not carried over as executable Java code. The original source was removed after its API was represented by the facade.

## Boundaries

- The repository implementation is in-memory only; data is lost when the process ends.
- The original `REQUIRES_SUPABASE` metadata flag remains true, but no Supabase client, schema, RLS policy, network call, or remote persistence is implemented.
- A production integration must provide authenticated identity, role-based authorization, reviewer/sample access controls, durable storage, audit logging, and server-side validation.
- Sample anonymization is an authoring responsibility. The prototype does not automatically remove identifying information from evidence.
- The prototype does not issue moderation commands, change ranks, grant permissions, or connect to live staff workflows.
- No GUI, Forge event hook, Mixin, AlphaClient Core integration, or AlphaLauncher change is included.

## Verification

Source and documentation are inspected. Compilation, automated tests, Java 8/Forge compatibility, numerical edge cases, persistence, authorization, GUI integration, and in-game behavior have not been verified.
