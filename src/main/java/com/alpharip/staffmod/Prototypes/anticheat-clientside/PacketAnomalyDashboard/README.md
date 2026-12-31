# PacketAnomalyDashboard

## Purpose
Stores externally supplied packet anomaly entries and an enabled flag. Packet capture and protocol-specific detection are not implemented.

## Files
- **PacketAnomalyDashboard.java** — Original compatibility facade, retained byte-for-byte in its original package.
- **PacketAnomalyDashboardSnapshot.java** — Immutable enabled/count/timestamp summary.
- **PacketAnomalyDashboardValidation.java** — Structured validation result for future event ingestion.
- **PacketAnomalyDashboardStore.java** — Storage adapter boundary; no external storage is implemented.
- **PacketAnomalyDashboardReportFormatter.java** — Readable monitoring summary.

## Boundaries
No live Minecraft/Forge hooks, Mixin, packet or movement event acquisition, GUI, persistence, Supabase, AlphaClient Core, alerts, punishments or AlphaLauncher integration. Existing entries remain caller-supplied. Compilation and automated tests have not been performed.
