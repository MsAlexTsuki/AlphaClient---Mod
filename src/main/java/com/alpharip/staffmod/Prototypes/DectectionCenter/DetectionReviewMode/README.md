# DetectionReviewMode Prototype

**Parent:** `Prototypes/DectectionCenter/`
**Category:** `review`
**Package:** `com.alpharip.staffmod.detectioncenter.reviewmode`

## Original idea
Holds the selected review mode for detections.

The original class is isolated in its own package. Existing public methods and nested public types are retained; only the package declaration changes.

**Existing public API:** getMode, setMode, allowsManualDecisions.

## Files
- **DetectionReviewMode.java** — original idea class and its current in-memory API/behavior.
- **DetectionReviewModeModule.java** — adapter connecting this feature to the shared module registry and event bus.
- **DetectionReviewModeValidator.java** — feature-bound validator for event type, payload and non-negative millisecond timestamp.

## Integration
The adapter publishes caller-supplied records through the shared Core event bus. Other Detection Center modules can observe those events.

No live Minecraft/Forge hooks, automatic player monitoring, packet inspection, screenshots, automated punishments, external persistence, networking, Supabase or GUI are added. Data is caller-supplied and in-memory. Shared redaction is basic, not a complete security boundary. Compilation, tests and in-game integration have not been verified.