package com.alpharip.staffmod.Prototypes.BreadcrumbPathRecorder;

/** One immutable, sequenced and timestamped position sample. */
public final class BreadcrumbPoint {
    private final int sequence;
    private final BreadcrumbPosition position;
    private final long capturedAtMillis;
    public BreadcrumbPoint(int sequence, BreadcrumbPosition position, long capturedAtMillis) {
        if (sequence < 0 || position == null || capturedAtMillis < 0L) throw new IllegalArgumentException("Invalid breadcrumb point.");
        this.sequence = sequence; this.position = position; this.capturedAtMillis = capturedAtMillis;
    }
    public int getSequence() { return sequence; }
    public BreadcrumbPosition getPosition() { return position; }
    public long getCapturedAtMillis() { return capturedAtMillis; }
}
