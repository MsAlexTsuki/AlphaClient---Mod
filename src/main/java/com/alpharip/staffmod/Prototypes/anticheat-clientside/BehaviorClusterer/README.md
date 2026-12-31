# BehaviorClusterer Prototype

**Location:** `src/main/java/com/alpharip/staffmod/Prototypes/anticheat-clientside/BehaviorClusterer/`  
**Branch:** `mod-ideas`

## Purpose

This prototype expands the original caller-defined behavior label grouping utility into a small, structured cluster data layer. The source does not infer behavior, inspect player activity, or perform machine-learning clustering. A caller supplies the cluster name and label; the prototype validates, normalizes, stores, and exposes those values.

## Original API preserved

The compatibility facade remains in the original package, `com.alpharip.staffmod.staffops.ideas`, and preserves:
- `boolean add(String clusterName, String label)`
- `List<String> getBehaviors(String clusterName)`
- `void clear()`

Original semantics are retained:
- Null or blank cluster names and labels are rejected.
- Accepted cluster names and labels are trimmed before storage.
- Cluster lookup trims the requested name and uses exact, case-sensitive matching.
- Duplicate labels are retained, and insertion order is preserved.
- Unknown or null cluster names return an empty list.
- Returned lists cannot be used to mutate internal storage.
- `clear()` removes all stored entries.

## Java files

- **BehaviorClusterer.java** — Compatibility facade in the original package; delegates the original three methods and adds an optional snapshot method.
- **BehaviorClusterEntry.java** — Immutable occurrence record containing normalized cluster name, normalized label, insertion sequence, and capture time.
- **BehaviorCluster.java** — Immutable view of one cluster with ordered entries and a derived immutable label list.
- **BehaviorClusterSnapshot.java** — Immutable snapshot of all clusters with local revision and capture timestamp; supports lookup by normalized cluster name.
- **BehaviorClusterValidation.java** — Structured valid/invalid result with stable code and readable message.
- **BehaviorClusterValidator.java** — Applies the original null/blank validation and trim normalization rules.
- **BehaviorClusterStore.java** — Defines the storage boundary for cluster entries.
- **InMemoryBehaviorClusterStore.java** — Provides synchronized, process-local storage and defensive-copy reads.
- **BehaviorClusterQuery.java** — Provides optional cluster-name and label-substring filters for entry inspection.
- **BehaviorClusterService.java** — Coordinates validation, normalized insertion, exact cluster retrieval, ordered snapshot construction, querying, counts, and revision tracking.
- **BehaviorClusterReportFormatter.java** — Creates readable plain-text reports of clusters and their entries.

## Data flow

1. A caller supplies a cluster name and behavior label.
2. The validator rejects null or blank values and trims accepted strings.
3. The service records an immutable entry in the store, retaining duplicates and insertion order.
4. Callers use the compatibility API or request snapshots, filtered entries, counts, and reports.
5. The report formatter displays stored labels without interpreting their meaning.

## Boundaries and verification

- The implementation is process-local and in-memory; it does not persist data.
- No automatic behavior collection, behavior inference, clustering algorithm, similarity scoring, machine learning, cheat detection, thresholds, alerts, or punishments are implemented.
- No Minecraft/Forge hooks, Mixins, packet listeners, GUI, HUD, Supabase, network transport, AlphaClient Core, `development`, Alpha Launcher, or rank/permission integration is included.
- The prototype uses Java 8-style language/library constructs, but actual project compilation and Forge compatibility have not been verified.
- Automated tests and runtime behavior have not been verified.
