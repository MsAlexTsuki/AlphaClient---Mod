package com.alpharip.staffmod.prototypes.blockcounterhud;
public final class BlockCounterDiagnostics {
    private final boolean enabled, visible;
    private final int total, types, history;
    public BlockCounterDiagnostics(BlockCounterSettings s, BlockCounterAggregate a, boolean visible, int history) {
        enabled=s!=null&&s.isEnabled();
        this.visible=visible;
        total=a==null?0:a.getTotalItems();
        types=a==null?0:a.getUniqueTypes();
        this.history=history;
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
