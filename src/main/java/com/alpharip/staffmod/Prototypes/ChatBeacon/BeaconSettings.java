package com.alpharip.staffmod.chatbeacon;

/** Immutable local parsing and capture limits. */
public final class BeaconSettings {
    private final boolean enabled;
    private final int maximumMatchesPerMessage;
    private final int maximumWaypoints;
    private final boolean captureMultipleMatches;
    private final boolean includeSourceMessage;

    public BeaconSettings(boolean enabled, int maximumMatchesPerMessage,
                          int maximumWaypoints, boolean captureMultipleMatches,
                          boolean includeSourceMessage) {
        if (maximumMatchesPerMessage < 1 || maximumMatchesPerMessage > 100
                || maximumWaypoints < 1 || maximumWaypoints > 10000) {
            throw new IllegalArgumentException("Beacon limits are outside supported bounds.");
        }
        this.enabled = enabled;
        this.maximumMatchesPerMessage = maximumMatchesPerMessage;
        this.maximumWaypoints = maximumWaypoints;
        this.captureMultipleMatches = captureMultipleMatches;
        this.includeSourceMessage = includeSourceMessage;
    }

    public static BeaconSettings defaults() {
        return new BeaconSettings(true, 10, 500, true, true);
    }

    public boolean isEnabled() { return enabled; }
    public int getMaximumMatchesPerMessage() { return maximumMatchesPerMessage; }
    public int getMaximumWaypoints() { return maximumWaypoints; }
    public boolean isCaptureMultipleMatches() { return captureMultipleMatches; }
    public boolean isIncludeSourceMessage() { return includeSourceMessage; }
}
