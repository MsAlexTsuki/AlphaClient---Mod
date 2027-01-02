package com.alpharip.staffmod.chatfilter;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Synchronized insertion-ordered process-local group repository. */
public final class InMemoryChatFilterGroupRepository implements ChatFilterGroupRepository {
    private final Map<String, ChatFilterGroup> groups = new LinkedHashMap<String, ChatFilterGroup>();

    public synchronized boolean addOrReplace(ChatFilterGroup group) {
        if (group == null) return false;
        groups.put(group.getId(), group);
        return true;
    }

    public synchronized ChatFilterGroup find(String id) {
        return id == null ? null : groups.get(id);
    }

    public synchronized boolean remove(String id) {
        return id != null && groups.remove(id) != null;
    }

    public synchronized List<ChatFilterGroup> snapshot() {
        return Collections.unmodifiableList(new ArrayList<ChatFilterGroup>(groups.values()));
    }
}
