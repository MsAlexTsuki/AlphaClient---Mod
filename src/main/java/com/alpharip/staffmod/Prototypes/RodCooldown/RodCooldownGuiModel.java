package com.alpharip.staffmod.prototypes.rodcooldown;

public final class RodCooldownGuiModel {
    private final RodCooldownTracker tracker;
    private final RodCooldownConfig config;
    private final RodClock clock;
    private final RodCooldownHudModel hudModel;
    public RodCooldownGuiModel(RodCooldownTracker tracker, RodCooldownConfig config, RodClock clock) {
        this.tracker = tracker;
        this.config = config;
        this.clock = clock;
        this.hudModel = new RodCooldownHudModel(config, new RodCooldownHudPosition());
    }
    public RodCooldownSnapshot snapshot() { return tracker.snapshot(); }
    public RodCooldownHudModel getHudModel() { return hudModel; }
    public int getHistorySize() { return tracker.getHistory().size(); }
    public String getLatestContext() {
        if (tracker.getHistory().size() == 0) return "No casts recorded";
        return tracker.getHistory().getEntries().get(0).getContext();
    }
    public long getConfiguredCooldown() { return config.getCooldownMillis(); }
    public long now() { return clock.now(); }
}
