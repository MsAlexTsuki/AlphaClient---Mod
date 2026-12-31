package com.alpharip.staffmod.alphalevelsystem;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/** Validated level requirements supplied by configuration; no progression values are assumed. */
public final class ConfiguredLevelCurve implements LevelCurve {
    private final Map<Integer, Long> requirements;

    public ConfiguredLevelCurve(Map<Integer, Long> requirements) {
        if (requirements == null || requirements.isEmpty()) throw new IllegalArgumentException("At least one level requirement is required");
        Map<Integer, Long> copy = new LinkedHashMap<Integer, Long>();
        for (Map.Entry<Integer, Long> entry : requirements.entrySet()) {
            if (entry.getKey() == null || entry.getKey().intValue() < 1 || entry.getValue() == null || entry.getValue().longValue() <= 0L)
                throw new IllegalArgumentException("Level numbers and XP requirements must be positive");
            copy.put(entry.getKey(), entry.getValue());
        }
        this.requirements = Collections.unmodifiableMap(copy);
    }

    @Override
    public long getXpRequiredForNextLevel(int currentLevel) {
        Long value = requirements.get(Integer.valueOf(currentLevel));
        return value == null ? 0L : value.longValue();
    }

    public Map<Integer, Long> getRequirements() { return requirements; }
}
