# PacketCounter — Ordered packet metadata entry-store prototype

## Important scope clarification

Despite its name and the original comment, the source does not count network packet events or estimate packet rates. Its actual implementation is an enabled flag plus an ordered `String` key/value store with lookup, removal, snapshot and substring search. This prototype preserves that actual behavior and does not invent packet counting.

## Preserved source API and behavior

Preserves `isEnabled`, `setEnabled`, `put`, `get`, `remove`, `snapshot` and the original search behavior. The store starts enabled. Keys and search queries are trimmed and must not be null or blank. Null values are converted to empty strings. Entries retain `LinkedHashMap` insertion order. The original snapshot is an unmodifiable defensive copy. Search uses case-insensitive substring matching with `Locale.ROOT` across both keys and values and returns matching keys in insertion order. The original store remains unsynchronized.

## Java files

- **PacketCounter.java** — Preserves the original public class and all original methods, enabled default, trimmed nonblank key/query validation, null values normalized to empty strings, insertion-order LinkedHashMap behavior, snapshot defensive copy, case-insensitive Locale.ROOT substring search across keys and values, and original unsynchronized behavior. Adds snapshot and analysis entry points.
- **PacketCounterSnapshot.java** — Adds an immutable defensive copy of enabled state and ordered key/value entries.
- **PacketCounterEntry.java** — Adds an immutable indexed representation of one key/value entry.
- **PacketCounterSettings.java** — Adds analysis-only maximum entry count (default 10,000) and optional value-length metrics; it does not limit or mutate the source store.
- **PacketCounterValidation.java** — Represents immutable validation status and diagnostics.
- **PacketCounterValidator.java** — Checks missing inputs, invalid analysis limits, oversized snapshots, blank keys and null values in externally constructed snapshots.
- **PacketCounterStatistics.java** — Stores entry totals, empty/non-empty value counts, key/value character totals, maximum value length and average value length.
- **PacketCounterAnalysisResult.java** — Combines validation, optional statistics and immutable insertion-order entry views.
- **PacketCounterAnalysisEngine.java** — Builds ordered entry views and calculates descriptive string-length metrics without reordering or changing entries.
- **PacketCounterAnalysisService.java** — Coordinates validation and analysis with default or injected collaborators.
- **PacketCounterQuery.java** — Defines a validated case-insensitive substring query.
- **PacketCounterSearch.java** — Searches snapshot keys and values case-insensitively while preserving insertion order.
- **PacketCounterDiff.java** — Stores immutable added, removed and changed key/value collections from a snapshot comparison.
- **PacketCounterComparator.java** — Compares two snapshots, preserving order from the after snapshot for additions/changes and before snapshot for removals.
- **PacketCounterReportFormatter.java** — Formats entry and value-length summaries and explicitly distinguishes this string-entry store from live packet capture or cheat detection.

## Example

```java
PacketCounter counter = new PacketCounter();
counter.put("movement", "position update");
counter.put("combat", "attack");
PacketCounterAnalysisResult result = counter.analyze();
String report = new PacketCounterReportFormatter().format(result);
```

## Interpretation boundaries

No packet event is captured, counted, timed, categorized or rated. The source does not define packet schemas, packet rates, time windows, network direction, protocol, connection state or thresholds. The enabled flag is preserved as stored state; the original methods do not use it to block put/get/remove/search operations. The analysis layer is descriptive only.

No Minecraft/Forge hooks, live packet interception, networking, persistence, Supabase, GUI/HUD, staff alerts, punishments, AlphaClient Core, Alpha Launcher, rank or permission integration is included.

## Verification

The source and repository structure were inspected. Compilation, automated tests, Java 8/Forge compatibility, concurrent access behavior and in-game behavior have not been verified.
