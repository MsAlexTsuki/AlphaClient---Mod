# ChatManager Prototype

## Purpose

ChatManager is a UI-neutral coordination layer for chat features. It registers independent modules, controls their enabled state, passes caller-supplied messages through a deterministic pipeline, isolates module exceptions, and retains bounded diagnostic events.

This prototype deliberately does not reimplement ChatFilter, ChatHistory, ChatHistorySearch, ChatKeywordAlerts or other existing features. Those features can implement the generic `ChatModule` contract through future adapters, but no adapter is included here.

## Architecture

1. **Module contract and registry** — modules expose an ID, display name, order and a processing method. The registry rejects duplicate IDs, enforces capacity and maintains enabled/disabled state.
2. **Message context** — immutable message data and immutable metadata are supplied to modules.
3. **Pipeline** — enabled modules execute by ascending order, then module ID. A transformation becomes the text passed to subsequent modules. A consume result can stop later modules when configured.
4. **Failure isolation** — exceptions and null module results are converted to ERROR executions; later modules continue unless a prior module consumed the message and stop-after-consume is enabled.
5. **Event history** — optional, bounded in-memory events record each execution.
6. **Management and diagnostics** — controller methods expose module operations, processing, event search/export and aggregate diagnostics.

## Defaults

- Manager enabled: `true`.
- Stop after CONSUME: `true`.
- Retain execution events: `true`.
- Maximum registered modules: `64`.
- Maximum retained events: `2000`.
- Maximum message length: `12000` characters.
- Modules are enabled when registered.
- Events and registry contents are in-memory only.

## Example

```java
ChatManagerService service = ChatManagerService.createDefault(ChatManagerSettings.defaults());
ChatManagerController controller = new ChatManagerController(service);

controller.register(new ChatModule() {
    @Override public String getId() { return "example.audit"; }
    @Override public String getDisplayName() { return "Example audit"; }
    @Override public int getOrder() { return 100; }
    @Override public ChatModuleResult process(ChatMessageContext context) {
        return ChatModuleResult.pass("Observed " + context.getMessage().getId());
    }
});

ChatMessage message = new ChatMessage("message-1", "Hello", "Player", "CHAT", System.currentTimeMillis());
ChatPipelineResult result = controller.process(new ChatMessageContext(message, null));
```

## Java file inventory

- `ChatManager.java` — Compatibility facade in the original package; preserves enabled state and legacy record methods while exposing the new service/controller..
- `ChatModule.java` — Defines the minimal contract for independently implemented chat modules..
- `ChatModuleState.java` — Defines enabled and disabled registry states..
- `ChatMessage.java` — Immutable normalized message value carrying identity, text, sender, source and timestamp..
- `ChatMessageContext.java` — Shares a message and immutable string attributes with each module invocation..
- `ChatModuleAction.java` — Defines PASS, CONSUME, TRANSFORM, ALERT and ERROR outcomes..
- `ChatModuleResult.java` — Represents a module outcome and optional replacement text, with factory methods..
- `ChatManagerSettings.java` — Stores immutable global enablement, stop-after-consume, event retention and capacity settings..
- `ChatManagerSettingsValidation.java` — Returns immutable settings validation errors..
- `ChatManagerSettingsValidator.java` — Validates module, event and message-length bounds..
- `ChatManagerResultCode.java` — Defines stable operation result codes..
- `ChatManagerResult.java` — Carries registration and module-state operation status..
- `ChatManagedModule.java` — Pairs a module with its manager-controlled state and registration timestamp..
- `ChatModuleRegistry.java` — Provides synchronized registration, removal, enablement and defensive snapshots with a fixed capacity..
- `ChatManagerClock.java` — Injectable clock interface for event timestamps and deterministic tests..
- `SystemChatManagerClock.java` — Supplies wall-clock time through the clock interface..
- `ChatManagerEvent.java` — Immutable record of one module execution, action, timestamp and detail..
- `ChatManagerEventRepository.java` — Defines bounded event-history storage operations..
- `InMemoryChatManagerEventRepository.java` — Implements synchronized bounded in-memory event retention..
- `ChatModuleExecution.java` — Captures an individual module's outcome and elapsed time..
- `ChatPipelineResult.java` — Aggregates ordered module executions, effective message text and consumption state..
- `ChatManagerPipeline.java` — Orders enabled modules, executes them, applies transformations/consumption and isolates module exceptions..
- `ChatManagerEventIdSequence.java` — Provides synchronized monotonically increasing event identifiers..
- `ChatManagerDiagnostics.java` — Summarizes module counts, module IDs and retained event count..
- `ChatManagerService.java` — Coordinates registry, pipeline, settings, clock and event repository..
- `ChatManagerController.java` — Exposes UI-neutral module management, processing, search, export and diagnostics operations..
- `ChatManagerSnapshot.java` — Provides immutable point-in-time settings, module and event views..
- `ChatManagerEventQuery.java` — Defines optional module/action/inclusive timestamp filters..
- `ChatManagerEventSearchService.java` — Searches retained events and returns newest-first immutable results..
- `ChatManagerEventFormatter.java` — Formats event history as readable plain text without performing file I/O..

## Boundaries and verification

- The pipeline only processes messages explicitly supplied by a caller. It does not subscribe to Minecraft chat events.
- No Forge event-bus registration, Mixin, GUI, HUD, keybind, sound playback, notification renderer or in-game command is included.
- No concrete adapters for existing chat prototypes are included. Module compatibility must be implemented and verified separately.
- No filesystem persistence, Supabase, telemetry, network transport, rank/permission integration, AlphaClient Core integration or AlphaLauncher changes are included.
- The manager event log is diagnostic data, not a replacement for the user's chat transcript/history.
- Compilation, automated tests, Java 8/Forge compatibility and in-game behavior have not been verified.
