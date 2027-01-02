package com.alpharip.staffmod.chattimerhud;
/** UI-neutral configuration, filtering and snapshot operations. */
public final class ChatTimerHudController {
    private final ChatTimerHudService service;
    public ChatTimerHudController(ChatTimerHudService service) {
        if (service == null) throw new IllegalArgumentException("service");
        this.service = service;
    }
    public ChatTimerHudSnapshot getSnapshot() { return service.snapshot(); }
    public ChatTimerHudRenderPlan getRenderPlan() { return service.renderPlan(); }
    public ChatTimerHudConfig getConfig() { return service.getConfig(); }
    public void updateConfig(ChatTimerHudConfig config) { service.setConfig(config); }
    public void updateFilter(ChatTimerHudFilter filter) { service.setFilter(filter); }
    public ChatTimerHudSettingsValidation validate(ChatTimerHudConfig config) {
        return new ChatTimerHudSettingsValidator().validate(config);
    }
}
