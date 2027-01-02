package com.alpharip.staffmod.chattimerhud;
/** Immutable display configuration. It does not own or mutate timer lifecycles. */
public final class ChatTimerHudConfig {
    private final boolean enabled;
    private final int maxVisibleTimers;
    private final long warningThresholdMillis;
    private final boolean showExpired;
    private final ChatTimerHudSortOrder sortOrder;
    private final ChatTimerHudStyle style;
    public ChatTimerHudConfig(boolean enabled, int maxVisibleTimers,
            long warningThresholdMillis, boolean showExpired,
            ChatTimerHudSortOrder sortOrder, ChatTimerHudStyle style) {
        if (maxVisibleTimers < 1 || maxVisibleTimers > 100
                || warningThresholdMillis < 0L || sortOrder == null || style == null) {
            throw new IllegalArgumentException("Invalid HUD configuration");
        }
        this.enabled = enabled;
        this.maxVisibleTimers = maxVisibleTimers;
        this.warningThresholdMillis = warningThresholdMillis;
        this.showExpired = showExpired;
        this.sortOrder = sortOrder;
        this.style = style;
    }
    public static ChatTimerHudConfig defaults() {
        return new ChatTimerHudConfig(true, 5, 10000L, false,
                ChatTimerHudSortOrder.REMAINING_TIME, ChatTimerHudStyle.defaults());
    }
    public boolean isEnabled() { return enabled; }
    public int getMaxVisibleTimers() { return maxVisibleTimers; }
    public long getWarningThresholdMillis() { return warningThresholdMillis; }
    public boolean isShowExpired() { return showExpired; }
    public ChatTimerHudSortOrder getSortOrder() { return sortOrder; }
    public ChatTimerHudStyle getStyle() { return style; }
    public ChatTimerHudConfig withEnabled(boolean value) {
        return new ChatTimerHudConfig(value, maxVisibleTimers, warningThresholdMillis,
                showExpired, sortOrder, style);
    }
    public ChatTimerHudConfig withSortOrder(ChatTimerHudSortOrder value) {
        return new ChatTimerHudConfig(enabled, maxVisibleTimers, warningThresholdMillis,
                showExpired, value, style);
    }
}
