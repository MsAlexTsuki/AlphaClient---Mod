# Auto Commands on Join Prototype

## Purpose
A local, engine-neutral expansion of the original idea. It keeps command lists per server, normalizes server identifiers case-insensitively, preserves insertion order and duplicate commands, and separates join planning from dispatch.

## Java files
- **AutoCommandsOnJoin.java** — Compatibility facade preserving the original enabled flag and add/get/clear API.
- **AutoCommand.java** — Immutable per-server command entry with insertion sequence.
- **AutoCommandValidator.java** — Validates non-empty server identifiers and slash-prefixed commands.
- **ServerIdentityNormalizer.java** — Trims server identifiers and normalizes case using Locale.ROOT.
- **AutoCommandStore.java** — Replaceable storage contract for per-server command lists.
- **InMemoryAutoCommandStore.java** — Synchronized process-local store with defensive snapshots.
- **AutoCommandService.java** — Coordinates validation, add/list/clear operations and immutable snapshots.
- **AutoCommandResult.java** — Typed accepted/rejected result for configuration changes.
- **AutoCommandSnapshot.java** — Immutable copy of the complete server-command mapping and counts.
- **JoinContext.java** — Server identity supplied by a future join-event adapter.
- **JoinCommandPlan.java** — Immutable ordered command list selected for one server.
- **JoinCommandPlanner.java** — Creates a server-specific plan only when global enablement is true.
- **CommandDispatchGateway.java** — Explicit host dispatch boundary; no Minecraft implementation.
- **CommandDispatchResult.java** — Represents the host gateway's accepted/rejected response.
- **AutoCommandExecutionStatus.java** — Dispatch states ACCEPTED, REJECTED and NOT_ATTEMPTED.
- **AutoCommandExecution.java** — Immutable outcome for one command dispatch attempt.
- **AutoCommandExecutionReport.java** — Aggregates ordered outcomes and accepted/rejected totals.
- **AutoCommandExecutionCoordinator.java** — Sequentially delegates a plan to a supplied gateway and captures failures.
- **AutoCommandQuery.java** — Optional server and command-substring filter criteria.
- **AutoCommandFilter.java** — Filters snapshots by server and case-insensitive command substring.
- **AutoCommandEventType.java** — Local lifecycle event categories.
- **AutoCommandEvent.java** — Timestamped local event data model; no event bus or remote reporting.
- **AutoCommandFormatter.java** — Formats dispatch reports into readable plain text.

## Data flow
1. The user explicitly configures slash-prefixed commands for a server.
2. The service validates and stores each entry in process-local memory.
3. A future host adapter supplies the joined server identity and current global enabled state.
4. The planner returns an immutable plan for that server only.
5. Dispatch occurs only if a host explicitly passes the plan and a `CommandDispatchGateway` to the coordinator.
6. The coordinator returns ordered outcomes; the gateway response is not proof that the server executed the command.

## Preserved behavior and boundaries
- Commands remain grouped by server; server matching is case-insensitive.
- Commands must begin with `/`; insertion order and duplicates are preserved.
- Clearing one server does not affect other server configurations.
- Disabled state produces an empty join plan.
- Configuration is in-memory only and is lost when the process exits.
- No default commands are invented or sent.
- No Forge event listener, Minecraft chat/network call, GUI, keybind, scheduler, persistence, Supabase, telemetry, production registration, Core/development, Launcher, or rank/permission change is included.
- Future integration must use the existing client join lifecycle and approved command/chat path, and must not send commands without explicit user configuration.

## Verification
Compilation, automated tests, Forge compatibility, live server matching, actual command dispatch and in-game behavior have not been verified.
