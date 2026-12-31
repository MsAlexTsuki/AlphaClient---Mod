package com.alpharip.staffmod.prototypes.blockitemdrop;
public final class DropDefaults {
    private DropDefaults() {
    }
    public static DropSettings settings() {
        return new DropSettings(true, true, true, true, 1500, 0L);
    }
}
