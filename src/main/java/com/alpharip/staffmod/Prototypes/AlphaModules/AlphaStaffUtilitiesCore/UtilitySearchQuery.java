package com.alpharip.staffmod.Prototypes.AlphaStaffUtilitiesCore;

public final class UtilitySearchQuery {
    private final String text;
    private final UtilityCategory category;
    public UtilitySearchQuery(String text, UtilityCategory category) {
        this.text = text == null ? "" : text.trim().toLowerCase();
        this.category = category;
    }
    public String getText() { return text; }
    public UtilityCategory getCategory() { return category; }
}
