package com.alpharip.staffmod.chatmentionalerts;

/** Synchronized monotonically increasing alert identifier generator. */
public final class MentionAlertIdSequence {
    private long next = 1L;
    public synchronized long next() {
        if (next == Long.MAX_VALUE) throw new IllegalStateException("Mention alert id sequence exhausted.");
        return next++;
    }
}