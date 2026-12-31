# Assist Tracker

**Branch:** `mod-ideas`  
**Location:** `src/main/java/com/alpharip/staffmod/Prototypes/AssistTracker/`  
**Package:** `com.alpharip.staffmod.prototypes.assisttracker`

## Purpose

A standalone Minecraft 1.8.9 prototype for calculating combat assists from damage contributions supplied by a caller. It aggregates damage per attacker and victim, then awards an assist when a different player is identified as the killer and the contribution meets the configured time-window and minimum-damage rules.

## Java files

- `AssistTracker.java`
- `AssistConfig.java`
- `DamageEvent.java`
- `DamageContribution.java`
- `AssistRecord.java`
- `AssistAward.java`
- `AssistResult.java`
- `AssistSession.java`
- `AssistLedger.java`
- `AssistPlayerStats.java`
- `AssistStats.java`
- `AssistHistory.java`
- `AssistService.java`
- `AssistValidator.java`
- `AssistFormatter.java`
- `AssistSnapshot.java`
- `AssistGuiModel.java`
- `AssistEventSource.java`
- `AssistTrackerGui.java`

## Current behavior

- Aggregates damage by victim and attacker identity.
- Excludes the final killer from assist awards.
- Uses a configurable contribution window and minimum total damage.
- Consumes a victim's contribution ledger when that victim's kill is resolved, preventing duplicate awards for the same stored contributions.
- Tracks assist totals and contributed damage in bounded in-memory history.
- Includes a basic Minecraft 1.8.9 GUI with demo damage and demo kill controls.

## Scope and limitations

- Local-only prototype; no Supabase, network calls, credentials, or remote persistence.
- Damage and kill data must be supplied to `AssistService`; automatic detection from Minecraft combat events is not implemented.
- `AssistEventSource` is only an integration contract. It is not connected to or registered with Forge.
- The GUI uses synthetic demo identities and events; it does not represent live combat.
- No team/faction logic, server authority, or anti-cheat validation is assumed.
- No menu registration or keybind is added. An approved owner must open `AssistTrackerGui`.
- History is stored in memory only and is lost when the process exits.
- No changes to AlphaClient Core, `development`, Alpha Launcher, rank rules, or StaffMods permissions.
- Compilation, Forge 1.8.9 API compatibility, and in-game behavior have not been verified.
