package com.alpharip.staffmod.prototypes.anticheatclientside.evidencedetectionmarker;

/** Descriptive marker measurements; these are not detection scores. */
public final class EvidenceDetectionMarkerStatistics {
    private final int detectorLabelLength;
    private final int descriptionLength;
    private final boolean confidenceFinite;
    private final boolean confidenceWithinUnitInterval;
    private final boolean timestampNonNegative;

    public EvidenceDetectionMarkerStatistics(int detectorLabelLength, int descriptionLength,
            boolean confidenceFinite, boolean confidenceWithinUnitInterval, boolean timestampNonNegative) {
        this.detectorLabelLength = detectorLabelLength;
        this.descriptionLength = descriptionLength;
        this.confidenceFinite = confidenceFinite;
        this.confidenceWithinUnitInterval = confidenceWithinUnitInterval;
        this.timestampNonNegative = timestampNonNegative;
    }

    public int getDetectorLabelLength() { return detectorLabelLength; }
    public int getDescriptionLength() { return descriptionLength; }
    public boolean isConfidenceFinite() { return confidenceFinite; }
    public boolean isConfidenceWithinUnitInterval() { return confidenceWithinUnitInterval; }
    public boolean isTimestampNonNegative() { return timestampNonNegative; }
}
