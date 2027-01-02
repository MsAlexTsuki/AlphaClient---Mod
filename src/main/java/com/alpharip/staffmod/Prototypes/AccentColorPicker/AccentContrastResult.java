package com.alpharip.staffmod.accentcolorpicker;

public final class AccentContrastResult {
    private final double ratio;
    private final boolean meetsSmallText;
    private final boolean meetsLargeText;

    public AccentContrastResult(double ratio) {
        this.ratio = ratio;
        this.meetsSmallText = ratio >= 4.5D;
        this.meetsLargeText = ratio >= 3.0D;
    }

    public double getRatio() { return ratio; }
    public boolean meetsSmallText() { return meetsSmallText; }
    public boolean meetsLargeText() { return meetsLargeText; }
}