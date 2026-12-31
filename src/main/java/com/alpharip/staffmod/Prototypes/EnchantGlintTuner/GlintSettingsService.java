package com.alpharip.staffmod.prototypes.enchantglinttuner;

public final class GlintSettingsService {
    private final GlintTunerConfig config;
    private final GlintSettingsHistory history;
    public GlintSettingsService(GlintTunerConfig config, GlintSettingsHistory history) {
        if (config == null || history == null) throw new IllegalArgumentException("dependencies must not be null");
        this.config=config; this.history=history;
    }
    public void saveSnapshot() { history.add(new GlintSettingsSnapshot(config)); }
    public void toggleEnabled() { config.setEnabled(!config.isEnabled()); saveSnapshot(); }
    public void cyclePreset() {
        GlintPreset[] values=GlintPreset.values();
        int next=(config.getPreset().ordinal()+1)%values.length;
        config.setPreset(values[next]); config.setUseCustomColor(values[next] == GlintPreset.CUSTOM); saveSnapshot();
    }
    public void cycleIntensity() {
        float[] values={0.45F,1.0F,1.45F,2.0F};
        int next=0;
        for(int i=0;i<values.length;i++) if(config.getIntensity() < values[i]-0.001F) { next=i; break; }
        config.setIntensity(values[next]); saveSnapshot();
    }
    public void cycleAnimation() {
        GlintAnimation[] values=GlintAnimation.values();
        config.setAnimation(values[(config.getAnimation().ordinal()+1)%values.length]); saveSnapshot();
    }
    public void adjustSpeed(float delta) { config.setSpeed(config.getSpeed()+delta); saveSnapshot(); }
    public void setCustomColor(GlintColor color) {
        config.setCustomColor(color); config.setUseCustomColor(true); config.setPreset(GlintPreset.CUSTOM); saveSnapshot();
    }
    public GlintTunerConfig getConfig() { return config; }
    public GlintSettingsHistory getHistory() { return history; }
}
