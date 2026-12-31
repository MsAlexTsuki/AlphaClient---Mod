package com.alpharip.staffmod.prototypes.blockinteractions;
public final class InteractionConfig {
    private InteractionSettings settings=InteractionDefaults.settings();
    public synchronized InteractionSettings get() {
        return settings;
    }
    public synchronized void set(InteractionSettings s) {
        if(s==null)throw new IllegalArgumentException();
        settings=s;
    }
}
