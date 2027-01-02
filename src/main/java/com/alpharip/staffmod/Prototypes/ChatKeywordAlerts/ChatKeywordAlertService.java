package com.alpharip.staffmod.chatkeywordalerts;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/** Coordinates rule evaluation, cooldowns, alert creation and bounded history. */
public final class ChatKeywordAlertService {
    private final ChatKeywordRuleRepository rules;
    private final ChatKeywordAlertHistoryRepository history;
    private final ChatKeywordMatcher matcher = new ChatKeywordMatcher();
    private final ChatKeywordCooldownTracker cooldowns = new ChatKeywordCooldownTracker();
    private final ChatKeywordAlertClock clock;
    private ChatKeywordAlertSettings settings;
    private long nextId = 1L;

    public ChatKeywordAlertService(ChatKeywordRuleRepository rules,
                                   ChatKeywordAlertHistoryRepository history,
                                   ChatKeywordAlertSettings settings) {
        this(rules, history, settings, new SystemChatKeywordAlertClock());
    }

    public ChatKeywordAlertService(ChatKeywordRuleRepository rules,
                                   ChatKeywordAlertHistoryRepository history,
                                   ChatKeywordAlertSettings settings,
                                   ChatKeywordAlertClock clock) {
        if (rules == null || history == null || clock == null
                || !new ChatKeywordAlertSettingsValidator().validate(settings).isValid()) {
            throw new IllegalArgumentException("Valid repositories, settings and clock are required.");
        }
        this.rules = rules;
        this.history = history;
        this.settings = settings;
        this.clock = clock;
        this.history.setCapacity(settings.getMaxHistoryEntries());
    }

    public synchronized ChatKeywordAlertResult process(ChatKeywordAlertRequest request) {
        if (request == null) return result(ChatKeywordAlertStatus.INVALID_INPUT, "Request is required.", null);
        if (!settings.isEnabled()) return result(ChatKeywordAlertStatus.DISABLED, "Alerts are disabled.", null);
        if (request.getMessage().length() > settings.getMaxMessageLength())
            return result(ChatKeywordAlertStatus.LIMIT_REACHED, "Message exceeds the configured length.", null);

        List<ChatKeywordRule> ordered = new ArrayList<ChatKeywordRule>(rules.snapshot());
        Collections.sort(ordered, new Comparator<ChatKeywordRule>() {
            @Override public int compare(ChatKeywordRule left, ChatKeywordRule right) {
                int priority = Integer.compare(right.getPriority(), left.getPriority());
                return priority != 0 ? priority : left.getId().compareTo(right.getId());
            }
        });

        List<ChatKeywordAlert> created = new ArrayList<ChatKeywordAlert>();
        boolean cooling = false;
        long now = clock.currentTimeMillis();
        for (ChatKeywordRule rule : ordered) {
            if (!rule.isEnabled()) continue;
            ChatKeywordMatch match = matcher.find(rule, request.getMessage());
            if (match == null) continue;
            if (cooldowns.isCoolingDown(rule.getId(), now, rule.getCooldownMillis())) {
                cooling = true;
                continue;
            }
            if (created.size() >= settings.getMaxAlertsPerMessage()) break;
            ChatKeywordAlert alert = new ChatKeywordAlert(nextId++, match, request);
            created.add(alert);
            history.add(alert);
            cooldowns.mark(rule.getId(), now);
        }
        if (!created.isEmpty()) return result(ChatKeywordAlertStatus.MATCHED, "Keyword rules matched.", created);
        return result(cooling ? ChatKeywordAlertStatus.COOLDOWN : ChatKeywordAlertStatus.NO_MATCH,
                cooling ? "Matching rules are cooling down." : "No enabled keyword rule matched.", null);
    }

    public synchronized boolean saveRule(ChatKeywordRule rule) {
        if (rule == null) return false;
        ChatKeywordRule existing = rules.find(rule.getId());
        if (existing == null && rules.snapshot().size() >= settings.getMaxRules()) return false;
        boolean saved = rules.save(rule);
        if (saved && !rule.isEnabled()) cooldowns.clear(rule.getId());
        return saved;
    }

    public synchronized boolean removeRule(String id) {
        boolean removed = rules.remove(id);
        if (removed) cooldowns.clear(id);
        return removed;
    }

    public synchronized List<ChatKeywordRule> rules() { return rules.snapshot(); }
    public synchronized List<ChatKeywordAlert> history() { return history.snapshot(); }
    public synchronized void clearHistory() { history.clear(); }
    public synchronized void clearRules() { rules.clear(); cooldowns.clear(null); }
    public synchronized ChatKeywordAlertSettings getSettings() { return settings; }
    public synchronized void setEnabled(boolean enabled) { settings = settings.withEnabled(enabled); }

    private ChatKeywordAlertResult result(ChatKeywordAlertStatus status, String message,
                                          List<ChatKeywordAlert> alerts) {
        return new ChatKeywordAlertResult(status, message, alerts);
    }
}