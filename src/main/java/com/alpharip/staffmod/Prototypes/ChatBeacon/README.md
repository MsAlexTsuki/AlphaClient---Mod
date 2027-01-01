# ChatBeacon Prototype

## Purpose

ChatBeacon extracts coordinate pairs and triples from plain chat text, represents them as waypoints, calculates distances from a supplied player position, and provides a local waypoint capture/listing service.

The prototype is deliberately independent of Minecraft and Forge classes. A future client adapter can supply chat messages and player coordinates after the required event and lifecycle integration is separately approved.

## Preserved original API

The compatibility facade remains at the original fully qualified class name:

`com.alpharip.staffmod.staffops.ideas.ChatBeacon`

It preserves:

- `ChatBeacon.Waypoint` with public final `x`, `y`, `z`, `hasY`, and `distance` fields.
- The original public Waypoint constructor.
- `parseFirst(String, double, double, double)`.
- Null messages and unparseable coordinate text return null.
- The first coordinate occurrence is returned by `parseFirst`.

The parser retains the original coordinate grammar: signed integers with one to seven digits, separated by a comma or whitespace, with two-axis and three-axis forms. Two-axis coordinates are interpreted as X/Z; their Y value is zero and distance is horizontal. Three-axis coordinates are interpreted as X/Y/Z and distance is spatial.

## Features

- Extracts one or multiple coordinate occurrences from a chat message.
- Retains the exact character range for each match.
- Supports signed coordinate values.
- Distinguishes two-axis X/Z coordinates from three-axis X/Y/Z coordinates.
- Calculates horizontal and spatial distances from validated finite player positions.
- Captures named waypoints with generated IDs, source-message metadata and timestamps.
- Configures maximum matches per message, maximum stored waypoints, multiple-match capture and source-message retention.
- Stores waypoints behind a repository interface with a synchronized in-memory implementation.
- Filters by waypoint name and sorts alphabetically or nearest-first.
- Exposes immutable parse, capture, distance, view and snapshot models.
- Reports disabled, invalid, missing-coordinate, over-limit and storage-limit outcomes.

## Java file inventory

- **`BeaconCoordinate.java`** — Immutable integer coordinate, including whether the source supplied a vertical Y axis.
- **`BeaconWaypoint.java`** — Immutable named destination with ID, coordinate, source message and timestamp.
- **`BeaconCoordinateMatch.java`** — Stores one coordinate occurrence and its source-message character offsets.
- **`BeaconParseStatus.java`** — Stable coordinate parser outcome identifiers.
- **`BeaconParseResult.java`** — Immutable parser status, diagnostic message and extracted coordinate matches.
- **`BeaconCoordinateParser.java`** — Extracts bounded two-axis and three-axis signed integer coordinates, supports multiple matches and safely handles numeric overflow.
- **`BeaconPlayerPosition.java`** — Validates finite player coordinates for distance calculations.
- **`BeaconDistance.java`** — Carries horizontal and spatial distances and whether vertical distance was included.
- **`BeaconDistanceCalculator.java`** — Calculates X/Z horizontal distance and optional X/Y/Z spatial distance.
- **`BeaconSettings.java`** — Stores enable state, parser match limit, waypoint capacity, multi-capture and source-message retention options.
- **`BeaconSettingsValidation.java`** — Immutable settings validation report.
- **`BeaconSettingsValidator.java`** — Checks settings presence and supported numeric bounds.
- **`BeaconWaypointRepository.java`** — Defines waypoint add, lookup, snapshot, remove and clear operations.
- **`InMemoryBeaconWaypointRepository.java`** — Synchronized process-local waypoint storage with duplicate-ID protection, capacity enforcement and defensive snapshots.
- **`BeaconCaptureStatus.java`** — Stable outcomes for capture, disabled state, invalid input and storage limits.
- **`BeaconCaptureResult.java`** — Immutable capture status, diagnostic message and successfully stored waypoints.
- **`BeaconWaypointQuery.java`** — Defines name filtering, optional player-position origin and maximum result count.
- **`BeaconWaypointView.java`** — Combines a waypoint with optional calculated distance information.
- **`BeaconWaypointSorter.java`** — Provides deterministic alphabetical and nearest-first ordering.
- **`BeaconWaypointSnapshot.java`** — Immutable enabled state, stored count and filtered waypoint views.
- **`BeaconChatMessage.java`** — Plain chat message model with sender label and receive timestamp, independent of Minecraft classes.
- **`BeaconMessageScanner.java`** — Connects plain chat-message data to the coordinate parser without registering a Forge event.
- **`BeaconWaypointService.java`** — Coordinates capture, parser outcomes, repository storage, filtering, distance calculations and snapshots.
- **`ChatBeacon.java`** — Compatibility facade retaining the original package name, nested Waypoint public fields and parseFirst signature.

