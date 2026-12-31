package com.alpharip.staffmod.prototypes.damagenumbers;

public final class DamageNumberColor {
    private DamageNumberColor() { }
    public static int forType(DamageNumberType type) {
        if (type == DamageNumberType.CRITICAL) return 0xFFFF5555;
        if (type == DamageNumberType.HEAL) return 0xFF55FF55;
        if (type == DamageNumberType.BLOCKED) return 0xFFAAAAAA;
        return 0xFFFFFFFF;
    }
}