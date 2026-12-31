# HitDelayIndicator

**Location:** src/main/java/com/alpharip/staffmod/Prototypes/anticheat-clientside/HitDelayIndicator/  
**Branch:** mod-ideas

## Purpose
Expands the original last-hit timestamp and last-interval holder into a standalone review pipeline. It records timestamps supplied by its caller; it does not subscribe to Minecraft combat events or infer why a hit occurred.

## Preserved source API and behavior
The original class remains non-final in package com.alpharip.staffmod.staffops.ideas and preserves:
- recordHit(long timestampMillis)
- getLastIntervalMillis()
- getHitsRecorded()

Exact behavior retained:
- lastHitMillis starts at -1L; lastIntervalMillis starts at 0L; hitsRecorded starts at 0.
- Every call increments hitsRecorded, including calls with negative timestamps.
- An interval is recalculated only if the previous lastHitMillis is >= 0.
- The calculation remains Math.max(0L, timestampMillis - lastHitMillis), including Java long subtraction overflow before clamping.
- The supplied timestamp always replaces lastHitMillis.
- If the previous timestamp is negative, the prior interval remains unchanged.

The implementation adds synchronized access, immutable snapshots, and analysis without removing or changing the legacy getters. An interval-availability flag is only used by the new analysis output.

## Java files
- **HitDelayIndicator.java** — Preserves the original package, class shape, three public methods, initial values, per-call hit increment, conditional interval calculation, timestamp replacement, Math.max clamp, and Java long arithmetic. Adds synchronized access, snapshot creation, and analysis.
- **HitDelaySnapshot.java** — Immutable point-in-time copy of last timestamp, interval, hit count, and interval availability.
- **HitDelayValidation.java** — Immutable structural diagnostics and validity state.
- **HitDelayValidator.java** — Checks missing snapshots, impossible interval-availability/count combinations, and negative stored intervals. Negative timestamps remain accepted.
- **HitDelayStatistics.java** — Describes hit count and availability/value of the last timestamp and interval; it does not invent an average or distribution.
- **HitDelayAnalysisResult.java** — Combines validation diagnostics and optional statistics.
- **HitDelayAnalysisEngine.java** — Converts validated snapshots into descriptive state without classifying timing as normal or suspicious.
- **HitDelayAnalysisService.java** — Facade for snapshot analysis.
- **HitDelayReportFormatter.java** — Formats valid/invalid reports and labels unavailable timing explicitly.

## Example
```java
HitDelayIndicator indicator = new HitDelayIndicator();
indicator.recordHit(1000L);
indicator.recordHit(1125L);
HitDelayAnalysisResult result = indicator.analyze();
String report = new HitDelayReportFormatter().format(result);
```

The example uses arbitrary caller-provided timestamps and does not create or observe Minecraft hits.

## Boundaries and verification
- No Minecraft/Forge combat hooks, packet listeners, attack/hit registration, target lookup, weapon context, or event subscription.
- No average hit rate, timing threshold, human baseline, latency compensation, cheat classification, alert, or punishment.
- No persistence, networking, Supabase, GUI, HUD, AlphaClient Core, Alpha Launcher, rank, or permission integration.
- Compilation, automated tests, Java 8/Forge compatibility, concurrency stress testing, and in-game behavior have not been verified.
