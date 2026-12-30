# DetectionProfiles Prototype

**Parent:** `Prototypes/DectectionCenter/`
**Category:** `configuration`
**Package:** `com.alpharip.staffmod.detectioncenter.profiles`

## Original idea
Stores named detection settings as simple key/value profiles.

The original class is isolated in its own package. Existing public methods and nested public types are retained; only the package declaration changes.

**Existing public API:** create, setValue, getValue, remove, snapshot.

## Files
- **DetectionProfiles.java** — original idea class and its current in-memory API/behavior.
- **DetectionProfilesModule.java** — adapter connecting this feature to the shared module registry and event bus.
- **DetectionProfilesValidator.java** — feature-bound validator for event type, payload and non-negative millisecond timestamp.

## Integration
The adapter publishes caller-supplied records through the shared Core event bus. Other Detection Center modules can observe those events.

No live Minecraft/Forge hooks, automatic player monitoring, packet inspection, screenshots, automated punishments, external persistence, networking, Supabase or GUI are added. Data is caller-supplied and in-memory. Shared redaction is basic, not a complete security boundary. Compilation, tests and in-game integration have not been verified.