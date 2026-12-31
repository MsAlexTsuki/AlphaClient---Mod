# BehaviorBaselineTracker Prototype

**Location:** `src/main/java/com/alpharip/staffmod/Prototypes/anticheat-clientside/BehaviorBaselineTracker/`  
**Branch:** `mod-ideas`

## Purpose

This prototype expands the original caller-driven observation collector into a structured, local behavior-baseline data layer. The original source did not observe player behavior itself: callers supplied a player ID, metric name, and finite numeric value. This prototype preserves that boundary. It does not read Minecraft movement, combat, packet, or world events.

## Original API preserved

The compatibility facade remains in the original package, `com.alpharip.staffmod.staffops.ideas`, and preserves:
- `record(String playerId, String metric, double value)`
- `getObservations(String playerId, String metric)`
- `clear()`

The original filtering behavior is retained: null/blank IDs and metric names and non-finite values are ignored; accepted strings are stored exactly as supplied (not trimmed); retrieval is exact-match and returns an unmodifiable defensive copy. `clear()` removes all stored observations.

## Java files

- **BehaviorBaselineTracker.java** — Compatibility facade in the original package. Delegates the original three public methods to the new service and adds a snapshot convenience method without changing the original signatures.
- **BehaviorObservation.java** — Immutable record of one caller-supplied player/metric/value observation, including local capture time and insertion sequence.
- **BehaviorMetricSeries.java** — Immutable ordered collection of observations for one exact player/metric pair.
- **BehaviorBaselineSnapshot.java** — Immutable point-in-time view of all metric series, with a service revision and capture timestamp.
- **BehaviorBaselineStatistics.java** — Immutable count, minimum, maximum, mean, median, and population standard deviation values.
- **BehaviorBaselineCalculator.java** — Calculates descriptive statistics from finite numeric values. It does not define thresholds or label behavior as cheating.
- **BehaviorBaselineComparison.java** — Describes the difference between a current supplied value and the observed mean, including standard-deviation distance when meaningful.
- **BehaviorBaselineStore.java** — Storage abstraction so the service is not tied to one concrete in-memory collection.
- **InMemoryBehaviorBaselineStore.java** — Synchronized process-local implementation of the storage boundary.
- **BehaviorBaselineQuery.java** — Optional exact-match player and metric filters for series.
- **BehaviorBaselineService.java** — Validates input, stores observations, preserves exact-key retrieval semantics, builds immutable snapshots, filters series, calculates statistics, compares supplied values, and tracks local revisions.
- **BehaviorBaselineReportFormatter.java** — Produces readable plain-text diagnostics for snapshots and statistical summaries.

## Data flow

1. An external caller supplies a player ID, metric name, and finite numeric value.
2. The service rejects missing/blank identifiers and non-finite numbers.
3. An immutable observation is added to the configured store.
4. Callers can retrieve the original list view, request an immutable snapshot, filter series, calculate descriptive statistics, or compare another supplied value against the mean.
5. The report formatter turns snapshots/statistics into diagnostic text.

## Boundaries and verification

- The store is in-memory and process-local; no persistence is provided.
- No automatic observation source, Minecraft/Forge event hooks, Mixin, packet listener, movement/combat analyzer integration, GUI, HUD, alert, cheat classification, detection threshold, punishment, or server action is included.
- No Supabase, network transport, AlphaClient Core, `development`, Alpha Launcher, or rank/permission integration is included.
- Standard deviation is descriptive only. No universal threshold is asserted, and a zero standard deviation does not establish a cheat.
- The prototype uses Java language/library features compatible with a Java 8 source style, but actual project compilation and Forge compatibility have not been verified.
- Automated tests, runtime behavior, and integration behavior have not been verified.
