package com.alpharip.staffmod.prototypes.blockcounterhud;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Immutable positioned render model passed to the eventual HUD drawing adapter. */
public final class BlockCounterRenderModel {
    private final List<BlockCounterRenderRow> rows;
    private final int x;
    private final int y;
    private final int width;
    private final int height;
    private final boolean visible;

    public BlockCounterRenderModel(
            List<BlockCounterRenderRow> rows,
            int x,
            int y,
            int width,
            int height,
            boolean visible) {
        if (rows == null || width < 0 || height < 0) {
            throw new IllegalArgumentException("Render rows and non-negative dimensions are required.");
        }
        this.rows = Collections.unmodifiableList(
                new ArrayList<BlockCounterRenderRow>(rows));
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
        this.visible = visible;
    }

    public List<BlockCounterRenderRow> getRows() {
        return rows;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public boolean isVisible() {
        return visible;
    }
}
