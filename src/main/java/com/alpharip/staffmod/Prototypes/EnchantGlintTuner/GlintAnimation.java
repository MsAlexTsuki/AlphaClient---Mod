package com.alpharip.staffmod.prototypes.enchantglinttuner;

public enum GlintAnimation {
    STATIC("Static"),
    DIAGONAL("Diagonal"),
    PULSE("Pulse"),
    WAVE("Wave");
    private final String displayName;
    GlintAnimation(String displayName) { this.displayName = displayName; }
    public String getDisplayName() { return displayName; }
}
