package com.alpharip.staffmod.chatspamfilter;

import java.util.List;

public interface SpamRuleRepository {
    void save(SpamRule rule);
    SpamRule get(SpamCategory category);
    boolean remove(SpamCategory category);
    List<SpamRule> snapshot();
}