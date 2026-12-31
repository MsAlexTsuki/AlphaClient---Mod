package com.alpharip.staffmod.prototypes.databoundaryviewer;

public enum DataStorageType {
    NONE("Not stored"), MEMORY("In memory"), LOCAL_FILE("Local file"),
    GAME_CONFIG("Game configuration"), SERVER("Server-managed"), UNKNOWN("Unknown");

    private final String label;
    DataStorageType(String label) { this.label = label; }
    public String getLabel() { return label; }
}
