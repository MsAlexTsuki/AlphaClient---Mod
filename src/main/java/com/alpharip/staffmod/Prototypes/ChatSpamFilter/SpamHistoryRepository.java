package com.alpharip.staffmod.chatspamfilter;

import java.util.List;

public interface SpamHistoryRepository {
    void add(SpamHistoryEntry entry);
    List<SpamHistoryEntry> snapshot();
    void clear();
    int size();
}