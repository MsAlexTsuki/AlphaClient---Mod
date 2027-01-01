package com.alpharip.staffmod.prototypes.budget;

import java.util.List;

/** Storage boundary for budget requests. */
public interface BudgetRequestRepository {
    boolean contains(String id);
    void insert(BudgetRequest request);
    void update(BudgetRequest request);
    BudgetRequest find(String id);
    List<BudgetRequest> findAll();
}
