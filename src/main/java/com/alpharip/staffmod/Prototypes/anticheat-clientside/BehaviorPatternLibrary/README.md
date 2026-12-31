# BehaviorPatternLibrary

## Purpose
Caller-supplied behavior pattern labels; preserves add, snapshot, size and clear. No automatic pattern inference.

## Files
- **BehaviorPatternLibrary.java** — Original compatibility facade, retained byte-for-byte in its original package and preserving the existing public API.
- **BehaviorPatternLibrarySnapshot.java** — Immutable count/timestamp summary for diagnostics.
- **BehaviorPatternLibraryValidation.java** — Structured validation result for future caller-side checks.
- **BehaviorPatternLibraryStore.java** — Storage adapter boundary; no external persistence implementation is supplied.
- **BehaviorPatternLibraryReportFormatter.java** — Human-readable diagnostic summary.

## Data flow and limits
The original facade remains the source of behavior. The supporting types establish boundaries for later expansion but are not automatically wired into gameplay. No Minecraft/Forge hooks, Mixin, event capture, GUI, persistence, Supabase, AlphaClient Core, alerts, punishments or AlphaLauncher integration are included. This is a prototype foundation, not a production cheat detector. Compilation and automated tests have not been performed.
