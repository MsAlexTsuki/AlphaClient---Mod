package com.alpharip.staffmod.accentcolorpicker;

public final class AccentColorValidator {
    public String validate(AccentColor color, int maximumNameLength) {
        if (color == null) { return "Color is required."; }
        if (color.getId() == null || color.getId().trim().isEmpty()
                || color.getId().length() > 128) { return "Color ID is invalid."; }
        if (color.getName() == null || color.getName().trim().isEmpty()
                || color.getName().length() > maximumNameLength) {
            return "Color name is invalid.";
        }
        if (!channel(color.getRed()) || !channel(color.getGreen())
                || !channel(color.getBlue()) || !channel(color.getAlpha())) {
            return "Color channels must be between 0 and 255.";
        }
        return null;
    }

    private boolean channel(int value) { return value >= 0 && value <= 255; }
}