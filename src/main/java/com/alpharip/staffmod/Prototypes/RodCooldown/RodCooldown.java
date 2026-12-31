package com.alpharip.staffmod.prototypes.rodcooldown;

public final class RodCooldown {
    private final RodCooldownConfig config;
    private final RodCooldownTracker tracker;
    private final RodCooldownGuiModel guiModel;

    public RodCooldown() {
        this(new RodCooldownConfig(), new SystemRodClock());
    }

    public RodCooldown(RodCooldownConfig config, RodClock clock) {
        if (config == null || clock == null) throw new IllegalArgumentException("config and clock are required");
        this.config = config;
        this.tracker = new RodCooldownTracker(config, clock);
        this.guiModel = new RodCooldownGuiModel(tracker, config, clock);
    }

    /** Call this when the local player successfully casts a fishing rod. */
    public boolean onRodCast(String context) {
        return tracker.start(context);
    }

    public void tick() { tracker.update(); }
    public RodCooldownConfig getConfig() { return config; }
    public RodCooldownTracker getTracker() { return tracker; }
    public RodCooldownGuiModel getGuiModel() { return guiModel; }
    public RodCooldownGui createGui() { return new RodCooldownGui(this); }
}
