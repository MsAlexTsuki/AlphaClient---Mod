package com.alpharip.staffmod.Prototypes.AreaSurfaceCalculator;

/** Immutable two-dimensional point supplied by a caller. */
public final class SurfacePoint {
    private final double x;
    private final double y;

    public SurfacePoint(double x, double y) {
        this.x = x;
        this.y = y;
    }
    public double getX() { return x; }
    public double getY() { return y; }
}
