package com.alpharip.staffmod.audiopresets;

import java.util.List;

/** Replaceable storage contract. The prototype supplies only process-local storage. */
public interface AudioPresetRepository {
    AudioPreset find(String id);
    List<AudioPreset> list();
    AudioPresetResult save(AudioPreset preset);
    AudioPresetResult delete(String id);
}