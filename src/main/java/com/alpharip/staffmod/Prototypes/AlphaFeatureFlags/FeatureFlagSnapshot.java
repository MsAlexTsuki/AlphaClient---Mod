package com.alpharip.staffmod.Prototypes.AlphaFeatureFlags;

public final class FeatureFlagSnapshot {
    private final FeatureFlag flag; private final boolean enabled,overridden;
    public FeatureFlagSnapshot(FeatureFlag flag,boolean enabled,boolean overridden){this.flag=flag;this.enabled=enabled;this.overridden=overridden;}
    public FeatureFlag getFlag(){return flag;} public boolean isEnabled(){return enabled;} public boolean isOverridden(){return overridden;}
}
