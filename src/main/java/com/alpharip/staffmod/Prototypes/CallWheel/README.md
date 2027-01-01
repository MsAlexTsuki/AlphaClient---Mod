# CallWheel

**Prototype location:** `src/main/java/com/alpharip/staffmod/Prototypes/CallWheel/`  
**Branch:** `mod-ideas`

## Purpose

CallWheel is a configurable quick-callout model for selecting short team messages from a radial menu. It retains the original two defaults, supports custom entries, computes GUI-independent radial positions, and exposes a sender adapter for the existing AlphaCommunicationCore service.

## Intended interaction flow

1. A future Minecraft keybind opens the wheel through `CallWheelInputHandler`.
2. The GUI reads `CallWheelSnapshot` to display enabled callouts and their radial coordinates.
3. A slot input selects an enabled callout.
4. A confirm input creates an immutable `CallWheelAction`.
5. `CallWheelCommunicationAdapter` forwards the message through AlphaCommunicationCore's GENERAL channel as a normal message.
6. Delivery feedback is returned to the caller; the wheel closes after an accepted send when configured.

## Original compatibility

The `CallWheel` facade retains the original public API and default messages:
- `addCallout(String)`
- `setCallout(int, String)`
- `getCallout(int)`
- `getCallouts()`

The facade delegates to the registry/service model. The default wheel retains `Enemy at my coordinates` and `Need pots`.

## Java file inventory

- **CallWheel.java** — Retains the original constructor, default messages, addCallout, setCallout, getCallout, and getCallouts API while delegating to the new service.
- **Callout.java** — Defines an immutable callout with stable ID, message, category, enabled state, and display order.
- **CalloutCategory.java** — Groups callouts into combat, movement, supplies, teamwork, status, and custom categories.
- **CalloutRegistry.java** — Provides synchronized ID-based storage, replacement, removal, lookup, and deterministic ordered listing.
- **CalloutValidator.java** — Rejects blank, oversized, multiline, and control-character callout content.
- **CallWheelSettings.java** — Defines bounded callout count, message/ID lengths, radial radius, and close-after-send behavior.
- **CallWheelPoint.java** — Stores one radial position and its angle relative to the wheel center.
- **CallWheelLayout.java** — Calculates evenly spaced coordinates for enabled callouts without binding to a GUI library.
- **CallWheelState.java** — Exposes immutable wheel visibility and selection state.
- **CallWheelSelectionController.java** — Controls opening, closing, and index-based selection of enabled callouts.
- **CallWheelAction.java** — Captures the immutable callout content and timestamp for an activation attempt.
- **CallWheelDeliveryResult.java** — Reports whether a selected callout was accepted and includes the attempted action.
- **CallWheelMessageSender.java** — Defines the pluggable boundary for sending a callout to a team communication system.
- **CallWheelCommunicationAdapter.java** — Connects callout delivery to the existing AlphaCommunicationCore GENERAL message pipeline.
- **CallWheelSnapshot.java** — Provides GUI-ready callout, selection, and radial-position data.
- **CallWheelService.java** — Coordinates registry, validation, selection, layout, and optional message delivery.
- **CallWheelInputHandler.java** — Defines open, close, slot-select, and confirm input callbacks for future keybind integration.
- **CallWheelResultCode.java** — Defines stable result identifiers for future UI feedback and telemetry.
- **CallWheelHistoryEntry.java** — Captures a timestamped record of a callout activation attempt.

## Integration boundary

The adapter uses the existing AlphaCommunicationCore API. That service's channel is an in-process logical channel, not a Minecraft server/team chat transport. A production integration still needs a real team transport, authenticated sender identity, team membership/access policy, and server-side routing. The adapter does not prove that a message reaches other players.

The prototype deliberately does not implement a Minecraft keybind registration, Forge GUI, Mixin, rendering loop, mouse-angle hit testing, or actual game chat command. `CallWheelInputHandler` is an input boundary, not a registered keybind.

## Verification status

The source is structured as readable, separate Java files. Compilation and automated tests have not been run. Compatibility with the project's exact Java/Forge toolchain, AlphaCommunicationCore runtime wiring, real multiplayer delivery, GUI behavior, and keybind behavior remain unverified.
