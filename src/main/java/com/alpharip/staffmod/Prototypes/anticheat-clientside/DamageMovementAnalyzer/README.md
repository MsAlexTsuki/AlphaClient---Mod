# DamageMovementAnalyzer

**Location:** `Prototypes/anticheat-clientside/DamageMovementAnalyzer/`  
**Branch:** `mod-ideas`

## Purpose and source behavior
The original class is a numeric observation collector. It accepts finite double values through `record`, exposes `size`, `snapshot`, and `mean`, and clears the collection through `reset`. It does not identify whether a value represents damage, movement, a timestamp, or another measurement. This prototype preserves that generic interpretation and expands the stored sequence into a validated descriptive analysis pipeline.

## Java file inventory
| File | Responsibility |
|---|---|
| `DamageMovementAnalyzer.java` | Compatibility facade; preserves record/size/snapshot/mean/reset and adds an analysis entry point. |
| `DamageMovementSettings.java` | Configures maximum sample count and optional significant-delta threshold. |
| `DamageMovementValidation.java` | Immutable validation outcome and diagnostics. |
| `DamageMovementValidator.java` | Rejects missing settings, invalid limits, excessive samples, null values, and non-finite values. |
| `DamageMovementStatistics.java` | Stores count, min/max, mean, median, population standard deviation, direction counts, total change, mean absolute change, and significant-change count. |
| `DamageMovementTrend.java` | Labels the observed sequence as increasing, decreasing, mixed, flat, or insufficient. |
| `DamageMovementResult.java` | Stores each sample's sequence index, value, delta from its predecessor, and threshold flag. |
| `DamageMovementAnalysis.java` | Immutable aggregate of validation, per-sample results, statistics, and trend. |
| `DamageMovementEngine.java` | Performs validation and descriptive calculations over the ordered numeric sequence. |
| `DamageMovementService.java` | Provides the service entry point for analysis. |
| `DamageMovementReportFormatter.java` | Produces a readable report and explicitly states the interpretation boundary. |

## Analysis details
Samples retain insertion order. The engine calculates min/max, arithmetic mean, median, population standard deviation, sequential positive/negative/unchanged changes, total change, mean absolute change, and a simple direction label. The optional significant-delta threshold flags absolute consecutive changes at or above the configured value; a zero threshold disables these flags.

## Example
```java
DamageMovementAnalyzer collector = new DamageMovementAnalyzer();
collector.record(1.2D);
collector.record(1.5D);
collector.record(1.1D);
DamageMovementAnalysis analysis = collector.analyze(new DamageMovementSettings(500, 0.25D));
String report = new DamageMovementReportFormatter().format(analysis);
```

## Boundaries and verification
This prototype analyzes generic finite numeric values supplied by a caller. It does not know whether values represent damage or movement, does not collect Minecraft/Forge events, inspect entities or packets, model knockback, derive physical units, calibrate cheat thresholds, issue cheat verdicts, or trigger alerts or punishments. No persistence, Supabase, GUI, or runtime/Core integration is included. Compilation, automated tests, Java 8/Forge compatibility, numerical edge cases, and in-game behavior have not been verified.
