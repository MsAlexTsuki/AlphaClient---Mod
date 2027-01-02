package com.alpharip.staffmod.chatkeywordalerts;

/** Immutable keyword rule with matching, priority and cooldown configuration. */
public final class ChatKeywordRule {
    private final String id;
    private final String keyword;
    private final ChatKeywordMatchMode matchMode;
    private final boolean caseSensitive;
    private final boolean enabled;
    private final int priority;
    private final long cooldownMillis;
    private final ChatKeywordAlertAction action;

    public ChatKeywordRule(String id, String keyword, ChatKeywordMatchMode matchMode,
                           boolean caseSensitive, boolean enabled, int priority,
                           long cooldownMillis, ChatKeywordAlertAction action) {
        this.id = requireText(id, "Rule ID");
        this.keyword = requireText(keyword, "Keyword");
        if (matchMode == null || action == null) {
            throw new IllegalArgumentException("Match mode and action are required.");
        }
        if (cooldownMillis < 0L) {
            throw new IllegalArgumentException("Cooldown must not be negative.");
        }
        this.matchMode = matchMode;
        this.caseSensitive = caseSensitive;
        this.enabled = enabled;
        this.priority = priority;
        this.cooldownMillis = cooldownMillis;
        this.action = action;
    }

    private static String requireText(String value, String label) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(label + " must not be blank.");
        }
        return value.trim();
    }

    public String getId() { return id; }
    public String getKeyword() { return keyword; }
    public ChatKeywordMatchMode getMatchMode() { return matchMode; }
    public boolean isCaseSensitive() { return caseSensitive; }
    public boolean isEnabled() { return enabled; }
    public int getPriority() { return priority; }
    public long getCooldownMillis() { return cooldownMillis; }
    public ChatKeywordAlertAction getAction() { return action; }

    public ChatKeywordRule withEnabled(boolean value) {
        return new ChatKeywordRule(id, keyword, matchMode, caseSensitive,
                value, priority, cooldownMillis, action);
    }
}