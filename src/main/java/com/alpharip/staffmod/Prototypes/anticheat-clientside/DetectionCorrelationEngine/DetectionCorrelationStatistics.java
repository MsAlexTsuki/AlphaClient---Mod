package com.alpharip.staffmod.prototypes.anticheatclientside.detectioncorrelationengine;

/** Descriptive counts; these are not detection-accuracy measurements. */
public final class DetectionCorrelationStatistics {
    private final int groupCount;
    private final int signalCount;
    private final int uniqueLabelCount;
    private final int repeatedLabelCount;
    private final int largestGroupSize;

    public DetectionCorrelationStatistics(int groupCount, int signalCount,
            int uniqueLabelCount, int repeatedLabelCount, int largestGroupSize) {
        this.groupCount = groupCount;
        this.signalCount = signalCount;
        this.uniqueLabelCount = uniqueLabelCount;
        this.repeatedLabelCount = repeatedLabelCount;
        this.largestGroupSize = largestGroupSize;
    }

    public int getGroupCount() { return groupCount; }
    public int getSignalCount() { return signalCount; }
    public int getUniqueLabelCount() { return uniqueLabelCount; }
    public int getRepeatedLabelCount() { return repeatedLabelCount; }
    public int getLargestGroupSize() { return largestGroupSize; }
}
