# MovementPatternLibrary — Descriptive observation profile prototype

## Preserved source API and behavior

The original public class stores caller-supplied finite `double` observations. The prototype preserves the public class and all original methods: `addObservation(double)`, `getObservations()`, `getObservationCount()`, `getAverage()`, and `clear()`. Non-finite values remain ignored; values remain in insertion order; retrieval remains an unmodifiable defensive copy; the empty average remains `0.0D`. The collector remains unsynchronized and unbounded. Added methods create a snapshot and request analysis without changing the original API.

## Java files

- **MovementPatternLibrary.java** — Preserves the original collector and methods and adds snapshot/analysis entry points.\n- **MovementPatternSnapshot.java** — Stores an immutable defensive copy of observations in insertion order.\n- **MovementPatternSettings.java** — Defines an analysis-only maximum observation count (default 10,000) and whether exact-value frequencies are calculated.\n- **MovementPatternValidation.java** — Represents immutable validation status and diagnostics.\n- **MovementPatternValidator.java** — Checks missing inputs, invalid limits, excessive snapshots, and null/non-finite values in externally created snapshots.\n- **MovementPatternFrequency.java** — Represents the count and proportion of one exact numeric value.\n- **MovementPatternStatistics.java** — Holds count, distinct count, sum, mean, minimum, maximum, median, population variance, standard deviation, and optional exact-value frequencies.\n- **MovementPatternProfile.java** — Combines statistics with a sorted defensive copy useful for inspection.\n- **MovementPatternAnalysisResult.java** — Combines validation and an optional profile.\n- **MovementPatternAnalysisEngine.java** — Calculates descriptive distribution metrics and optional exact-value frequencies. Sorting is performed on a copy; original insertion order is retained in the snapshot.\n- **MovementPatternAnalysisService.java** — Coordinates validation and profile generation and supports dependency injection.\n- **MovementPatternQuery.java** — Validates optional inclusive numeric minimum and maximum bounds.\n- **MovementPatternFilter.java** — Filters observations by numeric range while preserving their original order and leaving the snapshot unchanged.\n- **MovementPatternReportFormatter.java** — Creates a readable report and explicitly states that no movement semantics or detection verdict is defined.\n

## Example

```java
MovementPatternLibrary library = new MovementPatternLibrary();
library.addObservation(1.25D);
library.addObservation(2.50D);
library.addObservation(1.25D);
MovementPatternAnalysisResult result = library.analyze();
String report = new MovementPatternReportFormatter().format(result);
```

## Interpretation limits

The original source defines only finite scalar observations. It does not specify what a value represents, its unit, how it is collected, whether it is associated with a player or movement state, how long a sample window should be, or what constitutes a legitimate or suspicious pattern. Exact-value frequency is literal numeric equality, not approximate clustering. Mean, median, variance and range are descriptive only. No normalized score, domain-specific pattern label, threshold, cheat classification or action is inferred.

No Minecraft/Forge hooks, live movement capture, packet interception, persistence, networking, Supabase, GUI/HUD, staff alerts, punishments, AlphaClient Core, Alpha Launcher, rank or permission integration is included. The original collector remains unsynchronized and unbounded; external synchronization is the caller's responsibility where concurrent access is possible.

## Verification

The source and current branch structure were inspected. Compilation, automated tests, Java 8/Forge compatibility, numerical edge cases, concurrency behavior and in-game behavior have not been verified.
