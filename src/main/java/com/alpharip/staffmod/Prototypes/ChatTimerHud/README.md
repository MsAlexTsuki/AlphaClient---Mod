# ChatTimerHud Prototype

## Purpose
ChatTimerHud is a presentation-only prototype for displaying countdown data owned by an existing timer system. It deliberately does not implement a second timer engine. Existing timer modules remain responsible for creating, pausing, resuming, updating and removing timers.

## Architecture
- A caller implements `ChatTimerHudDataSource` and supplies immutable `ChatTimerHudTimerData` records.
- `ChatTimerHudSourceAdapter` reads and defensively copies that data.
- `ChatTimerHudService` calculates effective states, remaining time, warning flags, formatted labels, progress percentages, filtering, sorting and row limits.
- `ChatTimerHudController` exposes the UI-neutral operations.
- `ChatTimerHudRenderPlan` contains prepared display lines and style data for a future Minecraft renderer.
- The original `ChatTimerHud` facade remains in its original package and preserves the original public method shapes.

## Default presentation settings
- Enabled by default.
- Shows at most 5 timers.
- Warning threshold: 10 seconds.
- Expired timers are hidden by default.
- Sorts by shortest remaining time first.
- Supports name, source, start-time and remaining-time sorting.
- Supports optional name/source filters and paused/running visibility.
- Progress is represented as elapsed percentage (0% at start, 100% at expiry).
- Time labels use MM:SS, switching to HH:MM:SS when hours are present unless configured to always show hours.

## Source integration example
```java
ChatTimerHudDataSource source = new ChatTimerHudDataSource() {
    @Override
    public List<ChatTimerHudTimerData> getTimers() {
        // Map the existing timer service's read-only snapshot here.
        return Collections.emptyList();
    }
};
ChatTimerHudService service = new ChatTimerHudService(
    new ChatTimerHudSourceAdapter(source),
    ChatTimerHudConfig.defaults(),
    new SystemChatTimerHudClock());
ChatTimerHudController controller = new ChatTimerHudController(service);
ChatTimerHudRenderPlan plan = controller.getRenderPlan();
```

The example intentionally leaves the existing-engine mapping to an explicit adapter implementation. The current prototype does not directly import or modify either existing ChatDetectedEventTimers prototype.

## Java file inventory
- **ChatTimerHud.java** — Preserves the original start, remaining-time, remove and deadline-snapshot API with synchronized access and overflow-safe deadline addition.
- **ChatTimerHudBarCalculator.java** — Converts timer duration and remaining time into a clamped 0–100 percent elapsed-progress value.
- **ChatTimerHudClock.java** — Defines an injectable time source so countdown presentation can be evaluated deterministically.
- **ChatTimerHudConfig.java** — Defines immutable enablement, visible-row limit, warning threshold, expired-row policy, sorting and style settings.
- **ChatTimerHudController.java** — Exposes UI-neutral configuration, filter, validation, snapshot and render-plan operations.
- **ChatTimerHudDataSource.java** — Defines the read-only integration boundary through which an existing timer engine supplies timer data.
- **ChatTimerHudDisplayEntry.java** — Carries calculated remaining time, effective state, warning flag, formatted text and progress for one HUD row.
- **ChatTimerHudFilter.java** — Defines optional name/source substring filters and inclusion of paused/running timers.
- **ChatTimerHudFormatter.java** — Formats remaining durations as MM:SS or HH:MM:SS without Minecraft dependencies.
- **ChatTimerHudRenderPlan.java** — Provides a renderer-neutral snapshot, style and prepared text lines without drawing anything.
- **ChatTimerHudResult.java** — Carries a stable result code, diagnostic message and optional snapshot.
- **ChatTimerHudResultCode.java** — Defines success, disabled, invalid-configuration and source-unavailable result states.
- **ChatTimerHudService.java** — Builds sorted, filtered, capped HUD snapshots and renderer-neutral lines from source data without mutating timer state.
- **ChatTimerHudSettingsValidation.java** — Carries immutable settings validation errors.
- **ChatTimerHudSettingsValidator.java** — Checks HUD configuration presence and supported row-limit, warning, sort and style constraints.
- **ChatTimerHudSnapshot.java** — Stores an immutable view of visible timer rows, enabled state, capture time and total source timer count.
- **ChatTimerHudSortOrder.java** — Defines remaining-time, name, source and start-time ordering.
- **ChatTimerHudSourceAdapter.java** — Defensively copies and filters null entries from the injected timer data source.
- **ChatTimerHudStyle.java** — Defines colors, source/progress/hour visibility and progress-bar width as presentation settings.
- **ChatTimerHudTimerData.java** — Carries immutable source timer identity, timing, pause state and safe remaining-time calculation.
- **ChatTimerHudTimerState.java** — Defines running, paused and expired display states.
- **SystemChatTimerHudClock.java** — Provides the system wall-clock implementation of the injectable clock contract.

## Integration boundaries
- No Forge event listener, HUD render callback, Mixin, screen, keybind or automatic registration is included.
- No concrete adapter to either existing ChatDetectedEventTimers implementation is included; the generic data-source boundary is provided so a separately reviewed adapter can be added without coupling the presentation model to timer internals.
- No timer creation, pause/resume, adjustment, expiry cleanup or deletion is performed by this HUD service.
- No persistence, Supabase, telemetry, rank/permission changes, AlphaClient Core integration or AlphaLauncher changes.
- Existing timer prototypes are not modified.

## Verification
Compilation, automated tests, Java 8 / Forge compatibility, adapter mapping and in-game HUD rendering have not been verified.
