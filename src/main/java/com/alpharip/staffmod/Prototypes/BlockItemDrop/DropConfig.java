package com.alpharip.staffmod.prototypes.blockitemdrop;
public final class DropConfig {
    private DropSettings settings=DropDefaults.settings();
    public synchronized DropSettings get() {
        return settings;
    }
    public synchronized void set(DropSettings s) {
        if(s==null)throw new IllegalArgumentException();
        settings=s;
    }
}
