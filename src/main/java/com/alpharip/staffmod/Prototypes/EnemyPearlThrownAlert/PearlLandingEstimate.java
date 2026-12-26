package com.alpharip.staffmod.prototypes.enemypearlthrownalert;

/** Approximate straight-line preview only; not a Minecraft projectile simulation. */
public final class PearlLandingEstimate {
    private final double x, y, z;
    private final boolean available;
    public PearlLandingEstimate(double x, double y, double z, boolean available) {
        this.x=x; this.y=y; this.z=z; this.available=available;
    }
    public double getX(){return x;} public double getY(){return y;} public double getZ(){return z;}
    public boolean isAvailable(){return available;}
}
