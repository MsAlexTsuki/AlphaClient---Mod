package com.alpharip.staffmod.audiopresets;

import java.util.Map;

public final class AudioPresetValidator {
    public AudioPresetResult validate(AudioPreset preset) {
        if (preset == null) return AudioPresetResult.failure(AudioPresetResultCode.INVALID_PRESET, "Preset is null.");
        if (!validId(preset.getId())) return AudioPresetResult.failure(AudioPresetResultCode.INVALID_ID, "Preset ID must contain 1-64 letters, digits, dots, underscores or hyphens.");
        if (preset.getDisplayName() == null || preset.getDisplayName().trim().isEmpty())
            return AudioPresetResult.failure(AudioPresetResultCode.INVALID_PRESET, "Display name is required.");
        if (preset.getDescription() == null)
            return AudioPresetResult.failure(AudioPresetResultCode.INVALID_PRESET, "Description cannot be null.");
        for (Map.Entry<String, Double> entry : preset.getParameters().entrySet()) {
            if (entry.getKey() == null || entry.getKey().trim().isEmpty() || entry.getValue() == null
                    || Double.isNaN(entry.getValue()) || Double.isInfinite(entry.getValue()))
                return AudioPresetResult.failure(AudioPresetResultCode.INVALID_PARAMETER, "Parameter keys and finite numeric values are required.");
        }
        return AudioPresetResult.success("Preset is valid.");
    }
    public boolean validId(String id) {
        return id != null && id.matches("[A-Za-z0-9._-]{1,64}");
    }
}