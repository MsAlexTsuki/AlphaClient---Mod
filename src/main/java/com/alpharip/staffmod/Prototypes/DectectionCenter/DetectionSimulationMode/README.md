# DetectionSimulationMode

**Category:** `simulation`
**Purpose:** Maintains isolated simulation sessions and records simulated events without affecting live gameplay.

## Preserved original component
- **DetectionSimulationMode.java** — retains the original public API and existing in-memory behavior: `isEnabled, setEnabled, addEntry, getEntries, clearEntries`.

## Expanded feature implementation
- **SimulationModeRecord.java** — immutable, validated feature record with stable ID, kind, caller-supplied timestamp and payload.
- **SimulationModeQuery.java** — composable filter criteria for kind, text and timestamp range; provides an all-records query.
- **SimulationModeRepository.java** — synchronized insertion-ordered repository with bounded capacity, lookup, removal, filtered query and defensive snapshots.
- **SimulationModeAnalytics.java** — computes total records, critical markers, distinct kinds, first/last timestamps, average payload length, numeric-payload average and per-kind counts; also supports newest-first ordering.
- **SimulationModeService.java** — feature service that creates unique records, exposes the feature-specific operation below, queries and snapshots the repository, and produces analytics.
- **DetectionSimulationModeValidator.java** — validates the module-specific event envelope before storage and publication.
- **DetectionSimulationModeModule.java** — exposes the feature service and publishes accepted records to the shared Detection Center event bus.

## Feature-specific operation
`recordSimulation(long timestampMillis, String sessionId, String event, String outcome)` — Maintains isolated simulation sessions and records simulated events without affecting live gameplay.

## Data flow
1. The caller submits a feature event to the module or calls its service.
2. The validator rejects blank types, null payloads and negative timestamps.
3. The service stores an immutable record in its bounded repository.
4. The module adapter publishes the accepted event through the shared event bus.
5. Consumers can query local feature history or subscribe to the shared event stream.

## Boundaries
All records are caller-supplied and process-local. This prototype does not add automatic Minecraft/Forge hooks, packet inspection, player identification, external persistence, network transport, Supabase or automated punishment. Existing public APIs remain available. Compile and runtime behavior are not yet verified.
