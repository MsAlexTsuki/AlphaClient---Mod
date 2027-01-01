package com.alpharip.staffmod.prototypes.budget;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Append-only in-memory audit log. */
public final class InMemoryBudgetAuditRepository implements BudgetAuditRepository {
    private final List<BudgetAuditEntry> entries = new ArrayList<BudgetAuditEntry>();

    public synchronized void append(BudgetAuditEntry entry) {
        if (entry == null) throw new IllegalArgumentException("entry is required.");
        entries.add(entry);
    }

    public synchronized List<BudgetAuditEntry> findAll() {
        return Collections.unmodifiableList(new ArrayList<BudgetAuditEntry>(entries));
    }
}
