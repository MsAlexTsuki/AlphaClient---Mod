# Audio Presets Prototype

## Purpose
This prototype expands the original StaffOps `AudioPresets` idea, which only defined an enabled flag and a selected preset ID. It provides a local, engine-neutral catalog and management foundation.

## Preserved source defaults
- `enabled = true`
- `selectedPreset = "balanced"`

The default `balanced` entry is intentionally an empty placeholder. The source idea does not define sound categories, parameter names, values, units, or expected playback behavior. No audio profile values have been invented.

## Java file inventory
- **AudioPresets.java**
- **AudioPreset.java**
- **AudioPresetParameter.java**
- **AudioPresetValidator.java**
- **AudioPresetRegistry.java**
- **InMemoryAudioPresetRegistry.java**
- **AudioPresetRepository.java**
- **InMemoryAudioPresetRepository.java**
- **AudioPresetService.java**
- **AudioPresetSnapshot.java**
- **AudioPresetSelection.java**
- **AudioPresetResult.java**
- **AudioPresetResultCode.java**
- **AudioPresetEvent.java**
- **AudioPresetEventType.java**
- **AudioPresetQuery.java**
- **AudioPresetFormatter.java**

## Responsibilities
- `AudioPresets` is the compatibility-oriented facade.
- `AudioPreset` and `AudioPresetParameter` hold immutable preset data.
- `AudioPresetValidator` validates IDs, labels, descriptions, and finite parameter values.
- `AudioPresetRegistry` and `InMemoryAudioPresetRegistry` manage the local catalog.
- `AudioPresetRepository` and `InMemoryAudioPresetRepository` define and implement process-local storage.
- `AudioPresetService` coordinates operations and keeps at most 100 diagnostic events.
- `AudioPresetSnapshot`, `AudioPresetSelection`, and the result/event types provide immutable integration data.
- `AudioPresetQuery` and `AudioPresetFormatter` provide search and text presentation.

## Local flow
1. The facade creates a service with an in-memory registry and repository.
2. The service registers the empty `balanced` placeholder.
3. Callers may register additional presets with caller-defined parameter keys and finite numeric values.
4. Selection validates that the feature is enabled and the preset exists.
5. Removal of the default `balanced` entry is rejected.
6. Snapshots expose catalog and diagnostic state without accessing Minecraft.

## Explicit boundaries
- No sound playback, sound-category mapping, volume changes, audio engine integration, or claims about how any preset should sound.
- No Minecraft or Forge imports, event listeners, GUI, keybind, module registration, or production wiring.
- No file persistence, Supabase, network activity, telemetry, or remote synchronization.
- No AlphaClient Core, `development`, Alpha Launcher, rank, or permission changes.

## Verification status
Compilation, automated tests, Forge compatibility, and in-game audio behavior have not been verified.
