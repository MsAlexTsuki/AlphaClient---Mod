package com.alpharip.staffmod.prototypes.borderlessfullscreen;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Checks requests against display capabilities and current policy. */
public final class WindowTransitionValidator {
    public List<String> validate(WindowRequest request, DisplayInfo display, WindowSettings settings) {
        List<String> issues = new ArrayList<String>();
        if (request == null) {
            issues.add("Window request is missing");
            return Collections.unmodifiableList(issues);
        }
        if (settings == null || !settings.isEnabled()) {
            issues.add("Window mode transitions are disabled");
            return Collections.unmodifiableList(issues);
        }
        if (display == null) {
            issues.add("Requested display was not found");
            return Collections.unmodifiableList(issues);
        }
        if (!display.supports(request.getMode())) {
            issues.add("Display does not support requested mode");
        }
        if (request.getMode() == WindowMode.EXCLUSIVE_FULLSCREEN
                && !settings.isAllowExclusiveFullscreen()) {
            issues.add("Exclusive fullscreen is disabled by policy");
        }
        if (request.getMode() == WindowMode.WINDOWED && request.getWindowedBounds() == null) {
            issues.add("Windowed mode requires explicit bounds");
        }
        return Collections.unmodifiableList(issues);
    }
}
