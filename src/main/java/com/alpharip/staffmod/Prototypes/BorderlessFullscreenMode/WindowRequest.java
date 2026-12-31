package com.alpharip.staffmod.prototypes.borderlessfullscreen;

/** Requested window mode and optional explicit windowed bounds. */
public final class WindowRequest {
    private final WindowMode mode;
    private final WindowStyle style;
    private final String displayId;
    private final WindowBounds windowedBounds;

    public WindowRequest(WindowMode mode, WindowStyle style, String displayId, WindowBounds windowedBounds) {
        if (mode == null || style == null || displayId == null || displayId.trim().isEmpty()) {
            throw new IllegalArgumentException("Mode, style, and display ID are required");
        }
        this.mode = mode;
        this.style = style;
        this.displayId = displayId.trim();
        this.windowedBounds = windowedBounds;
    }

    public WindowMode getMode() { return mode; }
    public WindowStyle getStyle() { return style; }
    public String getDisplayId() { return displayId; }
    public WindowBounds getWindowedBounds() { return windowedBounds; }
}
