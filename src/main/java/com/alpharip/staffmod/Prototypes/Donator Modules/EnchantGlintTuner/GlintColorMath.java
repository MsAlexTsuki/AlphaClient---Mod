package com.alpharip.staffmod.prototypes.enchantglinttuner;

public final class GlintColorMath {
    private GlintColorMath() { }
    public static GlintColor multiply(GlintColor color, float intensity) {
        if (color == null) return new GlintColor(0, 0, 0);
        float factor = GlintSettingsValidator.clamp(intensity, 0.0F, 2.0F);
        return new GlintColor(Math.round(color.getRed() * factor),
                Math.round(color.getGreen() * factor),
                Math.round(color.getBlue() * factor));
    }
    public static int toArgb(GlintColor color, float alpha) {
        if (color == null) return 0;
        int a = Math.round(GlintSettingsValidator.clamp(alpha, 0.0F, 1.0F) * 255.0F);
        return (a << 24) | color.toRgb();
    }
}
