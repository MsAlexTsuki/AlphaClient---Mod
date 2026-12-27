package com.alpharip.staffmod.prototypes.rootcausereview;

public enum IncidentStatus {
    OPEN("Open"), INVESTIGATING("Investigating"), ACTION_REQUIRED("Action required"), RESOLVED("Resolved"), CLOSED("Closed");
    private final String label;
    IncidentStatus(String label) { this.label = label; }
    public String getLabel() { return label; }
}
