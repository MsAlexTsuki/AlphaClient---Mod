# Alpha System Monitor

## Purpose
A standalone StaffOps prototype for collecting JVM metrics and best-effort host resource metrics. The source idea contained only an enabled flag and a string-record list; this expansion preserves that API and adds a structured monitoring model.

## Java components
- `AlphaSystemMonitor.java` — Public facade; preserves `isEnabled`, `setEnabled`, `addRecord`, `getRecords`, and `clearRecords`; exposes explicit sampling.
- `SystemMetricsProvider.java` — Provider boundary for replaceable metric collectors.
- `JvmSystemMetricsProvider.java` — Collects JVM heap/non-heap usage, uptime, processor count, thread counts, garbage-collection counters, and best-effort process/system CPU and physical-memory metrics. Also samples usable/total disk space for the process working directory.
- `OperatingSystemMetrics.java` — Reflective access to optional operating-system MXBean metrics; unsupported values are omitted.
- `MetricType.java`, `MetricValue.java`, `MetricSnapshot.java` — Typed metric identifiers, values, units, and timestamped immutable snapshots.
- `SystemIdentity.java` — Operating system and Java runtime identity metadata.
- `MonitorSettings.java`, `MonitorState.java` — Validated sampling/history settings and monitor lifecycle states.
- `MonitorService.java` — Coordinates synchronous sampling, bounded history, threshold evaluation, status, and report creation.
- `MetricHistory.java` — Bounded in-memory snapshot history.
- `MetricThreshold.java`, `MetricThresholdEvaluator.java`, `MetricAlert.java`, `AlertSeverity.java` — Configurable threshold model and alert evaluation. The service currently supplies conservative example thresholds for heap usage and process CPU.
- `MonitorReport.java` — Immutable latest-snapshot and alert report.
- `MetricFormatter.java` — Human-readable formatting for metric values.
- `MetricFilter.java` — Filters null/unavailable metric entries from collections.

## Collection behavior
- Sampling is synchronous and explicit through `AlphaSystemMonitor.sample()` / `MonitorService.sample()`. This prototype does not create background threads or schedule sampling.
- JVM metrics use standard Java management APIs.
- CPU and physical-memory metrics depend on optional MXBean methods and are omitted when unavailable or unsupported.
- Disk values describe the filesystem containing the current process working directory, not every mounted volume.
- Collection failures are captured as monitor error state; unsupported optional metrics are not treated as fatal.
- History is bounded and stored in memory only.

## Integration still required
- Add an approved StaffOps UI/panel and host-owned sampling schedule.
- Decide which metrics and thresholds should be configurable in the final feature.
- Connect alerts to an approved local notification/presentation adapter.
- If Minecraft client/render/network metrics are required, implement a separate provider using verified Forge/Minecraft hooks.
- Add automated tests for provider failures, missing MXBean methods, history bounds, thresholds, and metric formatting.
- Verify Java 8 / project build compatibility and runtime behavior in Minecraft 1.8.9 with Forge 11.15.1.2318.

## Boundaries
No Minecraft/Forge hooks, GUI, automatic background sampling, disk scanning beyond the working-directory filesystem, persistent storage, Supabase, network calls, telemetry, AlphaClient Core integration, `development` changes, Alpha Launcher changes, or rank/permission changes are included. This prototype does not collect player identity, chat, or gameplay content. Compilation, automated tests, and in-game behavior have not been verified.
