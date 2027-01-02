package com.alpharip.staffmod.chatfilter;

/** Immutable rule describing a pattern, matching strategy and resulting action. */
public final class ChatFilterRule {
    private final String id;
    private final String groupId;
    private final String pattern;
    private final ChatFilterMatchMode matchMode;
    private final ChatFilterAction action;
    private final String replacement;
    private final int priority;
    private final boolean enabled;
    private final boolean caseSensitive;

    public ChatFilterRule(String id, String groupId, String pattern,
                          ChatFilterMatchMode matchMode, ChatFilterAction action,
                          String replacement, int priority, boolean enabled,
                          boolean caseSensitive) {
        this.id = requireText(id, "Rule ID");
        this.groupId = groupId == null ? "" : groupId.trim();
        this.pattern = requireText(pattern, "Pattern");
        if (matchMode == null || action == null) {
            throw new IllegalArgumentException("Match mode and action are required.");
        }
        this.matchMode = matchMode;
        this.action = action;
        this.replacement = replacement == null ? "" : replacement;
        this.priority = priority;
        this.enabled = enabled;
        this.caseSensitive = caseSensitive;
        if (action == ChatFilterAction.REPLACE && this.replacement.isEmpty()) {
            throw new IllegalArgumentException("Replacement text is required for REPLACE rules.");
        }
    }

    private static String requireText(String value, String label) {
        if (value == null || value.trim().isEmpty()) {
            throw new IllegalArgumentException(label + " must not be blank.");
        }
        return value.trim();
    }

    public String getId() { return id; }
    public String getGroupId() { return groupId; }
    public String getPattern() { return pattern; }
    public ChatFilterMatchMode getMatchMode() { return matchMode; }
    public ChatFilterAction getAction() { return action; }
    public String getReplacement() { return replacement; }
    public int getPriority() { return priority; }
    public boolean isEnabled() { return enabled; }
    public boolean isCaseSensitive() { return caseSensitive; }

    public ChatFilterRule withEnabled(boolean value) {
        return new ChatFilterRule(id, groupId, pattern, matchMode, action,
                replacement, priority, value, caseSensitive);
    }
}
