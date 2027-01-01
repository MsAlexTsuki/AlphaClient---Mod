package com.alpharip.staffmod.chatclipboardhistory;

/** Explicit selection result; it does not write anything to the system clipboard. */
public final class ClipboardHistorySelection {
    private final ClipboardHistoryEntry entry;
    private final boolean found;

    public ClipboardHistorySelection(ClipboardHistoryEntry entry) {
        this.entry = entry;
        this.found = entry != null;
    }

    public boolean isFound() { return found; }
    public ClipboardHistoryEntry getEntry() { return entry; }
    public String getText() { return found ? entry.getText() : ""; }
}
