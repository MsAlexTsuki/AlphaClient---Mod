package com.alpharip.staffmod.Prototypes.AlphaFeatureFlags;

import java.util.Map;
public interface FeatureFlagStorage {
    Map<String,Boolean> loadOverrides();
    void saveOverrides(Map<String,Boolean> overrides);
}
