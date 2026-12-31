package com.alpharip.staffmod.prototypes.borderlessfullscreen;

/** Small policy facade for deriving a request from the configured defaults. */
public final class WindowModePolicy {
    private final WindowSettings settings;

    public WindowModePolicy(WindowSettings settings) {
        if (settings == null) {
            throw new IllegalArgumentException("settings are required");
        }
        this.settings = settings;
    }

    public WindowRequest defaultRequest(String displayId, WindowBounds windowedBounds) {
        return new WindowRequest(settings.getDefaultMode(), settings.getDefaultStyle(),
                displayId, windowedBounds);
    }

    public boolean isModeAllowed(WindowMode mode) {
        return mode != null && (mode != WindowMode.EXCLUSIVE_FULLSCREEN
                || settings.isAllowExclusiveFullscreen());
    }
}
