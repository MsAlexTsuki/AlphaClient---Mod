package com.alpharip.staffmod.prototypes.borderlessfullscreen;

import java.util.Collections;
import java.util.EnumSet;
import java.util.Set;

/** Snapshot of a display discovered by a DisplayProvider. */
public final class DisplayInfo {
    private final String id;
    private final String name;
    private final WindowBounds bounds;
    private final boolean primary;
    private final Set<WindowMode> supportedModes;

    public DisplayInfo(String id, String name, WindowBounds bounds,
                       boolean primary, Set<WindowMode> supportedModes) {
        if (id == null || id.trim().isEmpty() || name == null || name.trim().isEmpty()
                || bounds == null || supportedModes == null || supportedModes.isEmpty()) {
            throw new IllegalArgumentException("Display identity, bounds, and supported modes are required");
        }
        this.id = id.trim();
        this.name = name.trim();
        this.bounds = bounds;
        this.primary = primary;
        this.supportedModes = Collections.unmodifiableSet(EnumSet.copyOf(supportedModes));
    }

    public String getId() { return id; }
    public String getName() { return name; }
    public WindowBounds getBounds() { return bounds; }
    public boolean isPrimary() { return primary; }
    public Set<WindowMode> getSupportedModes() { return supportedModes; }
    public boolean supports(WindowMode mode) { return supportedModes.contains(mode); }
}
