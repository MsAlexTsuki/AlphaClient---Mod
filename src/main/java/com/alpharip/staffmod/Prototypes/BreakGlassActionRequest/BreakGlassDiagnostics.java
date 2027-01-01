package com.alpharip.staffmod.prototypes.breakglass;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Non-mutating checks for missing or unsafe workflow integrations. */
public final class BreakGlassDiagnostics {
    public List<String> inspect(BreakGlassStore store, BreakGlassAuditStore audit,
                                BreakGlassReviewerAuthorizer authorizer,
                                boolean sharedStorageConfigured,
                                boolean serverReviewConfigured) {
        List<String> issues = new ArrayList<String>();
        if (store == null) issues.add("Request storage is not configured.");
        if (audit == null) issues.add("Audit storage is not configured.");
        if (authorizer == null) issues.add("Reviewer authorization is not configured.");
        if (authorizer instanceof DenyAllBreakGlassReviewerAuthorizer) {
            issues.add("The configured reviewer authorizer denies every reviewer.");
        }
        if (!sharedStorageConfigured) issues.add("Shared Supabase storage is not configured.");
        if (!serverReviewConfigured) issues.add("Trusted server-side review is not configured.");
        return Collections.unmodifiableList(issues);
    }
}
