package com.alpharip.staffmod.audiopresets;

import java.util.ArrayList;
import java.util.List;

public final class AudioPresetService {
    private final AudioPresetRegistry registry;
    private final AudioPresetRepository repository;
    private final AudioPresetValidator validator;
    private final List<AudioPresetEvent> events = new ArrayList<AudioPresetEvent>();
    private static final int EVENT_LIMIT = 100;

    public AudioPresetService(AudioPresetRegistry registry, AudioPresetRepository repository, AudioPresetValidator validator) {
        this.registry = registry; this.repository = repository; this.validator = validator;
    }
    public static AudioPresetService createDefault() {
        AudioPresetValidator validator = new AudioPresetValidator();
        InMemoryAudioPresetRegistry registry = new InMemoryAudioPresetRegistry(validator);
        InMemoryAudioPresetRepository repository = new InMemoryAudioPresetRepository();
        AudioPreset balanced = new AudioPreset("balanced", "Balanced", "Default placeholder; no audio values are defined by the source idea.", null);
        registry.register(balanced); repository.save(balanced);
        return new AudioPresetService(registry, repository, validator);
    }
    public synchronized AudioPresetResult register(AudioPreset preset) {
        AudioPresetResult valid = validator.validate(preset);
        if (!valid.isSuccessful()) return record(AudioPresetEventType.REJECTED, preset == null ? "" : preset.getId(), valid);
        AudioPresetResult result = registry.register(preset);
        if (result.isSuccessful()) repository.save(preset);
        return record(AudioPresetEventType.REGISTERED, preset.getId(), result);
    }
    public synchronized AudioPresetResult select(String id, boolean enabled) {
        if (!enabled) return record(AudioPresetEventType.REJECTED, id, AudioPresetResult.failure(AudioPresetResultCode.DISABLED, "Audio presets are disabled."));
        if (registry.find(id) == null) return record(AudioPresetEventType.REJECTED, id, AudioPresetResult.failure(AudioPresetResultCode.NOT_FOUND, "Preset was not found."));
        return record(AudioPresetEventType.SELECTED, id, AudioPresetResult.success("Preset selected."));
    }
    public synchronized AudioPresetResult remove(String id) {
        if ("balanced".equals(id)) return record(AudioPresetEventType.REJECTED, id, AudioPresetResult.failure(AudioPresetResultCode.PROTECTED, "The default balanced preset cannot be removed."));
        AudioPresetResult result = registry.remove(id);
        if (result.isSuccessful()) repository.delete(id);
        return record(AudioPresetEventType.REMOVED, id, result);
    }
    public synchronized AudioPresetSnapshot snapshot(boolean enabled, String selectedId) {
        return new AudioPresetSnapshot(enabled, selectedId, registry.list(), events);
    }
    private AudioPresetResult record(AudioPresetEventType type, String id, AudioPresetResult result) {
        events.add(new AudioPresetEvent(type, id, result.getMessage(), System.currentTimeMillis()));
        while (events.size() > EVENT_LIMIT) events.remove(0);
        return result;
    }
}