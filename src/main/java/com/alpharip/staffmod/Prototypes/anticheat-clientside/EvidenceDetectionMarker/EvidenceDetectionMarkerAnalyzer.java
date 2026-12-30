package com.alpharip.staffmod.prototypes.anticheatclientside.evidencedetectionmarker;

/** Validates and describes a marker without assigning a cheat classification. */
public final class EvidenceDetectionMarkerAnalyzer {
    public EvidenceDetectionMarkerResult analyze(EvidenceDetectionMarkerSnapshot snapshot) {
        EvidenceDetectionMarkerValidation validation =
                new EvidenceDetectionMarkerValidator().validate(snapshot);
        if (!validation.isValid()) {
            return new EvidenceDetectionMarkerResult(validation, null);
        }

        double confidence = snapshot.getConfidence();
        boolean finite = !Double.isNaN(confidence) && !Double.isInfinite(confidence);
        boolean inRange = finite && confidence >= 0.0D && confidence <= 1.0D;
        EvidenceDetectionMarkerStatistics statistics = new EvidenceDetectionMarkerStatistics(
                snapshot.getDetector().length(),
                snapshot.getDescription().length(),
                finite,
                inRange,
                snapshot.getTimestampMillis() >= 0L);
        return new EvidenceDetectionMarkerResult(validation, statistics);
    }
}
