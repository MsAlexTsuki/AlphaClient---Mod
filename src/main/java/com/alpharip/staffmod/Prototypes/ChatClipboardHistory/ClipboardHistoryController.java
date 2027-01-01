package com.alpharip.staffmod.chatclipboardhistory;

import java.util.List;

/** UI-neutral list navigation and selection state for a future history screen. */
public final class ClipboardHistoryController {
    private List<ClipboardHistoryEntry> entries;
    private int selectedIndex;

    public ClipboardHistoryController() {
        this.entries = java.util.Collections.emptyList();
        this.selectedIndex = -1;
    }

    public synchronized void setEntries(List<ClipboardHistoryEntry> entries) {
        this.entries = entries == null
            ? java.util.Collections.<ClipboardHistoryEntry>emptyList()
            : new java.util.ArrayList<ClipboardHistoryEntry>(entries);
        selectedIndex = this.entries.isEmpty() ? -1 : 0;
    }

    public synchronized ClipboardHistorySelection select(int index) {
        if (index < 0 || index >= entries.size()) return new ClipboardHistorySelection(null);
        selectedIndex = index;
        return new ClipboardHistorySelection(entries.get(index));
    }

    public synchronized ClipboardHistorySelection move(int offset) {
        if (entries.isEmpty()) return new ClipboardHistorySelection(null);
        int next = selectedIndex < 0 ? 0 : selectedIndex + offset;
        next = ((next % entries.size()) + entries.size()) % entries.size();
        selectedIndex = next;
        return new ClipboardHistorySelection(entries.get(selectedIndex));
    }

    public synchronized ClipboardHistorySelection getSelection() {
        return selectedIndex < 0 || selectedIndex >= entries.size()
            ? new ClipboardHistorySelection(null)
            : new ClipboardHistorySelection(entries.get(selectedIndex));
    }

    public synchronized int getSelectedIndex() { return selectedIndex; }
}
