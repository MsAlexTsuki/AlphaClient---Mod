package com.alpharip.staffmod.prototypes.blockcounterhud;

/** Fluent builder for immutable block-counter HUD settings. */
public final class BlockCounterSettingsBuilder {
    private boolean enabled = true;
    private boolean hideInDebug = true;
    private boolean showZero;
    private boolean showIcon;
    private boolean showBreakdown = true;
    private boolean showAlerts;
    private int x = 6;
    private int y = 6;
    private int maxLines = 8;
    private int refreshTicks = 10;
    private int warningThreshold;
    private BlockCounterPosition position = BlockCounterPosition.TOP_LEFT;
    private BlockCounterDisplayMode mode = BlockCounterDisplayMode.TOTAL_AND_TYPES;
    private BlockCounterSortMode sort = BlockCounterSortMode.COUNT_DESCENDING;
    private BlockCounterColor color = BlockCounterColor.white();
    private BlockCounterFilter filter = BlockCounterFilter.defaults();

    public BlockCounterSettingsBuilder enabled(boolean value) {
        enabled = value;
        return this;
    }

    public BlockCounterSettingsBuilder hideInDebug(boolean value) {
        hideInDebug = value;
        return this;
    }

    public BlockCounterSettingsBuilder showZero(boolean value) {
        showZero = value;
        return this;
    }

    public BlockCounterSettingsBuilder showIcon(boolean value) {
        showIcon = value;
        return this;
    }

    public BlockCounterSettingsBuilder showBreakdown(boolean value) {
        showBreakdown = value;
        return this;
    }

    public BlockCounterSettingsBuilder showAlerts(boolean value) {
        showAlerts = value;
        return this;
    }

    public BlockCounterSettingsBuilder position(BlockCounterPosition value) {
        position = value;
        return this;
    }

    public BlockCounterSettingsBuilder coordinates(int x, int y) {
        this.x = x;
        this.y = y;
        return this;
    }

    public BlockCounterSettingsBuilder maxLines(int value) {
        maxLines = value;
        return this;
    }

    public BlockCounterSettingsBuilder refreshTicks(int value) {
        refreshTicks = value;
        return this;
    }

    public BlockCounterSettingsBuilder warningThreshold(int value) {
        warningThreshold = value;
        return this;
    }

    public BlockCounterSettingsBuilder mode(BlockCounterDisplayMode value) {
        mode = value;
        return this;
    }

    public BlockCounterSettingsBuilder sort(BlockCounterSortMode value) {
        sort = value;
        return this;
    }

    public BlockCounterSettingsBuilder color(BlockCounterColor value) {
        color = value;
        return this;
    }

    public BlockCounterSettingsBuilder filter(BlockCounterFilter value) {
        filter = value;
        return this;
    }

    public BlockCounterSettings build() {
        return new BlockCounterSettings(
                enabled, hideInDebug, showZero, showIcon, showBreakdown, showAlerts,
                x, y, maxLines, refreshTicks, warningThreshold,
                position, mode, sort, color, filter);
    }
}
