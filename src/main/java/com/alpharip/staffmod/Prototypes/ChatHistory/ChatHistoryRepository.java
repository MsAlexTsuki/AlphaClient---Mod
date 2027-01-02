package com.alpharip.staffmod.chathistory;

import java.util.List;

/** Storage contract for ordered chat-history entries. */
public interface ChatHistoryRepository {
    boolean add(ChatHistoryEntry entry);
    ChatHistoryEntry find(long id);
    boolean remove(long id);
    boolean replace(ChatHistoryEntry entry);
    List<ChatHistoryEntry> snapshot();
    int size();
    void clear();
}