package com.alpharip.staffmod.prototypes.blockcounterhud;

/** Immutable label/count row used by the HUD formatter and renderer. */
public final class BlockCounterLine {
    private final String key;
    private final String label;
    private final int count;

    public BlockCounterLine(String key, String label, int count) {
        if (key == null || label == null || count < 0) {
            throw new IllegalArgumentException("Line key, label and non-negative count are required.");
        }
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
