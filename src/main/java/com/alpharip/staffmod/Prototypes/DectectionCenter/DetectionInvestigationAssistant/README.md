# DetectionInvestigationAssistant Prototype

**Parent:** `Prototypes/DectectionCenter/`
**Category:** `investigation`
**Package:** `com.alpharip.staffmod.detectioncenter.investigationassistant`

## Original idea
Tracks investigation steps and their completion state. This is a foundation component; application UI, persistence, and live event integration must be connected separately.

The original class is isolated in its own package. Existing public methods and nested public types are retained; only the package declaration changes.

**Existing public API:** addRecord, getRecords, isEnabled, setEnabled, clear.

## Files
- **DetectionInvestigationAssistant.java** — original idea class and its current in-memory API/behavior.
- **DetectionInvestigationAssistantModule.java** — adapter connecting this feature to the shared module registry and event bus.
- **DetectionInvestigationAssistantValidator.java** — feature-bound validator for event type, payload and non-negative millisecond timestamp.

## Integration
The adapter publishes caller-supplied records through the shared Core event bus. Other Detection Center modules can observe those events.

No live Minecraft/Forge hooks, automatic player monitoring, packet inspection, screenshots, automated punishments, external persistence, networking, Supabase or GUI are added. Data is caller-supplied and in-memory. Shared redaction is basic, not a complete security boundary. Compilation, tests and in-game integration have not been verified.