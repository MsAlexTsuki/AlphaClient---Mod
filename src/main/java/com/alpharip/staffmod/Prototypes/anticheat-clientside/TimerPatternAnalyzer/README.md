# TimerPatternAnalyzer

## Purpose
Stores non-negative caller-supplied millisecond intervals and calculates their arithmetic mean. It does not collect clock data or decide whether a timer is cheating.

## Files
- **TimerPatternAnalyzer.java** — Original compatibility facade, retained byte-for-byte in its original package.
- **TimerPatternAnalyzerSnapshot.java** — Immutable record-count and capture-time summary.
- **TimerPatternAnalyzerValidation.java** — Structured validation result for future integrations.
- **TimerPatternAnalyzerStore.java** — Storage adapter contract; no persistent implementation is included.
- **TimerPatternAnalyzerReportFormatter.java** — Readable diagnostic output.

## Expanded service workflow
- **TimerPatternStatistics.java** — Minimum, maximum, mean, median, standard deviation, and coefficient of variation for intervals.
- **TimerPatternAnalyzerService.java** — Maintains bounded non-negative interval samples and exposes descriptive timing consistency metrics without producing a cheat verdict.

## Boundaries
All data remains caller-supplied. No live Minecraft/Forge hooks, Mixin, automatic player monitoring, GUI, persistence, Supabase, AlphaClient Core, alerts, punishments or AlphaLauncher integration. Compilation and automated tests have not been performed.
