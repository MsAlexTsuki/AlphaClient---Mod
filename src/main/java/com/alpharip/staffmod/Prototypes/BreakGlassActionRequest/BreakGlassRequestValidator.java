package com.alpharip.staffmod.prototypes.breakglass;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;

/** Validates request content and local input limits before persistence. */
public final class BreakGlassRequestValidator {
    public BreakGlassValidationResult validate(BreakGlassRequester requester, String reason,
                                                Set<BreakGlassScope> scopes,
                                                BreakGlassSettings settings) {
        List<BreakGlassValidationIssue> issues = new ArrayList<BreakGlassValidationIssue>();
        if (requester == null) issues.add(issue("requester", "A requester is required."));
        if (reason == null || reason.trim().isEmpty()) {
            issues.add(issue("reason", "A reason is required."));
        } else if (settings != null && reason.trim().length() > settings.getMaximumReasonLength()) {
            issues.add(issue("reason", "The reason exceeds the configured length."));
        }
        if (scopes == null || scopes.isEmpty()) {
            issues.add(issue("scopes", "At least one requested scope is required."));
        } else if (scopes.contains(null)) {
            issues.add(issue("scopes", "Requested scopes cannot contain null."));
        }
        if (settings == null) issues.add(issue("settings", "Workflow settings are required."));
        return new BreakGlassValidationResult(issues);
    }

    private BreakGlassValidationIssue issue(String field, String message) {
        return new BreakGlassValidationIssue(field, message);
    }
}
