package com.alpharip.staffmod.prototypes.breakglass;

/** Default wall-clock implementation. */
public final class SystemBreakGlassClock implements BreakGlassClock {
    @Override
    public long now() { return System.currentTimeMillis(); }
}
