package com.alpharip.staffmod.audiopresets;

/** Configuration-compatible facade for the Audio Presets prototype. */
public final class AudioPresets {
    public boolean enabled = true;
    public String selectedPreset = "balanced";
    private final AudioPresetService service;

    public AudioPresets() {
        this.service = AudioPresetService.createDefault();
    }

    public AudioPresetService getService() { return service; }
    public AudioPresetSnapshot snapshot() { return service.snapshot(enabled, selectedPreset); }
    public AudioPresetResult select(String presetId) {
        AudioPresetResult result = service.select(presetId, enabled);
        if (result.isSuccessful()) selectedPreset = presetId;
        return result;
    }
    public AudioPresetResult register(AudioPreset preset) { return service.register(preset); }
    public AudioPresetResult remove(String presetId) { return service.remove(presetId); }
}