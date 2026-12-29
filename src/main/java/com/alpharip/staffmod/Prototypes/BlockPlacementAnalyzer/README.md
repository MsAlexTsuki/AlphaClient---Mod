# BlockPlacementAnalyzer Prototype

## Purpose

This prototype expands the original event collector into a caller-driven block-placement analysis component. It accepts records explicitly supplied by another component and summarizes their block types, timestamps and coordinates.

## Preserved API

The compatibility facade preserves the original nested `Placement(long timestampMillis, int x, int y, int z, String blockType)` constructor, all five getters, and synchronized `add(Placement)`, `getPlacements()` and `clear()` methods. Null placements are ignored; null block types become empty strings; other block types are trimmed; returned lists are immutable defensive copies.

## Java file responsibilities

- **BlockPlacementAnalyzer.java** — Preserves the original nested Placement constructor and getters, synchronized add/getPlacements/clear methods, null handling, block-type trimming and immutable defensive snapshots.
- **PlacementRecord.java** — Provides a normalized immutable record for analysis, retaining timestamp, block coordinates and block type.
- **PlacementCoordinate.java** — Implements coordinate value equality, hashing and readable formatting so placements can be grouped by exact block position.
- **PlacementBatch.java** — Groups caller-supplied records under an immutable batch identifier and exposes a defensive unmodifiable list.
- **PlacementSettings.java** — Defines configurable batch-size, history-retention and timeline-bucket limits with safe minimums and defaults.
- **PlacementValidationIssue.java** — Represents one validation problem and its source record index.
- **PlacementValidationResult.java** — Carries an immutable list of validation issues and exposes a validity check.
- **PlacementValidator.java** — Checks batch identifiers, null records, negative timestamps and empty block types without consulting Minecraft world state.
- **PlacementStatistics.java** — Stores total placements, unique block types and coordinates, repeated coordinates, and the observed timestamp span.
- **BlockTypeStatistics.java** — Provides per-block-type placement counts and first/last observed timestamps.
- **PlacementTimelineBucket.java** — Represents one configured time bucket and the number of placements assigned to it.
- **PlacementTimeline.java** — Wraps the ordered timeline buckets in an immutable snapshot.
- **PlacementPattern.java** — Describes a block coordinate used by multiple supplied placement records.
- **PlacementPatternAnalyzer.java** — Groups records by exact coordinates and reports coordinates that occur more than once.
- **PlacementAnalysis.java** — Combines overall statistics, per-type statistics, timeline buckets and repeated-coordinate patterns.
- **PlacementAnalyzer.java** — Sorts supplied records chronologically and calculates aggregate, per-type, timeline and coordinate-repetition statistics.
- **PlacementResultCode.java** — Defines typed outcomes for saving a placement batch.
- **PlacementResult.java** — Returns an operation status together with a human-readable explanation.
- **PlacementRepository.java** — Defines the storage contract for saving, finding, listing, removing and clearing batches.
- **InMemoryPlacementRepository.java** — Implements synchronized process-local batch storage and immutable list snapshots.
- **PlacementQuery.java** — Defines optional case-insensitive batch-ID and block-type search criteria.
- **PlacementFilter.java** — Filters batches by identifier and whether they contain the requested block type.
- **PlacementHistoryEntry.java** — Associates an analysis result with its batch identifier and caller-provided analysis timestamp.
- **PlacementHistory.java** — Defines operations for adding, listing and clearing analysis history.
- **InMemoryPlacementHistory.java** — Stores newest-first analysis entries in memory and enforces a configured retention limit.
- **PlacementSummary.java** — Projects the detailed statistics into compact values suitable for a future interface or log.
- **PlacementReportFormatter.java** — Formats aggregate statistics and per-type counts into a readable plain-text report.
- **PlacementService.java** — Coordinates validation, batch-size enforcement, repository storage, analysis, filtering, history and report generation.

## Capabilities

- Validate batch and record data.
- Calculate aggregate and per-block-type statistics.
- Group placements into configurable timeline buckets.
- Identify repeated coordinates in supplied records.
- Store and search batches, retain bounded in-memory history and generate text reports.

## Boundaries

This is not a live anti-cheat detector. It does not subscribe to Forge events, inspect world state, intercept packets, infer legitimate placement rules, identify players, issue staff alerts or apply punishments. The caller supplies all placement data. Repository and history are process-local. There is no GUI, persistence, Supabase, production registration, Core/development, launcher integration or rank/permission change.

## Verification

The source files and documentation are included in this repository change. Compilation, automated tests and in-game behavior have not been verified.
