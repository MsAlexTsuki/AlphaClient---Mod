package com.alpharip.staffmod.prototypes.databoundaryviewer;

public enum DataSensitivity {
    PUBLIC("Public"), PERSONAL("Personal"), STAFF_ONLY("Staff only"),
    SENSITIVE("Sensitive"), UNKNOWN("Unknown");

    private final String label;
    DataSensitivity(String label) { this.label = label; }
    public String getLabel() { return label; }
}
