# FirstHitReactionTime

**Location:** `src/main/java/com/alpharip/staffmod/Prototypes/anticheat-clientside/FirstHitReactionTime/`  
**Branch:** `mod-ideas`

## Purpose

This prototype expands the original first-hit reaction-time state holder into a small, reviewable analysis pipeline. It stores the elapsed time between a caller-defined observation start and the first caller-reported hit. It does not detect or subscribe to either event itself.

## Preserved source API

The original class remains in package `com.alpharip.staffmod.staffops.ideas` and preserves all five original public methods:

- `startObservation(long timestampMillis)`
- `recordFirstHit(long timestampMillis)`
- `getFirstHitReactionMillis()`
- `hasFirstHit()`
- `reset()`

Behavior preserved:
- Initial observation-start and reaction values are both `-1L`.
- Starting an observation stores the supplied timestamp verbatim and clears any prior first-hit result.
- A first hit is rejected if the observation start is negative, a first hit was already recorded, or the supplied hit timestamp precedes the observation start.
- An accepted first hit stores `timestampMillis - observationStartMillis` and returns `true`.
- A rejected first hit leaves the stored reaction value unchanged and returns `false`.
- `hasFirstHit()` is true exactly when the stored reaction duration is non-negative.
- `reset()` restores both fields to `-1L`.
- Methods are synchronized to provide consistent state access; the original single-threaded results are preserved.
- The sentinel behavior is preserved: negative observation start values cannot be used to record a hit.

## Java files

- **FirstHitReactionTime.java** — Preserves the original package, class name, five public methods, sentinel values, acceptance/rejection conditions, reset behavior, and elapsed-time calculation. Adds synchronized access, immutable snapshot creation, and an optional analysis entry point.
- **FirstHitReactionTimeSnapshot.java** — Represents the observation start and first-hit duration as an immutable point-in-time value, with state helpers for idle, pending, and completed observations.
- **FirstHitReactionTimeValidation.java** — Stores immutable structural diagnostics and exposes a validity check.
- **FirstHitReactionTimeValidator.java** — Checks missing snapshots and invalid sentinel/state combinations. It does not impose human reaction-time limits.
- **FirstHitReactionTimeStatistics.java** — Holds the observation availability, first-hit availability, original start timestamp, and measured reaction duration without inventing statistical baselines.
- **FirstHitReactionTimeResult.java** — Combines validation and optional summary data, and identifies a valid pending observation.
- **FirstHitReactionTimeAnalyzer.java** — Converts a validated snapshot into an idle, pending, or completed descriptive result.
- **FirstHitReactionTimeAnalysisService.java** — Provides a service facade for reviewing immutable snapshots.
- **FirstHitReactionTimeReportFormatter.java** — Produces readable reports and explicitly distinguishes a measurement from proof of cheating.

## Example

```java
FirstHitReactionTime tracker = new FirstHitReactionTime();
tracker.startObservation(1000L);

if (tracker.recordFirstHit(1240L)) {
    long reactionMillis = tracker.getFirstHitReactionMillis(); // 240
}

FirstHitReactionTimeResult result = tracker.analyze();
String report = new FirstHitReactionTimeReportFormatter().format(result);
```

The example timestamps are supplied by the caller. The prototype does not decide when combat observation starts or what constitutes a first hit.

## Boundaries and verification

- No Minecraft/Forge combat hooks, entity targeting, attack packet monitoring, hit confirmation, or player input collection.
- No reaction-time thresholds, human baseline, ping compensation, latency correction, confidence score, alert, punishment, or cheat verdict is invented.
- No persistence, networking, Supabase, GUI, HUD, AlphaClient Core, Alpha Launcher, rank, or permission integration.
- Compilation, automated tests, Java 8/Forge compatibility, concurrency stress testing, and in-game behavior have not been verified.
