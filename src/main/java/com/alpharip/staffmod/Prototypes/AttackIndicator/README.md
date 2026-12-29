# Attack Indicator Prototype

## Overview
A standalone prototype for displaying the local player's vanilla attack cooldown as a percentage. It follows the original idea's calculation and visibility conditions: player and font renderer must be available, the module must be enabled and unlocked, and the debug overlay must not be visible.

## Included
- Conversion of the supplied vanilla cooled-attack-strength value (0.0–1.0) into a clamped 0–100 percentage.
- Validation for non-finite and out-of-range values.
- Configurable HUD visibility, text prefix, and non-negative screen coordinates.
- READY/charging color selection and render-neutral HUD presentation data.
- A render-instruction adapter boundary for future Forge overlay integration.
- Bounded in-memory history of valid percentage snapshots.
- Injectable clock boundary and separated calculation, service, visibility, and formatting responsibilities.

## Important limitations
- The prototype does not read Minecraft player state itself. A future adapter must supply the actual value returned by EntityPlayerSP.getCooledAttackStrength(0.0F).
- No RenderGameOverlayEvent.Text listener is registered, no font renderer is called, and no overlay is drawn automatically.
- Module enabled/unlocked state is supplied by the host; the existing AlphaModuleRegistry is not accessed.
- No Minecraft settings screen, menu entry, keybind, or production registration is included.
- History and settings are in-memory only. No file persistence, server synchronization, Supabase, or network activity is included.
- No AlphaClient Core, development, Alpha Launcher, rank, or permission changes are included.

## Package
`com.alpharip.staffmod.prototypes.attackindicator`

## Verification
The source idea and existing prototype inventory were inspected before implementation. Repository paths were checked after creation. Compilation, Forge 1.8.9 API compatibility, automated tests, and in-game behavior have not been verified.
