package com.alpharip.staffmod.chatdetectedeventtimers;

/** System wall-clock implementation of ChatEventTimerClock. */
public final class SystemChatEventTimerClock implements ChatEventTimerClock {
    public long nowMillis() { return System.currentTimeMillis(); }
}
