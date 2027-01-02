package com.alpharip.staffmod.absorptiontimer;

/** Lifecycle state derived from effect timestamps and the injected clock. */
public enum AbsorptionEffectState {
    ACTIVE, WARNING, EXPIRED, PAUSED
}