package com.alpharip.staffmod.buttonhoversounds;

import java.util.Collections;
import java.util.EnumMap;
import java.util.Map;

/** In-memory prototype repository; no disk or remote writes occur. */
public final class InMemoryButtonHoverSettingsRepository
        implements ButtonHoverSettingsRepository {
    private ButtonHoverSettings settings = ButtonHoverSettings.defaults();

    private final EnumMap<ButtonHoverCategory, ButtonHoverMapping> mappings =
            new EnumMap<ButtonHoverCategory, ButtonHoverMapping>(ButtonHoverCategory.class);

    @Override
    public synchronized ButtonHoverSettings loadSettings() {
        return settings;
    }

    @Override
    public synchronized void saveSettings(ButtonHoverSettings value) {
        if (value == null) {
            throw new IllegalArgumentException("Settings are required.");
        }
        settings = value;
    }

    @Override
    public synchronized Map<ButtonHoverCategory, ButtonHoverMapping> loadMappings() {
        return Collections.unmodifiableMap(
                new EnumMap<ButtonHoverCategory, ButtonHoverMapping>(mappings));
    }

    @Override
    public synchronized void saveMapping(ButtonHoverMapping mapping) {
        if (mapping == null) {
            throw new IllegalArgumentException("Mapping is required.");
        }
        mappings.put(mapping.getCategory(), mapping);
    }

    @Override
    public synchronized void removeMapping(ButtonHoverCategory category) {
        if (category == null) {
            throw new IllegalArgumentException("Category is required.");
        }
        mappings.remove(category);
    }
}
