package com.alpharip.staffmod.prototypes.blockitemdrop;

/** Thread-safe holder for the current immutable drop settings value. */
public final class DropConfig {
    private DropSettings settings = DropDefaults.settings();

    public synchronized DropSettings get() {
        return settings;
    }

    public synchronized void set(DropSettings replacement) {
        if (replacement == null) {
            throw new IllegalArgumentException("Drop settings are required.");
        }
        settings = replacement;
    }
}
