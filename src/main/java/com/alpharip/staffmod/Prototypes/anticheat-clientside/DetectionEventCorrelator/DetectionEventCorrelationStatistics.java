package com.alpharip.staffmod.prototypes.anticheatclientside.detectioneventcorrelator;

/** Descriptive counts for opaque event-reference strings. */
public final class DetectionEventCorrelationStatistics {
    private final int entryCount;
    private final int distinctReferenceCount;
    private final int duplicateOccurrenceCount;
    private final int emptyReferenceCount;

    public DetectionEventCorrelationStatistics(int entryCount, int distinctReferenceCount,
            int duplicateOccurrenceCount, int emptyReferenceCount) {
        this.entryCount = entryCount;
        this.distinctReferenceCount = distinctReferenceCount;
        this.duplicateOccurrenceCount = duplicateOccurrenceCount;
        this.emptyReferenceCount = emptyReferenceCount;
    }

    public int getEntryCount() { return entryCount; }
    public int getDistinctReferenceCount() { return distinctReferenceCount; }
    public int getDuplicateOccurrenceCount() { return duplicateOccurrenceCount; }
    public int getEmptyReferenceCount() { return emptyReferenceCount; }
}
