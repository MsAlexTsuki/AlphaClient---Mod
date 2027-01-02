package com.alpharip.staffmod.chatevidencesnippetcutter;

import java.util.Objects;

/** Immutable chat line captured from an explicitly supplied caller input. */
public final class EvidenceLine {
    private final long sequence;
    private final String text;
    private final String sourceLabel;
    private final long timestampMillis;

    public EvidenceLine(long sequence, String text, String sourceLabel, long timestampMillis) {
        if (sequence < 1L) throw new IllegalArgumentException("sequence must be positive");
        if (text == null) throw new IllegalArgumentException("text cannot be null");
        if (timestampMillis < 0L) throw new IllegalArgumentException("timestamp cannot be negative");
        this.sequence = sequence;
        this.text = text;
        this.sourceLabel = sourceLabel == null ? "" : sourceLabel;
        this.timestampMillis = timestampMillis;
    }

    public long getSequence() { return sequence; }
    public String getText() { return text; }
    public String getSourceLabel() { return sourceLabel; }
    public long getTimestampMillis() { return timestampMillis; }

    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof EvidenceLine)) return false;
        EvidenceLine line = (EvidenceLine) other;
        return sequence == line.sequence && timestampMillis == line.timestampMillis
                && text.equals(line.text) && sourceLabel.equals(line.sourceLabel);
    }

    @Override
    public int hashCode() {
        return Objects.hash(sequence, text, sourceLabel, timestampMillis);
    }
}
