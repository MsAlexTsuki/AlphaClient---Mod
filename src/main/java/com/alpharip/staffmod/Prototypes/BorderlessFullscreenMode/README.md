# BorderlessFullscreenMode — Window Mode Prototype

## Purpose

This prototype expands the original `BorderlessFullscreenMode` idea into a structured window-mode system. It models windowed, borderless fullscreen, and exclusive fullscreen requests; display capabilities; window geometry; profiles; validation; transition results; rollback; recovery; and bounded transition history.

The original `BorderlessFullscreenMode.java` source is retained byte-for-byte, including its original package and public fields. The implementation classes use the separate package `com.alpharip.staffmod.prototypes.borderlessfullscreen`.

## Java file inventory

### Preserved idea source and mode model
- `BorderlessFullscreenMode.java` — Exact original source copy. Preserves the original `enabled` and `style` public fields and package.
- `WindowMode.java` — Enumerates WINDOWED, BORDERLESS_FULLSCREEN, and EXCLUSIVE_FULLSCREEN.
- `WindowStyle.java` — Enumerates DEFAULT, BORDERLESS, and MINIMAL decoration styles.
- `WindowBounds.java` — Immutable position and positive width/height rectangle.
- `DisplayInfo.java` — Immutable display identity, name, bounds, primary flag, and supported window modes.
- `WindowState.java` — Immutable observed mode, style, display, bounds, and visibility state.
- `WindowRequest.java` — Immutable requested mode/style/display and optional windowed geometry.
- `WindowTransitionStatus.java` — Stable outcomes for success, disabled policy, invalid requests, display/mode errors, backend rejection, backend errors, and rollback.
- `WindowTransitionResult.java` — Carries transition status, before/after state, message, and success indicator.

### Display and native-window boundaries
- `DisplayProvider.java` — Contract for listing and looking up connected displays.
- `StaticDisplayProvider.java` — Deterministic in-memory display registry for prototype execution.
- `WindowBackend.java` — Platform adapter contract for reading, applying, and restoring window state.
- `InMemoryWindowBackend.java` — Simulates window mode changes without calling the operating system; can reject the next apply request to exercise failure handling.

### Profiles and settings
- `WindowProfile.java` — Named reusable window request.
- `WindowProfileStore.java` — Storage contract for saving, looking up, listing, and removing profiles.
- `InMemoryWindowProfileStore.java` — Process-local profile storage with immutable list snapshots.
- `WindowProfileService.java` — Saves and applies named profiles through the same transition service as direct requests.
- `WindowSettings.java` — Immutable enabled flag, exclusive-fullscreen policy, rollback preference, default mode, and default style.
- `WindowSettingsValidator.java` — Detects incompatible settings such as exclusive fullscreen being selected as default while disabled.
- `WindowModePolicy.java` — Derives a request from configured defaults and answers whether a mode is permitted.

### Validation, transition, recovery, and history
- `WindowTransitionValidator.java` — Checks request presence, enabled settings, display availability, supported modes, exclusive-mode policy, and required windowed bounds.
- `WindowTransitionRecord.java` — Immutable record of attempted mode, display, status, timestamp, and message.
- `WindowHistoryStore.java` — Contract for recording and reading newest-first transition history.
- `InMemoryWindowHistoryStore.java` — Bounded, synchronized, process-local history.
- `WindowTransitionService.java` — Coordinates display lookup, policy checks, validation, backend application, optional rollback, result construction, and history recording.
- `WindowRecoveryService.java` — Restores a previously captured state through the backend adapter.
- `WindowDiagnostics.java` — Reports missing settings/providers/backend/history and missing registered displays without changing state.
- `WindowStateFormatter.java` — Formats a captured state for diagnostic output.

### Events and composition
- `WindowTransitionListener.java` — Listener contract for successful transition notifications.
- `WindowTransitionCoordinator.java` — Publishes successful transition results to registered listeners.
- `BorderlessFullscreenModule.java` — Composition root wiring simulated display/backend implementations, settings, validation, history, transitions, profiles, recovery, and policy.

## Processing flow

1. Obtain display information through `DisplayProvider`.
2. Construct a `WindowRequest` with a target mode, style, display ID, and explicit bounds when requesting WINDOWED mode.
3. Send the request through `WindowTransitionCoordinator` or `WindowTransitionService`.
4. The service validates settings and display capabilities before invoking `WindowBackend.apply`.
5. The backend returns an updated state. Failed applications can trigger restoration of the previous state when rollback is enabled.
6. Each non-null request attempt is recorded in bounded history.
7. Named profiles reuse the same transition pipeline; recovery can restore a previously captured `WindowState`.

## Example

```java
BorderlessFullscreenModule module = new BorderlessFullscreenModule();

WindowRequest borderless = new WindowRequest(
    WindowMode.BORDERLESS_FULLSCREEN,
    WindowStyle.BORDERLESS,
    "display-1",
    null
);

WindowTransitionResult result = module.getCoordinator().request(borderless);
if (result.isSuccessful()) {
    System.out.println(new WindowStateFormatter().format(result.getCurrentState()));
}
```

## Relationship to WindowedAndBorderlessToggle

`staffops/ideas/WindowedAndBorderlessToggle.java` remains a separate source idea and was not modified or removed. It describes a related toggle concept. This prototype focuses on the broader window-mode model, display abstraction, policy, profiles, transition validation, recovery, and history. The remaining idea should be reviewed separately before deciding whether it should become a small extension or a distinct prototype.

## Boundaries and verification

- The original source class is preserved unchanged; implementation classes live in a separate package.
- The module uses a simulated 1920x1080 display and an in-memory backend. It does not change the actual desktop or Minecraft window.
- A real implementation still needs a native platform backend and display provider. No GLFW, LWJGL, Forge, Minecraft, or operating-system window calls are included.
- The prototype does not automatically detect display hot-plug events, enumerate native refresh rates, select GPU/display adapters, or handle operating-system focus/minimize behavior.
- Profiles and transition history are process-local and are lost when the process ends.
- The original public `enabled` and `style` fields are preserved in the source copy; the new service uses its own immutable `WindowSettings` model and does not silently reinterpret the old string field.
- Compilation, automated tests, Java 8/Forge compatibility, native borderless behavior, and in-game behavior have not been verified.
