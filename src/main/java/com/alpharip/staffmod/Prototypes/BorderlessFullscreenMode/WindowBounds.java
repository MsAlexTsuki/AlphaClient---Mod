package com.alpharip.staffmod.prototypes.borderlessfullscreen;

/** Immutable display-space rectangle. */
public final class WindowBounds {
    private final int x;
    private final int y;
    private final int width;
    private final int height;

    public WindowBounds(int x, int y, int width, int height) {
        if (width <= 0 || height <= 0) {
            throw new IllegalArgumentException("Window dimensions must be positive");
        }
        this.x = x;
        this.y = y;
        this.width = width;
        this.height = height;
    }

    public int getX() { return x; }
    public int getY() { return y; }
    public int getWidth() { return width; }
    public int getHeight() { return height; }

    @Override
    public String toString() {
        return x + "," + y + " " + width + "x" + height;
    }
}
