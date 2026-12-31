package com.alpharip.staffmod.prototypes.databoundaryviewer;

/** Describes how strongly a data-boundary record is supported by evidence. */
public enum DataBoundaryEvidence {
    VERIFIED("Verified"), DECLARED("Declared"), ILLUSTRATIVE("Illustrative example"),
    UNKNOWN("Unverified");

    private final String label;
    DataBoundaryEvidence(String label) { this.label = label; }
    public String getLabel() { return label; }
}
