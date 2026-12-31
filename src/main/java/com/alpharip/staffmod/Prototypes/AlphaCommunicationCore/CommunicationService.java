package com.alpharip.staffmod.Prototypes.AlphaCommunicationCore;

import java.util.List;

/** Coordinates validation, authorization, local delivery, history, and events. */
public class CommunicationService {
    private final CommunicationAccessPolicy accessPolicy;
    private final CommunicationTransport transport;
    private final CommunicationEventBus eventBus;
    private final CommunicationHistory history;
    private final CommunicationSettings settings;
    private final CommunicationNotificationSink notificationSink;
    private final CommunicationMessageFactory factory;

    public CommunicationService(CommunicationAccessPolicy accessPolicy,
            CommunicationTransport transport, CommunicationEventBus eventBus,
            CommunicationHistory history, CommunicationSettings settings,
            CommunicationNotificationSink notificationSink) {
        if (accessPolicy == null || transport == null || eventBus == null || history == null)
            throw new IllegalArgumentException("Communication dependencies cannot be null.");
        this.accessPolicy = accessPolicy;
        this.transport = transport;
        this.eventBus = eventBus;
        this.history = history;
        this.settings = settings == null ? CommunicationSettings.defaults() : settings;
        this.notificationSink = notificationSink;
        this.factory = new CommunicationMessageFactory(new CommunicationMessageValidator());
    }

    public CommunicationTransportResult send(CommunicationIdentity sender,
            CommunicationChannel channel, CommunicationMessageType type,
            CommunicationMessagePriority priority, String content) {
        if (!settings.isEnabled()) return reject(null, "Communication is disabled.");
        String validation = new CommunicationMessageValidator().validate(
                channel, type, priority, sender, content);
        if (validation != null) return reject(null, validation);
        if (!accessPolicy.canSend(sender, channel))
            return reject(null, "Access denied for this channel.");

        CommunicationMessage message = factory.create(channel, type, priority, sender, content);
        CommunicationTransportResult result = transport.deliver(message);
        if (result == null || !result.isAccepted())
            return reject(message, result == null ? "Transport returned no result." : result.getMessage());

        history.add(message);
        eventBus.publish(new CommunicationEvent(CommunicationEventType.MESSAGE_DELIVERED, message, ""));
        if (settings.areNotificationsEnabled() && notificationSink != null) {
            try { notificationSink.onMessage(message); }
            catch (RuntimeException ignored) { /* Notification failure cannot undo delivery. */ }
        }
        return result;
    }

    private CommunicationTransportResult reject(CommunicationMessage message, String reason) {
        eventBus.publish(new CommunicationEvent(CommunicationEventType.MESSAGE_REJECTED, message, reason));
        return CommunicationTransportResult.rejected(reason);
    }

    public CommunicationSubscription subscribe(CommunicationEventListener listener) {
        return eventBus.subscribe(listener);
    }

    public List<CommunicationMessage> search(CommunicationMessageFilter filter) {
        return history.query(filter);
    }

    public void clearHistory() {
        history.clear();
        eventBus.publish(new CommunicationEvent(CommunicationEventType.HISTORY_CLEARED, null, ""));
    }

    public CommunicationSnapshot snapshot() {
        return new CommunicationSnapshot(settings.isEnabled(), eventBus.getListenerCount(), history.snapshot());
    }

    public CommunicationSettings getSettings() { return settings; }
}
