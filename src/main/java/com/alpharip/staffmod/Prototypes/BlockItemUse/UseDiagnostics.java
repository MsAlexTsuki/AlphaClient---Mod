package com.alpharip.staffmod.prototypes.blockitemuse;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Reports missing policy dependencies and enabled configurations without rules. */
public final class UseDiagnostics {
    public List<String> inspect(
            UseSettings settings,
            UseRuleRegistry rules,
            UsePermission permission) {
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
            issues.add("No rules configured; fallback applies");
        }

        return Collections.unmodifiableList(issues);
    }
}
