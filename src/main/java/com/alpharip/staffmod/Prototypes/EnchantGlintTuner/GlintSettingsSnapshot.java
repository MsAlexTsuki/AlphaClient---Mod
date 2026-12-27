package com.alpharip.staffmod.prototypes.enchantglinttuner;

public final class GlintSettingsSnapshot {
    private final boolean enabled, customColor;
    private final GlintPreset preset;
    private final GlintColor color;
    private final float intensity, speed;
    private final GlintAnimation animation;
    public GlintSettingsSnapshot(GlintTunerConfig c) {
        enabled=c.isEnabled(); customColor=c.isUseCustomColor(); preset=c.getPreset();
        color=c.getCustomColor(); intensity=c.getIntensity(); speed=c.getSpeed(); animation=c.getAnimation();
    }
    public boolean isEnabled() { return enabled; }
    public boolean isCustomColor() { return customColor; }
    public GlintPreset getPreset() { return preset; }
    public GlintColor getColor() { return color; }
    public float getIntensity() { return intensity; }
    public float getSpeed() { return speed; }
    public GlintAnimation getAnimation() { return animation; }
}
