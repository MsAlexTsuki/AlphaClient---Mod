package com.alpharip.staffmod.prototypes.blockitemuse;
public final class UseDefaults {
    private UseDefaults() {
    }
    public static UseSettings settings() {
        return new UseSettings(true, true, true, true, 2000, 0L);
    }
}
