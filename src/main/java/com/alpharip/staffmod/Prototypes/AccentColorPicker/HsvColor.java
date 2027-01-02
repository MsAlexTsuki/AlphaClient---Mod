package com.alpharip.staffmod.accentcolorpicker;

/** Immutable HSV representation; hue is 0..360 and saturation/value are 0..1. */
public final class HsvColor {
    private final double hue;
    private final double saturation;
    private final double value;

    public HsvColor(double hue, double saturation, double value) {
        this.hue = hue;
        this.saturation = saturation;
        this.value = value;
    }

    public double getHue() { return hue; }
    public double getSaturation() { return saturation; }
    public double getValue() { return value; }
}