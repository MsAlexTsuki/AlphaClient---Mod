package com.alpharip.staffmod.prototypes.blockcounterhud;

/** Immutable diagnostic view of HUD enablement, visibility and aggregate counts. */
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
            int historySize) {
        enabled = settings != null && settings.isEnabled();
        this.visible = visible;
        total = aggregate == null ? 0 : aggregate.getTotalItems();
        types = aggregate == null ? 0 : aggregate.getUniqueTypes();
        history = Math.max(0, historySize);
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
