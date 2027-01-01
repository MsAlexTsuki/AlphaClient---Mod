package com.alpharip.staffmod.prototypes.budget;

import java.util.List;

/** Append-only audit storage boundary. */
public interface BudgetAuditRepository {
    void append(BudgetAuditEntry entry);
    List<BudgetAuditEntry> findAll();
}
