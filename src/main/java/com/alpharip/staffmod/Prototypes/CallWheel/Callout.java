package com.alpharip.staffmod.Prototypes.CallWheel;

/** Immutable quick-message entry displayed by the radial wheel. */
public final class Callout {
    private final String id, message;
    private final CalloutCategory category;
    private final boolean enabled;
    private final int order;
    public Callout(String id, String message, CalloutCategory category, boolean enabled, int order) {
        if (id == null || id.trim().isEmpty() || message == null || message.trim().isEmpty() || category == null || order < 0)
            throw new IllegalArgumentException("Callout fields are invalid");
        this.id = id.trim(); this.message = message.trim(); this.category = category;
        this.enabled = enabled; this.order = order;
    }
    public static Callout custom(String message) {
        if (message == null || message.trim().isEmpty()) throw new IllegalArgumentException("message is required");
        return new Callout("custom-" + Integer.toHexString(message.trim().hashCode()), message, CalloutCategory.CUSTOM, true, Integer.MAX_VALUE);
    }
    public String getId() { return id; }
    public String getMessage() { return message; }
    public CalloutCategory getCategory() { return category; }
    public boolean isEnabled() { return enabled; }
    public int getOrder() { return order; }
    public Callout withMessage(String value) { return new Callout(id, value, category, enabled, order); }
    public Callout withEnabled(boolean value) { return new Callout(id, message, category, value, order); }
    public Callout withOrder(int value) { return new Callout(id, message, category, enabled, value); }
}