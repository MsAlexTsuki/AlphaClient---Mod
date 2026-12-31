package com.alpharip.staffmod.prototypes.blockcounterhud;

/** Immutable label and count value used by the HUD formatter. */
public final class BlockCounterLine {
    private final String key;
    private final String label;
    private final int count;

    public BlockCounterLine(String key, String label, int count) {
        this.key = key;
        this.label = label;
        this.count = count;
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
