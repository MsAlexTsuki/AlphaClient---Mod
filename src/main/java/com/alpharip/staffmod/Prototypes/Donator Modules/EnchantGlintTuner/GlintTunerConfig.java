package com.alpharip.staffmod.prototypes.enchantglinttuner;

public final class GlintTunerConfig {
    private boolean enabled = true;
    private GlintPreset preset = GlintPreset.CLASSIC;
    private GlintColor customColor = new GlintColor(170, 85, 255);
    private float intensity = 1.0F;
    private float speed = 1.0F;
    private GlintAnimation animation = GlintAnimation.DIAGONAL;
    private boolean useCustomColor = false;

    public boolean isEnabled() { return enabled; }
    public void setEnabled(boolean value) { enabled = value; }
    public GlintPreset getPreset() { return preset; }
    public void setPreset(GlintPreset value) { if (value != null) preset = value; }
    public GlintColor getCustomColor() { return customColor; }
    public void setCustomColor(GlintColor value) { if (value != null) customColor = value; }
    public float getIntensity() { return intensity; }
    public void setIntensity(float value) { intensity = GlintSettingsValidator.clamp(value, 0.0F, 2.0F); }
    public float getSpeed() { return speed; }
    public void setSpeed(float value) { speed = GlintSettingsValidator.clamp(value, 0.1F, 3.0F); }
    public GlintAnimation getAnimation() { return animation; }
    public void setAnimation(GlintAnimation value) { if (value != null) animation = value; }
    public boolean isUseCustomColor() { return useCustomColor; }
    public void setUseCustomColor(boolean value) { useCustomColor = value; }
}
