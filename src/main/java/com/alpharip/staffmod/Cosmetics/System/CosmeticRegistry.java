package com.alpharip.staffmod.Cosmetics.System;

import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;

/** Central registry for cosmetic definitions known to this client build. */
public final class CosmeticRegistry {
    private final Map<String, CosmeticDefinition> definitions = new LinkedHashMap<String, CosmeticDefinition>();

    public synchronized void register(CosmeticDefinition definition) {
        if (definition == null) throw new IllegalArgumentException("Cosmetic definition cannot be null.");
        if (definitions.containsKey(definition.getId())) {
            throw new IllegalArgumentException("A cosmetic with id '" + definition.getId() + "' is already registered.");
        }
        definitions.put(definition.getId(), definition);
    }

    public synchronized CosmeticDefinition get(String id) {
        if (id == null) return null;
        return definitions.get(normalizeId(id));
    }

    public synchronized Collection<CosmeticDefinition> getAll() {
        return Collections.unmodifiableList(new java.util.ArrayList<CosmeticDefinition>(definitions.values()));
    }

    public synchronized Collection<CosmeticDefinition> getByType(CosmeticType type) {
        java.util.List<CosmeticDefinition> matches = new java.util.ArrayList<CosmeticDefinition>();
        if (type == null) return Collections.unmodifiableList(matches);
        for (CosmeticDefinition definition : definitions.values()) {
            if (definition.getType() == type) matches.add(definition);
        }
        return Collections.unmodifiableList(matches);
    }

    public synchronized boolean contains(String id) {
        return get(id) != null;
    }

    private static String normalizeId(String id) {
        return id.trim().toLowerCase(java.util.Locale.ROOT);
    }
}
