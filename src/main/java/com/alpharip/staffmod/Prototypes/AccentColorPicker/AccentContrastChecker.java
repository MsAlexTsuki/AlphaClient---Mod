package com.alpharip.staffmod.accentcolorpicker;

/** Calculates WCAG contrast ratio between two opaque sRGB colors. */
public final class AccentContrastChecker {
    public AccentContrastResult compare(AccentColor foreground, AccentColor background) {
        if (foreground == null || background == null) {
            throw new IllegalArgumentException("Both colors are required.");
        }
        double first = luminance(foreground);
        double second = luminance(background);
        double lighter = Math.max(first, second);
        double darker = Math.min(first, second);
        return new AccentContrastResult((lighter + 0.05D) / (darker + 0.05D));
    }

    private double luminance(AccentColor color) {
        double red = linear(color.getRed() / 255.0D);
        double green = linear(color.getGreen() / 255.0D);
        double blue = linear(color.getBlue() / 255.0D);
        return 0.2126D * red + 0.7152D * green + 0.0722D * blue;
    }

    private double linear(double value) {
        return value <= 0.04045D ? value / 12.92D
            : Math.pow((value + 0.055D) / 1.055D, 2.4D);
    }
}