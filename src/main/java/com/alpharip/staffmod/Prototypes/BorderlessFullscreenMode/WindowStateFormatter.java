package com.alpharip.staffmod.prototypes.borderlessfullscreen;

/** Human-readable representation of a captured window state. */
public final class WindowStateFormatter {
    public String format(WindowState state) {
        if (state == null) {
            return "Window state unavailable";
        }
        return "mode=" + state.getMode()
                + ", style=" + state.getStyle()
                + ", display=" + state.getDisplayId()
                + ", bounds=" + state.getBounds()
                + ", visible=" + state.isVisible();
    }
}
