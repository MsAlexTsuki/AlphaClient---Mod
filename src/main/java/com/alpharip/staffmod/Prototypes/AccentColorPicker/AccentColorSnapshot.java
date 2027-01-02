package com.alpharip.staffmod.accentcolorpicker;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class AccentColorSnapshot {
    private final AccentColorSettings settings;
    private final AccentColor selected;
    private final List<AccentColor> colors;
    private final List<AccentPalette> palettes;
    private final List<String> recentIds;
    private final List<String> favoriteIds;

    public AccentColorSnapshot(AccentColorSettings settings, AccentColor selected,
            List<AccentColor> colors, List<AccentPalette> palettes,
            List<String> recentIds, List<String> favoriteIds) {
        this.settings = settings;
        this.selected = selected;
        this.colors = Collections.unmodifiableList(new ArrayList<AccentColor>(colors));
        this.palettes = Collections.unmodifiableList(new ArrayList<AccentPalette>(palettes));
        this.recentIds = Collections.unmodifiableList(new ArrayList<String>(recentIds));
        this.favoriteIds = Collections.unmodifiableList(new ArrayList<String>(favoriteIds));
    }

    public AccentColorSettings getSettings() { return settings; }
    public AccentColor getSelected() { return selected; }
    public List<AccentColor> getColors() { return colors; }
    public List<AccentPalette> getPalettes() { return palettes; }
    public List<String> getRecentIds() { return recentIds; }
    public List<String> getFavoriteIds() { return favoriteIds; }
}