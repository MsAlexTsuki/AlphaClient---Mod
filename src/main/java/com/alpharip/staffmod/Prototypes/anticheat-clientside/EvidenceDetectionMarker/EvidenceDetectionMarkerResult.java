package com.alpharip.staffmod.prototypes.anticheatclientside.evidencedetectionmarker;

/** Immutable structural review result for one marker snapshot. */
public final class EvidenceDetectionMarkerResult {
    private final EvidenceDetectionMarkerValidation validation;
    private final EvidenceDetectionMarkerStatistics statistics;

    public EvidenceDetectionMarkerResult(EvidenceDetectionMarkerValidation validation,
            EvidenceDetectionMarkerStatistics statistics) {
        this.validation = validation;
        this.statistics = statistics;
    }

    public EvidenceDetectionMarkerValidation getValidation() { return validation; }
    public EvidenceDetectionMarkerStatistics getStatistics() { return statistics; }
    public boolean isValid() {
        return validation != null && validation.isValid() && statistics != null;
    }
}
