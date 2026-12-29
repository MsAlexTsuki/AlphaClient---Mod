package com.alpharip.staffmod.audiopresets;

import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/** Immutable, engine-neutral preset containing caller-defined named numeric values. */
public final class AudioPreset {
    private final String id;
    private final String displayName;
    private final String description;
    private final Map<String, Double> parameters;

    public AudioPreset(String id, String displayName, String description, Map<String, Double> parameters) {
        this.id = id;
        this.displayName = displayName;
        this.description = description;
        this.parameters = Collections.unmodifiableMap(new LinkedHashMap<String, Double>(
                parameters == null ? Collections.<String, Double>emptyMap() : parameters));
    }
    public String getId() { return id; }
    public String getDisplayName() { return displayName; }
    public String getDescription() { return description; }
    public Map<String, Double> getParameters() { return parameters; }
}