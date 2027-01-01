package com.alpharip.staffmod.chateventtimersexpansion;

/** Default wall-clock implementation. */
public final class SystemChatEventTimersClock implements ChatEventTimersClock {
    public long nowMillis() { return System.currentTimeMillis(); }
}
