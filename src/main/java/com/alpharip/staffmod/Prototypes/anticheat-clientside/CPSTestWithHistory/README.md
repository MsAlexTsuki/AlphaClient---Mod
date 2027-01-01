# CPSTestWithHistory Prototype

## Purpose

This standalone prototype expands the original CPS test result/history foundation into a caller-driven timed test workflow. A caller starts a test, forwards accepted click events, and explicitly finishes or cancels the test. Completed tests are validated, calculated and retained in bounded process-local history.

The existing CPSMod HUD, AverageCombatCps, ClickAnalyzer and other click-analysis prototypes are separate systems and are not modified or imported by this prototype.

## Capabilities

- Start, finish and cancel one timed test at a time.
- Record clicks through a narrow caller-driven input adapter.
- Calculate CPS as clicks × 1000 / elapsed milliseconds.
- Enforce configurable maximum duration and click count.
- Keep bounded, newest-first in-memory history.
- Filter history by minimum/maximum CPS and result count.
- Calculate average, best and lowest CPS plus total clicks.
- Produce immutable snapshots and plain-text reports.
- Inject a clock implementation for deterministic timing in future tests.
- Preserve the original nested Result fields and legacy history methods.

## Java file inventory

- **`CPSTestWithHistory.java`** — Compatibility facade retaining the original Result fields, CPS calculation, addResult and defensive getHistory methods, while exposing the expanded service.
- **`CpsTestClock.java`** — Injectable time-source contract used to make test timing deterministic in future tests.
- **`SystemCpsTestClock.java`** — Default system clock implementation for elapsed-time measurement.
- **`CpsTestState.java`** — Defines IDLE, RUNNING, COMPLETED and CANCELLED test lifecycle states.
- **`CpsTestResultCode.java`** — Defines stable operation and validation codes for CPS test feedback.
- **`CpsTestSettings.java`** — Validates and stores maximum test duration, click count and bounded history capacity.
- **`CpsTestValidation.java`** — Immutable validation outcome containing validity, result code and diagnostic message.
- **`CpsTestValidator.java`** — Validates settings, positive durations, maximum duration and click-count limits.
- **`CpsTestSession.java`** — Tracks one active test, its start/end timestamps, click count and lifecycle transitions.
- **`CpsTestResult.java`** — Immutable completed result containing session identity, timestamps, duration, clicks and calculated CPS.
- **`CpsTestHistory.java`** — Defines replaceable add, snapshot and clear operations for completed test history.
- **`InMemoryCpsTestHistory.java`** — Provides synchronized, bounded, newest-first process-local result history.
- **`CpsTestStatistics.java`** — Stores test count, total clicks, arithmetic average CPS, best CPS and lowest CPS.
- **`CpsTestStatisticsCalculator.java`** — Calculates descriptive history statistics from completed results.
- **`CpsTestSnapshot.java`** — Provides immutable current-test and history data for a future UI.
- **`CpsTestOperationResult.java`** — Carries operation success, stable result code, diagnostic text and optional completed result.
- **`CpsTestService.java`** — Coordinates test start, click recording, finish/cancel, validation, snapshots and bounded history.
- **`CpsTestHistoryQuery.java`** — Defines minimum/maximum CPS filters and a result-count limit.
- **`CpsTestHistoryFilter.java`** — Filters newest-first history snapshots without mutating stored history.
- **`CpsTestReportFormatter.java`** — Formats individual results and aggregate history into locale-stable plain-text reports.
- **`CpsTestInputAdapter.java`** — Defines the caller-driven boundary for forwarding accepted mouse clicks into the service.

## Example

```java
CPSTestWithHistory module = new CPSTestWithHistory();
CpsTestService service = module.getService();

service.start();
CpsTestInputAdapter input = new CpsTestInputAdapter(service);

// Call input.onClick() for each accepted click event.
input.onClick();
input.onClick();

CpsTestOperationResult completed = service.finish();
if (completed.isSuccessful()) {
    String report = new CpsTestReportFormatter().format(completed.getResult());
}
```

## Calculation and lifecycle

- CPS is calculated using the exact elapsed duration: `clicks * 1000.0 / durationMillis`.
- A test must be started before clicks can be recorded.
- A completed result is only added to history after validation succeeds.
- Cancelled tests are not stored as completed results.
- The configured history limit of zero disables result retention.
- The statistics calculator reports descriptive values only; it does not classify players or infer cheating.

## Boundaries

**Present:** caller-driven timed test lifecycle, click count, CPS calculation, configurable limits, validation, in-memory history, history filtering, aggregate statistics, snapshots and report formatting.

**Not included:** automatic Forge mouse-event registration, GUI/HUD rendering, keybinds, persistent storage, Supabase, packet capture, server-side monitoring, staff alerts, cheat verdicts, punishments, AlphaClient Core integration, rank/permission changes or AlphaLauncher changes.

The input adapter is an explicit integration boundary. No Minecraft listener is registered by this prototype.

## Verification

The source idea and existing CPS-related modules were inspected. The prototype files and documentation are committed on the `mod-ideas` branch. Compilation, automated tests, Java 8/Forge compatibility, timing edge cases and in-game integration have not been verified.
