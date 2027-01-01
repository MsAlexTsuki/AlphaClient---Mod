# Burnout Risk Indicator — Workload and Wellbeing Prototype

## Purpose

This standalone prototype expands the original `BurnoutRiskIndicator` foundation into an opt-in, privacy-conscious workload and wellbeing indicator. It evaluates a small set of structured workload signals and produces explainable, non-clinical guidance.

It does **not** diagnose burnout, infer a medical condition, rank staff, score job performance, trigger discipline, or automatically notify management. A risk band is only a workload-strain indicator based on the configured inputs.

## Java file inventory

This folder contains **48 Java files**. The original source is preserved byte-for-byte.

- `AggregateReportCsvExporter.java`
- `AggregateReportService.java`
- `AggregateWellbeingReport.java`
- `AssessmentPeriod.java`
- `BurnoutAccessAuthorizer.java`
- `BurnoutClock.java`
- `BurnoutDashboardService.java`
- `BurnoutDashboardSnapshot.java`
- `BurnoutDiagnostics.java`
- `BurnoutObservation.java`
- `BurnoutRecommendation.java`
- `BurnoutRiskIndicator.java`
- `BurnoutRiskIndicatorController.java`
- `BurnoutRiskIndicatorModule.java`
- `BurnoutRiskIndicatorService.java`
- `BurnoutScoreCalculator.java`
- `BurnoutSettings.java`
- `BurnoutSettingsValidator.java`
- `BurnoutSignalSource.java`
- `BurnoutSignalType.java`
- `BurnoutSubject.java`
- `CheckInRepository.java`
- `ConsentService.java`
- `ConsentStatus.java`
- `DataRetentionPolicy.java`
- `DataRetentionService.java`
- `DenyAllBurnoutAccessAuthorizer.java`
- `InMemoryCheckInRepository.java`
- `InMemoryObservationRepository.java`
- `InMemoryRiskAssessmentRepository.java`
- `ObservationQuery.java`
- `ObservationQueryService.java`
- `ObservationRepository.java`
- `ObservationValidation.java`
- `ObservationValidator.java`
- `RecommendationEngine.java`
- `RiskAssessment.java`
- `RiskAssessmentRepository.java`
- `RiskAssessmentService.java`
- `RiskBand.java`
- `RiskFactor.java`
- `RiskThresholdValidator.java`
- `RiskThresholds.java`
- `RiskTrend.java`
- `RiskTrendAnalyzer.java`
- `SystemBurnoutClock.java`
- `WellbeingCheckIn.java`
- `WellbeingConsent.java`

## Main workflow

1. A trusted host adapter authorizes the subject's own opt-in/opt-out operation.
2. `ConsentService` records explicit consent. No observation or check-in is accepted without active consent.
3. `BurnoutRiskIndicatorService` checks module enablement, write authorization and consent before validating and storing structured observations.
4. `BurnoutScoreCalculator` selects observations inside an assessment period, calculates one explainable factor per signal type, and assigns LOW, MODERATE, HIGH or INSUFFICIENT_DATA.
5. `RiskAssessmentService` stores an immutable assessment snapshot.
6. `BurnoutDashboardService` requires a positive host authorization decision before exposing a person's own dashboard and recommendations.
7. `AggregateReportService` requires explicit aggregate-read authorization and exposes cohort totals only when the sample size is at least five. Its report and CSV exporter contain no subject identifiers or individual scores.
8. `DataRetentionService` removes expired local observations, check-ins and assessments when explicitly invoked.

## Supported signal types

- `WEEKLY_HOURS`
- `CONSECUTIVE_DAYS`
- `NIGHT_SHIFTS`
- `MISSED_BREAKS`
- `SELF_REPORTED_STRESS` — optional rating from 1 to 5; no free-text or diagnostic questionnaire is stored.

The default thresholds are configurable reference values, not medical or employment standards. The score is a transparent arithmetic summary, not a trained or predictive model. At least two distinct signal types are required before a numeric band is produced.

## Privacy and safety rules

- Subjects are represented by pseudonymous internal IDs; do not use display names as IDs.
- Consent is explicit and revocable. Revocation removes that subject's observations, check-ins and prior assessment snapshots from the local repositories.
- Access is delegated to `BurnoutAccessAuthorizer`; the default implementation denies all access.
- Personal dashboards require an affirmative read authorization.
- Revocation is subject-scoped; it never deletes another subject's records.
- Aggregate reports require a cohort of at least five and never include individual identifiers.
- Individual exports, manager alerts, public leaderboards, staff ranking and disciplinary workflows are intentionally absent.
- No medical diagnosis, treatment recommendation or mental-health inference is made.
- A production implementation must define lawful purpose, data minimization, access logging, deletion guarantees and retention controls with the relevant privacy/security owners.

## Example wiring

The default module intentionally denies all access. A host must inject a trusted authorization adapter before use:

```java
BurnoutRiskIndicatorModule module = new BurnoutRiskIndicatorModule(
    BurnoutSettings.defaults(),
    trustedAuthorizer,
    new SystemBurnoutClock()
);

BurnoutSubject subject = new BurnoutSubject("opaque-subject-id");
module.getService().grantConsent(subject, authenticatedSubjectId);
module.getService().record(
    subject,
    authenticatedSubjectId,
    BurnoutSignalType.WEEKLY_HOURS,
    BurnoutSignalSource.SCHEDULE_ADAPTER,
    42.0D
);
```

The example requires a real `trustedAuthorizer`; no permissive production implementation is included.

## Boundaries and verification

- Observation, check-in, consent and assessment repositories are in-memory only. Data is lost when the process ends.
- Consent is stored locally in memory and is not a substitute for a durable consent ledger.
- No real shift planner, workload board, staff schedule, Minecraft event, Forge event, Mixin, GUI, HUD, keybind, notification transport or background scheduler is connected.
- No Supabase, AlphaClient Core, `development` branch or AlphaLauncher integration is included.
- The prototype does not change Alpha ranks, staff roles or permissions.
- Retention cleanup is explicit; no automatic timer runs.
- The default access authorizer denies every operation requiring personal or aggregate access. Aggregate report generation is also authorization-gated, and raw repositories are not exposed through the module facade.
- Compilation, automated tests, Java 8/Forge compatibility and in-game behavior have not been verified.

The existing `WorkloadBalanceBoard`, `WorkloadBalanceView` and `WatchtowerShiftTimer` idea files remain separate. This prototype does not consume their data or modify them.
