# DetectionPerformanceMonitor Prototype

**Parent:** `Prototypes/DectectionCenter/`
**Category:** `performance`
**Package:** `com.alpharip.staffmod.detectioncenter.performancemonitor`

## Original idea
Tracks caller-supplied operation durations without instrumenting them automatically.

The original class is isolated in its own package. Existing public methods and nested public types are retained; only the package declaration changes.

**Existing public API:** recordDuration, getSampleCount, getTotalNanos, getMaximumNanos, getAverageNanos, reset.

## Files
- **DetectionPerformanceMonitor.java** — original idea class and its current in-memory API/behavior.
- **DetectionPerformanceMonitorModule.java** — adapter connecting this feature to the shared module registry and event bus.
- **DetectionPerformanceMonitorValidator.java** — feature-bound validator for event type, payload and non-negative millisecond timestamp.

## Integration
The adapter publishes caller-supplied records through the shared Core event bus. Other Detection Center modules can observe those events.

No live Minecraft/Forge hooks, automatic player monitoring, packet inspection, screenshots, automated punishments, external persistence, networking, Supabase or GUI are added. Data is caller-supplied and in-memory. Shared redaction is basic, not a complete security boundary. Compilation, tests and in-game integration have not been verified.