package com.alpharip.staffmod.prototypes.anticheatclientside.evidencedetectionmarker;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Stores the latest detection marker supplied by an existing detector.
 * This class does not run a detector or establish that a player cheated.
 */
public final class EvidenceDetectionMarker {
    private String detector = "";
    private String description = "";
    private double confidence;
    private long timestampMillis;

    public synchronized void setDetection(String detector, String description,
            double confidence, long timestampMillis) {
        this.detector = detector == null ? "" : detector;
        this.description = description == null ? "" : description;
        this.confidence = Math.max(0.0, Math.min(1.0, confidence));
        this.timestampMillis = timestampMillis;
    }

    public synchronized String getDetector() { return detector; }
    public synchronized String getDescription() { return description; }
    public synchronized double getConfidence() { return confidence; }
    public synchronized long getTimestampMillis() { return timestampMillis; }

    /** Returns an immutable point-in-time copy of the current marker. */
    public synchronized EvidenceDetectionMarkerSnapshot snapshot() {
        return new EvidenceDetectionMarkerSnapshot(detector, description, confidence, timestampMillis);
    }

    /** Reviews the current marker without changing it or issuing a cheat verdict. */
    public synchronized EvidenceDetectionMarkerResult analyze() {
        return new EvidenceDetectionMarkerService().analyze(snapshot());
    }
}
