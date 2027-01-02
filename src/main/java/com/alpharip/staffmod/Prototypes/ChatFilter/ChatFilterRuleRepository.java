package com.alpharip.staffmod.chatfilter;

import java.util.List;

/** Storage boundary for filter rules. */
public interface ChatFilterRuleRepository {
    boolean addOrReplace(ChatFilterRule rule);
    ChatFilterRule find(String id);
    boolean remove(String id);
    List<ChatFilterRule> snapshot();
    int size();
    void clear();
}
