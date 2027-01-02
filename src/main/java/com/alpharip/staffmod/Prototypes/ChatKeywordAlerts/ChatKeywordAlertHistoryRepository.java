package com.alpharip.staffmod.chatkeywordalerts;

import java.util.List;

/** Storage contract for bounded alert history. */
public interface ChatKeywordAlertHistoryRepository {
    void add(ChatKeywordAlert alert);
    List<ChatKeywordAlert> snapshot();
    void setCapacity(int capacity);
    void clear();
}