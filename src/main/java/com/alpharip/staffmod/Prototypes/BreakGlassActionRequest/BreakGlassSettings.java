package com.alpharip.staffmod.prototypes.breakglass;

/** Local workflow limits; these are not security or authorization policy. */
public final class BreakGlassSettings {
    private final boolean enabled;
    private final int maximumOpenRequests;
    private final int maximumReasonLength;
    private final int maximumDecisionsPerRequest;

    public BreakGlassSettings(boolean enabled, int maximumOpenRequests,
                              int maximumReasonLength, int maximumDecisionsPerRequest) {
        if (maximumOpenRequests < 1 || maximumReasonLength < 10 || maximumDecisionsPerRequest < 1) {
            throw new IllegalArgumentException("workflow limits must be positive and usable");
        }
        this.enabled = enabled;
        this.maximumOpenRequests = maximumOpenRequests;
        this.maximumReasonLength = maximumReasonLength;
        this.maximumDecisionsPerRequest = maximumDecisionsPerRequest;
    }

    public static BreakGlassSettings defaults() {
        return new BreakGlassSettings(true, 100, 2000, 20);
    }

    public boolean isEnabled() { return enabled; }
    public int getMaximumOpenRequests() { return maximumOpenRequests; }
    public int getMaximumReasonLength() { return maximumReasonLength; }
    public int getMaximumDecisionsPerRequest() { return maximumDecisionsPerRequest; }
}
