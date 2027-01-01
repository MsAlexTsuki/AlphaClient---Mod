package com.alpharip.staffmod.Prototypes.CallWheel;

/** Immutable limits and behavior settings for a callout wheel. */
public final class CallWheelSettings {
    private final int maximumCallouts, maximumMessageLength, maximumIdLength;
    private final double radius;
    private final boolean closeAfterSelection;
    public CallWheelSettings(int maximumCallouts, int maximumMessageLength, int maximumIdLength,
            double radius, boolean closeAfterSelection) {
        if (maximumCallouts < 1 || maximumCallouts > 64 || maximumMessageLength < 1 ||
                maximumMessageLength > 256 || maximumIdLength < 1 || maximumIdLength > 96 ||
                Double.isNaN(radius) || Double.isInfinite(radius) || radius <= 0.0D)
            throw new IllegalArgumentException("Invalid wheel settings");
        this.maximumCallouts = maximumCallouts; this.maximumMessageLength = maximumMessageLength;
        this.maximumIdLength = maximumIdLength; this.radius = radius; this.closeAfterSelection = closeAfterSelection;
    }
    public static CallWheelSettings defaults() { return new CallWheelSettings(8, 100, 64, 72.0D, true); }
    public int getMaximumCallouts() { return maximumCallouts; }
    public int getMaximumMessageLength() { return maximumMessageLength; }
    public int getMaximumIdLength() { return maximumIdLength; }
    public double getRadius() { return radius; }
    public boolean isCloseAfterSelection() { return closeAfterSelection; }
}