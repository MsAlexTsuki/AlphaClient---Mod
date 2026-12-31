# Knockback Tracking Prototype

## Purpose
Expands the original string-based collector with immutable snapshots, validation, exact-string statistics, filtering, search, and reporting. The source description mentions horizontal and vertical knockback values, but its API stores opaque strings; no undocumented format or physical meaning is assumed.

## Preserved behavior
The final public class, constants, enabled-state API, option API, record API, search API, and clear API are retained. The module starts enabled. Null/blank option keys are ignored; null option values remove entries; missing options return the fallback. Null records are ignored; blank strings and duplicates are accepted. Options and records preserve insertion order and are returned as unmodifiable defensive copies. Search remains case-insensitive substring matching with Locale.ROOT; null/blank queries return all records. Clearing records leaves options and enabled state unchanged. The collector remains unsynchronized.

## Java files
- **KnockbackTracking.java** — Preserves all original methods and semantics; adds snapshot and analysis entry points.
- **KnockbackTrackingSnapshot.java** — Immutable defensive copy of enabled state, options, and records, with size and distinct-record accessors.
- **KnockbackTrackingSettings.java** — Analysis-only maximum record count, default 10,000.
- **KnockbackTrackingValidation.java** — Immutable validation status and diagnostics.
- **KnockbackTrackingValidator.java** — Checks missing inputs, invalid limits, excessive snapshots, and null external records.
- **KnockbackTrackingStatistics.java** — Total, distinct, duplicate, blank, and exact-string frequency statistics.
- **KnockbackTrackingAnalysisResult.java** — Combines validation and optional statistics.
- **KnockbackTrackingAnalysisEngine.java** — Computes descriptive exact-string counts without interpreting record contents.
- **KnockbackTrackingAnalysisService.java** — Coordinates validation and analysis with injectable dependencies.
- **KnockbackTrackingQuery.java** — Optional case-sensitive substring query.
- **KnockbackTrackingFilter.java** — Filters snapshots without mutation.
- **KnockbackTrackingReportFormatter.java** — Formats validation and statistics with interpretation limits.
- **KnockbackTrackingOption.java** — Immutable key/value option representation.
- **KnockbackTrackingRecordSearch.java** — Reusable case-insensitive snapshot search.

## Example
```java
KnockbackTracking tracker = new KnockbackTracking();
tracker.record("horizontal=0.42;vertical=0.18");
KnockbackTrackingAnalysisResult result = tracker.analyze();
String report = new KnockbackTrackingReportFormatter().format(result);
```
The sample string is arbitrary caller input, not a defined event schema.

## Boundaries and verification
No Minecraft/Forge hooks, packet capture, physical measurement, physics calculations, GUI/HUD, persistence, networking, Supabase, staff alerts, punishments, AlphaClient Core, Alpha Launcher, rank, or permission integration. No units, timestamps, coordinate system, capture source, structured event model, or detection thresholds are defined. Analysis limits do not restrict recording. Compilation, automated tests, Java 8/Forge compatibility, concurrency, and in-game behavior have not been verified.
