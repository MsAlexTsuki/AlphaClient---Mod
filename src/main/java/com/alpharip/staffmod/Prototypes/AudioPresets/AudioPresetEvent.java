package com.alpharip.staffmod.audiopresets;

public final class AudioPresetEvent {
    private final AudioPresetEventType type;
    private final String presetId;
    private final String message;
    private final long timestamp;
    public AudioPresetEvent(AudioPresetEventType type, String presetId, String message, long timestamp) {
        this.type = type; this.presetId = presetId; this.message = message; this.timestamp = timestamp;
    }
    public AudioPresetEventType getType() { return type; }
    public String getPresetId() { return presetId; }
    public String getMessage() { return message; }
    public long getTimestamp() { return timestamp; }
}