package com.alpharip.staffmod.prototypes.rodcooldown;

public final class RodCooldownTracker {
    private final RodCooldownConfig config;
    private final RodClock clock;
    private final RodCooldownTimer timer = new RodCooldownTimer();
    private final RodCooldownHistory history;
    private int castsRecorded;

    public RodCooldownTracker(RodCooldownConfig config, RodClock clock) {
        this.config = config;
        this.clock = clock;
        this.history = new RodCooldownHistory(config.getHistoryLimit());
    }
    public boolean start(String context) {
        if (!RodCooldownValidator.isValidContext(context)) return false;
        long now = clock.now();
        timer.start(now, config.getCooldownMillis());
        castsRecorded++;
        history.add(new RodCooldownHistoryEntry(context, now, config.getCooldownMillis()));
        return true;
    }
    public void update() { timer.isActive(clock.now()); }
    public RodCooldownSnapshot snapshot() {
        long now = clock.now();
        long remaining = timer.getRemaining(now);
        return new RodCooldownSnapshot(remaining > 0L ? RodCooldownState.COOLING_DOWN : RodCooldownState.READY,
                remaining, config.getCooldownMillis(), castsRecorded);
    }
    public void reset() { timer.clear(); }
    public void clearHistory() { history.clear(); }
    public RodCooldownHistory getHistory() { return history; }
    public int getCastsRecorded() { return castsRecorded; }
}
