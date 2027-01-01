package com.alpharip.staffmod.prototypes.budget;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Synchronized in-memory request repository for prototype execution. */
public final class InMemoryBudgetRequestRepository implements BudgetRequestRepository {
    private final Map<String, BudgetRequest> requests = new LinkedHashMap<String, BudgetRequest>();

    public synchronized boolean contains(String id) { return requests.containsKey(id); }

    public synchronized void insert(BudgetRequest request) {
        if (request == null || requests.containsKey(request.getId())) {
            throw new IllegalArgumentException("Request is null or its ID already exists.");
        }
        requests.put(request.getId(), request);
    }

    public synchronized void update(BudgetRequest request) {
        if (request == null || !requests.containsKey(request.getId())) {
            throw new IllegalArgumentException("Request does not exist.");
        }
        requests.put(request.getId(), request);
    }

    public synchronized BudgetRequest find(String id) { return requests.get(id); }

    public synchronized List<BudgetRequest> findAll() {
        return Collections.unmodifiableList(new ArrayList<BudgetRequest>(requests.values()));
    }
}
