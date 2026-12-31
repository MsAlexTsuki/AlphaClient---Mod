package com.alpharip.staffmod.blockguide;

/** Centralized, locale-independent labels used by the overlay and settings preview. */
public final class BlockGuideFormatter {
    private BlockGuideFormatter() { }
    public static String hardness(float value) {
        if (Float.isNaN(value)) return "Unknown";
        if (value < 0.0F) return "Unbreakable";
        return String.format(java.util.Locale.ROOT, "%.2f", value);
    }
    public static String harvestLevel(int level) {
        if (level < 0) return "Not specified";
        if (level == 0) return "Wood / Gold";
        if (level == 1) return "Stone";
        if (level == 2) return "Iron";
        if (level == 3) return "Diamond";
        return "Level " + level;
    }
    public static String harvestTool(String tool) {
        return tool == null || tool.trim().isEmpty() ? "No required tool" : tool;
    }
}
