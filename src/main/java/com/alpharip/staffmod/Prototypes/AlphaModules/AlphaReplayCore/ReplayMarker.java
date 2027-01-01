package com.alpharip.staffmod.Prototypes.AlphaReplayCore;

public final class ReplayMarker {
    private final String id;
    private final long timestampMillis;
    private final String label;
    private final String description;

    public ReplayMarker(String id, long timestampMillis, String label, String description) {
        if (id == null || id.trim().isEmpty() || timestampMillis < 0L) throw new IllegalArgumentException("Invalid marker");
        this.id = id;
        this.timestampMillis = timestampMillis;
        this.label = label == null ? "" : label;
        this.description = description == null ? "" : description;
    }
    public String getId() { return id; }
    public long getTimestampMillis() { return timestampMillis; }
    public String getLabel() { return label; }
    public String getDescription() { return description; }
}
