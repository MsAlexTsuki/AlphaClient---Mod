package com.alpharip.staffmod.prototypes.budget;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Applies request filters without exposing mutable repository collections. */
public final class BudgetRequestQueryService {
    private final BudgetRequestRepository repository;

    public BudgetRequestQueryService(BudgetRequestRepository repository) {
        if (repository == null) throw new IllegalArgumentException("repository is required.");
        this.repository = repository;
    }

    public List<BudgetRequest> find(BudgetRequestQuery query) {
        List<BudgetRequest> result = new ArrayList<BudgetRequest>();
        for (BudgetRequest request : repository.findAll()) {
            if (query == null || matches(request, query)) result.add(request);
        }
        return Collections.unmodifiableList(result);
    }

    private boolean matches(BudgetRequest request, BudgetRequestQuery query) {
        return (query.getStatus() == null || request.getStatus() == query.getStatus())
                && (query.getCategory() == null || request.getCategory() == query.getCategory())
                && (query.getRequesterId() == null || query.getRequesterId().equals(request.getRequesterId()))
                && (query.getCurrency() == null || query.getCurrency().equalsIgnoreCase(request.getRequested().getCurrency()));
    }
}
