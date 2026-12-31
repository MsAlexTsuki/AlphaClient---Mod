package com.alpharip.staffmod.prototypes.databoundaryviewer;

public enum DataSyncDirection {
    NONE("No sync"), UPLOAD("Client to server"), DOWNLOAD("Server to client"),
    BIDIRECTIONAL("Two-way sync"), UNKNOWN("Unknown");

    private final String label;
    DataSyncDirection(String label) { this.label = label; }
    public String getLabel() { return label; }
}
