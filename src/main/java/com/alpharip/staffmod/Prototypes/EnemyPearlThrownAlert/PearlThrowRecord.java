package com.alpharip.staffmod.prototypes.enemypearlthrownalert;

public final class PearlThrowRecord {
    private final PearlThrowDetection detection;
    private final PearlLandingEstimate estimate;
    public PearlThrowRecord(PearlThrowDetection detection, PearlLandingEstimate estimate) {
        this.detection = detection; this.estimate = estimate;
    }
    public PearlThrowDetection getDetection() { return detection; }
    public PearlLandingEstimate getEstimate() { return estimate; }
}
