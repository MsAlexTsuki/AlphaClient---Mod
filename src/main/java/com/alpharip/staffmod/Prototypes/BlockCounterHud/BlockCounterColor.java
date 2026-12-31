package com.alpharip.staffmod.prototypes.blockcounterhud;
public final class BlockCounterColor {
    private final int argb;
    public BlockCounterColor(int argb) {
        this.argb=argb;
    }
    public int getArgb() {
        return argb;
    }
    public static BlockCounterColor white() {
        return new BlockCounterColor(0xFFFFFFFF);
    }
    public static BlockCounterColor warning() {
        return new BlockCounterColor(0xFFFFAA00);
    }
}
