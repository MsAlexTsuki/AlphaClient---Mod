# Enemy Pearl Thrown Alert

**Branch:** `mod-ideas`  
**Location:** `src/main/java/com/alpharip/staffmod/Prototypes/EnemyPearlThrownAlert/`  
**Package:** `com.alpharip.staffmod.prototypes.enemypearlthrownalert`

## Purpose

A standalone Minecraft 1.8.9 prototype for recording and presenting enemy ender-pearl throw alerts. The service accepts a structured detection from an integration boundary, validates it, applies friend filtering and per-player cooldowns, stores recent records, and creates a rough one-second trajectory preview.

## Java files

- `EnemyPearlThrownAlert.java`
- `PearlAlertConfig.java`
- `PearlThrowDetection.java`
- `PearlThrowRecord.java`
- `PearlLandingEstimate.java`
- `PearlLandingEstimator.java`
- `PearlAlertCooldown.java`
- `PearlAlertHistory.java`
- `PearlAlertService.java`
- `PearlAlertValidator.java`
- `PearlAlertFormatter.java`
- `PearlAlertSnapshot.java`
- `PearlAlertGuiModel.java`
- `PearlThrowEventSource.java`
- `PearlAlertNotification.java`
- `PearlAlertNotificationFactory.java`
- `EnemyPearlThrownAlertGui.java`

## Current behavior

- Includes an initial Minecraft GUI with alert enable/disable, recent-history display, clear-history control, and a demo alert action.
- Tracks player name/identifier, origin, motion vector, detection time, and friend status.
- Filters invalid detections, optionally ignores friends, and suppresses repeated alerts per player during the cooldown.
- Stores a bounded recent history in memory.
- Shows an approximate one-second straight-line position preview.

## Important limitations

- **Automatic detection is not implemented.** `PearlThrowEventSource` is only an integration interface; no Forge event listener is registered or connected.
- The GUI's “Add demo alert” button inserts synthetic sample data. It does not detect a real player's throw.
- The position preview is a simple motion-vector projection, not a physics simulation and not a verified landing location.
- No world, entity, projectile, or packet hooks are included.
- Local-only prototype: no Supabase, network calls, credentials, or remote persistence.
- No menu registration or keybind is added. A caller must open `EnemyPearlThrownAlertGui`.
- History is in memory only and is lost when the game process exits.
- Compilation, Forge 1.8.9 API compatibility, and in-game behavior have not been verified.

## Scope

Only this prototype directory and the original idea placeholder are in scope. AlphaClient Core, the `development` branch, Alpha Launcher, rank rules, StaffMods permissions, and Supabase are not changed.
