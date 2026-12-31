package com.alpharip.staffmod.prototypes.databoundaryviewer;

public enum DataBoundaryCategory {
    ACCOUNT("Account"), GAMEPLAY("Gameplay"), STAFF("Staff"), COSMETIC("Cosmetic"),
    CONFIGURATION("Configuration"), DIAGNOSTIC("Diagnostic"), OTHER("Other");

    private final String label;
    DataBoundaryCategory(String label) { this.label = label; }
    public String getLabel() { return label; }
}
