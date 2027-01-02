package com.alpharip.staffmod.absorptiontimer;

/** Injectable time source for deterministic callers and tests. */
public interface AbsorptionTimerClock {
    long nowMillis();
}