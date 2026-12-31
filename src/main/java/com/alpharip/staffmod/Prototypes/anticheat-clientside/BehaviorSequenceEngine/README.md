# BehaviorSequenceEngine

## Purpose
Ordered caller-supplied behavior labels; preserves add, snapshot, size and clear. No gameplay event capture.

## Files
- **BehaviorSequenceEngine.java** — Original compatibility facade, retained byte-for-byte in its original package and preserving the existing public API.
- **BehaviorSequenceEngineSnapshot.java** — Immutable count/timestamp summary for diagnostics.
- **BehaviorSequenceEngineValidation.java** — Structured validation result for future caller-side checks.
- **BehaviorSequenceEngineStore.java** — Storage adapter boundary; no external persistence implementation is supplied.
- **BehaviorSequenceEngineReportFormatter.java** — Human-readable diagnostic summary.

## Data flow and limits
The original facade remains the source of behavior. The supporting types establish boundaries for later expansion but are not automatically wired into gameplay. No Minecraft/Forge hooks, Mixin, event capture, GUI, persistence, Supabase, AlphaClient Core, alerts, punishments or AlphaLauncher integration are included. This is a prototype foundation, not a production cheat detector. Compilation and automated tests have not been performed.
