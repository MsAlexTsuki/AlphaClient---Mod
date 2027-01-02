package com.alpharip.staffmod.chatkeywordalerts;

import java.util.List;

/** Storage contract for keyword rules. */
public interface ChatKeywordRuleRepository {
    boolean save(ChatKeywordRule rule);
    ChatKeywordRule find(String id);
    boolean remove(String id);
    List<ChatKeywordRule> snapshot();
    void clear();
}