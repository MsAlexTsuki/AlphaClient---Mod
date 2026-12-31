package com.alpharip.staffmod.prototypes.blockcounterhud;
public final class BlockCounterSettingsBuilder {
    private boolean enabled=true, hide=true, zero, icon, breakdown=true, alerts;
    private int x=6, y=6, lines=8, refresh=10, threshold;
    private BlockCounterPosition position=BlockCounterPosition.TOP_LEFT;
    private BlockCounterDisplayMode mode=BlockCounterDisplayMode.TOTAL_AND_TYPES;
    private BlockCounterSortMode sort=BlockCounterSortMode.COUNT_DESCENDING;
    private BlockCounterColor color=BlockCounterColor.white();
    private BlockCounterFilter filter=BlockCounterFilter.defaults();
    public BlockCounterSettingsBuilder enabled(boolean v) {
        enabled=v;
        return this;
    }
    public BlockCounterSettingsBuilder hideInDebug(boolean v) {
        hide=v;
        return this;
    }
    public BlockCounterSettingsBuilder showZero(boolean v) {
        zero=v;
        return this;
    }
    public BlockCounterSettingsBuilder showIcon(boolean v) {
        icon=v;
        return this;
    }
    public BlockCounterSettingsBuilder showBreakdown(boolean v) {
        breakdown=v;
        return this;
    }
    public BlockCounterSettingsBuilder showAlerts(boolean v) {
        alerts=v;
        return this;
    }
    public BlockCounterSettingsBuilder position(BlockCounterPosition v) {
        position=v;
        return this;
    }
    public BlockCounterSettingsBuilder coordinates(int a, int b) {
        x=a;
        y=b;
        return this;
    }
    public BlockCounterSettingsBuilder maxLines(int v) {
        lines=v;
        return this;
    }
    public BlockCounterSettingsBuilder refreshTicks(int v) {
        refresh=v;
        return this;
    }
    public BlockCounterSettingsBuilder warningThreshold(int v) {
        threshold=v;
        return this;
    }
    public BlockCounterSettingsBuilder mode(BlockCounterDisplayMode v) {
        mode=v;
        return this;
    }
    public BlockCounterSettingsBuilder sort(BlockCounterSortMode v) {
        sort=v;
        return this;
    }
    public BlockCounterSettingsBuilder color(BlockCounterColor v) {
        color=v;
        return this;
    }
    public BlockCounterSettingsBuilder filter(BlockCounterFilter v) {
        filter=v;
        return this;
    }
    public BlockCounterSettings build() {
        return new BlockCounterSettings(enabled, hide, zero, icon, breakdown, alerts, x, y, lines, refresh, threshold, position, mode, sort, color, filter);
    }
}
