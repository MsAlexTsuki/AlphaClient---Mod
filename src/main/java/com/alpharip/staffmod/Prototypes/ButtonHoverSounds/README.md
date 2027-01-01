# Button Hover Sounds

## Purpose

Button Hover Sounds is a standalone GUI-audio prototype. It requests a sound when the pointer enters a new interactive control, rather than repeatedly requesting playback on every frame while the pointer remains over that control.

The prototype keeps hover transition handling separate from sound playback and from the existing Alert Sound module. It provides category-based mappings, master volume, per-mapping volume and pitch, a cooldown, explicit preview calls, and adapter boundaries.

## Java file inventory

- **ButtonHoverSounds.java** — Preserves the original public class name and public `enabled` and `volume` fields. It is a compatibility facade over the service. Its no-argument constructor deliberately uses a rejecting placeholder backend; playback requires a real backend to be supplied.
- **ButtonHoverSoundService.java** — Coordinates screen and pointer transitions, detects entry into a different control, resolves category mappings, checks enable state and cooldown, requests playback, handles preview requests, and exposes immutable snapshots.
- **ButtonHoverCategory.java** — Defines semantic categories: primary, secondary, navigation, toggle, module, tab, destructive, and custom.
- **ButtonHoverTarget.java** — Identifies a control using stable screen and control IDs and associates it with a category. Equality uses screen/control identity so repeated frame updates do not retrigger the same hover.
- **ButtonHoverEvent.java** — Models enter, exit, and screen-change transitions for GUI adapters. The service processes these through `handleEvent`.
- **ButtonHoverMapping.java** — Holds a category's sound identifier, volume multiplier, and pitch. Constructor validation rejects missing identifiers and out-of-range audio values.
- **ButtonHoverSettings.java** — Holds immutable global enable state, master volume, and cooldown duration, with validated copy-style update methods and defaults.
- **ButtonHoverMappingValidator.java** — Centralizes mapping validation before the service accepts a mapping.
- **ButtonHoverCooldownTracker.java** — Applies per-control cooldowns and bounds its in-memory timestamp map to avoid unbounded growth.
- **ButtonHoverAudioBackend.java** — Defines the playback adapter contract. A Minecraft 1.8.9 sound implementation must be supplied separately.
- **ButtonHoverSettingsRepository.java** — Defines local settings and mapping persistence operations without choosing a file format or path.
- **InMemoryButtonHoverSettingsRepository.java** — Provides synchronized process-local settings and mapping storage for prototype use.
- **ButtonHoverSoundResult.java** — Returns a typed operation result and diagnostic message.
- **ButtonHoverSoundResultCode.java** — Defines playback, preview, disabled, missing mapping, cooldown, invalid event, and backend-rejection outcomes.
- **ButtonHoverSoundSnapshot.java** — Exposes an immutable view of current settings, category mappings, and the active hover target.

## Intended event flow

1. A GUI adapter determines which interactive control is currently under the pointer.
2. It creates a `ButtonHoverTarget` using stable screen/control identifiers and a semantic category.
3. It calls `ButtonHoverSoundService.pointerMoved(screenId, target, timestamp)` or submits a `ButtonHoverEvent` to `handleEvent`.
4. The service ignores repeated updates for the same target, checks global enable state, resolves the category mapping, and applies the per-control cooldown.
5. The configured backend receives the sound ID, effective volume, and pitch.
6. When the pointer leaves controls or the screen changes/closes, the adapter clears the active hover state.

## Separation from existing audio modules

- **AudioPresets** provides preset-oriented audio data and selection. Button Hover Sounds uses its own small category mapping model and does not change or depend on AudioPresets.
- **Sounds/Alert Sound** maps named feature events to sounds and already has its own local settings and test UI. Button Hover Sounds is specifically driven by pointer-enter transitions and does not modify, replace, or duplicate the Alert Sound GUI or its event mappings.
- No existing GUI, module button, menu, or screen is modified by this prototype.

## Integration and safety boundaries

- **No automatic GUI hook:** the prototype does not install a Mixin, patch vanilla buttons, subscribe to mouse events, or register itself in existing screens. A separately reviewed Minecraft 1.8.9 adapter must supply accurate hover targets and screen lifecycle callbacks.
- **No concrete playback engine:** `ButtonHoverAudioBackend` is an interface only. The no-argument compatibility facade intentionally rejects playback until a real backend is supplied.
- **No default sound mapping:** categories have no assumed sound identifiers. A caller must explicitly configure mappings.
- **No persistence implementation:** the included repository is in-memory only. The repository interface is the boundary for a later local configuration adapter; no file path or storage behavior is assumed.
- **No remote services:** no Supabase, network calls, credentials, or remote persistence are included.
- **No existing Alert Sound changes:** its code and configuration remain separate and unchanged.

## Verification status

The source and documentation were added to the `mod-ideas` branch. Compilation, automated tests, Java 8/Forge compatibility, actual Minecraft sound playback, GUI hover detection, screen integration, and in-game behavior have not been verified. This is a standalone prototype, not an already-connected client feature.
