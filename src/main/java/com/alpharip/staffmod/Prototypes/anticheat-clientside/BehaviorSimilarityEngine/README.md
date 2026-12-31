# BehaviorSimilarityEngine

## Purpose
Calculates Jaccard similarity between two caller-supplied label sets. Null inputs return 0.0; two empty sets return 1.0. No automatic player comparison.

## Files
- **BehaviorSimilarityEngine.java** — Original compatibility facade, retained byte-for-byte with its original package and public API.
- **BehaviorSimilarityEngineSnapshot.java** — Immutable sample-count and capture-time summary.
- **BehaviorSimilarityEngineValidation.java** — Structured validation result for future input validation.
- **BehaviorSimilarityEngineStore.java** — Storage adapter boundary; no persistent backend is implemented.
- **BehaviorSimilarityEngineReportFormatter.java** — Plain-text review summary that explicitly avoids automatic verdicts.

## Expanded service workflow
- **BehaviorSimilarityProfile.java** — Immutable normalized feature set for one player.
- **BehaviorSimilarityResult.java** — Pairwise Jaccard score and shared feature set.
- **BehaviorSimilarityCalculator.java** — Calculates similarity and feature intersection using the original engine.
- **BehaviorSimilarityEngineService.java** — Stores profiles, compares pairs, and ranks candidates above a caller-selected finite threshold; NaN and infinite thresholds are rejected.

## Boundaries
No live Minecraft/Forge event capture, Mixin, packet interception, GUI, persistence, Supabase, AlphaClient Core, alerts, punishments or AlphaLauncher integration. Existing code remains caller-driven. Compilation and automated tests have not been performed.
