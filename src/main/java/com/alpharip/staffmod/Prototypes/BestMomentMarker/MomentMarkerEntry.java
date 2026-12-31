package com.alpharip.staffmod.Prototypes.BestMomentMarker;

/** Immutable marker with a prototype-local identifier and insertion sequence. */
public final class MomentMarkerEntry {
    private final long id;
    private final long timestamp;
    private final long sequence;
    private final String label;

    public MomentMarkerEntry(long id, long timestamp, String label, long sequence) {
        this.id = id;
        this.timestamp = timestamp;
        this.label = label == null || label.trim().isEmpty()
                ? "Best moment"
                : label.trim();
        this.sequence = sequence;
    }

    public long getId() {
        return id;
    }

    public long getTimestamp() {
        return timestamp;
    }

    public String getLabel() {
        return label;
    }

    public long getSequence() {
        return sequence;
    }
}
