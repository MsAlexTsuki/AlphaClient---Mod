# BackgroundFPSLimit Prototype

## Purpose
The original idea defines an enabled flag and an FPS value defaulting to 30, clamped to 1–240. Its comment describes a cap while the game window is unfocused. It does not contain window-focus detection or renderer integration.

This prototype expands that stated behavior into a testable policy and timing layer. It selects a target FPS and calculates the frame delay required to respect that target. It does **not** apply the delay to Minecraft's render loop; a future Forge/client adapter must provide real focus state and enforce the returned delay.

## Java file guide
- **BackgroundFPSLimit.java** — Compatibility copy in the original package, preserving the original getter/setter API and 1–240 clamp.
- **BackgroundFPSLimitPrototype.java** — Composition root for settings, event log, clock and service.
- **BackgroundFpsSettings.java** — Thread-safe enabled/background/foreground target settings; background default is 30 and both FPS values clamp to 1–240.
- **FpsWindowState.java** — Focused, unfocused and unknown window states.
- **FpsClock.java / SystemFpsClock.java** — Injectable monotonic clock contract and system implementation.
- **FpsLimitDecision.java** — Explains why a target was selected.
- **FpsPolicyResult.java** — Immutable result with decision, target FPS and observed state.
- **FpsPolicy.java** — Pure policy selection: background cap when unfocused, foreground target when focused, safe foreground target when state is unknown, and foreground target when disabled.
- **FpsWindowStateProvider.java** — Adapter contract for a future real window-focus source.
- **MutableFpsWindowStateProvider.java** — Simple thread-safe state holder for integration tests or manual prototype driving.
- **FpsLimiter.java** — Converts target FPS to a nanosecond frame interval and calculates remaining delay from elapsed frame time.
- **FpsTimingSample.java** — Immutable elapsed-time, remaining-delay and target-FPS sample.
- **FpsEventType.java / FpsEvent.java** — Diagnostic event categories and immutable timestamped event data.
- **BackgroundFpsEventLog.java** — Bounded synchronized newest-first diagnostic history.
- **FpsPolicyStatistics.java** — Immutable policy-evaluation counters.
- **FpsPolicyMetrics.java** — Synchronized counters for background, foreground/disabled and unknown-state selections. These are policy counts, not measured FPS.
- **FpsSnapshot.java** — Immutable combined window-state, policy and metrics snapshot.
- **BackgroundFpsService.java** — Coordinates policy evaluation, state-change logging, timing samples and metrics.
- **FpsSettingsFormatter.java** — Formats settings and policy decisions for a future UI or debug display.

## Example
```java
BackgroundFPSLimitPrototype prototype = new BackgroundFPSLimitPrototype();
BackgroundFpsSettings settings = prototype.getSettings();
settings.setBackgroundFps(30);
FpsPolicyResult decision = prototype.getService().evaluate(FpsWindowState.UNFOCUSED);
long interval = new FpsLimiter().getTargetFrameIntervalNanos(decision.getTargetFps());
```

The example calculates the selected target and frame interval. It does not throttle Minecraft by itself.

## Policy behavior
- Enabled + unfocused: select the configured background FPS cap.
- Enabled + focused: select the configured foreground target (default 240).
- Enabled + unknown focus: use the foreground target rather than accidentally applying the background cap.
- Disabled: select the foreground target.
- FPS values are clamped to 1–240.
- Frame interval is integer nanoseconds per frame; the caller must perform any waiting/throttling.

## Boundaries
- No real OS/Minecraft window-focus detection is connected.
- No Minecraft 1.8.9/Forge render-loop hook, sleep/yield strategy, frame pacing, or actual FPS enforcement is connected.
- The prototype does not change Minecraft's built-in FPS setting.
- Metrics count policy decisions, not actual rendered frames or measured FPS.
- Settings and diagnostic events are in memory only; no persistence, UI, Supabase or network integration.
- Compilation, automated tests, Java 8/Forge compatibility and in-game behavior have not been verified.
