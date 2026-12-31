# AutoTip Prototype

## Purpose
This prototype expands the original configuration-only AutoTip scaffold into a local, configurable per-server tip-command scheduler. It preserves the original defaults: `enabled=false`, category `Server utility/automation`, and style `default`.

## Java file inventory
- **AutoTip.java** — Facade preserving the original disabled/category/style defaults and exposing the service.
- **AutoTipRule.java** — Immutable per-server rule with caller-defined ID, command, interval and enabled state.
- **AutoTipValidator.java** — Validates required rule fields, slash-prefixed commands and positive intervals.
- **AutoTipRepository.java** — Rule storage contract.
- **InMemoryAutoTipRepository.java** — Synchronized process-local rule storage.
- **AutoTipResultCode.java** — Typed configuration outcome codes.
- **AutoTipResult.java** — Configuration result and explanatory message.
- **AutoTipContext.java** — Host-supplied server identity and current timestamp.
- **AutoTipPlan.java** — Immutable collection of due rules.
- **AutoTipHistory.java** — Last-attempt and execution-history contract.
- **InMemoryAutoTipHistory.java** — Process-local latest-attempt timestamps.
- **AutoTipScheduler.java** — Finds enabled rules matching the current server whose intervals have elapsed.
- **AutoTipDispatchGateway.java** — Explicit host dispatch boundary; no Minecraft implementation.
- **AutoTipDispatchResult.java** — Gateway acceptance/rejection response.
- **AutoTipExecutionStatus.java** — Accepted, rejected and failed outcome states.
- **AutoTipExecution.java** — One immutable dispatch-attempt record.
- **AutoTipExecutionReport.java** — Aggregate attempt report and outcome counts.
- **AutoTipEventType.java** — Local rule/dispatch event categories.
- **AutoTipEvent.java** — Timestamped local diagnostic event.
- **AutoTipService.java** — Coordinates rule management, planning, gateway dispatch, history and bounded diagnostics.
- **AutoTipSnapshot.java** — Immutable configuration and event snapshot.
- **AutoTipQuery.java** — Optional server/text filter criteria.
- **AutoTipFilter.java** — Case-insensitive server and ID/command filtering.
- **AutoTipFormatter.java** — Plain-text execution report formatter.

## Intended flow
1. A user or future settings UI explicitly creates a rule with a stable ID, server identifier, slash-prefixed command, interval in milliseconds and enabled state.
2. The host supplies the current server identity and timestamp.
3. When global AutoTip is enabled, the scheduler creates a plan for matching enabled rules whose interval has elapsed.
4. A future approved host adapter passes that plan to a dispatch gateway. The prototype records the gateway's acceptance/rejection result and attempt timestamp.
5. The local snapshot and formatter expose configuration and diagnostic results.

## Boundaries and preserved behavior
- Original defaults remain `enabled=false`, `category="Server utility/automation"`, and `style="default"`.
- No command, server, interval, trigger cadence, tip message or server-specific behavior is preconfigured or assumed.
- Gateway acceptance is not proof that the server granted a tip or reward.
- Rules, event diagnostics and attempt history are process-local only and are lost on restart.
- Global disablement produces an empty plan. Only enabled rules matching the supplied server can become due.
- No live Minecraft chat/command dispatch, Forge event hook, GUI, keybind, automatic timer registration, file persistence, Supabase, telemetry, network integration, production registration, AlphaClient Core, `development`, Alpha Launcher, or rank/permission changes are included.

## Verification
Compilation, automated tests, Forge compatibility, actual server command formats, live command dispatch and in-game behavior have not been verified.
