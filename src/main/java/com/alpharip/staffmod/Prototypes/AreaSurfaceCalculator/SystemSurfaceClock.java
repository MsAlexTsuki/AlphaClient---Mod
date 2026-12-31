package com.alpharip.staffmod.Prototypes.AreaSurfaceCalculator;

public final class SystemSurfaceClock implements SurfaceClock {
    public long now() { return System.currentTimeMillis(); }
}
