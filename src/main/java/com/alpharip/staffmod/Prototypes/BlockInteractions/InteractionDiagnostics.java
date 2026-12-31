package com.alpharip.staffmod.prototypes.blockinteractions;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Reports missing policy dependencies and enabled configurations without rules. */
public final class InteractionDiagnostics {
    public List<String> inspect(
            InteractionSettings settings,
            InteractionRuleRegistry rules,
            InteractionPermission permission) {
        List<String> issues = new ArrayList<String>();

        if (settings == null) {
            issues.add("Settings missing");
        }
        if (rules == null) {
            issues.add("Rule registry missing");
        }
        if (permission == null) {
            issues.add("Permission provider missing");
        }
        if (settings != null && settings.isEnabled()
                && rules != null && rules.ordered().isEmpty()) {
            issues.add("No rules configured; fallback decision applies");
        }

        return Collections.unmodifiableList(issues);
    }
}
