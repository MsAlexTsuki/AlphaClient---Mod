package com.alpharip.staffmod.prototypes.blockcounterhud;
public final class BlockCounterLine {
    private final String key, label;
    private final int count;
    public BlockCounterLine(String key, String label, int count) {
        this.key=key;
        this.label=label;
        this.count=count;
    }
    public String getKey() {
        return key;
    }
    public String getLabel() {
        return label;
    }
    public int getCount() {
        return count;
    }
}
