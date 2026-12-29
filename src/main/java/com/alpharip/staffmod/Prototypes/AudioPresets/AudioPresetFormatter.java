package com.alpharip.staffmod.audiopresets;

public final class AudioPresetFormatter {
    public String format(AudioPreset preset) {
        if (preset == null) return "No preset selected.";
        return preset.getDisplayName() + " (" + preset.getId() + ") — " + preset.getParameters().size() + " parameters";
    }
    public String format(AudioPresetSnapshot snapshot) {
        if (snapshot == null) return "No audio preset data.";
        return "Audio presets: " + (snapshot.isEnabled() ? "enabled" : "disabled")
                + "; selected=" + snapshot.getSelectedPreset() + "; available=" + snapshot.getPresets().size();
    }
}