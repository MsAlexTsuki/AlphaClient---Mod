# DetectionThresholdProfiles — Named Threshold Registry Prototype

**Package:** `com.alpharip.staffmod.prototypes.anticheatclientside.detectionthresholdprofiles`  
**Branch:** `mod-ideas`

## Original behavior preserved

The source provides a named threshold map:
- `set(String, double)` returns `false` for null/blank names and non-finite values.
- Valid names are trimmed before storage. Existing names are replaced.
- `get(String)` returns `null` for a null or unknown name; otherwise it returns the stored value using a trimmed lookup key.
- `snapshot()` returns an unmodifiable defensive copy.
- Values are finite but are not constrained to [0,1] or any other range.

The prototype preserves those method signatures and return/input semantics. Registry operations are synchronized as an additive change. The backing map remains a HashMap; iteration order is therefore not guaranteed.

## Java files

- **DetectionThresholdProfiles.java** — Preserves the original set/get/snapshot behavior and adds clear, detailed snapshot and review entry points.
- **DetectionThresholdProfile.java** — Models one immutable named finite threshold with a trimmed name.
- **DetectionThresholdProfileSnapshot.java** — Provides an immutable defensive map snapshot.
- **DetectionThresholdProfileValidation.java** — Holds immutable validation messages and validity.
- **DetectionThresholdProfileValidator.java** — Checks missing snapshots, blank keys, null values and non-finite values without inventing allowed numeric bounds.
- **DetectionThresholdProfileStatistics.java** — Holds count, minimum, maximum and average for a valid set; reports whether values exist.
- **DetectionThresholdProfileResult.java** — Combines validation and aggregate statistics.
- **DetectionThresholdProfileService.java** — Reviews a defensive snapshot and calculates descriptive aggregates.
- **DetectionThresholdProfileReportFormatter.java** — Formats stored profiles or review results and states that threshold interpretation is detector-specific.

## Example

```java
DetectionThresholdProfiles profiles = new DetectionThresholdProfiles();
profiles.set("movement", 0.82D);
profiles.set("combat", 145.0D);
Double movementThreshold = profiles.get("movement");
DetectionThresholdProfileResult review = profiles.review();
String report = new DetectionThresholdProfileReportFormatter().format(review);
```

These example values are illustrative only. The source defines no units, detector mapping, threshold direction, safe range, sensitivity scale, default profiles or enforcement policy.

## Boundaries

This is an in-memory named numeric registry and descriptive review layer. It does not evaluate player behavior, connect values to detectors, decide whether a threshold is too high/low, calculate cheat probabilities, or trigger alerts/punishments. No persistence, Supabase, GUI, live Minecraft/Forge hooks, packet inspection, production Core, Alpha Launcher, rank or permission integration was added.

Compilation, automated tests, Java 8/Forge compatibility, concurrency stress testing and in-game behavior have not been verified.
