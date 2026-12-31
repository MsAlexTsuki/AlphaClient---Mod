package com.alpharip.staffmod.audiopresets;

public final class AudioPresetQuery {
    private final String text;
    public AudioPresetQuery(String text) { this.text = text == null ? "" : text.trim().toLowerCase(); }
    public String getText() { return text; }
    public boolean matches(AudioPreset preset) {
        if (text.isEmpty()) return true;
        return contains(preset.getId()) || contains(preset.getDisplayName()) || contains(preset.getDescription());
    }
    private boolean contains(String value) { return value != null && value.toLowerCase().contains(text); }
}