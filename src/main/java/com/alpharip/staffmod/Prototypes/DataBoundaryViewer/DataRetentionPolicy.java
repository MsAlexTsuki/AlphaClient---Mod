package com.alpharip.staffmod.prototypes.databoundaryviewer;

public enum DataRetentionPolicy {
    SESSION_ONLY("Current session"), UNTIL_CLEARED("Until manually cleared"),
    CONFIGURATION_LIFETIME("While configuration exists"),
    SERVER_MANAGED("Server-managed retention"), UNKNOWN("Unknown");

    private final String label;
    DataRetentionPolicy(String label) { this.label = label; }
    public String getLabel() { return label; }
}
