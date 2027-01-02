package com.alpharip.staffmod.accentcolorpicker;

/** Immutable opaque sRGB color with an optional user-facing name. */
public final class AccentColor {
    private final String id;
    private final String name;
    private final int red;
    private final int green;
    private final int blue;
    private final int alpha;

    public AccentColor(String id, String name, int red, int green, int blue, int alpha) {
        this.id = id;
        this.name = name;
        this.red = red;
        this.green = green;
        this.blue = blue;
        this.alpha = alpha;
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public int getRed() { return red; }
    public int getGreen() { return green; }
    public int getBlue() { return blue; }
    public int getAlpha() { return alpha; }
}