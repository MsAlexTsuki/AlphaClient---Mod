# Animated Profile Frame Prototype

## Purpose

A standalone Java 8 prototype for the source idea `AnimatedProfileFrame`. It models selecting a profile-frame animation, defining its ordered frames, and calculating playback at a configurable speed.

The original public metadata and methods are preserved:
- `FEATURE_NAME = "Animated Profile Frame"`
- `CATEGORY = "Donator Alpha+"`
- `STATUS = "NEW"`
- `getFrame()` / `setFrame(String)`
- `getSpeed()` / `setSpeed(float)`

## Included

- Select an animation by identifier.
- Define immutable animations containing ordered frame asset identifiers and per-frame durations.
- Register, retrieve, list, and remove animation definitions in a local in-memory catalog.
- Validate non-empty identifiers, frame durations from 50 to 10,000 ms, and playback speed from 0.25x to 3.0x.
- Calculate the current frame using an injectable monotonic clock.
- Support looping and one-shot playback, plus pause, resume, stop, and immutable playback snapshots.
- Expose a render-neutral frame descriptor and a renderer adapter interface for future integration.
- Keep the original Donator Alpha+ category as descriptive metadata only; this prototype does not implement rank checks or change existing rank rules.

## Java file inventory

- `AnimatedProfileFrame.java` — Compatibility facade, original constants/accessors, and service composition.
- `ProfileFrame.java` — Immutable frame asset reference and display duration.
- `ProfileFrameAnimation.java` — Immutable ordered animation definition and loop setting.
- `ProfileFrameCatalog.java` — In-memory animation registry.
- `ProfileFrameValidator.java` — Shared identifier, duration, and speed validation.
- `ProfileFrameSelection.java` — Selected animation identifier.
- `ProfileFramePlaybackSettings.java` — Validated playback-speed preference.
- `ProfileFrameClock.java` / `SystemProfileFrameClock.java` — Injectable monotonic clock and system implementation.
- `ProfileFramePlaybackState.java` — Playback lifecycle states.
- `ProfileFramePlaybackController.java` — Frame timing and playback lifecycle calculations.
- `ProfileFrameRenderFrame.java` — Immutable current-frame descriptor with progress.
- `ProfileFramePlaybackSnapshot.java` — Immutable playback state for a future UI.
- `ProfileFrameRenderer.java` — Future renderer adapter contract.

## Example

```java
import java.util.ArrayList;
import java.util.List;

AnimatedProfileFrame feature = new AnimatedProfileFrame();

List<ProfileFrame> frames = new ArrayList<ProfileFrame>();
frames.add(new ProfileFrame("profile-frame/blue/0", 120L));
frames.add(new ProfileFrame("profile-frame/blue/1", 120L));
frames.add(new ProfileFrame("profile-frame/blue/2", 120L));

feature.getCatalog().register(
    new ProfileFrameAnimation("blue", frames, true)
);
feature.setFrame("blue");
feature.setSpeed(1.25f);

ProfileFramePlaybackSnapshot state = feature.startSelectedAnimation();
ProfileFramePlaybackSnapshot nextFrame = feature.updatePlayback();
```

## Scope and limitations

- Prototype only on branch `mod-ideas`.
- The catalog is in-memory only; registered animations are not saved across process restarts.
- Frame asset identifiers are metadata strings. No image files, animated textures, asset loading, texture upload, or rendering implementation is included.
- `ProfileFrameRenderer` is an adapter boundary only; no Minecraft 1.8.9 / Forge GUI, profile renderer hook, menu entry, or lifecycle registration is wired.
- No Supabase, network calls, remote persistence, credentials, or account-data integration are included.
- The Donator Alpha+ category is copied from the source idea as descriptive metadata. Actual entitlement checks must use the existing approved permission system in a separately authorized integration.
- AlphaClient Core, the `development` branch, Alpha Launcher, and existing rank/permission rules are not modified.

## Verification

The source idea and existing prototype inventory were inspected before implementation. Repository paths and file presence can be checked after the changes. Compilation, automated tests, asset loading, and in-game behavior have not been verified.
