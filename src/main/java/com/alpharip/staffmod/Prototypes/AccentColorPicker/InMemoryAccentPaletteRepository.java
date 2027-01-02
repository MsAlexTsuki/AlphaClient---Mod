package com.alpharip.staffmod.accentcolorpicker;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class InMemoryAccentPaletteRepository implements AccentPaletteRepository {
    private final Map<String, AccentPalette> palettes =
        new LinkedHashMap<String, AccentPalette>();

    public synchronized AccentPalette get(String id) { return palettes.get(id); }
    public synchronized boolean put(AccentPalette palette) {
        if (palette == null || palette.getId() == null) { return false; }
        boolean added = !palettes.containsKey(palette.getId());
        palettes.put(palette.getId(), palette);
        return added;
    }
    public synchronized boolean remove(String id) { return palettes.remove(id) != null; }
    public synchronized List<AccentPalette> getAll() {
        return Collections.unmodifiableList(new ArrayList<AccentPalette>(palettes.values()));
    }
}