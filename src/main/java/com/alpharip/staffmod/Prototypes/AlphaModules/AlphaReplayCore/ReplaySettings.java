package com.alpharip.staffmod.Prototypes.AlphaReplayCore;

public final class ReplaySettings {
    private final int maximumEvents;
    private final boolean captureChat;
    private final boolean captureInput;

    public ReplaySettings(int maximumEvents, boolean captureChat, boolean captureInput) {
        if (maximumEvents < 1) throw new IllegalArgumentException("maximumEvents must be positive");
        this.maximumEvents = maximumEvents;
        this.captureChat = captureChat;
        this.captureInput = captureInput;
    }
    public static ReplaySettings defaults() { return new ReplaySettings(100000, false, true); }
    public int getMaximumEvents() { return maximumEvents; }
    public boolean isCaptureChat() { return captureChat; }
    public boolean isCaptureInput() { return captureInput; }
}
