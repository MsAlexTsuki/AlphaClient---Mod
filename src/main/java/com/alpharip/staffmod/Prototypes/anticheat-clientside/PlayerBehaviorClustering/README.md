# PlayerBehaviorClustering

## Purpose
Groups player identifiers only when a caller explicitly assigns them to a named cluster. No behavioral classification is performed.

## Files
- **PlayerBehaviorClustering.java** — Original compatibility facade, retained byte-for-byte in its original package.
- **PlayerBehaviorClusteringSnapshot.java** — Immutable record-count and capture-time summary.
- **PlayerBehaviorClusteringValidation.java** — Structured validation result for future integrations.
- **PlayerBehaviorClusteringStore.java** — Storage adapter contract; no persistent implementation is included.
- **PlayerBehaviorClusteringReportFormatter.java** — Readable diagnostic output.

## Expanded service workflow
- **PlayerBehaviorProfile.java** — Immutable normalized feature set for one player.
- **PlayerClusterAssignment.java** — Cluster assignment and similarity to the representative.
- **PlayerBehaviorCluster.java** — Immutable cluster membership view.
- **PlayerBehaviorClusteringService.java** — Deterministic greedy Jaccard clustering with full reclustering when a player's profile changes; non-finite thresholds are rejected.

## Boundaries
All data remains caller-supplied. No live Minecraft/Forge hooks, Mixin, automatic player monitoring, GUI, persistence, Supabase, AlphaClient Core, alerts, punishments or AlphaLauncher integration. Compilation and automated tests have not been performed.
