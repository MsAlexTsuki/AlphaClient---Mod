# PacketAnomalyDashboard

## Purpose
Stores externally supplied packet anomaly entries and an enabled flag. Packet capture and protocol-specific detection are not implemented.

## Files
- **PacketAnomalyDashboard.java** — Original compatibility facade, retained byte-for-byte in its original package.
- **PacketAnomalyDashboardSnapshot.java** — Immutable enabled/count/timestamp summary.
- **PacketAnomalyDashboardValidation.java** — Structured validation result for future event ingestion.
- **PacketAnomalyDashboardStore.java** — Storage adapter boundary; no external storage is implemented.
- **PacketAnomalyDashboardReportFormatter.java** — Readable monitoring summary.

## Expanded service workflow
- **PacketAnomalyEvent.java** — Validated packet metric observation and expected value.
- **PacketAnomalyQuery.java** — Player, packet-type, time-window, and result-limit filters.
- **PacketAnomalyStatistics.java** — Event counts, distinct players, packet-type distribution, and total absolute deviation.
- **PacketAnomalyDashboardService.java** — Maintains bounded packet observations and descriptive statistics; the dashboard view is rebuilt from retained events so it cannot grow beyond the configured history; queries return newest-first; no packet interception is included.

## Boundaries
No live Minecraft/Forge hooks, Mixin, packet or movement event acquisition, GUI, persistence, Supabase, AlphaClient Core, alerts, punishments or AlphaLauncher integration. Existing entries remain caller-supplied. Compilation and automated tests have not been performed.
