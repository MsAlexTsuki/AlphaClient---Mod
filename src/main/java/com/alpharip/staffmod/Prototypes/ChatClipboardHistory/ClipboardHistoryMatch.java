package com.alpharip.staffmod.chatclipboardhistory;

/** One matching history entry and the field in which the query was found. */
public final class ClipboardHistoryMatch {
    private final ClipboardHistoryEntry entry;
    private final boolean matchedSourceLabel;

    public ClipboardHistoryMatch(ClipboardHistoryEntry entry, boolean matchedSourceLabel) {
        if (entry == null) throw new IllegalArgumentException("Entry must not be null.");
        this.entry = entry;
        this.matchedSourceLabel = matchedSourceLabel;
    }

    public ClipboardHistoryEntry getEntry() { return entry; }
    public boolean isMatchedSourceLabel() { return matchedSourceLabel; }
}
