# Alpha Social Network Client Prototype

## Purpose

A standalone Java 8 prototype for the Alpha Social Network Client idea. The inspected source describes a client foundation that stores social-service connection state and queues requests; it does not specify a particular social feed, messaging product, or remote API. This prototype stays within that boundary and models the local client/request lifecycle rather than inventing a complete social platform.

## Included

- Preserve the original `FEATURE_NAME`, `DESCRIPTION`, enabled-state, options, record, and record-search API on `AlphaSocialNetworkClient`.
- Track named social-service connection states: Disconnected, Connecting, Connected, Degraded, and Error.
- Store immutable queued-request records with a service ID, operation type, opaque payload, timestamps, status, attempt count, retry time, and last error.
- Enqueue, claim, complete, fail, retry, and cancel local requests with validation and queue-size limits.
- Apply bounded exponential retry-delay calculations.
- Search/filter queued requests by service, status, and text.
- Publish local connection and request lifecycle events to removable listeners.
- Expose immutable snapshots for a future client GUI.
- Keep request persistence behind a storage interface; the included implementation is in-memory only.
- Define a future transport interface without providing a network implementation.

## Java file inventory

- `AlphaSocialNetworkClient.java` — Compatibility facade and local service factory.
- `config/SocialClientSettings.java` — Immutable enablement, queue-size, attempt, and retry-delay settings.
- `model/SocialConnectionState.java` / `SocialConnection.java` — Connection lifecycle values and immutable per-service state.
- `model/SocialRequestType.java` / `SocialRequestStatus.java` / `SocialRequest.java` — Request intent, lifecycle status, and immutable request data.
- `model/SocialClientEventType.java` / `SocialClientEvent.java` — Typed local lifecycle events.
- `model/SocialClientSnapshot.java` — Immutable overview for a future UI.
- `storage/SocialRequestStore.java` / `InMemorySocialRequestStore.java` — Storage contract and process-local implementation.
- `queue/SocialRequestValidator.java` — Required-field and payload-size validation.
- `queue/SocialRetryPolicy.java` — Bounded retry eligibility and exponential delay calculation.
- `queue/SocialRequestFilter.java` / `SocialRequestSearchService.java` — Local request filtering and search.
- `queue/SocialRequestQueue.java` — Synchronized request lifecycle and queue-size enforcement.
- `service/SocialConnectionService.java` — Local connection-state registry.
- `service/SocialRequestService.java` — Queue operations and request discovery facade.
- `service/SocialNetworkClientService.java` — Composition root and lifecycle-event publication.
- `service/SocialRequestTransport.java` / `SocialRequestTransportResult.java` — Future delivery contract and result shape; no transport implementation.
- `event/SocialClientEventListener.java` / `SocialClientSubscription.java` / `SocialClientEventBus.java` — Local observer contracts and event dispatch.

## Separation from existing prototypes and ideas

- `AlphaFriends` remains the friend-list, friend-request, friend-presence, category, and friend-note prototype. This client does not duplicate that domain model.
- `AlphaCommunicationCore` remains the local message/event communication pipeline. This client does not add chat or message delivery.
- Other `staffops/ideas` entries concerning friend APIs, client sync, launcher sync, groups, notifications, and privacy remain separate ideas; they were not merged or deleted as part of this transfer.

## Scope and limitations

- Prototype only on branch `mod-ideas`.
- No HTTP, sockets, server protocol, remote API, authentication, account linking, or actual social-service connection is implemented. A `CONNECTED` state is only locally declared state and does not verify remote reachability.
- Requests are queued and transitioned locally; no request is transmitted or automatically dispatched.
- The in-memory store loses data when the process exits.
- Payloads are opaque strings; no serialization format or endpoint contract is defined.
- No Supabase, remote persistence, credentials, or telemetry are included.
- No Minecraft/Forge hooks, GUI, keybinds, production module registration, or AlphaClient Core integration are connected.
- No Alpha rank or StaffMods permission rules are defined or changed.
- Alpha Launcher and the `development` branch are untouched.

## Verification

The source idea, related prototype boundaries, and resulting repository paths were inspected. Repository presence can be verified after creation. Compilation, automated tests, live transport, and in-game behavior have not been verified.
