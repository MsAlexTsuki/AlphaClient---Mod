# Anniversary Fireworks

## Purpose
A standalone StaffOps prototype for configuring annual anniversary dates and producing renderer-neutral firework particle bursts when a configured month/day matches the supplied current date.

The source idea already provided a MonthDay date set with add, remove, match, and immutable-read operations. This prototype preserves those operations and expands them into named anniversary entries, configurable burst patterns, and a particle-renderer adapter boundary.

## Java components
- AnniversaryFireworks.java — Main facade; preserves the source constants and addDate, removeDate, isAnniversary, and getDates behavior.
- AnniversaryDateEntry.java / AnniversaryDateRegistry.java — Named, enabled anniversary records and synchronized in-memory registration/lookup.
- AnniversaryDateMatcher.java — Annual month/day matching independent of year.
- AnniversaryFireworksSettings.java — Local enablement, particle-count, and effect-pattern settings.
- FireworkPattern.java / FireworkColor.java — Supported burst patterns and validated RGB color values.
- FireworkParticle.java / FireworkBurst.java — Immutable renderer-neutral particle and burst descriptions.
- FireworkEffectFactory.java — Creates randomized-color particle bursts for starburst, fountain, and ring patterns.
- FireworkParticleSink.java — Adapter contract for a future Minecraft particle renderer.
- AnniversaryCelebrationResult.java — Typed result state and submitted-particle count.
- AnniversaryEventHistory.java — Prevents duplicate celebration for the same entry and calendar date during the current process.
- AnniversaryCelebrationService.java — Matches configured dates, applies settings, submits particle descriptions, and records successful celebrations.
- AnniversaryFireworksSnapshot.java — Immutable view model for a future settings or status screen.

## Date behavior
- Configured dates use MonthDay; the year is not part of annual matching.
- February 29 matches February 29 only. No fallback date is inferred for non-leap years.
- Multiple configured entries may match the same calendar date and each can produce its own burst.
- A matching entry is celebrated at most once per calendar date per running process.

## Relationship to existing Birthday Confetti prototype
The existing Badges/Anniversary/Birthday prototype already contains a birthday settings screen, a once-per-day confetti service, particle descriptions, and a sink interface. This prototype does not modify or replace those files. It expands the separate Founder Fun anniversary-date idea into a multi-date registry and configurable firework patterns. A future integration can share a renderer adapter if that is explicitly designed and reviewed.

## Integration required
- Call the celebration service from an approved client tick/event lifecycle when the player and world are available.
- Implement FireworkParticleSink using the Minecraft 1.8.9 effect renderer.
- Decide how anniversary dates are configured and supplied by an authorized local source.
- Add a user-facing settings screen and persist settings only after a separate storage design is approved.
- Add tests for date boundaries, February 29 behavior, duplicate suppression, multiple matching entries, particle bounds, and sink failures.
- Verify Java 8 / ForgeGradle compatibility and actual particle rendering in Minecraft 1.8.9.

## Boundaries and verification
The Founder Fun category is preserved as descriptive source metadata only. This prototype does not implement rank checks, Founder access rules, or permission grants. It does not connect to Supabase, network services, persistent storage, a GUI, Forge events, or the live Minecraft particle renderer. No existing Birthday Confetti files, AlphaClient Core, development, Alpha Launcher, or rank/permission rules are changed. Compilation, automated tests, and in-game behavior have not been verified.