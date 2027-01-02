package com.alpharip.staffmod.chatsearch;

import java.util.List;

public interface ChatSearchRepository {
    boolean add(ChatSearchEntry entry);
    boolean remove(long id);
    void clear();
    List<ChatSearchEntry> snapshot();
    int size();
}