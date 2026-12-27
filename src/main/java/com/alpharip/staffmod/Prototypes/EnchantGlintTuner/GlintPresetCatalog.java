package com.alpharip.staffmod.prototypes.enchantglinttuner;

public final class GlintPresetCatalog {
    private GlintPresetCatalog() { }
    public static GlintColor colorFor(GlintPreset preset) {
        if (preset == null) return new GlintColor(170, 85, 255);
        switch (preset) {
            case AMETHYST: return new GlintColor(178, 110, 255);
            case OCEAN: return new GlintColor(65, 155, 255);
            case EMERALD: return new GlintColor(65, 220, 135);
            case SUNSET: return new GlintColor(255, 125, 70);
            case MONOCHROME: return new GlintColor(225, 225, 235);
            case CUSTOM: return new GlintColor(170, 85, 255);
            case CLASSIC:
            default: return new GlintColor(170, 85, 255);
        }
    }
}
