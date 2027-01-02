package com.alpharip.staffmod.accentcolorpicker;

/** Creates derived variants without changing the source color. */
public final class AccentThemeVariantGenerator {
    public AccentColor create(AccentColor source, AccentThemeVariant variant, String id) {
        if (source == null || variant == null || id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("Source, variant and new ID are required.");
        }
        int red = source.getRed();
        int green = source.getGreen();
        int blue = source.getBlue();
        if (variant == AccentThemeVariant.LIGHTER) {
            red = lighten(red);
            green = lighten(green);
            blue = lighten(blue);
        } else if (variant == AccentThemeVariant.DARKER) {
            red = darken(red);
            green = darken(green);
            blue = darken(blue);
        } else if (variant == AccentThemeVariant.MUTED) {
            double gray = red * 0.299D + green * 0.587D + blue * 0.114D;
            red = mix(gray, red, 0.55D);
            green = mix(gray, green, 0.55D);
            blue = mix(gray, blue, 0.55D);
        }
        return new AccentColor(id, source.getName() + " "
            + variant.name().toLowerCase(), red, green, blue, source.getAlpha());
    }

    private int lighten(int value) { return mix(value, 255, 0.25D); }
    private int darken(int value) { return mix(value, 0, 0.22D); }
    private int mix(double first, double second, double amount) {
        return (int) Math.max(0, Math.min(255,
            Math.round(first + (second - first) * amount)));
    }
}