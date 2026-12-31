package com.alpharip.staffmod.Prototypes.StaffQuietHours;

/** Immutable result returned by the quiet-hours notification policy. */
public final class QuietHoursDecision {
    public enum Action { DELIVER, SUPPRESS }
    private final Action action;
    private final String reason;

    public QuietHoursDecision(Action action, String reason) {
        if (action == null) throw new IllegalArgumentException("action");
        this.action = action;
        this.reason = reason == null ? "" : reason;
    }
    public Action getAction() { return action; }
    public String getReason() { return reason; }
    public boolean shouldDeliver() { return action == Action.DELIVER; }
}
