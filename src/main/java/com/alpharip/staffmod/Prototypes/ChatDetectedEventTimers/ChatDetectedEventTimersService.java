package com.alpharip.staffmod.chatdetectedeventtimers;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Coordinates rule evaluation, timer updates, expiry and snapshots. */
public final class ChatDetectedEventTimersService {
    private final ChatEventRuleRepository rules;
    private final ChatEventTimerRepository timers;
    private final ChatEventRuleMatcher matcher;
    private ChatEventTimerSettings settings;

    public ChatDetectedEventTimersService() {
        this(new InMemoryChatEventRuleRepository(),
                new InMemoryChatEventTimerRepository(),
                new ChatEventRuleMatcher(), ChatEventTimerSettings.defaults());
    }

    public ChatDetectedEventTimersService(ChatEventRuleRepository rules,
            ChatEventTimerRepository timers, ChatEventRuleMatcher matcher,
            ChatEventTimerSettings settings) {
        if (rules == null || timers == null || matcher == null || settings == null)
            throw new IllegalArgumentException("Dependencies cannot be null");
        this.rules = rules;
        this.timers = timers;
        this.matcher = matcher;
        this.settings = settings;
    }

    public synchronized void setSettings(ChatEventTimerSettings value) {
        if (value == null) throw new IllegalArgumentException("settings cannot be null");
        settings = value;
        trimToCapacity();
    }

    public synchronized ChatEventTimerSettings getSettings() { return settings; }
    public ChatEventRuleRepository getRuleRepository() { return rules; }
    public synchronized void addRule(ChatEventRule rule) { rules.put(rule); }
    public synchronized boolean removeRule(String id) { return rules.remove(id); }
    public synchronized List<ChatEventRule> getRules() { return rules.snapshot(); }

    public synchronized void startTimer(String name, long now, long duration, String source) {
        String cleanName = requiredName(name);
        if (duration < 0L) throw new IllegalArgumentException("duration cannot be negative");
        long deadline = safeAdd(now, duration);
        String retained = settings.isRetainSourceMessage() ? source : null;
        timers.put(new ChatEventTimer(cleanName, now, duration, deadline, retained));
        trimToCapacity();
    }

    public synchronized ChatEventDetectionResult processMessage(String message, long receivedAt) {
        if (!settings.isEnabled())
            return ChatEventDetectionResult.of(ChatEventDetectionStatus.DISABLED,
                    "Chat event timers are disabled");
        if (message == null || message.trim().isEmpty()
                || message.length() > settings.getMaximumMessageLength())
            return ChatEventDetectionResult.of(ChatEventDetectionStatus.INVALID_MESSAGE,
                    "Message is empty or exceeds the configured length");

        List<ChatEventTimer> created = new ArrayList<ChatEventTimer>();
        for (ChatEventRule rule : rules.snapshot()) {
            if (!matcher.matches(rule, message)) continue;
            if (timers.snapshot().size() >= settings.getMaximumTimers()
                    && !timers.contains(rule.getName())) {
                return new ChatEventDetectionResult(
                        created.isEmpty() ? ChatEventDetectionStatus.TIMER_LIMIT_REACHED
                                : ChatEventDetectionStatus.MATCHED,
                        "Timer capacity reached; later matching rules were skipped", created);
            }
            startTimer(rule.getName(), receivedAt, rule.getDurationMillis(), message);
            ChatEventTimer timer = timers.get(rule.getName());
            if (timer != null) created.add(timer);
        }
        if (created.isEmpty())
            return ChatEventDetectionResult.of(ChatEventDetectionStatus.NO_MATCH,
                    "No enabled rule matched the message");
        return new ChatEventDetectionResult(ChatEventDetectionStatus.MATCHED,
                "Created or refreshed " + created.size() + " timer(s)", created);
    }

    public synchronized long getRemainingMillis(String name, long now) {
        ChatEventTimer timer = timers.get(name);
        return timer == null ? 0L : timer.getRemainingMillis(now);
    }

    public synchronized boolean removeTimer(String name) { return timers.remove(name); }

    public synchronized int removeExpired(long now) {
        int count = 0;
        for (ChatEventTimer timer : timers.snapshot()) {
            if (timer.isExpired(now) && timers.remove(timer.getName())) count++;
        }
        return count;
    }

    public synchronized List<ChatEventTimer> getTimers() { return timers.snapshot(); }

    public synchronized List<ChatEventTimer> getActiveTimers(long now) {
        List<ChatEventTimer> active = new ArrayList<ChatEventTimer>();
        for (ChatEventTimer timer : timers.snapshot())
            if (!timer.isExpired(now)) active.add(timer);
        return Collections.unmodifiableList(active);
    }

    public synchronized ChatEventTimerSnapshot snapshot(long now) {
        removeExpired(now);
        return new ChatEventTimerSnapshot(settings.isEnabled(), rules.snapshot(),
                timers.snapshot(), now);
    }

    private void trimToCapacity() {
        List<ChatEventTimer> current = timers.snapshot();
        for (int i = 0; current.size() > settings.getMaximumTimers(); i++)
            timers.remove(current.get(i).getName());
    }

    private static String requiredName(String value) {
        if (value == null || value.trim().isEmpty())
            throw new IllegalArgumentException("Timer name cannot be blank");
        return value.trim();
    }

    private static long safeAdd(long a, long b) {
        if (b > 0L && a > Long.MAX_VALUE - b) return Long.MAX_VALUE;
        return a + b;
    }
}
