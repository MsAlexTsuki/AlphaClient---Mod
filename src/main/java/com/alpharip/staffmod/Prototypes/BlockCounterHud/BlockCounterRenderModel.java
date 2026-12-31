package com.alpharip.staffmod.prototypes.blockcounterhud;
import java.util.*;
public final class BlockCounterRenderModel {
    private final List<BlockCounterRenderRow>rows;
    private final int x, y, width, height;
    private final boolean visible;
    public BlockCounterRenderModel(List<BlockCounterRenderRow>r, int x, int y, int w, int h, boolean v) {
        rows=Collections.unmodifiableList(new ArrayList<BlockCounterRenderRow>(r));
        this.x=x;
        this.y=y;
        width=w;
        height=h;
        visible=v;
    }
    public List<BlockCounterRenderRow>getRows() {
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
