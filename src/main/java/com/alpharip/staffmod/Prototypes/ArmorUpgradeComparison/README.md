# Armor Upgrade Comparison

## Purpose
Compare a caller-supplied current armor loadout with a caller-supplied candidate loadout. The prototype reports protection and durability differences per armor slot and as an overall weighted score.

## Included
- Four armor slots: helmet, chestplate, leggings, and boots.
- Immutable armor-piece and loadout models.
- Explicit protection values and remaining/maximum durability values.
- Configurable protection/durability weighting and three presets.
- Input validation and weighted score calculation.
- Per-slot comparison results and an overall upgrade/downgrade/equivalent recommendation.
- Bounded in-memory comparison history, snapshots, basic statistics, and text formatting.
- Compatibility facade preserving the original `enabled`, `compareProtection`, and `compareDurability` fields.

## Comparison model
The caller supplies each armor piece's protection value and durability values. Durability is normalized as remaining durability divided by maximum durability. Each slot score is a weighted combination of protection and normalized durability (durability expressed as a percentage). The overall score is the arithmetic mean of slots present in either loadout. Missing pieces contribute zero for that slot.

The weights are relative prototype inputs, not a Minecraft armor formula. Protection values must use a consistent caller-defined scale across both loadouts. Results should not be interpreted as verified in-game damage reduction or a guaranteed upgrade.

## Boundaries
- No automatic inventory or equipped-armor detection.
- No enchantment, material, toughness, damage-reduction, or combat simulation.
- No Minecraft item mutation, rendering, preview, HUD, GUI, or Forge event integration.
- No persistence, Supabase, networking, or telemetry.
- No AlphaClient Core, `development`, Alpha Launcher, production registration, or rank/permission changes.

## Verification
Compilation, automated tests, and Minecraft in-game behavior have not been verified. This is a standalone prototype and not a production-connected feature.
