package com.alpharip.staffmod.Prototypes.AlphaFeatureFlags;

public final class FeatureFlagSettings {
    private final int auditLimit; private final boolean allowExperimentalByDefault;
    public FeatureFlagSettings(int auditLimit,boolean allowExperimentalByDefault){if(auditLimit<1)throw new IllegalArgumentException("auditLimit must be positive");this.auditLimit=auditLimit;this.allowExperimentalByDefault=allowExperimentalByDefault;}
    public int getAuditLimit(){return auditLimit;} public boolean isAllowExperimentalByDefault(){return allowExperimentalByDefault;}
    public static FeatureFlagSettings defaults(){return new FeatureFlagSettings(250,false);}
}
