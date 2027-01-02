package com.alpharip.staffmod.chattabs;
import java.util.*;
public interface ChatTabRuleRepository {
    boolean put(ChatTabRoutingRule r);
    boolean remove(String id);
    List<ChatTabRoutingRule> snapshot();
}
