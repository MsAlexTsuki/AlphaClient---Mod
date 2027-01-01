package com.alpharip.staffmod.chatdetectedeventtimers;

import java.util.List;

/** Ordered rule-storage contract. */
public interface ChatEventRuleRepository {
    void put(ChatEventRule rule);
    ChatEventRule get(String id);
    boolean remove(String id);
    List<ChatEventRule> snapshot();
}
