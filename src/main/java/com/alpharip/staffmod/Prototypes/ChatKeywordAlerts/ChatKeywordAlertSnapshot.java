package com.alpharip.staffmod.chatkeywordalerts;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Immutable snapshot of alert settings, rules and retained alert history. */
public final class ChatKeywordAlertSnapshot {
    private final ChatKeywordAlertSettings settings;
    private final List<ChatKeywordRule> rules;
    private final List<ChatKeywordAlert> alerts;

    public ChatKeywordAlertSnapshot(ChatKeywordAlertSettings settings,
                                    List<ChatKeywordRule> rules,
                                    List<ChatKeywordAlert> alerts) {
        if (settings == null) throw new IllegalArgumentException("Settings are required.");
        this.settings = settings;
        this.rules = Collections.unmodifiableList(new ArrayList<ChatKeywordRule>(rules));
        this.alerts = Collections.unmodifiableList(new ArrayList<ChatKeywordAlert>(alerts));
    }

    public ChatKeywordAlertSettings getSettings() { return settings; }
    public List<ChatKeywordRule> getRules() { return rules; }
    public List<ChatKeywordAlert> getAlerts() { return alerts; }
}