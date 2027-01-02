package com.alpharip.staffmod.chatmentionalerts;

/** Immutable mention rule with a stable identifier and deterministic priority. */
public final class MentionRule {
    private final String id;
    private final String token;
    private final String owner;
    private final MentionMatchMode mode;
    private final MentionAlertType alertType;
    private final int priority;
    private final boolean enabled;
    private final boolean caseSensitive;
    private final long cooldownMillis;

    public MentionRule(String id, String token, String owner, MentionMatchMode mode,
                       MentionAlertType alertType, int priority, boolean enabled,
                       boolean caseSensitive, long cooldownMillis) {
        if (id == null || id.trim().isEmpty() || token == null || token.trim().isEmpty())
            throw new IllegalArgumentException("Rule id and token are required.");
        if (mode == null || alertType == null || cooldownMillis < 0L)
            throw new IllegalArgumentException("Invalid mention rule configuration.");
        this.id = id.trim();
        this.token = token.trim();
        this.owner = owner == null ? "" : owner.trim();
        this.mode = mode;
        this.alertType = alertType;
        this.priority = priority;
        this.enabled = enabled;
        this.caseSensitive = caseSensitive;
        this.cooldownMillis = cooldownMillis;
    }
    public String getId() { return id; }
    public String getToken() { return token; }
    public String getOwner() { return owner; }
    public MentionMatchMode getMode() { return mode; }
    public MentionAlertType getAlertType() { return alertType; }
    public int getPriority() { return priority; }
    public boolean isEnabled() { return enabled; }
    public boolean isCaseSensitive() { return caseSensitive; }
    public long getCooldownMillis() { return cooldownMillis; }
    public MentionRule withEnabled(boolean value) {
        return new MentionRule(id, token, owner, mode, alertType, priority, value, caseSensitive, cooldownMillis);
    }
}