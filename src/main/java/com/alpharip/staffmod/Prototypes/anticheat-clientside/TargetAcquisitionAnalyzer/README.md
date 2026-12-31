# TargetAcquisitionAnalyzer

## Purpose
Preserves the finite-double collector. The current source does not define target events, angular calculations or acquisition-time semantics, so those are not invented.

## Files
- **TargetAcquisitionAnalyzer.java** — Original compatibility facade, retained byte-for-byte with original public API and behavior.
- **TargetAcquisitionAnalyzerSnapshot.java** — Immutable count/timestamp summary.
- **TargetAcquisitionAnalyzerValidation.java** — Structured validation result.
- **TargetAcquisitionAnalyzerStore.java** — Storage adapter boundary for a future implementation.
- **TargetAcquisitionAnalyzerReportFormatter.java** — Plain-text diagnostic summary.

## Expanded service workflow
- **TargetAcquisitionStatistics.java** — Minimum, maximum, mean, median, and standard deviation of reaction-time samples.
- **TargetAcquisitionAnalyzerService.java** — Rejects negative/non-finite samples, maintains bounded history, and calculates descriptive statistics through the original analyzer.

## Boundaries
No live Minecraft/Forge hooks, Mixin, packet or combat event capture, GUI, persistence, Supabase, AlphaClient Core, alerts, punishments or AlphaLauncher integration. No detection rules are inferred beyond the source. Compilation and automated tests have not been performed.
