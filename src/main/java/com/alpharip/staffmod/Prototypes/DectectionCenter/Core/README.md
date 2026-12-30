# Detection Center Core

This package composes and connects the 54 feature prototypes.

## Java files
- **DetectionCenter.java** — composition root; creates the shared event bus and registers all 54 feature adapters. Exposes module discovery, event publishing, recent-event snapshots and listener subscription.
- **DetectionCenterBus.java** — bounded synchronized in-memory event history and listener fan-out; isolates observer runtime exceptions.
- **DetectionCenterDescriptor.java** — immutable module ID and category metadata.
- **DetectionCenterEvent.java** — immutable event envelope with event ID, module ID, type, caller timestamp and filtered payload.
- **DetectionCenterListener.java** — observer contract for shared event delivery.
- **DetectionCenterModule.java** — common adapter base; validates metadata, creates module-local event IDs, redacts obvious secret-like values and publishes events.
- **DetectionCenterPrivacyFilter.java** — basic token/password/secret/authorization key-value redaction.
- **DetectionCenterRegistry.java** — ordered module registration, duplicate-ID rejection, discovery and ID-based dispatch.
- **DetectionCenterValidationResult.java** — typed accepted/rejected result with explanation.
- **DetectionCenterValidator.java** — validates module ID, event type, non-negative timestamp and non-null payload.

## Boundaries
The privacy filter is not comprehensive. Permission state is supplied by the caller; no Alpha staff rank or permission rules are changed. All events remain in memory. There is no live Minecraft/Forge collection, packet inspection, player identification, external persistence, network transport, Supabase, telemetry, GUI or automatic enforcement. This is a prototype integration layer, not a production-ready monitoring system.
