package com.alpharip.staffmod.Prototypes.AlphaCommunicationCore;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Stores deliveries in this process only; it performs no network operations. */
public class InMemoryCommunicationTransport implements CommunicationTransport {
    private final List<CommunicationMessage> delivered = new ArrayList<CommunicationMessage>();

    @Override public synchronized CommunicationTransportResult deliver(CommunicationMessage message) {
        if (message == null) return CommunicationTransportResult.rejected("Message is null.");
        delivered.add(message);
        return CommunicationTransportResult.accepted();
    }

    public synchronized List<CommunicationMessage> getDeliveredMessages() {
        return Collections.unmodifiableList(new ArrayList<CommunicationMessage>(delivered));
    }

    public synchronized void clear() { delivered.clear(); }
}
