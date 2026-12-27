# Alpha Communication Core

## Purpose

A standalone Minecraft 1.8.9 / StaffOps prototype for routing messages and module notifications through one local communication service. The design treats communication as an in-process event pipeline rather than a replacement for Minecraft chat or a remote messaging platform.

## Included behavior

- Separate logical channels: General, Staff, Alerts, and System.
- Message types and priorities for normal messages, announcements, alerts, and system events.
- Immutable message and sender data objects with unique message IDs and timestamps.
- Input validation, including required sender/channel/type/priority and a 500-character content limit.
- An authorization-policy interface that the caller must supply.
- A permissive policy explicitly limited to isolated local demonstrations; it is not a rank or permission implementation.
- A transport interface and an in-memory transport implementation.
- A thread-safe event bus with subscriptions that can be closed and isolated listener failures.
- Bounded in-memory message history with channel, type, text, sender, and timestamp filtering.
- Optional notification-sink adapter for a future UI.
- Immutable snapshots for a future communication panel or diagnostics.
- The original `enabled` and string-record methods remain available on `AlphaCommunicationCore`.

## Message flow

1. A caller submits a sender identity, channel, message type, priority, and content.
2. The service validates the message and checks the injected access policy.
3. The transport accepts or rejects delivery. The included transport stores messages in memory only.
4. Accepted messages are added to bounded history and published to event subscribers.
5. If enabled, the optional notification sink receives the accepted message.

## Scope and limitations

- No network, socket, server chat, Discord, or player-to-player delivery is implemented.
- No Supabase, remote persistence, file persistence, or credentials are used.
- The included permissive access policy is for local prototype demonstrations only. It must not be used as production authorization.
- No Alpha rank mapping or StaffMods permission rules are defined or changed here.
- No Forge event registration, module registry registration, StaffMods menu entry, or live Minecraft UI integration is performed.
- The notification sink is an adapter boundary; it does not render a notification by itself.
- The prototype does not modify AlphaClient Core, the `development` branch, or Alpha Launcher.

## Java file inventory

- `AlphaCommunicationCore.java` — Retains the original enabled-state and record-list API and provides a local prototype service factory.
- `CommunicationAccessPolicy.java` — Defines the authorization boundary required before a message can be sent.
- `CommunicationChannel.java` — Defines General, Staff, Alerts, and System channels.
- `CommunicationEvent.java` — Immutable event data for delivery, rejection, and history-clear events.
- `CommunicationEventBus.java` — Thread-safe event dispatcher with removable subscriptions.
- `CommunicationEventListener.java` — Listener contract for communication events.
- `CommunicationEventType.java` — Defines the supported event types.
- `CommunicationHistory.java` — Maintains bounded, searchable in-memory message history.
- `CommunicationIdentity.java` — Holds the sender ID and display name without authenticating them.
- `CommunicationMessage.java` — Immutable message envelope.
- `CommunicationMessageFactory.java` — Creates validated messages with IDs and timestamps.
- `CommunicationMessageFilter.java` — Filters history by channel, type, text, sender, and time.
- `CommunicationMessagePriority.java` — Defines Low, Normal, High, and Critical priorities.
- `CommunicationMessageType.java` — Defines Message, Announcement, Alert, and System message types.
- `CommunicationMessageValidator.java` — Validates message fields and content length.
- `CommunicationNotificationSink.java` — Future UI notification adapter contract.
- `CommunicationService.java` — Coordinates validation, authorization, delivery, history, events, and notifications.
- `CommunicationSettings.java` — Holds enabled state, notification preference, and history limit.
- `CommunicationSnapshot.java` — Exposes an immutable read-only state snapshot.
- `CommunicationSubscription.java` — Handle for unsubscribing from events.
- `CommunicationTransport.java` — Delivery abstraction.
- `CommunicationTransportResult.java` — Accepted/rejected transport result.
- `InMemoryCommunicationTransport.java` — Local-only transport implementation.
- `PrototypeCommunicationAccessPolicy.java` — Permissive local demonstration policy; not suitable for production.

## Verification boundary

The source files and documentation have been added to the `mod-ideas` branch. Compilation, automated tests, Forge registration, and in-game behavior have not been verified. Production authorization, UI integration, and any remote transport require separate implementation and approval.
