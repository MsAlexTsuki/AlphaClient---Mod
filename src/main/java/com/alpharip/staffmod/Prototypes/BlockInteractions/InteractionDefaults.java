package com.alpharip.staffmod.prototypes.blockinteractions;
public final class InteractionDefaults {
    private InteractionDefaults() {
    }
    public static InteractionSettings settings() {
        return new InteractionSettings(true, true, true, true, 1000);
    }
}
