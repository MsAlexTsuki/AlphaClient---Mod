# Attack Timing Analyzer Prototype

## Purpose
A standalone local expansion of the original `AttackTimingAnalyzer` sample-list utility.

## Preserved API
The compatibility facade remains in the original package and preserves `record(long)`, `getCount()`, `getSamples()`, `getAverage()`, and `clear()`. Negative values remain ignored; an empty legacy list returns an average of zero. The facade's legacy list and structured service repository are separate stores.

## Java components
- `AttackTimingAnalyzer.java`: original API facade and structured-service access.
- `AttackTimingSample.java`: immutable sequence, raw value, and timestamp.
- `AttackTimingSettings.java`: bounded retention and rolling analysis window.
- `AttackTimingStatistics.java`: count, mean, median, minimum, maximum, population standard deviation, and mean absolute deviation.
- `AttackTimingSequence.java`: signed differences between consecutive observations.
- `AttackTimingRepository.java` / `InMemoryAttackTimingRepository.java`: replaceable process-local storage with oldest-sample eviction.
- `AttackTimingQuery.java`: inclusive timestamp range query.
- `AttackTimingEvent.java`: local record/clear diagnostic event.
- `AttackTimingAnalyzerService.java`: explicit ingestion, filtering, bounded history, rolling statistics, and sequence analysis.

## Interpretation limits
The source does not define the unit, event origin, or meaning of a sample. Values are therefore treated as opaque non-negative timing quantities. The prototype does not assume milliseconds, attack intervals, clicks, hit registration, or a specific Minecraft event. Signed differences are descriptive only; no thresholds or cheat verdicts are defined.

## Not included
No live Minecraft/Forge event capture, packet listeners, GUI/HUD, StaffMods registration, persistence, Supabase, network activity, telemetry, production wiring, AlphaClient Core / `development` integration, Alpha Launcher changes, or rank/permission changes.

Compilation, automated tests, and in-game behavior have not been verified.
