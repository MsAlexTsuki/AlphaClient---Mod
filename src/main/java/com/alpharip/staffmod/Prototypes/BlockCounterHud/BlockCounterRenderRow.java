package com.alpharip.staffmod.prototypes.blockcounterhud;

/** Immutable rendered text row with color and warning state. */
public final class BlockCounterRenderRow {
    private final String text;
    private final int color;
    private final boolean warning;

    public BlockCounterRenderRow(String text, int color, boolean warning) {
        if (text == null) {
            throw new IllegalArgumentException("Render row text is required.");
        }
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
