# ScaffoldPatternDetector

## Purpose
Stores caller-supplied timestamped player/block placement samples for manual review. No automatic scaffold detection or verdict.

## Files
- **ScaffoldPatternDetector.java** — Original compatibility facade, retained byte-for-byte with its original package and public API.
- **ScaffoldPatternDetectorSnapshot.java** — Immutable sample-count and capture-time summary.
- **ScaffoldPatternDetectorValidation.java** — Structured validation result for future input validation.
- **ScaffoldPatternDetectorStore.java** — Storage adapter boundary; no persistent backend is implemented.
- **ScaffoldPatternDetectorReportFormatter.java** — Plain-text review summary that explicitly avoids automatic verdicts.

## Boundaries
No live Minecraft/Forge event capture, Mixin, packet interception, GUI, persistence, Supabase, AlphaClient Core, alerts, punishments or AlphaLauncher integration. Existing code remains caller-driven. Compilation and automated tests have not been performed.
