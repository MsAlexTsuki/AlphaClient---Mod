package com.alpharip.staffmod.Prototypes.BreadcrumbPathRecorder;

/** Immutable finite player position in Minecraft block coordinates. */
public final class BreadcrumbPosition {
    private final double x, y, z;
    public BreadcrumbPosition(double x, double y, double z) {
        if (!finite(x) || !finite(y) || !finite(z)) throw new IllegalArgumentException("Coordinates must be finite.");
        this.x = x; this.y = y; this.z = z;
    }
    public double getX() { return x; }
    public double getY() { return y; }
    public double getZ() { return z; }
    private static boolean finite(double value) {
        return !Double.isNaN(value) && !Double.isInfinite(value);
    }
}
