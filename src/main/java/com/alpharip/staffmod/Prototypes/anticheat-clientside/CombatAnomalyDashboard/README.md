# CombatAnomalyDashboard

## Purpose
Stores caller-supplied combat anomaly counters. It is a counter/summary foundation, not a combat cheat detector.

## Files
- **CombatAnomalyDashboard.java** — Original compatibility facade, retained byte-for-byte with original public API and behavior.
- **CombatAnomalyDashboardSnapshot.java** — Immutable count/timestamp summary.
- **CombatAnomalyDashboardValidation.java** — Structured validation result.
- **CombatAnomalyDashboardStore.java** — Storage adapter boundary for a future implementation.
- **CombatAnomalyDashboardReportFormatter.java** — Plain-text diagnostic summary.

## Expanded service workflow
- **CombatAnomalyEvent.java** — Validated caller-supplied combat anomaly event.
- **CombatAnomalyQuery.java** — Player, type, time-window, and result-limit filters.
- **CombatAnomalyStatistics.java** — Immutable type counts and distinct-player summary.
- **CombatAnomalyDashboardService.java** — Maintains bounded event history, newest-first query results, and summary statistics alongside the original counter facade.

## Boundaries
No live Minecraft/Forge hooks, Mixin, packet or combat event capture, GUI, persistence, Supabase, AlphaClient Core, alerts, punishments or AlphaLauncher integration. No detection rules are inferred beyond the source. Compilation and automated tests have not been performed.
