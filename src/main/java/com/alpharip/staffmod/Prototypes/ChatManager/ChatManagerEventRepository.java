package com.alpharip.staffmod.chatmanager;

import java.util.List;

/** Storage boundary for manager execution events. */
public interface ChatManagerEventRepository {
    void add(ChatManagerEvent event);
    List<ChatManagerEvent> snapshot();
    void setCapacity(int capacity);
    void clear();
}