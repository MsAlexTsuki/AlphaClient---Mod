# DetectionEvidenceBuilder — Evidence Note Review Prototype

**Package:** `com.alpharip.staffmod.prototypes.anticheatclientside.detectionevidencebuilder`  
**Branch:** `mod-ideas`

## Purpose and preserved behavior

The source stores caller-supplied evidence notes in insertion order. Each item contains a millisecond timestamp, category and description. Null category/description values become empty strings. Every call to `add` appends an item, including duplicates. `getEvidence` returns an unmodifiable defensive copy; `clear` empties the collection.

The prototype preserves `add(long,String,String)`, `getEvidence()`, `clear()`, the nested public `EvidenceItem` class, its constructor, and its public final fields `timestampMillis`, `category`, and `description`. Collection methods are synchronized as an additive change.

## Java files

- **DetectionEvidenceBuilder.java** — Preserves the collector API, nested item type, public fields, null-to-empty conversion, duplicate retention and insertion-order snapshots; adds synchronized access and a review entry point.
- **DetectionEvidenceReviewSettings.java** — Configures a maximum item count and optional non-empty category/description requirements.
- **DetectionEvidenceReviewValidation.java** — Holds immutable validation messages and validity.
- **DetectionEvidenceReviewValidator.java** — Checks missing inputs, invalid limits, excessive item counts, null records and optional blank-field requirements.
- **DetectionEvidenceReviewStatistics.java** — Reports item count, distinct categories, empty fields, adjacent timestamp decreases in insertion order and timestamp range.
- **DetectionEvidenceTimeline.java** — Provides an immutable timestamp-sorted view while retaining original insertion indexes; equal timestamps retain insertion order.
- **DetectionEvidenceReviewResult.java** — Combines validation, statistics and the chronological view.
- **DetectionEvidenceReviewAnalyzer.java** — Validates input, calculates descriptive counts and sorts a separate timeline without reordering stored evidence.
- **DetectionEvidenceReviewService.java** — Reviews a defensive snapshot through a service facade.
- **DetectionEvidenceReviewReportFormatter.java** — Formats diagnostics, summary statistics and chronological notes with interpretation limitations.

## Example

```java
DetectionEvidenceBuilder builder = new DetectionEvidenceBuilder();
builder.add(1730000000000L, "movement", "Unexpected horizontal displacement observed.");
builder.add(1730000000500L, "combat", "Rotation sample recorded.");
DetectionEvidenceReviewResult result = builder.review(DetectionEvidenceReviewSettings.defaults());
String report = new DetectionEvidenceReviewReportFormatter().format(result);
```

## Interpretation and boundaries

Timestamps, categories and descriptions remain caller-provided. The source does not establish timestamp accuracy, event identity, evidence authenticity, causal relationships or detector output. Timestamp-decrease counts compare adjacent records in insertion order; the separate timeline sorts only for presentation and retains original indexes.

No confidence score, evidence authentication, causal inference, event correlation, cheat verdict, staff alert or punishment is implemented. No live Minecraft/Forge event listeners, packet hooks, automatic evidence collection, persistence, Supabase, GUI, production Core, Alpha Launcher, rank or permission integration was added.

Compilation, automated tests, Java 8/Forge compatibility, concurrency stress testing and in-game behavior have not been verified.
