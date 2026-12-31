package com.alpharip.staffmod.audiopresets;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class AudioPresetSnapshot {
    private final boolean enabled;
    private final String selectedPreset;
    private final List<AudioPreset> presets;
    private final List<AudioPresetEvent> events;
    public AudioPresetSnapshot(boolean enabled, String selectedPreset, List<AudioPreset> presets, List<AudioPresetEvent> events) {
        this.enabled = enabled; this.selectedPreset = selectedPreset;
        this.presets = Collections.unmodifiableList(new ArrayList<AudioPreset>(presets));
        this.events = Collections.unmodifiableList(new ArrayList<AudioPresetEvent>(events));
    }
    public boolean isEnabled() { return enabled; }
    public String getSelectedPreset() { return selectedPreset; }
    public List<AudioPreset> getPresets() { return presets; }
    public List<AudioPresetEvent> getEvents() { return events; }
}