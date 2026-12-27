package com.alpharip.staffmod.prototypes.rootcausereview;

public enum IncidentRootCause {
    HUMAN_ERROR("Human error"), PROCESS_GAP("Process gap"), CONFIGURATION("Configuration"), SOFTWARE_DEFECT("Software defect"), COMMUNICATION("Communication"), EXTERNAL_FACTOR("External factor"), UNKNOWN("Unknown");
    private final String label;
    IncidentRootCause(String label) { this.label = label; }
    public String getLabel() { return label; }
}
