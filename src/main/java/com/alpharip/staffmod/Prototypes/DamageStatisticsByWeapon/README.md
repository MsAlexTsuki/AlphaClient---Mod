# Damage Statistics by Weapon

**Branch:** `mod-ideas`  
**Location:** `src/main/java/com/alpharip/staffmod/Prototypes/DamageStatisticsByWeapon/`  
**Package:** `com.alpharip.staffmod.prototypes.damagestatisticsbyweapon`

## Purpose

A standalone Minecraft 1.8.9 prototype that groups recorded damage events by weapon and summarizes damage contribution per weapon.

## Java files

- `DamageStatisticsByWeapon.java` — prototype state, filter selection, and summary access.
- `WeaponDamageRecord.java` — validated immutable record for one weapon damage event.
- `WeaponDamageStats.java` — immutable aggregate for one weapon.
- `WeaponDamageSummary.java` — immutable overall summary and per-weapon results.
- `WeaponDamageTracker.java` — bounded in-memory history and aggregation, sorted by total damage.
- `DamageStatisticsByWeaponGui.java` — demonstration screen with synthetic sword and bow events.

## Current behavior

- Records weapon identity/name, positive damage amount, critical-hit state, and timestamp.
- Aggregates hit count, critical-hit count, total damage, average damage, and highest hit per weapon.
- Shows overall hit, critical-hit, and damage totals.
- Sorts weapon rows by total damage (highest first).
- Supports an All-events filter and a Critical-only filter.
- Keeps at most 500 records by default; the tracker constructor can use another positive history limit.
- Provides demo buttons to add synthetic Diamond Sword and critical Bow events, change the filter, and clear the history.

## Scope and limitations

- Local/in-memory prototype only; there are no Supabase calls, network requests, credentials, or remote persistence.
- The GUI's sword and bow actions create synthetic records. They are not connected to actual attacks.
- Automatic weapon identification and live Minecraft/Forge damage-event capture are not implemented.
- No world/HUD rendering, menu registration, keybind, or production module registration is added. An approved caller must open `DamageStatisticsByWeaponGui`.
- History is lost when the process exits.
- No changes to AlphaClient Core, the `development` branch, Alpha Launcher, rank rules, or StaffMods permissions.
- Compilation, Forge 1.8.9 API compatibility, and in-game behavior have not been verified.
