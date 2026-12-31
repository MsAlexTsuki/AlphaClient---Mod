# BedwarsOverlay Prototype

## Purpose
Expands the original BedWars match overlay state holder into a caller-driven match-state and presentation pipeline. The original compatibility class is preserved unchanged; additional classes provide snapshots, validation, state operations, a local store, renderer-neutral presentation values, and diagnostics.

## Original behavior
- `BedwarsOverlay.java` is byte-for-byte identical to the source file and remains in the original `com.alpharip.staffmod.staffops.ideas` package.
- Preserves `FEATURE_NAME`, disabled default, unknown bed-count sentinel `-1`, bed-count cap of 1000, match start/reset behavior, elapsed-time calculation, kill counters, and team-status normalization.
- The separate `BedStatusHUD` prototype remains separate; it models settings only, not match statistics.

## Java files
- **BedwarsOverlay.java** — Original compatibility facade, unchanged.
- **BedwarsOverlayConfig.java** — Immutable display switches for enablement, time, bed counts, kill counts, and team status.
- **BedwarsOverlayMatchStatus.java** — Explicit not-started, active, finished, and unknown lifecycle states.
- **BedwarsOverlaySnapshot.java** — Immutable match data, timestamps, and revision; unknown bed counts remain -1.
- **BedwarsOverlayIssue.java** — Stable validation code and readable diagnostic.
- **BedwarsOverlayValidation.java** — Immutable validation issue collection and aggregate validity.
- **BedwarsOverlayValidator.java** — Checks snapshot presence, count ranges, final-kill consistency, and non-negative timestamps.
- **BedwarsOverlayResult.java** — Standard update result with success, code, validation, and snapshot.
- **BedwarsOverlayStore.java** — Save/load/clear storage boundary.
- **InMemoryBedwarsOverlayStore.java** — Synchronized process-local latest-snapshot storage.
- **BedwarsOverlayService.java** — Caller-driven enable, start, bed-count update, kill recording, team-status update, finish, reset, snapshot, and retrieval operations. It restores and validates the latest stored snapshot on construction, exposes an explicit reload operation, persists candidate updates before changing live state, and rejects invalid timestamps, counter overflow, and revision overflow.
- **BedwarsOverlayViewModel.java** — Renderer-neutral visibility and display-string model.
- **BedwarsOverlayViewModelFactory.java** — Converts validated snapshots into display values, formats elapsed time, and respects display switches.
- **BedwarsOverlayReportFormatter.java** — Readable text report that identifies the data as caller-supplied.

## Data flow
1. A caller supplies match/statistic changes to the service.
2. The service validates candidate state and stores accepted snapshots.
3. A caller requests a snapshot and converts it to a view model.
4. A future HUD renderer may consume that view model; no renderer is included here.

## Example
```java
BedwarsOverlayService service = new BedwarsOverlayService(new InMemoryBedwarsOverlayStore());
service.startMatch(System.currentTimeMillis());
service.setBedCounts(1, 3, System.currentTimeMillis());
service.recordKill(true, System.currentTimeMillis());
BedwarsOverlaySnapshot snapshot = service.snapshot(System.currentTimeMillis());
BedwarsOverlayViewModel view = new BedwarsOverlayViewModelFactory().create(
    snapshot, BedwarsOverlayConfig.defaults(), System.currentTimeMillis());
```

## Boundaries and verification
No automatic match detection, server-specific scoreboard/chat parsing, team identification, bed/kill event observation, Forge listeners, Mixin, HUD drawing, GUI, keybind, automatic registration, or Minecraft runtime adapter is implemented. Storage is in-memory only. No Supabase, network service, AlphaClient Core, `development`, Alpha Launcher, rank, or permission integration is included. Compilation, tests, Java 8/Forge compatibility, data accuracy, and in-game rendering have not been verified.
