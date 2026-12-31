package com.alpharip.staffmod.prototypes.anticheatclientside.evidencedetectionmarker;

/** Immutable point-in-time representation of one detection marker. */
public final class EvidenceDetectionMarkerSnapshot {
    private final String detector;
    private final String description;
    private final double confidence;
    private final long timestampMillis;

    public EvidenceDetectionMarkerSnapshot(String detector, String description,
            double confidence, long timestampMillis) {
        this.detector = detector == null ? "" : detector;
        this.description = description == null ? "" : description;
        this.confidence = confidence;
        this.timestampMillis = timestampMillis;
    }

    public String getDetector() { return detector; }
    public String getDescription() { return description; }
    public double getConfidence() { return confidence; }
    public long getTimestampMillis() { return timestampMillis; }
}
