# Rod Cooldown Prototype

## Overview
A standalone Minecraft 1.8.9 prototype for tracking a configurable fishing-rod cooldown. It provides a cooldown timer, readiness state, remaining-time formatting, a small local history, a HUD presentation model, and an initial in-game demonstration screen.

## Included
- Configurable cooldown duration (250 ms to 60 seconds).
- Start/reset operations and automatic expiry when the tracker is updated or queried.
- Ready/cooling-down state and normalized progress value.
- Bounded in-memory cast history with a context label and timestamp.
- HUD visibility, position model, and status text/color model.
- GUI demonstration controls for a synthetic rod cast, reset, and HUD toggle.
- Input-source interface reserved for a future Forge event integration.

## Important limitations
- The GUI's **Simulate rod cast** button inserts synthetic demo data; it does not use a real fishing rod.
- No Forge item-use event listener is registered. A future integration must call `RodCooldown.onRodCast(context)` only after a successful local-player rod cast.
- The HUD classes currently prepare presentation data only. No in-game HUD render event is registered and no overlay is drawn automatically.
- History and configuration are held in memory; no disk persistence, server synchronization, or Supabase integration is included.
- This prototype is not registered in a menu and has no keybind.

## Package
`com.alpharip.staffmod.prototypes.rodcooldown`

## Verification
Source files and repository paths were checked after creation. Compilation, Forge 1.8.9 API compatibility, and in-game behavior have not been verified.
