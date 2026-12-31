package com.alpharip.staffmod.prototypes.borderlessfullscreen;

/** Immutable policy settings for window mode transitions. */
public final class WindowSettings {
    private final boolean enabled;
    private final boolean allowExclusiveFullscreen;
    private final boolean restoreOnFailure;
    private final WindowMode defaultMode;
    private final WindowStyle defaultStyle;

    public WindowSettings(boolean enabled, boolean allowExclusiveFullscreen, boolean restoreOnFailure,
                          WindowMode defaultMode, WindowStyle defaultStyle) {
        if (defaultMode == null || defaultStyle == null) {
            throw new IllegalArgumentException("Default mode and style are required");
        }
        this.enabled = enabled;
        this.allowExclusiveFullscreen = allowExclusiveFullscreen;
        this.restoreOnFailure = restoreOnFailure;
        this.defaultMode = defaultMode;
        this.defaultStyle = defaultStyle;
    }

    public static WindowSettings defaults() {
        return new WindowSettings(true, false, true, WindowMode.BORDERLESS_FULLSCREEN, WindowStyle.DEFAULT);
    }

    public boolean isEnabled() { return enabled; }
    public boolean isAllowExclusiveFullscreen() { return allowExclusiveFullscreen; }
    public boolean isRestoreOnFailure() { return restoreOnFailure; }
    public WindowMode getDefaultMode() { return defaultMode; }
    public WindowStyle getDefaultStyle() { return defaultStyle; }
}
