package com.alpharip.staffmod.chatspamfilter;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class SpamSnapshot {
    private final SpamSettings settings;
    private final List<SpamRule> rules;
    private final List<SpamHistoryEntry> history;
    private final SpamStatistics statistics;

    public SpamSnapshot(SpamSettings settings, List<SpamRule> rules, List<SpamHistoryEntry> history, SpamStatistics statistics) {
        this.settings = settings;
        this.rules = Collections.unmodifiableList(new ArrayList<SpamRule>(rules));
        this.history = Collections.unmodifiableList(new ArrayList<SpamHistoryEntry>(history));
        this.statistics = statistics;
    }

    public SpamSettings getSettings() { return settings; }
    public List<SpamRule> getRules() { return rules; }
    public List<SpamHistoryEntry> getHistory() { return history; }
    public SpamStatistics getStatistics() { return statistics; }
}