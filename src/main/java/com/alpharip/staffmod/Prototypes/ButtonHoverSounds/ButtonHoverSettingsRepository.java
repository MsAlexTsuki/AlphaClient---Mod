package com.alpharip.staffmod.buttonhoversounds;

import java.util.Map;

/** Persistence boundary for local settings and category mappings. */
public interface ButtonHoverSettingsRepository {
    ButtonHoverSettings loadSettings();
    void saveSettings(ButtonHoverSettings settings);
    Map<ButtonHoverCategory, ButtonHoverMapping> loadMappings();
    void saveMapping(ButtonHoverMapping mapping);
    void removeMapping(ButtonHoverCategory category);
}
