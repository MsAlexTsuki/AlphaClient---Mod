package com.alpharip.staffmod.prototypes.borderlessfullscreen;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Non-mutating checks of the prototype's runtime dependencies and display state. */
public final class WindowDiagnostics {
    public List<String> inspect(WindowSettings settings, DisplayProvider displays,
                                WindowBackend backend, WindowHistoryStore history) {
        List<String> issues = new ArrayList<String>();
        if (settings == null) {
            issues.add("Window settings are missing");
        }
        if (displays == null) {
            issues.add("Display provider is missing");
        } else if (displays.getDisplays().isEmpty()) {
            issues.add("No displays are registered");
        }
        if (backend == null) {
            issues.add("Window backend is missing");
        } else if (backend.getCurrentState() == null) {
            issues.add("Backend has no current window state");
        }
        if (history == null) {
            issues.add("Transition history store is missing");
        }
        return Collections.unmodifiableList(issues);
    }
}
