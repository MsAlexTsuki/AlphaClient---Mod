package com.alpharip.staffmod.prototypes.enchantglinttuner;

public final class GlintSettingsValidator {
    private GlintSettingsValidator() { }
    public static float clamp(float value, float min, float max) {
        if (Float.isNaN(value) || Float.isInfinite(value)) return min;
        return Math.max(min, Math.min(max, value));
    }
    public static boolean isValid(GlintTunerConfig config) {
        return config != null && config.getPreset() != null && config.getCustomColor() != null
                && config.getAnimation() != null && config.getIntensity() >= 0.0F
                && config.getIntensity() <= 2.0F && config.getSpeed() >= 0.1F
                && config.getSpeed() <= 3.0F;
    }
}
