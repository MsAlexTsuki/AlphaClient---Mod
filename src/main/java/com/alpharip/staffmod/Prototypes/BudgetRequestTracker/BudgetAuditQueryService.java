package com.alpharip.staffmod.prototypes.budget;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Read-only audit filtering by subject and actor. */
public final class BudgetAuditQueryService {
    private final BudgetAuditRepository repository;

    public BudgetAuditQueryService(BudgetAuditRepository repository) {
        if (repository == null) throw new IllegalArgumentException("repository is required.");
        this.repository = repository;
    }

    public List<BudgetAuditEntry> find(String subjectId, String actorId) {
        List<BudgetAuditEntry> result = new ArrayList<BudgetAuditEntry>();
        for (BudgetAuditEntry entry : repository.findAll()) {
            if ((subjectId == null || subjectId.equals(entry.getSubjectId()))
                    && (actorId == null || actorId.equals(entry.getActorId()))) result.add(entry);
        }
        return Collections.unmodifiableList(result);
    }
}
