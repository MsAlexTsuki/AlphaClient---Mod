package com.alpharip.staffmod.Prototypes.BurnoutRiskIndicator;

/** Inclusive time interval used for one assessment. */
public final class AssessmentPeriod {
    private final long start;
    private final long end;

    public AssessmentPeriod(long start, long end) {
        if (start < 0L || end < start) throw new IllegalArgumentException("Invalid assessment period.");
        this.start = start;
        this.end = end;
    }

    public long getStart() { return start; }
    public long getEnd() { return end; }
}
