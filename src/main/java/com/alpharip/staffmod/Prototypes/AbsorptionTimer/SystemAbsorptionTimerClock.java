package com.alpharip.staffmod.absorptiontimer;

public final class SystemAbsorptionTimerClock implements AbsorptionTimerClock {
    public long nowMillis() { return System.currentTimeMillis(); }
}