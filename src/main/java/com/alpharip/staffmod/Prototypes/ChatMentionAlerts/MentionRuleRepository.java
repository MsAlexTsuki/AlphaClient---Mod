package com.alpharip.staffmod.chatmentionalerts;

import java.util.List;

/** Storage boundary for mention rules. */
public interface MentionRuleRepository {
    boolean save(MentionRule rule);
    boolean remove(String id);
    MentionRule find(String id);
    List<MentionRule> list();
    void clear();
}