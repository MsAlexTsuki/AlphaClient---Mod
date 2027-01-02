package com.alpharip.staffmod.accentcolorpicker;

import java.util.List;

public interface AccentPaletteRepository {
    AccentPalette get(String id);
    boolean put(AccentPalette palette);
    boolean remove(String id);
    List<AccentPalette> getAll();
}