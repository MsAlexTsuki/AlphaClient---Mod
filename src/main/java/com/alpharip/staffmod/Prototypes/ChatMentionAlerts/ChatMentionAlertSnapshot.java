package com.alpharip.staffmod.chatmentionalerts;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Immutable point-in-time view of settings, rules and alert history. */
public final class ChatMentionAlertSnapshot {
    private final ChatMentionAlertSettings settings;
    private final List<MentionRule> rules;
    private final List<MentionAlert> alerts;
    public ChatMentionAlertSnapshot(ChatMentionAlertSettings settings, List<MentionRule> rules, List<MentionAlert> alerts) {
        this.settings = settings;
        this.rules = Collections.unmodifiableList(new ArrayList<MentionRule>(rules));
        this.alerts = Collections.unmodifiableList(new ArrayList<MentionAlert>(alerts));
    }
    public ChatMentionAlertSettings getSettings() { return settings; }
    public List<MentionRule> getRules() { return rules; }
    public List<MentionAlert> getAlerts() { return alerts; }
}