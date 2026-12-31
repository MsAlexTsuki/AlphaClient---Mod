package com.alpharip.staffmod.Prototypes.AlphaCommunicationCore;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Immutable read model for a communication panel or diagnostic view. */
public final class CommunicationSnapshot {
    private final boolean enabled;
    private final int listenerCount;
    private final List<CommunicationMessage> recentMessages;

    public CommunicationSnapshot(boolean enabled, int listenerCount, List<CommunicationMessage> messages) {
        this.enabled = enabled;
        this.listenerCount = listenerCount;
        this.recentMessages = Collections.unmodifiableList(
                new ArrayList<CommunicationMessage>(messages == null
                        ? Collections.<CommunicationMessage>emptyList() : messages));
    }

    public boolean isEnabled() { return enabled; }
    public int getListenerCount() { return listenerCount; }
    public List<CommunicationMessage> getRecentMessages() { return recentMessages; }
}
