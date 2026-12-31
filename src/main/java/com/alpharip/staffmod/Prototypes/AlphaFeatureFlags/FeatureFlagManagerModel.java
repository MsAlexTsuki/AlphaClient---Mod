package com.alpharip.staffmod.Prototypes.AlphaFeatureFlags;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
/** UI-independent view model for a future settings screen. */
public final class FeatureFlagManagerModel {
    private final FeatureFlagRegistry registry; private final FeatureFlagService service;
    public FeatureFlagManagerModel(FeatureFlagRegistry registry,FeatureFlagService service){if(registry==null||service==null)throw new IllegalArgumentException("dependencies required");this.registry=registry;this.service=service;}
    public List<FeatureFlagSnapshot> snapshot(){List<FeatureFlagSnapshot> out=new ArrayList<FeatureFlagSnapshot>();for(FeatureFlag flag:registry.all())out.add(new FeatureFlagSnapshot(flag,service.isEnabled(flag.getKey()),service.isOverridden(flag.getKey())));return Collections.unmodifiableList(out);}
}
