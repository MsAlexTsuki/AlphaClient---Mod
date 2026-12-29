# Automatic Ready Message — Prototype

## Purpose
Caller-driven prototype for a configurable chat message when an external component explicitly reports that the player is ready. The original idea only defined an enabled flag and mode string; it did not specify an activity detector, trigger, recipient, or chat adapter.

## Included
- Preserves public `enabled` and `mode` fields.
- Accepts explicit READY/NOT_READY context from an external caller.
- Supports DEFAULT, TEAMFIGHT, EVENT, and CUSTOM templates.
- Formats `{player}`, `{activity}`, and `{mode}` placeholders.
- Suppresses repeated READY signals for the same activity and applies a configurable cooldown.
- Validates context/templates and records bounded in-memory history.
- Delegates output to `ReadyMessageDispatcher`.

## Example
```java
AutomaticReadyMessage feature = new AutomaticReadyMessage();
feature.getSettings().setProfile(ReadyMode.EVENT, "{player} is ready for {activity}!");
ReadyContext context = new ReadyContext("ExamplePlayer", "event-42", "The Nibbler event", ReadyMode.EVENT, System.currentTimeMillis());
ReadyMessageResult result = feature.onReady(context, message -> ReadyMessageDispatchResult.accepted());
```
The lambda is only a demonstration dispatcher and does not send Minecraft chat.

## Limitations
No activity/readiness detection, Minecraft/Forge adapter, recipient selection, persistence, GUI, network, Supabase, launcher connection, or production registration. An external caller must supply context. State/history are memory-only.

## Java files
- `AutomaticReadyMessage.java`: Compatibility facade preserving public enabled/mode fields and exposing service operations.
- `ReadyMode.java`: Defines DEFAULT, TEAMFIGHT, EVENT, and CUSTOM modes with safe string parsing.
- `ReadyState.java`: Defines UNKNOWN, READY, and NOT_READY lifecycle states.
- `ReadySignal.java`: Defines future signal vocabulary without implementing activity detection.
- `ReadyContext.java`: Carries immutable caller-supplied player, activity, mode, and timestamp data.
- `ReadyMessageProfile.java`: Stores the template associated with one mode.
- `ReadyMessageSettings.java`: Stores enablement, mode, cooldown, duplicate policy, history limit, and built-in templates.
- `ReadyMessageValidator.java`: Validates context fields and single-line template constraints.
- `ReadyMessageFormatter.java`: Replaces player/activity/mode placeholders and normalizes inserted line breaks.
- `ReadyMessageDispatcher.java`: Defines the boundary for a future Minecraft chat adapter.
- `ReadyMessageDispatchStatus.java`: Defines accepted, rejected, and failed dispatcher outcomes.
- `ReadyMessageDispatchResult.java`: Carries structured adapter status and detail.
- `ReadyMessageResultCode.java`: Enumerates sent, disabled, validation, duplicate, cooldown, and dispatch outcomes.
- `ReadyMessageResult.java`: Represents a service operation result and acceptance state.
- `ReadyMessageHistoryEntry.java`: Stores one timestamped activity/message outcome.
- `ReadyMessageHistory.java`: Maintains bounded thread-safe in-memory diagnostics.
- `ReadyMessageService.java`: Coordinates validation, mode selection, formatting, state transitions, duplicate suppression, cooldown, dispatch, and history.

Java 8 language features and standard-library types only. Compilation and in-game integration have not been verified.
