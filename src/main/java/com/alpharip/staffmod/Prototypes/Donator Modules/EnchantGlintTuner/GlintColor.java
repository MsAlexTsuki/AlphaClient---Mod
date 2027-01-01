package com.alpharip.staffmod.prototypes.enchantglinttuner;

public final class GlintColor {
    private final int red, green, blue;
    public GlintColor(int red, int green, int blue) {
        this.red = clamp(red); this.green = clamp(green); this.blue = clamp(blue);
    }
    private static int clamp(int value) { return Math.max(0, Math.min(255, value)); }
    public int getRed() { return red; }
    public int getGreen() { return green; }
    public int getBlue() { return blue; }
    public int toRgb() { return (red << 16) | (green << 8) | blue; }
    @Override public boolean equals(Object other) {
        if (!(other instanceof GlintColor)) return false;
        GlintColor c = (GlintColor) other;
        return red == c.red && green == c.green && blue == c.blue;
    }
    @Override public int hashCode() { return toRgb(); }
}
