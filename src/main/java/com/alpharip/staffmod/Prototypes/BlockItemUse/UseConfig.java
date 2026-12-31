package com.alpharip.staffmod.prototypes.blockitemuse;

/** Thread-safe holder for the current immutable item-use settings. */
public final class UseConfig {
    private UseSettings value = UseDefaults.settings();

    public synchronized UseSettings get() {
        return value;
    }

    public synchronized void set(UseSettings replacement) {
        if (replacement == null) {
            throw new IllegalArgumentException("Use settings are required.");
        }
        value = replacement;
    }
}
