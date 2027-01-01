package com.alpharip.staffmod.Prototypes.BurnoutRiskIndicator;

/** Injectable time source for deterministic assessment and retention behavior. */
public interface BurnoutClock {
    long now();
}
