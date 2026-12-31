package com.alpharip.staffmod.prototypes.blockinteractions;

/** Central default settings for the standalone interaction policy prototype. */
public final class InteractionDefaults {
    private InteractionDefaults() {
    }

    public static InteractionSettings settings() {
        return new InteractionSettings(true, true, true, true, 1000, 0L);
    }
}
