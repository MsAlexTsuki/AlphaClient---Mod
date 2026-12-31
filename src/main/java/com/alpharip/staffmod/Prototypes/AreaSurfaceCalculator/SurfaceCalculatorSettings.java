package com.alpharip.staffmod.Prototypes.AreaSurfaceCalculator;

public final class SurfaceCalculatorSettings {
    private final boolean enabled;
    private final int maxPolygons;
    private final int maxVertices;

    public SurfaceCalculatorSettings(boolean enabled, int maxPolygons, int maxVertices) {
        this.enabled = enabled;
        this.maxPolygons = Math.max(1, Math.min(10000, maxPolygons));
        this.maxVertices = Math.max(3, Math.min(100000, maxVertices));
    }
    public static SurfaceCalculatorSettings defaults() {
        return new SurfaceCalculatorSettings(true, 512, 4096);
    }
    public boolean isEnabled() { return enabled; }
    public int getMaxPolygons() { return maxPolygons; }
    public int getMaxVertices() { return maxVertices; }
}
