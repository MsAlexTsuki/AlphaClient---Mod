package com.alpharip.staffmod.Prototypes.AlphaCommunicationCore;

/** Handle used to stop receiving communication events. */
public interface CommunicationSubscription extends AutoCloseable {
    @Override void close();
    boolean isClosed();
}
