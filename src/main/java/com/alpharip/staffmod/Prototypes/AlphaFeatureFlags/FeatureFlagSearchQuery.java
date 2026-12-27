package com.alpharip.staffmod.Prototypes.AlphaFeatureFlags;

public final class FeatureFlagSearchQuery {
    private final String text; private final FeatureFlagCategory category; private final FeatureFlagState state;
    public FeatureFlagSearchQuery(String text,FeatureFlagCategory category,FeatureFlagState state){this.text=text==null?"":text.trim().toLowerCase(java.util.Locale.ROOT);this.category=category;this.state=state;}
    public String getText(){return text;} public FeatureFlagCategory getCategory(){return category;} public FeatureFlagState getState(){return state;}
}
