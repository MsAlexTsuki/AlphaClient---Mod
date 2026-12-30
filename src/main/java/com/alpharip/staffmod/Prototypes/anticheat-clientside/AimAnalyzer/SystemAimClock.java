package com.alpharip.staffmod.Prototypes.AimAnalyzer;

/** System clock implementation for the local prototype. */
public final class SystemAimClock implements AimClock {
    @Override public long currentTimeMillis() { return System.currentTimeMillis(); }
}