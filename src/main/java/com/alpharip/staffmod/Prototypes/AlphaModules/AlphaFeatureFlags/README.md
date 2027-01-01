# AlphaFeatureFlags Prototype

## Purpose
AlphaFeatureFlags is a standalone, local feature-flag management prototype. It gives future AlphaClient modules a consistent way to register named capabilities, inspect their state, and apply explicit local overrides.

## Included functionality
- Register immutable feature definitions with a unique key, display name, description, category, and default state.
- Organize flags into Client, StaffMods, User Interface, Experimental, and Internal categories.
- Resolve a flag from its default state or a local enabled/disabled override.
- Reset individual flags to their declared defaults.
- Apply named presets to multiple registered flags.
- Search by key, display name, description, category, and enabled state.
- Produce immutable manager snapshots for a future settings screen.
- Keep a bounded local audit history of flag changes.
- Load and save overrides through a storage interface; the included implementation is in-memory only.
- Preserve the original idea class methods: enabled state and string-record add/list/clear operations.

## Java files
- `AlphaFeatureFlags.java` — Facade and compatibility surface for the original idea.
- `FeatureFlag.java` — Immutable feature definition.
- `FeatureFlagCategory.java` — Feature grouping.
- `FeatureFlagState.java` — Enabled/disabled filter state.
- `FeatureFlagOverride.java` — Explicit override value and metadata.
- `FeatureFlagRegistry.java` — Unique-key definition registry.
- `FeatureFlagContext.java` — Caller-supplied evaluation attributes.
- `FeatureFlagEvaluator.java` / `DefaultFeatureFlagEvaluator.java` — Evaluation contract and default resolver.
- `FeatureFlagService.java` — Override, reset, preset, and storage orchestration.
- `FeatureFlagPreset.java` / `FeatureFlagPresetCatalog.java` — Named flag configurations.
- `FeatureFlagSearchQuery.java` / `FeatureFlagSearchService.java` — Search and filtering.
- `FeatureFlagSnapshot.java` / `FeatureFlagManagerModel.java` — Immutable UI-facing state.
- `FeatureFlagAuditEntry.java` / `FeatureFlagAuditLog.java` — Bounded change history.
- `FeatureFlagSettings.java` — Prototype defaults and audit configuration.
- `FeatureFlagStorage.java` / `InMemoryFeatureFlagStorage.java` — Storage boundary and process-local implementation.
- `FeatureFlagValidator.java` — Key and required-text validation.

## Scope and limitations
- This is a prototype under the `mod-ideas` branch only.
- No Supabase, network calls, remote configuration, or disk persistence are included.
- No Minecraft/Forge event hooks, production module registration, or graphical screen are wired.
- This module does not resolve Alpha ranks or permissions. A feature flag must never grant access to StaffMods, Founder resources, or any protected functionality.
- Unknown flag keys evaluate to disabled.
- The in-memory storage implementation loses its values when the process ends.
- The default evaluator uses local flag state; the context object is an extension point, not an active targeting engine.

## Verification
Source files and repository paths were checked after creation. Compilation, automated tests, and in-game behavior have not been verified.
