package com.alpharip.staffmod.Prototypes.AlphaFeatureFlags;

/** Explicit local override; null is never used to represent an override. */
public final class FeatureFlagOverride {
    private final String flagKey, reason;
    private final boolean enabled;
    private final long changedAt;
    public FeatureFlagOverride(String flagKey, boolean enabled, String reason, long changedAt) {
        this.flagKey=FeatureFlagValidator.requireKey(flagKey); this.enabled=enabled;
        this.reason=reason==null?"":reason; this.changedAt=changedAt;
    }
    public String getFlagKey(){return flagKey;} public boolean isEnabled(){return enabled;}
    public String getReason(){return reason;} public long getChangedAt(){return changedAt;}
}
