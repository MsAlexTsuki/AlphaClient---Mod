package com.alpharip.staffmod.prototypes.budget;

import java.util.List;

/** Storage boundary for budget allocations. */
public interface BudgetAllocationRepository {
    BudgetAllocation find(String key);
    void save(BudgetAllocation allocation);
    List<BudgetAllocation> findAll();
}
