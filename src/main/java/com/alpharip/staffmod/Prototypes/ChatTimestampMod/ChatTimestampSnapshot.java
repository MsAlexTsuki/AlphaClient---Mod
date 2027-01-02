package com.alpharip.staffmod.chattimestampmod;
public final class ChatTimestampSnapshot {
    private final ChatTimestampConfig config;
    private final long capturedAtMillis;
    public ChatTimestampSnapshot(ChatTimestampConfig config,long capturedAtMillis) {
        if(config==null || capturedAtMillis<0L) throw new IllegalArgumentException("Invalid snapshot");
        this.config=config; this.capturedAtMillis=capturedAtMillis;
    }
    public ChatTimestampConfig getConfig() { return config; }
    public long getCapturedAtMillis() { return capturedAtMillis; }
}
