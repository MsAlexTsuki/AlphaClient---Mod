package com.alpharip.staffmod.prototypes.borderlessfullscreen;

/** Immutable observed window state returned by a backend. */
public final class WindowState {
    private final WindowMode mode;
    private final WindowStyle style;
    private final String displayId;
    private final WindowBounds bounds;
    private final boolean visible;

    public WindowState(WindowMode mode, WindowStyle style, String displayId,
                       WindowBounds bounds, boolean visible) {
        if (mode == null || style == null || displayId == null || displayId.trim().isEmpty() || bounds == null) {
            throw new IllegalArgumentException("Complete window state is required");
        }
        this.mode = mode;
        this.style = style;
        this.displayId = displayId.trim();
        this.bounds = bounds;
        this.visible = visible;
    }

    public WindowMode getMode() { return mode; }
    public WindowStyle getStyle() { return style; }
    public String getDisplayId() { return displayId; }
    public WindowBounds getBounds() { return bounds; }
    public boolean isVisible() { return visible; }
}
