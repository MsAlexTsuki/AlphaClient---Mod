package com.alpharip.staffmod.prototypes.databoundaryviewer;

public enum DataBoundarySortOrder {
    NAME("Name"), CATEGORY("Category"), STORAGE("Storage"), SYNC("Sync");

    private final String label;
    DataBoundarySortOrder(String label) { this.label = label; }
    public String getLabel() { return label; }
}
