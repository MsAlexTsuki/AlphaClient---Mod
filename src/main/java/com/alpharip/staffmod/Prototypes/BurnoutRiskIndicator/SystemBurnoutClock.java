package com.alpharip.staffmod.Prototypes.BurnoutRiskIndicator;

/** System wall-clock implementation; timestamps are stored as epoch milliseconds. */
public final class SystemBurnoutClock implements BurnoutClock {
    @Override public long now() { return System.currentTimeMillis(); }
}
