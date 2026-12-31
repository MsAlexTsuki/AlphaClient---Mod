# ScaffoldPatternDetector

## Purpose
Stores caller-supplied timestamped player/block placement samples for manual review. No automatic scaffold detection or verdict.

## Files
- **ScaffoldPatternDetector.java** — Original compatibility facade, retained byte-for-byte with its original package and public API.
- **ScaffoldPatternDetectorSnapshot.java** — Immutable sample-count and capture-time summary.
- **ScaffoldPatternDetectorValidation.java** — Structured validation result for future input validation.
- **ScaffoldPatternDetectorStore.java** — Storage adapter boundary; no persistent backend is implemented.
- **ScaffoldPatternDetectorReportFormatter.java** — Plain-text review summary that explicitly avoids automatic verdicts.

## Expanded service workflow
- **ScaffoldPatternAnalysis.java** — Immutable descriptive metrics for sample count, placement interval, same-column ratio, and player-to-block distance.
- **ScaffoldPatternDetectorService.java** — Validates caller-supplied placement samples, enforces timestamp order and bounded history, and calculates metrics without automatic cheat verdicts.

## Boundaries
No live Minecraft/Forge event capture, Mixin, packet interception, GUI, persistence, Supabase, AlphaClient Core, alerts, punishments or AlphaLauncher integration. Existing code remains caller-driven. Compilation and automated tests have not been performed.
