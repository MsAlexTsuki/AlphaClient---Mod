# HitAccuracyPercentage

**Location:** `src/main/java/com/alpharip/staffmod/Prototypes/anticheat-clientside/HitAccuracyPercentage/`  
**Branch:** `mod-ideas`

## Purpose

This prototype expands the original two-counter hit-accuracy tracker into a small analysis pipeline. It records only caller-reported attempt outcomes and calculates the same percentage as the source. It does not collect Minecraft combat events or judge a player's aim or legitimacy.

## Preserved source API and behavior

The original class remains in package `com.alpharip.staffmod.staffops.ideas`, remains non-final, and preserves all four public methods:

- `recordAttempt(boolean successful)`
- `getAttempts()`
- `getHits()`
- `getAccuracyPercent()`

Exact behavior:
- Every call to `recordAttempt` increments attempts once.
- A call with `successful == true` also increments hits once; false does not.
- Counters are Java `long` values and retain normal Java overflow behavior.
- `getAccuracyPercent()` returns `0.0` when attempts is zero.
- Otherwise it uses the original expression: `(double) hits * 100.0 / attempts`.
- No reset, history, target data, or event collection method is added to the legacy API.
- Access to counter updates and reads is synchronized in the expanded implementation.

## Java files

- **HitAccuracyPercentage.java** — Preserves the original package, non-final class, four public methods, counter increments, zero-attempt result, and exact percentage expression. Adds synchronized access, immutable snapshot creation, and optional analysis.
- **HitAccuracySnapshot.java** — Stores an immutable point-in-time copy of attempts and hits.
- **HitAccuracyValidation.java** — Holds immutable structural issues and validity state.
- **HitAccuracyValidator.java** — Checks missing snapshots, negative counters, and hit totals greater than attempts. These checks are for externally constructed/corrupted snapshots; no detection threshold is applied.
- **HitAccuracyStatistics.java** — Stores attempts, successful hits, derived misses, and the percentage.
- **HitAccuracyAnalysisResult.java** — Combines validation diagnostics and optional statistics.
- **HitAccuracyAnalysisEngine.java** — Validates a snapshot, derives misses as attempts minus hits, and calculates accuracy using the same expression as the original source.
- **HitAccuracyAnalysisService.java** — Provides a service facade for snapshot analysis.
- **HitAccuracyReportFormatter.java** — Formats valid/invalid summaries and explicitly limits the meaning of the percentage to supplied attempt outcomes.

## Example

```java
HitAccuracyPercentage tracker = new HitAccuracyPercentage();
tracker.recordAttempt(true);
tracker.recordAttempt(false);
tracker.recordAttempt(true);

HitAccuracyAnalysisResult result = tracker.analyze();
String report = new HitAccuracyReportFormatter().format(result);
```

The example represents caller-supplied outcomes only. No actual Minecraft attack or hit is generated or observed by this prototype.

## Boundaries and verification

- No Minecraft/Forge attack hooks, ray tracing, target selection, hit registration, packet capture, entity lookup, or event subscription.
- No aim-assist detection, accuracy thresholds, weapon/range normalization, latency compensation, confidence score, alert, punishment, or cheat verdict.
- No persistence, networking, Supabase, GUI, HUD, AlphaClient Core, Alpha Launcher, rank, or permission integration.
- Compilation, automated tests, Java 8/Forge compatibility, concurrency stress testing, and in-game behavior have not been verified.
