package com.alpharip.staffmod.prototypes.blockitemdrop;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Reports incomplete local wiring and policy states requiring operator attention. */
public final class DropDiagnostics {
    public List<String> inspect(
            DropSettings settings,
            DropRuleRegistry rules,
            DropPermission permission) {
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
