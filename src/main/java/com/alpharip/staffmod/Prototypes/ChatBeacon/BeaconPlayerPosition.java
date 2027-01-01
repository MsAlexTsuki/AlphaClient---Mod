package com.alpharip.staffmod.chatbeacon;

/** Finite player position used only for local distance calculations. */
public final class BeaconPlayerPosition {
    private final double x;
    private final double y;
    private final double z;

    public BeaconPlayerPosition(double x, double y, double z) {
        if (Double.isNaN(x) || Double.isInfinite(x)
                || Double.isNaN(y) || Double.isInfinite(y)
                || Double.isNaN(z) || Double.isInfinite(z)) {
            throw new IllegalArgumentException("Player coordinates must be finite.");
        }
        this.x = x;
        this.y = y;
        this.z = z;
    }

    public double getX() { return x; }
    public double getY() { return y; }
    public double getZ() { return z; }
}
