package com.alpharip.staffmod.prototypes.blockcounterhud;

/** Immutable diagnostic summary of HUD state and the latest aggregate. */
public final class BlockCounterDiagnostics {
    private final boolean enabled;
    private final boolean visible;
    private final int total;
    private final int types;
    private final int history;

    public BlockCounterDiagnostics(
            BlockCounterSettings settings,
            BlockCounterAggregate aggregate,
            boolean visible,
            int history) {
        this.enabled = settings != null && settings.isEnabled();
        this.visible = visible;
        this.total = aggregate == null ? 0 : aggregate.getTotalItems();
        this.types = aggregate == null ? 0 : aggregate.getUniqueTypes();
        this.history = history;
    }

    public boolean isEnabled() {
        return enabled;
    }

    public boolean isVisible() {
        return visible;
    }

    public int getTotal() {
        return total;
    }

    public int getTypes() {
        return types;
    }

    public int getHistorySize() {
        return history;
    }
}
