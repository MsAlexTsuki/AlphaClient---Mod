package com.alpharip.staffmod.prototypes.budget;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/** Synchronized in-memory allocation repository. */
public final class InMemoryBudgetAllocationRepository implements BudgetAllocationRepository {
    private final Map<String, BudgetAllocation> budgets = new LinkedHashMap<String, BudgetAllocation>();

    public synchronized BudgetAllocation find(String key) { return budgets.get(key); }

    public synchronized void save(BudgetAllocation allocation) {
        if (allocation == null) throw new IllegalArgumentException("allocation is required.");
        budgets.put(allocation.getKey(), allocation);
    }

    public synchronized List<BudgetAllocation> findAll() {
        return Collections.unmodifiableList(new ArrayList<BudgetAllocation>(budgets.values()));
    }
}
