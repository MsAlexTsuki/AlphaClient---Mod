package com.alpharip.staffmod.chattimestampmod;
public final class ChatTimestampController {
    private final ChatTimestampService service;
    private final ChatTimestampClock clock;
    public ChatTimestampController(ChatTimestampService service,ChatTimestampClock clock) {
        if(service==null || clock==null) throw new IllegalArgumentException("Dependencies are required");
        this.service=service; this.clock=clock;
    }
    public ChatTimestampConfig getConfig() { return service.getConfig(); }
    public void updateConfig(ChatTimestampConfig config) { service.setConfig(config); }
    public ChatTimestampSettingsValidation validate(ChatTimestampConfig config) {
        return new ChatTimestampSettingsValidator().validate(config);
    }
    public ChatTimestampSnapshot snapshot() { return new ChatTimestampSnapshot(service.getConfig(),clock.nowMillis()); }
}
