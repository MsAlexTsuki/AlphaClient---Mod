package com.alpharip.staffmod.prototypes.enchantglinttuner;

public final class EnchantGlintTunerPrototype {
    private final GlintTunerConfig config = new GlintTunerConfig();
    private final GlintSettingsHistory history = new GlintSettingsHistory(40);
    private final GlintSettingsService service = new GlintSettingsService(config, history);
    private final GlintTunerGuiModel guiModel = new GlintTunerGuiModel(service);

    public GlintTunerConfig getConfig() { return config; }
    public GlintSettingsService getService() { return service; }
    public GlintTunerGuiModel getGuiModel() { return guiModel; }
}
