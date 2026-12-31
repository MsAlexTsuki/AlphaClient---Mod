# Enchant Glint Tuner

**Branch:** `mod-ideas`  
**Location:** `src/main/java/com/alpharip/staffmod/Prototypes/EnchantGlintTuner/`  
**Package:** `com.alpharip.staffmod.prototypes.enchantglinttuner`

## Purpose

A standalone Minecraft 1.8.9 prototype for configuring the appearance parameters of the enchantment glint. It models enable/disable, color presets, custom RGB color, intensity, animation mode, and speed.

## Java files

- `EnchantGlintTunerPrototype.java`
- `GlintTunerConfig.java`
- `GlintPreset.java`
- `GlintPresetCatalog.java`
- `GlintColor.java`
- `GlintColorMath.java`
- `GlintIntensity.java`
- `GlintAnimation.java`
- `GlintSettingsValidator.java`
- `GlintRenderContext.java`
- `GlintRenderStyle.java`
- `GlintStyleResolver.java`
- `GlintSettingsSnapshot.java`
- `GlintSettingsService.java`
- `GlintSettingsHistory.java`
- `GlintTunerGuiModel.java`
- `GlintTunerGui.java`
- `EnchantGlintRenderAdapter.java`

## Current behavior

- Stores an enabled flag and cycles through Classic, Amethyst, Ocean, Emerald, Sunset, Monochrome, and Custom presets.
- Supports a custom RGB color through the service API.
- Clamps intensity to 0–2 and speed to 0.1–3.
- Models Static, Diagonal, Pulse, and Wave animation modes.
- Resolves a color/intensity/alpha/speed style object for a future rendering adapter.
- Includes a basic Minecraft 1.8.9 GUI for toggling, preset cycling, intensity cycling, speed adjustment, and animation cycling.
- Keeps a bounded settings-change history in memory.

## Scope and limitations

- Local-only prototype; no Supabase, network calls, credentials, or remote persistence.
- **The actual Minecraft enchantment-glint render pass is not modified.** The resolver only prepares style data; `EnchantGlintRenderAdapter` is an integration contract, not a registered render hook.
- The GUI does not expose RGB sliders yet; custom RGB values can be supplied through the service API.
- Diagonal and Wave are configuration modes only; no animation renderer is connected. Pulse is represented in the resolved alpha calculation only.
- No menu registration, keybind, configuration-file persistence, or production module integration is added.
- No changes to AlphaClient Core, `development`, Alpha Launcher, rank rules, or StaffMods permissions.
- Compilation, Forge 1.8.9 API compatibility, and in-game behavior have not been verified.
