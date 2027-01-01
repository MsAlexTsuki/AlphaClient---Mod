package com.alpharip.staffmod.chatclipboardhistory;

import java.util.Objects;

/** Immutable record of text explicitly submitted to the clipboard-history service. */
public final class ClipboardHistoryEntry {
    private final String id;
    private final String text;
    private final String sourceLabel;
    private final long capturedAtMillis;

    public ClipboardHistoryEntry(String id, String text, String sourceLabel,
                                 long capturedAtMillis) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("Entry ID must not be blank.");
        }
        if (text == null || text.isEmpty()) {
            throw new IllegalArgumentException("Entry text must not be empty.");
        }
        if (capturedAtMillis < 0L) {
            throw new IllegalArgumentException("Capture timestamp must not be negative.");
        }
        this.id = id;
        this.text = text;
        this.sourceLabel = sourceLabel == null ? "" : sourceLabel;
        this.capturedAtMillis = capturedAtMillis;
    }

    public String getId() { return id; }
    public String getText() { return text; }
    public String getSourceLabel() { return sourceLabel; }
    public long getCapturedAtMillis() { return capturedAtMillis; }

    @Override
    public boolean equals(Object other) {
        if (this == other) return true;
        if (!(other instanceof ClipboardHistoryEntry)) return false;
        ClipboardHistoryEntry that = (ClipboardHistoryEntry) other;
        return capturedAtMillis == that.capturedAtMillis
            && id.equals(that.id) && text.equals(that.text)
            && sourceLabel.equals(that.sourceLabel);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, text, sourceLabel, capturedAtMillis);
    }
}
