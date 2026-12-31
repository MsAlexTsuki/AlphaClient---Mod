package com.alpharip.staffmod.prototypes.rootcausereview;

public enum IncidentSeverity {
    LOW("Low"), MEDIUM("Medium"), HIGH("High"), CRITICAL("Critical");
    private final String label;
    IncidentSeverity(String label) { this.label = label; }
    public String getLabel() { return label; }
}
