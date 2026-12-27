package com.alpharip.staffmod.Prototypes.AlphaFeatureFlags;

/** Immutable definition of a named feature flag. */
public final class FeatureFlag {
    private final String key, name, description;
    private final FeatureFlagCategory category;
    private final boolean defaultEnabled;
    public FeatureFlag(String key, String name, String description, FeatureFlagCategory category, boolean defaultEnabled) {
        this.key = FeatureFlagValidator.requireKey(key);
        this.name = FeatureFlagValidator.requireText(name, "name");
        this.description = description == null ? "" : description;
        if (category == null) throw new IllegalArgumentException("category is required");
        this.category = category; this.defaultEnabled = defaultEnabled;
    }
    public String getKey(){return key;} public String getName(){return name;}
    public String getDescription(){return description;} public FeatureFlagCategory getCategory(){return category;}
    public boolean isDefaultEnabled(){return defaultEnabled;}
}
