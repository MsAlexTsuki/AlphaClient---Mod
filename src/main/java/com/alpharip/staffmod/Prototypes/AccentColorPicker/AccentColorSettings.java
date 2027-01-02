package com.alpharip.staffmod.accentcolorpicker;

/** Immutable limits and behavior settings for the picker. */
public final class AccentColorSettings {
    private final boolean enabled;
    private final int maximumColors;
    private final int maximumPalettes;
    private final int maximumRecentColors;
    private final int maximumNameLength;
    private final boolean requireUniqueHex;

    public AccentColorSettings(boolean enabled, int maximumColors, int maximumPalettes,
            int maximumRecentColors, int maximumNameLength, boolean requireUniqueHex) {
        this.enabled = enabled;
        this.maximumColors = maximumColors;
        this.maximumPalettes = maximumPalettes;
        this.maximumRecentColors = maximumRecentColors;
        this.maximumNameLength = maximumNameLength;
        this.requireUniqueHex = requireUniqueHex;
    }

    public static AccentColorSettings defaults() {
        return new AccentColorSettings(true, 256, 64, 20, 48, true);
    }

    public boolean isEnabled() { return enabled; }
    public int getMaximumColors() { return maximumColors; }
    public int getMaximumPalettes() { return maximumPalettes; }
    public int getMaximumRecentColors() { return maximumRecentColors; }
    public int getMaximumNameLength() { return maximumNameLength; }
    public boolean isRequireUniqueHex() { return requireUniqueHex; }
}