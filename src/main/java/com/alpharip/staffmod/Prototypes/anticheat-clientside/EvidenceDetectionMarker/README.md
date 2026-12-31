# EvidenceDetectionMarker

**Location:** `src/main/java/com/alpharip/staffmod/Prototypes/anticheat-clientside/EvidenceDetectionMarker/`  
**Branch:** `mod-ideas`

## Purpose

This prototype expands the original single detection-marker holder into a small, standalone marker model with immutable snapshots and structural review. It stores metadata supplied by another component. It does not execute a detector, collect player data, establish evidence authenticity, or decide whether a player cheated.

## Preserved source API and behavior

The original public methods remain available:

- `setDetection(String detector, String description, double confidence, long timestampMillis)`
- `getDetector()`
- `getDescription()`
- `getConfidence()`
- `getTimestampMillis()`

The original value handling is retained:

- A null detector or description is stored as an empty string.
- Confidence is normalized using the original `Math.max(0.0, Math.min(1.0, confidence))` expression.
- Finite values below zero become 0; finite values above one become 1.
- Positive and negative infinity are clamped to the corresponding endpoint.
- NaN remains NaN under the original expression and is not silently rewritten.
- Timestamp values are stored unchanged, including negative values.
- The class represents one current marker; each call to `setDetection` replaces its previous fields.

The methods are synchronized to keep snapshots consistent while retaining the same signatures and field-level behavior.

## Java files

- **EvidenceDetectionMarker.java** — Preserves the original setter and four getters, including null-to-empty text conversion, confidence clamping, NaN propagation, unchanged timestamps, and replacement semantics. Adds synchronized access, immutable snapshot creation, and an optional structural review entry point.
- **EvidenceDetectionMarkerSnapshot.java** — Adds an immutable point-in-time representation of detector label, description, confidence, and timestamp.
- **EvidenceDetectionMarkerValidation.java** — Stores immutable structural diagnostics and exposes a validity check.
- **EvidenceDetectionMarkerValidator.java** — Checks for missing snapshots and reports NaN confidence explicitly. It does not reject negative timestamps or invent detector-name/description rules.
- **EvidenceDetectionMarkerStatistics.java** — Holds descriptive metadata measurements: label length, description length, confidence finiteness/range, and whether the timestamp is non-negative.
- **EvidenceDetectionMarkerResult.java** — Combines validation diagnostics and optional statistics in an immutable result.
- **EvidenceDetectionMarkerAnalyzer.java** — Performs structural validation and calculates metadata measurements. It does not interpret confidence as a calibrated probability or produce a cheat verdict.
- **EvidenceDetectionMarkerService.java** — Provides a service facade for reviewing marker snapshots.
- **EvidenceDetectionMarkerReportFormatter.java** — Formats marker fields and structural review details, while explicitly warning that marker metadata and confidence are not independent proof of cheating.

## Example

```java
EvidenceDetectionMarker marker = new EvidenceDetectionMarker();
marker.setDetection("MovementDetector", "Caller supplied detection note", 0.82D, 123456L);

EvidenceDetectionMarkerSnapshot snapshot = marker.snapshot();
EvidenceDetectionMarkerResult result =
        new EvidenceDetectionMarkerService().analyze(snapshot);
String report = new EvidenceDetectionMarkerReportFormatter().format(snapshot, result);
```

The detector name, description, confidence, and timestamp in this example are supplied by the caller. They are not produced or verified by this prototype.

## Boundaries and verification

- No detector implementation, Minecraft/Forge hooks, packet inspection, player-state collection, evidence storage, replay capture, GUI, HUD, persistence, networking, Supabase, or AlphaClient Core integration.
- No confidence calibration, probability interpretation, severity scale, detector registry, threshold, trust score, or enforcement action is invented.
- No Alpha Launcher, rank, staff permission, or production `development` branch changes.
- Compilation, automated tests, Java 8/Forge compatibility, concurrency stress testing, and in-game behavior have not been verified.
