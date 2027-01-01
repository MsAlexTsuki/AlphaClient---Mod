package com.alpharip.staffmod.chatdetectedeventtimers;

/** Injectable clock boundary for deterministic tests and future adapters. */
public interface ChatEventTimerClock {
    long nowMillis();
}
