package com.alpharip.staffmod.buttonhoversounds;

import java.util.Collections;
import java.util.EnumMap;
import java.util.Map;

/** Immutable diagnostic snapshot of settings, mappings and active control. */
public final class ButtonHoverSoundSnapshot {
    private final ButtonHoverSettings settings;
    private final Map<ButtonHoverCategory, ButtonHoverMapping> mappings;
    private final ButtonHoverTarget activeTarget;

    public ButtonHoverSoundSnapshot(ButtonHoverSettings settings,
                                    Map<ButtonHoverCategory, ButtonHoverMapping> mappings,
                                    ButtonHoverTarget activeTarget) {
        if (settings == null || mappings == null) {
            throw new IllegalArgumentException("Snapshot data is required.");
        }
        this.settings = settings;
        this.mappings = Collections.unmodifiableMap(
                new EnumMap<ButtonHoverCategory, ButtonHoverMapping>(mappings));
        this.activeTarget = activeTarget;
    }

    public ButtonHoverSettings getSettings() { return settings; }
    public Map<ButtonHoverCategory, ButtonHoverMapping> getMappings() { return mappings; }
    public ButtonHoverTarget getActiveTarget() { return activeTarget; }
}
