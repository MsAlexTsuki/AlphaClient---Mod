package com.alpharip.staffmod.accentcolorpicker;

/** Pure RGB/HSV conversion and color-channel helpers. */
public final class AccentColorMath {
    public HsvColor toHsv(AccentColor color) {
        double r = color.getRed() / 255.0D;
        double g = color.getGreen() / 255.0D;
        double b = color.getBlue() / 255.0D;
        double max = Math.max(r, Math.max(g, b));
        double min = Math.min(r, Math.min(g, b));
        double delta = max - min;
        double hue = 0.0D;
        if (delta != 0.0D) {
            if (max == r) { hue = 60.0D * (((g - b) / delta) % 6.0D); }
            else if (max == g) { hue = 60.0D * (((b - r) / delta) + 2.0D); }
            else { hue = 60.0D * (((r - g) / delta) + 4.0D); }
        }
        if (hue < 0.0D) { hue += 360.0D; }
        double saturation = max == 0.0D ? 0.0D : delta / max;
        return new HsvColor(hue, saturation, max);
    }

    public AccentColor fromHsv(String id, String name, HsvColor hsv, int alpha) {
        double h = ((hsv.getHue() % 360.0D) + 360.0D) % 360.0D;
        double s = clamp(hsv.getSaturation());
        double v = clamp(hsv.getValue());
        double c = v * s;
        double x = c * (1.0D - Math.abs((h / 60.0D) % 2.0D - 1.0D));
        double m = v - c;
        double r = 0.0D, g = 0.0D, b = 0.0D;
        if (h < 60.0D) { r = c; g = x; }
        else if (h < 120.0D) { r = x; g = c; }
        else if (h < 180.0D) { g = c; b = x; }
        else if (h < 240.0D) { g = x; b = c; }
        else if (h < 300.0D) { r = x; b = c; }
        else { r = c; b = x; }
        return new AccentColor(id, name, channel(r + m), channel(g + m),
            channel(b + m), Math.max(0, Math.min(255, alpha)));
    }

    private double clamp(double value) { return Math.max(0.0D, Math.min(1.0D, value)); }
    private int channel(double value) { return (int) Math.round(clamp(value) * 255.0D); }
}