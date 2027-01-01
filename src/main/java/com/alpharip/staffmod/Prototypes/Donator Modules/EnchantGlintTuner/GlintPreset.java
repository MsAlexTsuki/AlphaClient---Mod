package com.alpharip.staffmod.prototypes.enchantglinttuner;

public enum GlintPreset {
    CLASSIC("Classic"),
    AMETHYST("Amethyst"),
    OCEAN("Ocean"),
    EMERALD("Emerald"),
    SUNSET("Sunset"),
    MONOCHROME("Monochrome"),
    CUSTOM("Custom");

    private final String displayName;
    GlintPreset(String displayName) { this.displayName = displayName; }
    public String getDisplayName() { return displayName; }
}
