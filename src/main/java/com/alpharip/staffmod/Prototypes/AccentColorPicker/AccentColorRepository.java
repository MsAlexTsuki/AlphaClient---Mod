package com.alpharip.staffmod.accentcolorpicker;

import java.util.List;

public interface AccentColorRepository {
    AccentColor get(String id);
    boolean put(AccentColor color);
    boolean remove(String id);
    List<AccentColor> getAll();
    int size();
    void clear();
}