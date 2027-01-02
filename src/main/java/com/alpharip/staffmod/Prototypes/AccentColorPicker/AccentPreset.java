package com.alpharip.staffmod.accentcolorpicker;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/** Built-in preset palettes. Presets are copied into user storage only on request. */
public enum AccentPreset {
    OCEAN("Ocean", new String[] {"#167DAD", "#35B7C9", "#B6E5E8"}),
    SUNSET("Sunset", new String[] {"#E85D75", "#F28C45", "#FFD166"}),
    FOREST("Forest", new String[] {"#276749", "#48A868", "#B7D7A8"}),
    VIOLET("Violet", new String[] {"#6542A6", "#9B72CF", "#D7C2F0"}),
    MONOCHROME("Monochrome", new String[] {"#404040", "#808080", "#C0C0C0"});

    private final String displayName;
    private final List<String> hexColors;

    AccentPreset(String displayName, String[] colors) {
        this.displayName = displayName;
        this.hexColors = Collections.unmodifiableList(Arrays.asList(colors));
    }

    public String getDisplayName() { return displayName; }
    public List<String> getHexColors() { return hexColors; }
}