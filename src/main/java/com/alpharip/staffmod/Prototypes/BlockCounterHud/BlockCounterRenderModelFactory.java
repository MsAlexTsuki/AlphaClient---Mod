package com.alpharip.staffmod.prototypes.blockcounterhud;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Builds positioned HUD rows from an aggregate and validated display settings. */
public final class BlockCounterRenderModelFactory {
    public BlockCounterRenderModel create(
            BlockCounterAggregate aggregate,
            BlockCounterSettings settings,
            int screenWidth,
            int screenHeight,
            int textWidth,
            int lineHeight,
            boolean debug) {
        if (settings == null || !settings.isEnabled()
                || (settings.hideInDebug() && debug)
                || aggregate == null
                || (aggregate.getTotalItems() == 0 && !settings.showZero())) {
            return hiddenModel();
        }

        int safeScreenWidth = Math.max(0, screenWidth);
        int safeScreenHeight = Math.max(0, screenHeight);
        int safeTextWidth = Math.max(0, textWidth);
        int safeLineHeight = Math.max(1, lineHeight);

        List<BlockCounterRenderRow> rows = new ArrayList<BlockCounterRenderRow>();
        for (BlockCounterLine line : new BlockCounterFormatter().format(aggregate, settings)) {
            if (line == null || rows.size() >= settings.getMaxLines()) {
                break;
            }

            boolean warning = settings.getWarningThreshold() > 0
                    && line.getCount() <= settings.getWarningThreshold();
            int color = warning
                    ? BlockCounterColor.warning().getArgb()
                    : settings.getColor().getArgb();
            rows.add(new BlockCounterRenderRow(
                    line.getLabel() + ": " + line.getCount(),
                    color,
                    warning));
        }

        int x = settings.getX();
        int y = settings.getY();
        BlockCounterPosition position = settings.getPosition() == null
                ? BlockCounterPosition.TOP_LEFT
                : settings.getPosition();

        if (position == BlockCounterPosition.TOP_RIGHT
                || position == BlockCounterPosition.BOTTOM_RIGHT
                || position == BlockCounterPosition.CENTER_RIGHT) {
            x = Math.max(0, safeScreenWidth - safeTextWidth - settings.getX());
        } else if (position == BlockCounterPosition.TOP_CENTER
                || position == BlockCounterPosition.BOTTOM_CENTER) {
            x = Math.max(0, (safeScreenWidth - safeTextWidth) / 2);
        }

        if (position == BlockCounterPosition.BOTTOM_LEFT
                || position == BlockCounterPosition.BOTTOM_CENTER
                || position == BlockCounterPosition.BOTTOM_RIGHT) {
            y = Math.max(0, safeScreenHeight - rows.size() * safeLineHeight - settings.getY());
        }

        return new BlockCounterRenderModel(
                rows, x, y, safeTextWidth, rows.size() * safeLineHeight, true);
    }

    private BlockCounterRenderModel hiddenModel() {
        return new BlockCounterRenderModel(
                Collections.<BlockCounterRenderRow>emptyList(),
                0,
                0,
                0,
                0,
                false);
    }
}
