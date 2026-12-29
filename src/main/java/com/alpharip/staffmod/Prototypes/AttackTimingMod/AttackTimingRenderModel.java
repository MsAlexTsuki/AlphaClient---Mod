package com.alpharip.staffmod.attacktimingmod;

/** Renderer-neutral HUD instruction. Colors use ARGB integers. */
public final class AttackTimingRenderModel {
    private final boolean visible;
    private final String text;
    private final int x;
    private final int y;
    private final int color;

    public AttackTimingRenderModel(boolean visible, String text, int x, int y, int color) {
        this.visible = visible;
        this.text = text;
        this.x = x;
        this.y = y;
        this.color = color;
    }

    public boolean isVisible() { return visible; }
    public String getText() { return text; }
    public int getX() { return x; }
    public int getY() { return y; }
    public int getColor() { return color; }
}
