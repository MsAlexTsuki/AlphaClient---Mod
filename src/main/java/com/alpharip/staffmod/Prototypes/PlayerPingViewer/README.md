# PlayerPingViewer (prototype)

## Project context
- AlphaClient, Minecraft 1.8.9, Forge 11.15.1.2318, Java 8.
- Branch: `mod-ideas`.
- Original source: `staffops/ideas/PlayerPingViewer.java`.

## Purpose
The original idea stores a locally supplied player name, ping value, and capture timestamp. Its `update(String, int, long)`, `hasPingValue()`, and getter operations are preserved by the prototype facade. This prototype also adds a standalone viewer for server-reported player ping values from the current client tab list.

The viewer supports player-name filtering, highest/lowest/name sorting, scrolling, player count, average and highest ping, and refreshes every 20 client ticks while open.

## Architecture
- `PlayerPingViewer.java`: original update/getter API plus standalone `open()`.
- `config/PingViewerSettings.java`: validated refresh interval and initial sort.
- `data/PlayerPingSource.java`, `PingSnapshot.java`, `MinecraftPlayerPingSource.java`: source boundary, immutable snapshot, and Minecraft tab-list adapter.
- `model/PlayerPing.java`, `PingQuality.java`, `PingSortMode.java`, `PingStatistics.java`: values and display metadata.
- `logic/PlayerNameSanitizer.java`, `PlayerNameFilter.java`, `PingSorter.java`, `PingStatisticsCalculator.java`, `RefreshTimer.java`, `PingViewController.java`: processing and view state.
- `format/PingFormatter.java`: display formatting.
- `gui/PingScrollState.java`, `PingListRenderer.java`, `GuiPlayerPingViewer.java`: screen and rendering.

## Data semantics
- Negative ping means unknown. Zero remains a known value, matching the original `hasPingValue()` behavior.
- Values come from the client player-info map; they are server-reported values, not independently measured latency.
- Quality bands are descriptive UI labels only.
- The tab list may omit players, include NPC-like entries, or expose delayed/server-controlled values.

## Status
- **Present:** compatibility update/getter API, tab-list source, search, sorting, scrolling, summary statistics, and periodic refresh while open.
- **Not implemented:** key binding, command, StaffMods menu registration, permission checks, persistent settings, ping history, alerts, and production integration.
- **Unverified:** compilation against the current ForgeGradle setup, GUI rendering, runtime data access, and in-game behavior.

## Boundaries
Standalone prototype only. No automatic access grant, rank inference, Supabase, remote persistence, telemetry, AlphaClient Core/`development` integration, or Alpha Launcher changes.

## Next verification
Compile against the repository's actual Minecraft 1.8.9 / Forge 11.15.1.2318 setup. Verify disconnected state, negative and zero ping, sorting, search, scrolling, and screen closing in-game.
