package com.alpharip.staffmod.prototypes.borderlessfullscreen;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Validates policy combinations before the module is started. */
public final class WindowSettingsValidator {
    public List<String> validate(WindowSettings settings) {
        List<String> issues = new ArrayList<String>();
        if (settings == null) {
            issues.add("Window settings are missing");
        } else if (settings.getDefaultMode() == WindowMode.EXCLUSIVE_FULLSCREEN
                && !settings.isAllowExclusiveFullscreen()) {
            issues.add("Exclusive fullscreen is the default but is disabled by policy");
        }
        return Collections.unmodifiableList(issues);
    }
}
