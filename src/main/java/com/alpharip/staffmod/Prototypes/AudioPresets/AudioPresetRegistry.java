package com.alpharip.staffmod.audiopresets;

import java.util.List;

public interface AudioPresetRegistry {
    AudioPreset find(String id);
    List<AudioPreset> list();
    AudioPresetResult register(AudioPreset preset);
    AudioPresetResult remove(String id);
}