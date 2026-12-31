package com.alpharip.staffmod.audiopresets;

public final class AudioPresetSelection {
    private final String presetId;
    private final long selectedAt;
    public AudioPresetSelection(String presetId, long selectedAt) { this.presetId = presetId; this.selectedAt = selectedAt; }
    public String getPresetId() { return presetId; }
    public long getSelectedAt() { return selectedAt; }
}