# MovementAnomalyDashboard

## Purpose
Stores externally supplied movement anomaly entries and an enabled flag. Detection rules and movement event acquisition are not implemented.

## Files
- **MovementAnomalyDashboard.java** — Original compatibility facade, retained byte-for-byte in its original package.
- **MovementAnomalyDashboardSnapshot.java** — Immutable enabled/count/timestamp summary.
- **MovementAnomalyDashboardValidation.java** — Structured validation result for future event ingestion.
- **MovementAnomalyDashboardStore.java** — Storage adapter boundary; no external storage is implemented.
- **MovementAnomalyDashboardReportFormatter.java** — Readable monitoring summary.

## Expanded service workflow
- **MovementAnomalyEvent.java** — Validated observed movement metric and baseline value.
- **MovementAnomalyQuery.java** — Player, metric, time-window, and result-limit filters.
- **MovementAnomalyStatistics.java** — Event counts, distinct players, metric distribution, and mean absolute deviation.
- **MovementAnomalyDashboardService.java** — Maintains bounded movement observations and descriptive statistics; the dashboard view is rebuilt from retained events so it cannot grow beyond the configured history; queries return newest-first; it does not classify players as cheaters.

## Boundaries
No live Minecraft/Forge hooks, Mixin, packet or movement event acquisition, GUI, persistence, Supabase, AlphaClient Core, alerts, punishments or AlphaLauncher integration. Existing entries remain caller-supplied. Compilation and automated tests have not been performed.
