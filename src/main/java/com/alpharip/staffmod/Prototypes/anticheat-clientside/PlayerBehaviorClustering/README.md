# PlayerBehaviorClustering

## Purpose
Groups player identifiers only when a caller explicitly assigns them to a named cluster. No behavioral classification is performed.

## Files
- **PlayerBehaviorClustering.java** — Original compatibility facade, retained byte-for-byte in its original package.
- **PlayerBehaviorClusteringSnapshot.java** — Immutable record-count and capture-time summary.
- **PlayerBehaviorClusteringValidation.java** — Structured validation result for future integrations.
- **PlayerBehaviorClusteringStore.java** — Storage adapter contract; no persistent implementation is included.
- **PlayerBehaviorClusteringReportFormatter.java** — Readable diagnostic output.

## Boundaries
All data remains caller-supplied. No live Minecraft/Forge hooks, Mixin, automatic player monitoring, GUI, persistence, Supabase, AlphaClient Core, alerts, punishments or AlphaLauncher integration. Compilation and automated tests have not been performed.
