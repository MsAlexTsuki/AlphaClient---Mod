package com.alpharip.staffmod.prototypes.breakglass;

import java.util.List;
import java.util.Set;

/** UI-neutral facade for submitting, reviewing, cancelling and querying requests. */
public final class BreakGlassWorkflowFacade {
    private final BreakGlassService service;
    private final BreakGlassQueryService queries;

    public BreakGlassWorkflowFacade(BreakGlassService service, BreakGlassQueryService queries) {
        if (service == null || queries == null) {
            throw new IllegalArgumentException("service and queries are required");
        }
        this.service = service;
        this.queries = queries;
    }

    public BreakGlassOperationResult submit(BreakGlassRequester requester, String reason,
                                            Set<BreakGlassScope> scopes) {
        return service.create(requester, reason, scopes);
    }

    public BreakGlassOperationResult review(String requestId, String reviewerId,
                                            BreakGlassDecisionType decision, String note) {
        return service.review(requestId, reviewerId, decision, note);
    }

    public BreakGlassOperationResult cancel(String requestId, String requesterId) {
        return service.cancel(requestId, requesterId);
    }

    public List<BreakGlassRequestRecord> list(BreakGlassRequestQuery query) {
        return queries.find(query);
    }
}
