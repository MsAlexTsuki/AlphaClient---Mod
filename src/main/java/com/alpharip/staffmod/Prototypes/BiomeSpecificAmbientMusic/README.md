# BiomeSpecificAmbientMusic Prototype

## Purpose
A standalone configuration and selection foundation for assigning ambient music track metadata to biome identifiers. The prototype can validate profiles and deterministically resolve a weighted track choice from caller-supplied biome IDs and seeds. It does not inspect the Minecraft world, load sound assets, or play audio.

## Preserved original
- `BiomeSpecificAmbientMusic.java` is preserved byte-for-byte, including its original `com.alpharip.staffmod.staffops.ideas` package and public fields.
- Existing defaults remain unchanged: `enabled = true` and `volume = 1.0F`.
- The original class is retained as a compatibility source file; the new prototype classes use their own package.

## Java files
- **BiomeSpecificAmbientMusic.java** — Original unchanged configuration foundation.
- **AmbientMusicTrack.java** — Immutable metadata for a track ID, resource identifier, display name, and positive selection weight.
- **BiomeMusicProfile.java** — Immutable per-biome settings, track list, enabled flag, and profile volume.
- **BiomeMusicConfig.java** — Global enablement, master volume, and deterministic selection seed, with defaults matching the original enabled/full-volume state.
- **BiomeMusicIssue.java** — Structured validation issue code and message.
- **BiomeMusicValidation.java** — Immutable collection of validation issues.
- **BiomeMusicValidator.java** — Checks required configuration/profile values, volume ranges, track IDs/resources, unique IDs, and positive weights.
- **BiomeMusicSnapshot.java** — Immutable global configuration/profile snapshot with revision tracking.
- **BiomeMusicStore.java** — Storage boundary for snapshots.
- **InMemoryBiomeMusicStore.java** — Synchronized process-local snapshot storage.
- **BiomeMusicResult.java** — Standard operation result with status, validation, and snapshot.
- **BiomeMusicSelector.java** — Deterministic weighted track selection using a caller-supplied seed.
- **BiomeMusicService.java** — Caller-driven global configuration, profile add/update/removal, track resolution, and snapshot management.
- **BiomeMusicViewModel.java** — Renderer/audio-engine-neutral selected-track presentation data and effective volume.
- **BiomeMusicViewModelFactory.java** — Builds display data for a caller-selected biome and seed.
- **BiomeMusicReportFormatter.java** — Human-readable report of global settings, profiles, track metadata, and weights.

## Data flow
1. A caller supplies global settings and a biome profile.
2. The validator checks volume values, identifiers, track resources, and weights.
3. The service stores valid profiles in a snapshot and can resolve a weighted track using a supplied biome identifier and seed.
4. The view-model factory exposes selected metadata and calculated effective volume for a future UI/audio integration.
5. The report formatter exposes configuration state for diagnostics.

## Example
```java
BiomeMusicService service = new BiomeMusicService(new InMemoryBiomeMusicStore());
List<AmbientMusicTrack> tracks = Arrays.asList(
    new AmbientMusicTrack("forest_day", "alphastaffmod:music/forest_day", "Forest Day", 3),
    new AmbientMusicTrack("forest_night", "alphastaffmod:music/forest_night", "Forest Night", 1)
);
service.putProfile(new BiomeMusicProfile("minecraft:forest", tracks, true, 0.8F));
AmbientMusicTrack selected = service.resolve("minecraft:forest", 12345L);
```

## Boundaries and verification
No Minecraft biome registry lookup, world/player context access, sound-event registration, asset existence checking, audio playback, crossfade, music scheduling, Forge event listener, Mixin, HUD/GUI, keybind, file persistence, Supabase, network service, AlphaClient Core, `development`, Alpha Launcher, rank, or permission integration is included. Storage is in-memory only. Compilation, automated tests, Java 8 compatibility, and runtime integration have not been verified.
