package com.alpharip.staffmod.prototypes.enchantglinttuner;

public final class GlintTunerGuiModel {
    private final GlintSettingsService service;
    private final GlintStyleResolver resolver = new GlintStyleResolver();
    public GlintTunerGuiModel(GlintSettingsService service) {
        if(service == null) throw new IllegalArgumentException("service must not be null");
        this.service=service;
    }
    public GlintSettingsSnapshot snapshot() { return new GlintSettingsSnapshot(service.getConfig()); }
    public GlintRenderStyle preview(long now) {
        return resolver.resolve(service.getConfig(), new GlintRenderContext(now, 0.0F));
    }
    public GlintSettingsService getService() { return service; }
}
