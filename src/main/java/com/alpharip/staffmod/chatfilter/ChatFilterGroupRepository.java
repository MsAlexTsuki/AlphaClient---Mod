package com.alpharip.staffmod.chatfilter;

import java.util.List;

/** Storage boundary for named filter groups. */
public interface ChatFilterGroupRepository {
    boolean addOrReplace(ChatFilterGroup group);
    ChatFilterGroup find(String id);
    boolean remove(String id);
    List<ChatFilterGroup> snapshot();
}
