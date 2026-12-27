# Alpha Crash Reporter Prototype

Package: `com.alpharip.staffmod.AlphaCrashReporter`

## Overview

A standalone crash-reporting prototype for collecting structured diagnostic reports, reviewing local crash history, grouping recurring failures, and exporting reports for manual investigation.

## Preserved foundation API

The original `staffops/ideas/AlphaCrashReporter.java` API is retained:

- `isEnabled()` and `setEnabled(boolean)`.
- `addRecord(String)` ignores null values and retains insertion order and duplicates.
- `getRecords()` returns an immutable copy.
- `clearRecords()` clears the legacy string-record list.

The reporter's enabled state also controls whether `capture(...)` records a report.

## Included functionality

- Explicit throwable capture with supplied source and module context.
- Optional JVM uncaught-exception-handler adapter; it is not installed automatically.
- Structured reports containing timestamps, client/Minecraft/Forge versions, exception type, message, stack trace, source, category, severity, module, fingerprint, and environment metadata.
- Local versioned report files with history loading, retention, status updates, and deletion.
- Fingerprint-based duplicate grouping and heuristic crash classification.
- Suggested diagnostic fixes, best-effort privacy redaction, and plain-text export.
- Minecraft 1.8.9 history and report-details screens with paged stack-trace output.
- Separate model, repository, codec, detector, analyzer, controller, export, privacy, and UI classes.

## Entry point

```java
AlphaCrashReporter reporter =
        AlphaCrashReporter.open(reportDirectory, new CrashReporterConfig());

reporter.setVersions(alphaClientVersion, "1.8.9", forgeVersion);
CrashReport report =
        reporter.capture(error, CrashSource.ALPHA_MODULE, "ExampleModule");

reporter.openScreen(parentScreen);
```

## Prototype boundary and limitations

- Local-only: no Supabase, network upload, telemetry, or account data.
- The prototype is not registered in AlphaClient menus, keybinds, startup hooks, or module events.
- Capture is explicit unless a future integration deliberately installs the optional uncaught-exception adapter.
- Minecraft/Forge crash hooks, module instrumentation, persistent settings, and runtime integration remain separate work.
- Heuristic suggestions are diagnostic hints, not verified root causes.
- Privacy filtering is best-effort and is not a guarantee that every secret is removed.
- Compilation, automated tests, and in-game behavior have not been verified as part of this repository update.

This folder is a sibling of `staffops/`. No AlphaClient Core, `development` branch, Alpha Launcher, rank rules, or Supabase configuration is changed.
