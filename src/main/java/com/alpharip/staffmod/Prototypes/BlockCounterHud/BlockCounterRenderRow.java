package com.alpharip.staffmod.prototypes.blockcounterhud;

/** Immutable text row and styling values consumed by a renderer adapter. */
public final class BlockCounterRenderRow {
    private final String text;
    private final int color;
    private final boolean warning;

    public BlockCounterRenderRow(String text, int color, boolean warning) {
        this.text = text;
        this.color = color;
        this.warning = warning;
    }

    public String getText() {
        return text;
    }

    public int getColor() {
        return color;
    }

    public boolean isWarning() {
        return warning;
    }
}
