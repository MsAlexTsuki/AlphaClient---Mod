# Breadcrumb Path Recorder Prototype

## Purpose

This prototype expands the original configuration-only idea into a standalone, caller-driven route recorder. It records player positions, rejects samples that are too close or too soon, isolates recordings by server and dimension, enforces the configured point limit, and stores completed paths behind a replaceable storage interface.

The existing `staffops/done/WayPoints` feature remains separate. It manages named destinations, manually selected waypoint routes and coordinate history. This prototype records the player's continuously travelled path and does not replace or modify that feature.

## Java file inventory

| File | Responsibility |
| --- | --- |
| `BreadcrumbPathRecorder.java` | Exact byte-for-byte original idea copy; original package, public fields and defaults remain unchanged. |
| `BreadcrumbPosition.java` | Immutable finite x/y/z player position. |
| `BreadcrumbWorldContext.java` | Server key, dimension and world identity; prevents mixed-world recordings. |
| `BreadcrumbPoint.java` | Sequenced timestamped position sample. |
| `BreadcrumbRecordingStatus.java` | Explicit idle, recording, paused, completed and discarded lifecycle states. |
| `BreadcrumbRecorderSettings.java` | Immutable validated enablement, point cap, minimum distance and time interval settings. |
| `BreadcrumbSettingsValidator.java` | Validates and adapts the original mutable idea settings into typed settings. |
| `BreadcrumbDistanceCalculator.java` | Shared 3D and horizontal Euclidean distance calculations. |
| `BreadcrumbSampleDecision.java` | Explicit reasons for accepted and rejected observations. |
| `BreadcrumbSampleResult.java` | Sampling outcome, current point count and measured distance. |
| `BreadcrumbPointBuffer.java` | Bounded FIFO buffer that evicts oldest samples at capacity. |
| `BreadcrumbRecordingSession.java` | Session metadata, lifecycle transitions, bounded samples and counters. |
| `BreadcrumbPath.java` | Immutable completed route and metadata. |
| `BreadcrumbSessionSnapshot.java` | Immutable view of a live or closed session. |
| `BreadcrumbPathStatistics.java` | Point count, total and horizontal distance, largest segment and duration. |
| `BreadcrumbPathStore.java` | Storage contract for completed paths. |
| `InMemoryBreadcrumbPathStore.java` | Synchronized process-local store for tests and temporary sessions. |
| `FileBreadcrumbPathStore.java` | Versioned local Properties persistence with validation, rollback on failed writes and atomic replacement; caller supplies the file path. |
| `BreadcrumbClock.java` | Injectable time-source boundary. |
| `SystemBreadcrumbClock.java` | Default system wall-clock implementation. |
| `BreadcrumbPositionSource.java` | Adapter contract for player position and world context. |
| `BreadcrumbRecorderEvent.java` | Typed lifecycle and sampling notifications. |
| `BreadcrumbRecorderListener.java` | Observer contract for recorder events. |
| `BreadcrumbRecorderService.java` | Coordinates lifecycle, sample filtering, world isolation, event dispatch and persistence. |
| `BreadcrumbRecorderController.java` | Caller-facing operations using the supplied position source. |
| `BreadcrumbPathQuery.java` | Optional server, dimension and name-substring filters. |
| `BreadcrumbPathQueryService.java` | Read-only filtering of stored paths. |
| `BreadcrumbPathSimplifier.java` | Ramer-Douglas-Peucker simplification without mutating saved paths. |
| `BreadcrumbExportFormat.java` | CSV and GPX format identifiers. |
| `BreadcrumbPathExporter.java` | Common path export contract. |
| `BreadcrumbCsvExporter.java` | Exports ordered samples as CSV. |
| `BreadcrumbGpxExporter.java` | Exports GPX track XML with UTC timestamps; Minecraft coordinates are placeholders, not GPS coordinates. |
| `BreadcrumbRecorderModule.java` | Composition root wiring settings, service, controller, store and clock. |

## Data flow

1. A caller supplies a `BreadcrumbPositionSource` adapter for the local player and current world.
2. `BreadcrumbRecorderModule` validates the original fields and creates typed settings and service dependencies.
3. `start(name)` captures the world context and creates a bounded session.
4. Each `sampleCurrentPosition()` call reads position and world identity. The service rejects disabled, inactive, invalid, cross-world, too-close or too-soon observations.
5. Accepted positions receive a sequence number and timestamp. At the point cap, the oldest point is evicted.
6. Pause and resume control the session. Resume resets the distance baseline so movement while paused does not create an artificial segment.
7. `stopAndSave()` creates an immutable path and stores it. `discard()` clears the active samples without saving.
8. Saved paths can be queried, analyzed, simplified for presentation and exported.

## Example

```java
BreadcrumbPathRecorder legacy = new BreadcrumbPathRecorder();
BreadcrumbPathStore store = new InMemoryBreadcrumbPathStore();
BreadcrumbClock clock = new SystemBreadcrumbClock();

// Implement this adapter using the approved Minecraft player/world context.
BreadcrumbPositionSource source = new MyBreadcrumbPositionSource();

BreadcrumbRecorderModule module =
        new BreadcrumbRecorderModule(legacy, source, store, clock);
module.getController().start("Spawn to Base");
// Call sampleCurrentPosition() from an approved client tick callback.
module.getController().sampleCurrentPosition();
BreadcrumbPath saved = module.getController().stopAndSave();
String csv = new BreadcrumbCsvExporter().export(saved);
```

## Recording rules

- Defaults preserve `enabled=true`, `maximumPoints=500`, and `minimumPointDistance=2.0`.
- Maximum points is a hard per-session cap. Oldest-first eviction keeps the most recent trail.
- Minimum distance uses 3D block coordinates. An optional minimum time interval can further reduce sample frequency.
- A session is bound to its starting server key, world name and dimension. A changed context is rejected; coordinate spaces are never silently mixed.
- The first accepted sample is immediate. After resume, the next observation establishes a new distance baseline.
- Completed paths are immutable. Simplification returns a separate list.
- GPX maps Minecraft x/z/y into longitude/latitude/elevation-shaped fields for generic interchange only. These are not geographic GPS coordinates.
- `InMemoryBreadcrumbPathStore` is process-local and loses data on restart. `FileBreadcrumbPathStore` provides durable local persistence when constructed with an explicit file path.
- Listener callbacks are synchronous and should remain lightweight.

## Relationship to existing WayPoints

The existing `staffops/done/WayPoints` implementation provides named destinations, manual routes between waypoints, waypoint history and local waypoint persistence. This prototype records continuous movement. It does not call or mutate the existing WayPoints manager. A future explicit conversion action could be considered separately.

## Not included or not verified

No Forge tick listener, Minecraft player adapter, command, keybind, GUI, HUD/world renderer, durable file store, automatic route detection, disconnect handling, server upload, Supabase, AlphaClient Core, `development`, AlphaLauncher, rank or staff-permission integration is installed. Compilation against Minecraft 1.8.9 / Forge 11.15.1.2318 and in-game behavior have not been verified.
