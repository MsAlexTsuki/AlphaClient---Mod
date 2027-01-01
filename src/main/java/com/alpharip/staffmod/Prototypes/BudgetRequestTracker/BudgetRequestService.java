package com.alpharip.staffmod.prototypes.budget;

import java.time.Clock;
import java.time.Instant;
import java.util.UUID;

/** Creates and retrieves budget requests without bypassing validation or duplicate-ID checks. */
public final class BudgetRequestService {
    private final BudgetRequestRepository requests;
    private final BudgetAuditRepository audit;
    private final BudgetRequestValidator validator;
    private final Clock clock;

    public BudgetRequestService(BudgetRequestRepository requests, BudgetAuditRepository audit, Clock clock) {
        if (requests == null || audit == null || clock == null) throw new IllegalArgumentException("Dependencies are required.");
        this.requests = requests;
        this.audit = audit;
        this.clock = clock;
        this.validator = new BudgetRequestValidator();
    }

    public synchronized BudgetRequestResult create(BudgetRequestDraft draft) {
        BudgetValidationResult validation = validator.validate(draft);
        if (!validation.isValid()) return new BudgetRequestResult(false, "Request validation failed.", null, validation);
        if (requests.contains(draft.getId().trim())) {
            return new BudgetRequestResult(false, "A request with this ID already exists.", null, null);
        }
        Instant now = clock.instant();
        BudgetRequest request = new BudgetRequest(draft.getId(), draft.getRequesterId(), draft.getTitle(),
                draft.getDescription(), draft.getAmount(), draft.getCategory(), now, now,
                BudgetRequestStatus.PENDING, null, "");
        requests.insert(request);
        audit.append(new BudgetAuditEntry(UUID.randomUUID().toString(), draft.getRequesterId(),
                request.getId(), BudgetAuditAction.REQUEST_CREATED, request.getRequested().toString(), now));
        return new BudgetRequestResult(true, "Request created.", request, validation);
    }

    public BudgetRequest find(String id) { return requests.find(id); }
}
