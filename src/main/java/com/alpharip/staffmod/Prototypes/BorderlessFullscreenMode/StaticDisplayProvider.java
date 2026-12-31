package com.alpharip.staffmod.prototypes.borderlessfullscreen;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Deterministic display provider for local prototypes and tests. */
public final class StaticDisplayProvider implements DisplayProvider {
    private final Map<String, DisplayInfo> displays = new LinkedHashMap<String, DisplayInfo>();

    public StaticDisplayProvider(List<DisplayInfo> initialDisplays) {
        if (initialDisplays != null) {
            for (DisplayInfo display : initialDisplays) {
                register(display);
            }
        }
    }

    public synchronized void register(DisplayInfo display) {
        if (display == null) {
            throw new IllegalArgumentException("display is required");
        }
        displays.put(display.getId(), display);
    }

    @Override
    public synchronized List<DisplayInfo> getDisplays() {
        return Collections.unmodifiableList(new ArrayList<DisplayInfo>(displays.values()));
    }

    @Override
    public synchronized DisplayInfo getDisplay(String displayId) {
        return displayId == null ? null : displays.get(displayId);
    }
}
