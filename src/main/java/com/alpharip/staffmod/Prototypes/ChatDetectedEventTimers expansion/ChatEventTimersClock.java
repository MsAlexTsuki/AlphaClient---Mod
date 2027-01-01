package com.alpharip.staffmod.chateventtimersexpansion;

/** Injectable time source for deterministic tests and runtime adapters. */
public interface ChatEventTimersClock {
    long nowMillis();
}
