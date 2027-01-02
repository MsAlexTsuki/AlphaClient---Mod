package com.alpharip.staffmod.chatmanager;

/** Synchronized monotonic identifier source for manager events. */
public final class ChatManagerEventIdSequence {
    private long next = 1L;
    public synchronized long next() {
        if (next == Long.MAX_VALUE) throw new IllegalStateException("Event id sequence exhausted.");
        return next++;
    }
}