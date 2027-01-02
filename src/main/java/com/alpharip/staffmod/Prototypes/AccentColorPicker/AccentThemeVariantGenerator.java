package com.alpharip.staffmod.accentcolorpicker;

/** Creates derived variants without changing the source color. */
public final class AccentThemeVariantGenerator {
    public AccentColor create(AccentColor source, AccentThemeVariant variant, String id) {
        if (source == null || variant == null) {
            throw new IllegalArgumentException("Source color and variant are required.");
        }
        double factor = variant == AccentThemeVariant.LIGHTER ? 1.18D
            : variant == AccentThemeVariant.DARKER ? 0.78D : 1.0D;
        double saturationFactor = variant == AccentThemeVariant.MUTED ? 0.55D : 1.0D;
        int red = channel(source.getRed() * factor);
        int green = channel(source.getGreen() * factor);
        int blue = channel(source.getBlue() * factor);
        if (saturationFactor < 1.0D) {
            double gray = red * 0.299D + green * 0.587D + blue * 0.114D;
            red = channel(gray + (red - gray) * saturationFactor);
            green = channel(gray + (green - gray) * saturationFactor);
            blue = channel(gray + (blue - gray) * saturationFactor);
        }
        return new AccentColor(id, source.getName() + " " + variant.name().toLowerCase(),
            red, green, blue, source.getAlpha());
    }

    private int channel(double value) {
        return (int) Math.max(0, Math.min(255, Math.round(value)));
    }
}