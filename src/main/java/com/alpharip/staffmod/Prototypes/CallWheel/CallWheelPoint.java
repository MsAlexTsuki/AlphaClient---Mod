package com.alpharip.staffmod.Prototypes.CallWheel;

/** Immutable 2D wheel coordinate relative to the wheel center. */
public final class CallWheelPoint {
    private final double x, y, angleDegrees;
    public CallWheelPoint(double x, double y, double angleDegrees) {
        this.x = x; this.y = y; this.angleDegrees = angleDegrees;
    }
    public double getX() { return x; }
    public double getY() { return y; }
    public double getAngleDegrees() { return angleDegrees; }
}