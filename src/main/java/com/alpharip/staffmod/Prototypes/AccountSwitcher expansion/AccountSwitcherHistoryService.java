package com.alpharip.staffmod.accountswitchexpansion;

import java.util.ArrayList;
import java.util.List;

public final class AccountSwitcherHistoryService {
    private final AccountActivityRepository repository;
    public AccountSwitcherHistoryService(AccountActivityRepository repository) {
        if (repository == null) throw new IllegalArgumentException("Repository is required.");
        this.repository = repository;
    }
    public List<AccountActivityEvent> search(AccountSwitcherHistoryQuery query) {
        if (query == null) throw new IllegalArgumentException("Query is required.");
        List<AccountActivityEvent> result = new ArrayList<AccountActivityEvent>();
        for (AccountActivityEvent event : repository.getAll()) {
            if (!query.getAccountKey().isEmpty()
                    && !query.getAccountKey().equals(event.getAccountKey())) continue;
            if (query.getType() != null && query.getType() != event.getType()) continue;
            result.add(event);
            if (result.size() >= query.getLimit()) break;
        }
        return result;
    }
}
