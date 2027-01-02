package com.alpharip.staffmod.accentcolorpicker;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Immutable named collection of accent colors. */
public final class AccentPalette {
    private final String id;
    private final String name;
    private final List<AccentColor> colors;

    public AccentPalette(String id, String name, List<AccentColor> colors) {
        this.id = id;
        this.name = name;
        this.colors = Collections.unmodifiableList(new ArrayList<AccentColor>(colors));
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public List<AccentColor> getColors() { return colors; }
}