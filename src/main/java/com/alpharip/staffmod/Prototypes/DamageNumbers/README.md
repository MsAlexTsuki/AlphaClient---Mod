# Damage Numbers

**Branch:** `mod-ideas`  
**Location:** `src/main/java/com/alpharip/staffmod/Prototypes/DamageNumbers/`  
**Package:** `com.alpharip.staffmod.prototypes.damagenumbers`

## Purpose

A standalone Minecraft 1.8.9 prototype for recording damage/healing events and preparing animated floating-number render instructions. It distinguishes normal damage, critical damage, healing, and blocked damage.

## Java files

- `DamageNumbers.java`
- `DamageNumberConfig.java`
- `DamageNumberType.java`
- `DamageNumberEvent.java`
- `DamageNumber.java`
- `DamageNumberPosition.java`
- `DamageNumberAnimation.java`
- `DamageNumberFormatter.java`
- `DamageNumberValidator.java`
- `DamageNumberColor.java`
- `DamageNumberHistory.java`
- `DamageNumberService.java`
- `DamageNumberSnapshot.java`
- `DamageNumberRenderEntry.java`
- `DamageNumberOverlayModel.java`
- `DamageNumberGuiModel.java`
- `DamageNumbersGui.java`

## Current behavior

- Accepts validated damage events with a target identity, amount, type, timestamp, and world coordinates.
- Formats normal, critical, healing, and blocked values differently.
- Calculates a rising animation offset and fade-out alpha over a configurable lifetime.
- Produces immutable render entries containing text, position, color, scale, and animation state.
- Keeps a bounded in-memory event history.
- Includes a basic Minecraft 1.8.9 GUI with synthetic normal, critical, and healing event controls.

## Scope and limitations

- Local-only prototype; no Supabase, network calls, credentials, or remote persistence.
- Automatic damage detection from Minecraft/Forge combat events is not implemented.
- `DamageNumberOverlayModel` prepares render data only; no world-render event listener or actual in-world text renderer is registered.
- GUI buttons insert synthetic demo events at fixed coordinates; they do not represent live entity positions or combat.
- No menu registration or keybind is added. An approved owner must open `DamageNumbersGui`.
- History is stored in memory only and is lost when the process exits.
- No changes to AlphaClient Core, `development`, Alpha Launcher, rank rules, or StaffMods permissions.
- Compilation, Forge 1.8.9 API compatibility, and in-game behavior have not been verified.
