package com.alpharip.staffmod.accentcolorpicker;

/** Converts colors to and from #RRGGBB and #AARRGGBB notation. */
public final class AccentColorFormat {
    public String toHex(AccentColor color, boolean includeAlpha) {
        if (includeAlpha) {
            return String.format("#%02X%02X%02X%02X", color.getAlpha(),
                color.getRed(), color.getGreen(), color.getBlue());
        }
        return String.format("#%02X%02X%02X",
            color.getRed(), color.getGreen(), color.getBlue());
    }

    public AccentColor parse(String id, String name, String hex) {
        if (hex == null) { throw new IllegalArgumentException("HEX color is required."); }
        String value = hex.trim();
        if (value.startsWith("#")) { value = value.substring(1); }
        if (!value.matches("(?i)[0-9a-f]{6}|[0-9a-f]{8}")) {
            throw new IllegalArgumentException("Expected RRGGBB or AARRGGBB hexadecimal color.");
        }
        long parsed = Long.parseLong(value, 16);
        if (value.length() == 6) {
            return new AccentColor(id, name, (int) ((parsed >> 16) & 255),
                (int) ((parsed >> 8) & 255), (int) (parsed & 255), 255);
        }
        return new AccentColor(id, name, (int) ((parsed >> 16) & 255),
            (int) ((parsed >> 8) & 255), (int) (parsed & 255),
            (int) ((parsed >> 24) & 255));
    }
}