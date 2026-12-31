package com.alpharip.staffmod.prototypes.blockitemuse;
public final class UseConfig {
    private UseSettings value=UseDefaults.settings();
    public synchronized UseSettings get() {
        return value;
    }
    public synchronized void set(UseSettings s) {
        if(s==null)throw new IllegalArgumentException();
        value=s;
    }
}
