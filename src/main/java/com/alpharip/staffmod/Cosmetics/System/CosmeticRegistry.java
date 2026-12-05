package com.alpharip.staffmod.Cosmetics.System;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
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
        return Collections.unmodifiableList(new ArrayList<CosmeticDefinition>(definitions.values()));
    }

    public synchronized Collection<CosmeticDefinition> getByType(CosmeticType type) {
        List<CosmeticDefinition> matches = new ArrayList<CosmeticDefinition>();
        if (type == null) return Collections.unmodifiableList(matches);
        for (CosmeticDefinition definition : definitions.values()) {
            if (definition.hasCategory(type)) matches.add(definition);
        }
        return Collections.unmodifiableList(matches);
    }

    /**
     * Carries category metadata from another catalog into matching definitions.
     * The receiving catalog keeps its own names, types, descriptions and assets.
     */
    public synchronized void mergeAdditionalCategoriesFrom(CosmeticRegistry categorySource) {
        if (categorySource == null || categorySource == this) return;
        for (CosmeticDefinition sourceDefinition : categorySource.getAll()) {
            CosmeticDefinition targetDefinition = definitions.get(sourceDefinition.getId());
            if (targetDefinition != null && !sourceDefinition.getAdditionalCategories().isEmpty()) {
                definitions.put(targetDefinition.getId(),
                        targetDefinition.withAdditionalCategories(sourceDefinition.getAdditionalCategories()));
            }
        }
    }

    /** Returns only definitions that have both 3D model and texture references. */
    public synchronized Collection<CosmeticDefinition> getModelled() {
        List<CosmeticDefinition> matches = new ArrayList<CosmeticDefinition>();
        for (CosmeticDefinition definition : definitions.values()) {
            if (definition.has3DModel()) matches.add(definition);
        }
        return Collections.unmodifiableList(matches);
    }

    /** Returns model-ready definitions for one cosmetic attachment category. */
    public synchronized Collection<CosmeticDefinition> getModelledByType(CosmeticType type) {
        List<CosmeticDefinition> matches = new ArrayList<CosmeticDefinition>();
        if (type == null) return Collections.unmodifiableList(matches);
        for (CosmeticDefinition definition : definitions.values()) {
            if (definition.getType() == type && definition.has3DModel()) matches.add(definition);
        }
        return Collections.unmodifiableList(matches);
    }

    public synchronized boolean contains(String id) {
        return get(id) != null;
    }

    public synchronized int size() {
        return definitions.size();
    }

    private static String normalizeId(String id) {
        return id.trim().toLowerCase(java.util.Locale.ROOT);
    }
}
