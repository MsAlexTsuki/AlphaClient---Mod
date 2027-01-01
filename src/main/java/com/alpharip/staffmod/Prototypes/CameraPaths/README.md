# CameraPaths

**Location:** `src/main/java/com/alpharip/staffmod/Prototypes/CameraPaths/`  
**Branch:** `mod-ideas`

## Purpose

CameraPaths expands named 3D camera paths into a keyframe model with validation, timeline generation, interpolation, bounded manual recording, playback state, storage boundaries, and replay export.

## Workflow

1. Create a named path and append ordered camera keyframes.
2. Validate it against the configured point limit and minimum keyframe count.
3. Save or load through the configured `CameraPathStore`.
4. Start playback. Segment durations are derived from distance and configured movement speed; keyframe hold times are included.
5. Advance playback with elapsed milliseconds and read the evaluated pose from the snapshot.
6. Optionally export keyframes to an existing AlphaReplayCore replay session.

Yaw uses shortest-arc interpolation. Position and pitch use linear or smooth-step interpolation.

## Original API compatibility

The `CameraPaths` facade retains the nested `Point` constructor, public final fields `x`, `y`, `z`, `yaw`, `pitch`, and `holdMillis`, and the methods `addPoint`, `getPoints`, `getNames`, `remove`, and `clearPoints`. Negative hold durations continue to normalize to zero.

## Java file inventory

- **CameraPathPoint.java** — Stores validated finite coordinates, yaw, pitch, and non-negative hold duration; calculates 3D distance.
- **CameraPath.java** — Owns an identified path and ordered keyframes with rename, insert, replace, remove, clear, revision, and defensive-copy operations.
- **CameraPathRegistry.java** — Provides synchronized path registration, lookup, update, removal, and defensive listing.
- **CameraPathSettings.java** — Defines path and keyframe limits, minimum segment time, movement speed, and smoothing.
- **CameraPathValidation.java** — Returns an immutable list of validation issues.
- **CameraPathValidator.java** — Checks minimum keyframe count and configured keyframe limits.
- **CameraPathInterpolation.java** — Selects linear or smooth-step interpolation.
- **CameraPathSample.java** — Carries an evaluated camera pose and playback position.
- **CameraPathInterpolator.java** — Interpolates XYZ and shortest-arc yaw/pitch between keyframes.
- **CameraPathTimelineEntry.java** — Describes one segment's start, movement duration, and hold duration.
- **CameraPathTimeline.java** — Builds deterministic movement/hold timing from distance and configured speed.
- **CameraPathPlaybackState.java** — Defines stopped, playing, paused, and completed states.
- **CameraPathPlaybackSnapshot.java** — Exposes immutable playback state, duration, position, and evaluated pose.
- **CameraPathPlaybackController.java** — Handles load, play, pause, stop, seek, time advancement, completion, and pose evaluation without moving Minecraft's camera.
- **CameraPathRecorderState.java** — Defines the manual recording lifecycle.
- **CameraPathRecorder.java** — Records caller-provided poses with bounded capacity and pause/resume/complete/discard operations.
- **CameraPathStore.java** — Defines a replaceable path persistence interface.
- **InMemoryCameraPathStore.java** — Provides synchronized process-local storage with defensive copies.
- **CameraPathResultCode.java** — Defines stable path operation result identifiers.
- **CameraPathResult.java** — Carries operation status, result code, message, and optional defensive path copy.
- **CameraPathSnapshot.java** — Provides immutable registry and playback data for a future UI.
- **CameraPathService.java** — Coordinates path creation, editing, validation, storage, and playback.
- **CameraPathReplayAdapter.java** — Exports keyframes into AlphaReplayCore custom replay events and timeline markers.
- **CameraPaths.java** — Preserves the original nested Point public fields and named-path add/get/list/remove/clear API; adapts legacy points to the expanded model.

## Integration boundaries

- Playback evaluates poses but does not manipulate the Minecraft camera. A future approved adapter must apply poses safely and restore the normal view.
- Recording accepts caller-supplied poses; it does not automatically sample Minecraft camera events.
- The AlphaReplayCore adapter writes CUSTOM replay events and markers; it does not add camera rendering to replay playback.
- The in-memory store is process-local. No durable file persistence, Supabase, or launcher integration is included.
- No keybind, GUI, Mixin, Forge listener, or automatic module registration is installed.

## Verification

Compilation and automated tests have not been run. Java 8/Forge compatibility, interpolation edge cases, runtime replay integration, and in-game camera behavior remain unverified.
