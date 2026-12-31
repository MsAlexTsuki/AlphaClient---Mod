package com.alpharip.staffmod.prototypes.damagenumbers;

/** Immutable render instruction; a world-render hook must consume this in a later integration. */
public final class DamageNumberRenderEntry {
    private final String text;
    private final double x, y, z;
    private final float verticalOffset, alpha, scale;
    private final int color;
    public DamageNumberRenderEntry(String text, double x, double y, double z,
                                   float verticalOffset, float alpha, float scale, int color) {
        this.text=text; this.x=x; this.y=y; this.z=z; this.verticalOffset=verticalOffset;
        this.alpha=alpha; this.scale=scale; this.color=color;
    }
    public String getText() { return text; }
    public double getX() { return x; }
    public double getY() { return y; }
    public double getZ() { return z; }
    public float getVerticalOffset() { return verticalOffset; }
    public float getAlpha() { return alpha; }
    public float getScale() { return scale; }
    public int getColor() { return color; }
}