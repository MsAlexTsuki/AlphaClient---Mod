package com.alpharip.staffmod.audiopresets;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class InMemoryAudioPresetRegistry implements AudioPresetRegistry {
    private final Map<String, AudioPreset> presets = new LinkedHashMap<String, AudioPreset>();
    private final AudioPresetValidator validator;
    public InMemoryAudioPresetRegistry(AudioPresetValidator validator) { this.validator = validator; }
    public synchronized AudioPreset find(String id) { return presets.get(id); }
    public synchronized List<AudioPreset> list() { return new ArrayList<AudioPreset>(presets.values()); }
    public synchronized AudioPresetResult register(AudioPreset preset) {
        AudioPresetResult valid = validator.validate(preset);
        if (!valid.isSuccessful()) return valid;
        presets.put(preset.getId(), preset);
        return AudioPresetResult.success("Preset registered.");
    }
    public synchronized AudioPresetResult remove(String id) {
        if (id == null || !presets.containsKey(id))
            return AudioPresetResult.failure(AudioPresetResultCode.NOT_FOUND, "Preset was not found.");
        presets.remove(id);
        return AudioPresetResult.success("Preset removed.");
    }
}