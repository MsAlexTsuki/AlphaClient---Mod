package com.alpharip.staffmod.chatclipboardhistory;

import java.util.List;

/** Storage boundary for clipboard-history entries. */
public interface ClipboardHistoryRepository {
    boolean add(ClipboardHistoryEntry entry);
    ClipboardHistoryEntry findById(String id);
    ClipboardHistoryEntry findNewest();
    List<ClipboardHistoryEntry> snapshot();
    boolean remove(String id);
    void clear();
    int size();
}
