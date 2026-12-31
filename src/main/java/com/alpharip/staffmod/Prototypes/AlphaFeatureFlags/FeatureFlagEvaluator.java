package com.alpharip.staffmod.Prototypes.AlphaFeatureFlags;

public interface FeatureFlagEvaluator {
    boolean isEnabled(FeatureFlag flag, FeatureFlagContext context);
}