- **BeaconCoordinate.java — Immutable integer coordinate with an explicit two-axis/three-axis flag and value equality.
- **BeaconWaypoint.java** — Immutable named destination with ID, coordinate, original chat text and capture timestamp.
- **BeaconCoordinateMatch.java** — Stores one extracted coordinate and its exact start/end offsets in the source message.
- **BeaconParseStatus.java** — Defines stable parser outcomes, including invalid input, no match and match-limit overflow.
- **BeaconParseResult.java** — Packages parser status, diagnostic text and an immutable list of coordinate matches.
- **BeaconCoordinateParser.java** — Extracts bounded coordinate pairs/triples, supports multiple matches, preserves source offsets and safely skips numeric overflow.
- **BeaconPlayerPosition.java** — Validates and stores finite player coordinates for distance calculations.
- **BeaconDistance.java** — Holds horizontal and spatial distance values and indicates whether vertical distance was included.
- **BeaconDistanceCalculator.java** — Calculates horizontal X/Z distance and optional full 3D distance.
- **BeaconSettings.java** — Stores enable state, parser match limit, waypoint capacity, multi-capture option and source-message retention setting.
- **BeaconSettingsValidation.java** — Exposes an immutable settings validation report.
- **BeaconSettingsValidator.java** — Checks settings references and supported numeric bounds.
- **BeaconWaypointRepository.java** — Defines add, find, snapshot, remove and clear operations for waypoint storage.
- **InMemoryBeaconWaypointRepository.java** — Provides synchronized process-local storage, duplicate-ID protection, capacity enforcement and immutable snapshots.
- **BeaconCaptureStatus.java** — Defines stable outcomes for capture, disabled state, invalid input and storage limits.
- **BeaconCaptureResult.java** — Returns the capture outcome and the waypoints successfully added during that attempt.
- **BeaconWaypointQuery.java** — Defines name filtering, optional distance origin and result limit.
- **BeaconWaypointView.java** — Combines a waypoint with an optional calculated distance.
- **BeaconWaypointSorter.java** — Provides deterministic alphabetical and nearest-first sorting.
- **BeaconWaypointSnapshot.java** — Exposes immutable enabled state, stored count and filtered waypoint views.
- **BeaconChatMessage.java** — Represents plain chat text, sender label and receive timestamp without Minecraft dependencies.
- **BeaconMessageScanner.java** — Adapts a plain chat-message model to the coordinate parser.
- **BeaconWaypointService.java** — Coordinates capture, parser outcomes, settings, repository storage, filtering, distance calculations and snapshots.
- **ChatBeacon.java** — Compatibility facade preserving the original package name, nested Waypoint fields and parseFirst signature.

## Example

```java
BeaconWaypointService service = new BeaconWaypointService();

BeaconChatMessage message = new BeaconChatMessage(
    "Meet here: -120, 68, 245",
    "ExamplePlayer",
    System.currentTimeMillis()
);

BeaconCaptureResult capture = service.capture(message, "Meetup");
BeaconWaypointSnapshot snapshot = service.snapshot(
    new BeaconWaypointQuery("", new BeaconPlayerPosition(0, 64, 0), 50),
    true
);
```

## Capture behavior

- By default, up to ten coordinate matches are parsed from one message.
- Multiple matches are captured as separate waypoints named with a numeric suffix.
- The source message is retained by default; disable that setting to avoid storing chat text.
- The waypoint limit is enforced by the repository.
- Capture is not transactional across multiple matches: if capacity is reached partway through, earlier successfully added waypoints remain stored and are returned in the result.
- Duplicate coordinates are allowed. Duplicate waypoint IDs are rejected.
- The service does not automatically infer a sender's identity or trust the message as authoritative.

## Boundaries

**Present:** local text parsing, coordinate models, distance calculation, waypoint capture, filtering, sorting, and in-memory repository storage.

**Not included:** Forge chat event registration, clickable chat components, GUI/map rendering, waypoint beam rendering, automatic player-position lookup, dimension/world identity, server-specific coordinate formats, automatic notifications, persistent disk storage, Supabase, multiplayer synchronization, rank/permission integration, AlphaClient Core integration, or AlphaLauncher changes.

The original idea comment explicitly left chat-click handling and map rendering pending. Those remain unimplemented; no fake clickable behavior or renderer is claimed.

## Verification

The original source and related coordinate/waypoint prototype names were inspected. The compatibility facade and expanded source structure were added to the `mod-ideas` branch. Compilation, automated tests, Java 8/Forge compatibility, regex edge cases, and in-game behavior have not been verified.
