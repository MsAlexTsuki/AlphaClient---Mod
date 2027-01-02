package com.alpharip.staffmod.chatfilter;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Immutable view of current filter settings, rules and groups. */
public final class ChatFilterSnapshot {
    private final ChatFilterSettings settings;
    private final List<ChatFilterRule> rules;
    private final List<ChatFilterGroup> groups;

    public ChatFilterSnapshot(ChatFilterSettings settings, List<ChatFilterRule> rules,
                              List<ChatFilterGroup> groups) {
        this.settings = settings;
        this.rules = Collections.unmodifiableList(new ArrayList<ChatFilterRule>(rules));
        this.groups = Collections.unmodifiableList(new ArrayList<ChatFilterGroup>(groups));
    }

    public ChatFilterSettings getSettings() { return settings; }
    public List<ChatFilterRule> getRules() { return rules; }
    public List<ChatFilterGroup> getGroups() { return groups; }
    public int getRuleCount() { return rules.size(); }
    public int getGroupCount() { return groups.size(); }
}
