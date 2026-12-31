package com.alpharip.staffmod.prototypes.blockcounterhud;
public final class BlockCounterSettings {
    private final boolean enabled, hideInDebug, showZero, showIcon, showBreakdown, showAlerts;
    private final int x, y, maxLines, refreshTicks, warningThreshold;
    private final BlockCounterPosition position;
    private final BlockCounterDisplayMode mode;
    private final BlockCounterSortMode sort;
    private final BlockCounterColor color;
    private final BlockCounterFilter filter;
    public BlockCounterSettings(boolean enabled, boolean hide, boolean zero, boolean icon, boolean breakdown, boolean alerts, int x, int y, int lines, int refresh, int threshold, BlockCounterPosition pos, BlockCounterDisplayMode mode, BlockCounterSortMode sort, BlockCounterColor color, BlockCounterFilter filter) {
        this.enabled=enabled;
        hideInDebug=hide;
        showZero=zero;
        showIcon=icon;
        showBreakdown=breakdown;
        showAlerts=alerts;
        this.x=x;
        this.y=y;
        maxLines=lines;
        refreshTicks=refresh;
        warningThreshold=threshold;
        position=pos;
        this.mode=mode;
        this.sort=sort;
        this.color=color;
        this.filter=filter;
    }
    public static BlockCounterSettings defaults() {
        return new BlockCounterSettings(true, true, false, false, true, false, 6, 6, 8, 10, 0, BlockCounterPosition.TOP_LEFT, BlockCounterDisplayMode.TOTAL_AND_TYPES, BlockCounterSortMode.COUNT_DESCENDING, BlockCounterColor.white(), BlockCounterFilter.defaults());
    }
    public boolean isEnabled() {
        return enabled;
    }
    public boolean hideInDebug() {
        return hideInDebug;
    }
    public boolean showZero() {
        return showZero;
    }
    public boolean showIcon() {
        return showIcon;
    }
    public boolean showBreakdown() {
        return showBreakdown;
    }
    public boolean showAlerts() {
        return showAlerts;
    }
    public int getX() {
        return x;
    }
    public int getY() {
        return y;
    }
    public int getMaxLines() {
        return maxLines;
    }
    public int getRefreshTicks() {
        return refreshTicks;
    }
    public int getWarningThreshold() {
        return warningThreshold;
    }
    public BlockCounterPosition getPosition() {
        return position;
    }
    public BlockCounterDisplayMode getMode() {
        return mode;
    }
    public BlockCounterSortMode getSort() {
        return sort;
    }
    public BlockCounterColor getColor() {
        return color;
    }
    public BlockCounterFilter getFilter() {
        return filter;
    }
}
