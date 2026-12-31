package com.alpharip.staffmod.prototypes.rodcooldown;

public final class RodCooldownHudPosition {
    private int x = 8;
    private int y = 8;
    public int getX() { return x; }
    public int getY() { return y; }
    public void setPosition(int x, int y) {
        this.x = Math.max(0, x);
        this.y = Math.max(0, y);
    }
}
