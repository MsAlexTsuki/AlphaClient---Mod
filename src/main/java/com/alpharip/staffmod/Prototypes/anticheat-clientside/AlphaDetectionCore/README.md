# Alpha Detection Core — Prototype

## Purpose
The original AlphaDetectionCore is a small string-based component registry. This prototype preserves its public methods and expands the registry into a typed component-management foundation. It deliberately does not claim to detect cheats: actual detection algorithms and trusted game telemetry must be supplied separately.

## Included capabilities
- Backward-compatible register(String), unregister(String), getRegisteredComponents(), and clear() methods.
- Descriptor-based component registration with stable ID, display name, description, version, and category.
- Duplicate-ID prevention and descriptor validation.
- Explicit enabled/disabled state per registered component.
- Registration and unregistration lifecycle callbacks.
- Registry observers for lifecycle changes.
- Timestamped, bounded in-memory event history.
- Immutable registry snapshots and readable diagnostic formatting.
- Synchronized in-memory registry operations.

## Example: original API
```java
AlphaDetectionCore core = new AlphaDetectionCore();
core.register("movement-check");
core.register("combat-check");
java.util.Set<String> names = core.getRegisteredComponents();
core.unregister("movement-check");
core.clear();
```

## Example: descriptor API
```java
DetectionComponent component = new DetectionComponent() {
    private final DetectionComponentDescriptor descriptor =
        new DetectionComponentDescriptor("movement.sample", "Sample Movement", "Example metadata only", "1.0", DetectionCategory.MOVEMENT);
    public DetectionComponentDescriptor getDescriptor() { return descriptor; }
};
DetectionRegistrationResult result = core.register(component);
core.setEnabled("movement.sample", true);
DetectionRegistrySnapshot snapshot = core.snapshot();
String diagnostics = new DetectionRegistryFormatter().format(snapshot);
```

## Boundaries
- Registry metadata and lifecycle only; no movement, combat, click, reach, packet, or other cheat-detection algorithms.
- No Minecraft/Forge event collection, packet inspection, player-input reading, punishment actions, or server communication.
- Enabling a component changes registry state only; it does not start a detector or execute game-event logic.
- Registry and event history are in-memory only; no disk/database/Supabase persistence or launcher integration.
- Listener callbacks observe registry changes, not game events.
- The legacy string API maps names to legacy: IDs and remains available.
- No production registration, staff permissions, rank rules, or Alpha Launcher behavior is changed.

## Java file inventory
- `AlphaDetectionCore.java`: Preserves the original register(String), unregister(String), getRegisteredComponents(), and clear() API; adds typed registration, enable/disable, lookup, snapshots, settings, event-log access, and listener management.
- `DetectionComponent.java`: Defines the extension contract and optional registration lifecycle callbacks. It does not execute or implement an anticheat check.
- `DetectionComponentDescriptor.java`: Stores immutable component identity, display name, description, version, and category metadata.
- `DetectionCategory.java`: Provides consistent categories for movement, combat, clicking, interaction, packet, world, and other components.
- `DetectionComponentState.java`: Represents whether a registered component is enabled or disabled in the registry.
- `DetectionRegistrationCode.java`: Defines typed outcomes for registration, duplicate IDs, validation, registry state, removal, and enablement changes.
- `DetectionRegistrationResult.java`: Returns a structured operation code, affected component ID, explanatory message, and success predicate.
- `DetectionRegistry.java`: Defines the storage contract for adding, looking up, removing, enabling, listing, and clearing components.
- `InMemoryDetectionRegistry.java`: Implements synchronized, insertion-ordered component storage with defensive list snapshots.
- `DetectionRegistrySettings.java`: Controls whether registration is accepted and bounds the number of retained registry events.
- `DetectionRegistryValidator.java`: Validates component descriptors and limits IDs, names, descriptions, and version strings.
- `DetectionRegistryEventType.java`: Enumerates registration, removal, enablement, disablement, and clear events.
- `DetectionRegistryEvent.java`: Stores an immutable timestamped registry audit event with component ID and message.
- `DetectionRegistryEventLog.java`: Maintains a synchronized, bounded in-memory history of registry operations.
- `DetectionRegistryListener.java`: Defines an observer callback for registry lifecycle events.
- `DetectionRegistrySnapshot.java`: Provides immutable list snapshots of component records and registry events, plus an enabled count.
- `DetectionRegistryService.java`: Coordinates validation, registration, duplicate handling, lifecycle callbacks, enablement, event publication, snapshots, and clearing.
- `LegacyDetectionComponent.java`: Adapts the original string-based component names to the expanded descriptor-based component contract.
- `DetectionComponentRecord.java`: Combines a component implementation with its enabled/disabled registry state.
- `DetectionRegistryFormatter.java`: Formats registry snapshots into readable diagnostic text.

## Verification
The source was reviewed and the repository tree/file inventory was checked after the update. Compilation, automated tests, Forge compatibility, integration with the existing anticheat idea files, and in-game behavior have not been verified.
