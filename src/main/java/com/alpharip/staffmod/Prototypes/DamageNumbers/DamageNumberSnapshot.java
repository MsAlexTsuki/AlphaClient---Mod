package com.alpharip.staffmod.prototypes.damagenumbers;

public final class DamageNumberSnapshot {
    private final int total, visible;
    private final String latest;
    public DamageNumberSnapshot(int total, int visible, String latest) {
        this.total=total; this.visible=visible; this.latest=latest == null ? "" : latest;
    }
    public int getTotal() { return total; }
    public int getVisible() { return visible; }
    public String getLatest() { return latest; }
}