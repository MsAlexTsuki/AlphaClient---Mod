# ClickSequenceAnalyzer — Click Sequence Analysis Prototype

**Location:** `Prototypes/anticheat-clientside/ClickSequenceAnalyzer/`  
**Branch:** `mod-ideas`

## Purpose
Expands the original click-value collector into a caller-driven timestamp analysis pipeline. It validates ordered timestamps and calculates interval statistics.

## Java files
- **ClickSequenceAnalyzer.java** — Preserves the original addValue/getCount/getValues/getMean/clear API and adds analysis.
- **ClickSequenceInput.java** — Immutable sequence ID and caller-supplied timestamps.
- **ClickSequenceSettings.java** — Configures minimum/maximum clicks and burst-gap limit.
- **ClickSequenceValidator.java** — Checks input, settings, ID, timestamp validity, order and size.
- **ClickSequenceStatistics.java** — Stores interval count, mean, median, standard deviation, coefficient of variation and duration bounds.
- **ClickSequenceAnalyzerEngine.java** — Calculates descriptive interval statistics.
- **ClickSequenceResult.java** — Bundles validation diagnostics and optional statistics.
- **ClickSequenceService.java** — Coordinates validation and analysis.

## Example
```java
List<Long> times = Arrays.asList(1000L, 1120L, 1240L, 1370L);
ClickSequenceResult result = new ClickSequenceService().analyze(new ClickSequenceInput("session-1", times));
```

## Boundaries and verification
Only caller-supplied timestamps are analyzed. There is no mouse capture, Minecraft/Forge listener, packet interception, cheat verdict, punishment, staff alert, GUI, command, persistence or Supabase integration. Compilation, tests, Java 8/Forge compatibility, calibration and in-game behavior have not been verified.
