package com.alpharip.staffmod.audiopresets;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class InMemoryAudioPresetRepository implements AudioPresetRepository {
    private final Map<String, AudioPreset> values = new LinkedHashMap<String, AudioPreset>();
    public synchronized AudioPreset find(String id) { return values.get(id); }
    public synchronized List<AudioPreset> list() { return new ArrayList<AudioPreset>(values.values()); }
    public synchronized AudioPresetResult save(AudioPreset preset) {
        if (preset == null) return AudioPresetResult.failure(AudioPresetResultCode.INVALID_PRESET, "Preset is null.");
        values.put(preset.getId(), preset);
        return AudioPresetResult.success("Preset saved in memory.");
    }
    public synchronized AudioPresetResult delete(String id) {
        if (id == null || values.remove(id) == null)
            return AudioPresetResult.failure(AudioPresetResultCode.NOT_FOUND, "Preset was not found.");
        return AudioPresetResult.success("Preset deleted from memory.");
    }
}