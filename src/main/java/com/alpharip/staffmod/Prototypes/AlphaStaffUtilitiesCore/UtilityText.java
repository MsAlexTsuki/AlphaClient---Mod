package com.alpharip.staffmod.Prototypes.AlphaStaffUtilitiesCore;

final class UtilityText {
    private UtilityText() { }
    static String require(String value, String field) {
        if (value == null || value.trim().isEmpty()) throw new IllegalArgumentException(field + " is required");
        return value.trim();
    }
}
