package com.alpharip.staffmod.prototypes.databoundaryviewer;

public enum DataAccessScope {
    CLIENT_ONLY("Client only"), SERVER_ONLY("Server only"),
    CLIENT_AND_SERVER("Client and server"), UNKNOWN("Unknown");

    private final String label;
    DataAccessScope(String label) { this.label = label; }
    public String getLabel() { return label; }
}
