package com.alpharip.staffmod.Prototypes.AlphaFeatureFlags;

public final class DefaultFeatureFlagEvaluator implements FeatureFlagEvaluator {
    private final FeatureFlagService service;
    public DefaultFeatureFlagEvaluator(FeatureFlagService service){if(service==null)throw new IllegalArgumentException("service required");this.service=service;}
    public boolean isEnabled(FeatureFlag flag, FeatureFlagContext context){return flag!=null && service.isEnabled(flag.getKey());}
}
