package com.alpharip.staffmod.prototypes.blockitemdrop;

/** Central default policy values for the standalone item-drop prototype. */
public final class DropDefaults {
    private DropDefaults() {
    }

    public static DropSettings settings() {
        return new DropSettings(true, true, true, true, 1500, 0L);
    }
}
