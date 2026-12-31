# BeaconBeamSettings Prototype

## Purpose
This prototype expands the original beacon beam preference class into a renderer-neutral settings pipeline. It preserves the original visibility and thickness behavior and adds immutable snapshots, validation, explicit update results, and renderer-neutral decision data.

## Preserved source behavior
The compatibility class remains in the original `com.alpharip.staffmod.staffops.ideas` package and preserves all five original methods:
- `isHidden()` — hidden preference; default `false`.
- `setHidden(boolean)` — stores the supplied value.
- `getThickness()` — thickness factor; default `1.0f`.
- `setThickness(float)` — retains `Math.max(0.05f, Math.min(1.0f, value))`.
- `shouldRender()` — returns the inverse of hidden state.

The source does not define color, animation, geometry, distance limits, performance controls, or renderer hooks. None are invented here.

## Java file inventory
- **BeaconBeamSettings.java** — Original-package compatibility facade. Preserves all five methods and defaults; adds `snapshot()` and `getService()`.
- **BeaconBeamConfiguration.java** — Immutable value object for hidden state and thickness.
- **BeaconBeamSettingsSnapshot.java** — Immutable settings snapshot with local revision and configuration conversion.
- **BeaconBeamSettingsIssue.java** — Structured validation issue with code and message.
- **BeaconBeamSettingsValidation.java** — Immutable validation issue collection and aggregate validity.
- **BeaconBeamSettingsValidator.java** — Validates required configuration and finite thickness in the source-defined inclusive 0.05–1.0 range.
- **BeaconBeamSettingsResult.java** — Update outcome with success, code, message, validation, and resulting snapshot.
- **BeaconBeamSettingsService.java** — Synchronized process-local settings owner; preserves the original clamp expression; supports atomic validated replacement and revision tracking.
- **BeaconBeamRenderState.java** — Renderer-neutral visibility/thickness decision data; no drawing or geometry.
- **BeaconBeamRenderStateFactory.java** — Creates render-state data only from valid snapshots.

## Processing flow
1. Existing callers continue using the original-package compatibility facade.
2. Callers may read an immutable snapshot.
3. Updates can use the service.
4. The validator checks finite thickness in the original range.
5. The service applies valid configurations atomically and increments its local revision only when values change.
6. A factory exposes a renderer-neutral decision for a future, separately implemented renderer.

## Example
```java
BeaconBeamSettings settings = new BeaconBeamSettings();
settings.setHidden(false);
settings.setThickness(0.65f);
BeaconBeamSettingsSnapshot snapshot = settings.snapshot();
BeaconBeamRenderState state = new BeaconBeamRenderStateFactory().create(snapshot);
```
This creates data only; it does not draw a beacon beam.

## Boundaries and verification
- Settings and revision are process-local; there is no file persistence or Supabase integration.
- No Minecraft/Forge listener, Mixin, OpenGL call, beam geometry, color, animation, GUI, keybind, or automatic registration is included.
- A production renderer must consume this state through a separately implemented integration.
- No AlphaClient Core, `development`, Alpha Launcher, rank, or permission integration was added.
- Compilation, automated tests, Java 8/Forge compatibility, GUI behavior, and in-game rendering have not been verified.
